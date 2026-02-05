package parser;

import ast.Program;
import ast.expressions.Eof;
import ast.expressions.Text;
import ast.statements.Insert;
import ast.statements.JumpTo;
import ast.statements.Statement;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.junit.Test;
import parser.TextScriptLexer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class ParserTest {
    private TextScriptParser.ProgramContext parseScript(String input) {
        TextScriptLexer lexer = new TextScriptLexer(CharStreams.fromString(input));
        lexer.reset();
        TokenStream tokens = new CommonTokenStream(lexer);
        TextScriptParser parser = new TextScriptParser(tokens);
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
        Insert insertNewline = new Insert(new Text("\\n"));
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
        //TODO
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
        //TODO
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
        //TODO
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
        //TODO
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
        //TODO
    }

    // --- NEGATIVE TESTS ---

    @Test
    public void testFail_InvalidCommand() {
        // "DECLx" should trigger UNKNOWN_CMD -> Mismatched Input exception
        String input = "DECLx count\n";
        parseScript(input);
        //TODO
    }

    @Test
    public void testFail_MissingThen() {
        // Missing "THEN" in IF statement
        String input = """
                IF MATCH "cat"
                REPLACE "dog"
                END IF
                """;
        parseScript(input);
        //TODO
    }

    @Test
    public void testFail_DeclCursor() {
        // Should fail because CURSOR is not a NAME
        String input = "DECL CURSOR\n";
        parseScript(input);
        //TODO
    }


}