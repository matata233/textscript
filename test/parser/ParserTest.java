/*
 * This file is adapted from course examples and exercises:
 * (tinyVar, tinyHTML, tinyHTMLColored, and verboseTurtle-starter).
 * * Modifications have been made to support the specific requirements of this DSL.
 *
 * Acknowledgement of AI Use:
 * This file contains code modified with the assistance of Gemini (Jan-Feb 2026).
 * AI was used across the file to support code refactoring, and to improve
 * code structure, library usage, and readability.
 */

package parser;

import ast.Program;
import ast.conditions.Comparison;
import ast.conditions.Match;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.*;
import org.antlr.v4.runtime.*;
import org.junit.Test;
import parser.TextScriptLexer;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.*;

public class ParserTest {

    // Modified from https://stackoverflow.com/a/26573239
    public static class ThrowingErrorListener extends BaseErrorListener {
        public static final ThrowingErrorListener INSTANCE = new ThrowingErrorListener();
        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e)
                throws RuntimeException {
            throw new RuntimeException(msg, e);
        }
    }


    private TextScriptParser.ProgramContext parseScript(String input) {
        TextScriptLexer lexer = new TextScriptLexer(CharStreams.fromString(input));
        lexer.reset();
        lexer.removeErrorListeners();;
        lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
        TokenStream tokens = new CommonTokenStream(lexer);
        TextScriptParser parser = new TextScriptParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(ThrowingErrorListener.INSTANCE);
        return parser.program();
    }

    // Helper: Parses text and returns the Root AST Node (Program)
    private Program parseToAST(String input) {
        TextScriptParser.ProgramContext tree = parseScript(input);
        ParseTreeToAST visitor = new ParseTreeToAST();
        return visitor.visitProgram(tree);
    }
    @Test
    public void testExample1_InsertString() {
        String input = "INSERT \"Hello! \"\n"; // Needs newline at end!
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        Text textArg = new Text("Hello! ");
        Insert insertStmt = new Insert(textArg);
        List<Statement> statements = new ArrayList<>();
        statements.add(insertStmt);
        Program expectedAst = new Program(statements);
        assertEquals(expectedAst, actualAst);
    }

    @Test
    public void testExample2_JumpAndInsert() {
        String input = """
                JUMP TO EOF
                INSERT "\\n"
                INSERT "Goodbye!"
                """;
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        JumpTo jump = new JumpTo(new Eof());
        Insert insertNewline = new Insert(new Text("\n"));
        Insert insertGoodbye = new Insert(new Text("Goodbye!"));
        List<Statement> statements = new ArrayList<>();
        statements.add(jump);
        statements.add(insertNewline);
        statements.add(insertGoodbye);
        Program expectedAst = new Program(statements);
        assertEquals(expectedAst, actualAst);
    }

    @Test
    public void testExample3_MatchCat() {
        String input = """
                LOOP UNTIL MATCH "CAT"
                END LOOP
                IF MATCH "CAT" THEN
                INSERT "\\n"
                END IF
                """;
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        Match matchCat = new Match(new Text("CAT"));
        List<Statement> loopBody = new ArrayList<>();
        LoopUntil loopStmt = new LoopUntil(matchCat, loopBody);
        Insert insertNewline = new Insert(new Text("\n"));
        List<Statement> ifBody = new ArrayList<>();
        ifBody.add(insertNewline);
        IfThen ifStmt = new IfThen(new Match(new Text("CAT")), ifBody);
        List<Statement> statements = new ArrayList<>();
        statements.add(loopStmt);
        statements.add(ifStmt);
        Program expectedAst = new Program(statements);
        assertEquals(expectedAst, actualAst);
    }

    @Test
    public void testExample4_ReplacePeriods() {
        String input = """
                LOOP UNTIL CURSOR = EOF
                IF MATCH "." THEN
                REPLACE ","
                END IF
                END LOOP
                """;
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        Replace replaceComma = new Replace(new Text(","));
        Match matchPeriod = new Match(new Text("."));
        List<Statement> ifBody = new ArrayList<>();
        ifBody.add(replaceComma);
        IfThen ifStmt = new IfThen(matchPeriod, ifBody);
        Comparison loopCondition = new Comparison(
                new Cursor(),
                ComparisonOperator.EQ,
                new Eof()
        );
        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(ifStmt);
        LoopUntil loopStmt = new LoopUntil(loopCondition, loopBody);
        List<Statement> programStatements = new ArrayList<>();
        programStatements.add(loopStmt);
        Program expectedAst = new Program(programStatements);
        assertEquals(expectedAst, actualAst);
    }

    @Test
    public void testExample5_CountVariableAndMath() {
        String input = """
                DECL count
                LET count, 0
                LOOP UNTIL count = 3
                IF MATCH "cat" THEN
                REPLACE "CAT"
                LET count, count + 1
                END IF
                END LOOP
                """;
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        Decl declCount = new Decl(new Name("count"));
        Let letCountZero = new Let(new Name("count"), new Number(0));
        Replace replaceCat = new Replace(new Text("CAT"));
        MathOperation addOne = new MathOperation(
                new Name("count"),
                new Number(1),
                MathOperator.ADD // Check if your enum is MathOp or MathOperator
        );
        Let letCountInc = new Let(new Name("count"), addOne);
        List<Statement> ifBody = new ArrayList<>();
        ifBody.add(replaceCat);
        ifBody.add(letCountInc);
        IfThen ifStmt = new IfThen(new Match(new Text("cat")), ifBody);
        Comparison loopCond = new Comparison(
                new Name("count"),
                ComparisonOperator.EQ,
                new Number(3)
        );
        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(ifStmt); // The IF is inside the LOOP
        LoopUntil loopStmt = new LoopUntil(loopCond, loopBody);
        List<Statement> statements = new ArrayList<>();
        statements.add(declCount);
        statements.add(letCountZero);
        statements.add(loopStmt);
        Program expectedAst = new Program(statements);
        assertEquals(expectedAst, actualAst);
    }

    @Test
    public void testExample6_RemoveWhitespace() {
        String input = """
                LOOP UNTIL CURSOR = EOF
                IF MATCH " " THEN
                REPLACE ""
                END IF
                END LOOP
                """;
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        Replace replaceEmpty = new Replace(new Text(""));
        Match matchSpace = new Match(new Text(" "));
        List<Statement> ifBody = new ArrayList<>();
        ifBody.add(replaceEmpty);
        IfThen ifStmt = new IfThen(matchSpace, ifBody);
        Comparison loopCond = new Comparison(
                new Cursor(),
                ComparisonOperator.EQ,
                new Eof()
        );
        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(ifStmt);
        LoopUntil loopStmt = new LoopUntil(loopCond, loopBody);
        List<Statement> statements = new ArrayList<>();
        statements.add(loopStmt);
        Program expectedAst = new Program(statements);
        assertEquals(expectedAst, actualAst);
    }

    @Test
    public void testExample7_ComplexLogic() {
        String input = """
            DECL count
            LET count, 0
            LOOP UNTIL CURSOR = EOF
            IF MATCH "," THEN
            REPLACE ";"
            LET count, count + 1
            END IF
            IF count = 3 THEN
            INSERT "\\n"
            LET count, 0
            END IF
            END LOOP
            """;
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        Decl declCount = new Decl(new Name("count"));
        Let letCountZero = new Let(new Name("count"), new Number(0));
        Replace replaceSemi = new Replace(new Text(";"));
        MathOperation addOne = new MathOperation(
                new Name("count"),
                new Number(1),
                MathOperator.ADD
        );
        Let letCountInc = new Let(new Name("count"), addOne);
        List<Statement> ifBody1 = new ArrayList<>();
        ifBody1.add(replaceSemi);
        ifBody1.add(letCountInc);
        IfThen ifComma = new IfThen(new Match(new Text(",")), ifBody1);
        Comparison countEq3 = new Comparison(
                new Name("count"),
                ComparisonOperator.EQ,
                new Number(3)
        );
        Insert insertNewline = new Insert(new Text("\n"));
        Let letCountReset = new Let(new Name("count"), new Number(0));
        List<Statement> ifBody2 = new ArrayList<>();
        ifBody2.add(insertNewline);
        ifBody2.add(letCountReset);
        IfThen ifCount = new IfThen(countEq3, ifBody2);
        Comparison loopCond = new Comparison(
                new Cursor(),
                ComparisonOperator.EQ,
                new Eof()
        );
        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(ifComma);
        loopBody.add(ifCount); // Important: Added AFTER the first IF
        LoopUntil loopStmt = new LoopUntil(loopCond, loopBody);
        List<Statement> statements = new ArrayList<>();
        statements.add(declCount);
        statements.add(letCountZero);
        statements.add(loopStmt);
        Program expectedAst = new Program(statements);
        assertEquals(expectedAst, actualAst);
    }

    @Test
    public void testExample8_MathPrecedence() {
        String input = """
                DECL x
                LET x, 2 + 3 * 4
                """;
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        Decl decl = new Decl(new Name("x"));
        MathOperation mult = new MathOperation(
                new Number(3),
                new Number(4),
                MathOperator.MULTIPLY
        );
        MathOperation add = new MathOperation(
                new Number(2),
                mult,
                MathOperator.ADD
        );
        Let letStmt = new Let(new Name("x"), add);
        List<Statement> statements = new ArrayList<>();
        statements.add(decl);
        statements.add(letStmt);
        Program expectedAst = new Program(statements);
        assertEquals(expectedAst, actualAst);
    }

    @Test
    public void testExample8_EscapeDoubleQuote() {
        String input = """
                DECL x
                LET x, "he said \\"hello\\"."
                DECL y
                LET y, "/\\""
                """;
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));

        Program actualAst = parseToAST(input);
        Let letX = new Let(new Name("x"), new Text("he said \"hello\"."));
        Let letY = new Let(new Name("y"), new Text("/\""));
        List<Statement> statements = new ArrayList<>();
        statements.add(new Decl(new Name("x")));
        statements.add(letX);
        statements.add(new Decl(new Name("y")));
        statements.add(letY);
        Program expectedAst = new Program(statements);

        assertEquals(expectedAst, actualAst);
    }

    // --- NEGATIVE TESTS ---

    @Test
    public void testFail_InvalidCommand() {
        // "DECLx" should trigger UNKNOWN_CMD -> Mismatched Input exception
        String input = "DECLx count\n";
        try {
            parseScript(input);
            fail();
        } catch (Exception e) {
            assertEquals("mismatched input 'DECLx' expecting {<EOF>, DECL, LET, INSERT, REPLACE, DELETE, JUMP_TO, IF, LOOP_UNTIL, STMT_NEWLINE}", e.getMessage());
        }
    }

    @Test
    public void testFail_MissingThen() {
        // Missing "THEN" in IF statement
        String input = """
                IF MATCH "cat"
                REPLACE "dog"
                END IF
                """;
        try {
            parseScript(input);
            fail();
        } catch (Exception e) {
            assertEquals("mismatched input '\\n' expecting {'THEN', '+', '-', '*', '/'}", e.getMessage());
        }
    }

    @Test
    public void testFail_DeclCursor() {
        // Should fail because CURSOR is not a NAME
        String input = "DECL CURSOR\n";
        try {
            parseScript(input);
            fail();
        } catch (Exception e) {
            assertEquals("mismatched input 'CURSOR' expecting NAME", e.getMessage());
        }
    }

    @Test
    public void testFail_MissingEscapeDoubleQuote() {
        String input = """
                DECL x
                LET x, "he said "hello"."
                DECL y
                LET y, "/""
                """;
        try {
            parseScript(input);
            fail();
        } catch (Exception e) {
            assertEquals("mismatched input 'hello' expecting {'+', '-', '*', '/', NEWLINE}", e.getMessage());
        }
    }

}