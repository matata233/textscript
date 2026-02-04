package parser;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.junit.Test;
import parser.TextScriptLexer;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class ParserTest {
// TODO: build the actual test after AST is defined
    private TextScriptParser.ProgramContext parseScript(String input) {
        TextScriptLexer lexer = new TextScriptLexer(CharStreams.fromString(input));
        lexer.reset();
        TokenStream tokens = new CommonTokenStream(lexer);
        TextScriptParser parser = new TextScriptParser(tokens);
        return parser.program();
    }
    @Test
    public void testExample1_InsertString() {
        String input = "INSERT \"Hello! \"\n"; // Needs newline at end!
        TextScriptParser.ProgramContext tree = parseScript(input);
        assertNotNull(tree);
        System.out.println(tree.toStringTree(new TextScriptParser(null)));
        //TODO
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
        //TODO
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