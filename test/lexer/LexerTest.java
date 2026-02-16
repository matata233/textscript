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

package lexer;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Token;
import org.junit.Test;
import parser.TextScriptLexer;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;

public class LexerTest {
    // Helper method to get non-hidden tokens
    private List<? extends Token> getTokens(String input) {
        TextScriptLexer lexer = new TextScriptLexer(CharStreams.fromString(input));
        return lexer.getAllTokens().stream()
                .filter(t -> t.getChannel() == Token.DEFAULT_CHANNEL)
                .collect(Collectors.toList());
    }

    @Test
    public void testExample1_InsertString() {
        // Example 1: Insert the text "Hello! " at the beginning of the file.
        String input = "INSERT \"Hello! \"";
        List<? extends Token> tokens = getTokens(input);

        assertEquals(2, tokens.size());
        assertEquals(TextScriptLexer.INSERT, tokens.get(0).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(1).getType());
    }

    @Test
    public void testExample2_JumpAndInsert() {
        // Example 2: Insert the text "Goodbye!" on a new line at the end of the file.
        String input = """
                JUMP TO EOF
                INSERT "\\n"
                INSERT "Goodbye!"
                """;
        List<? extends Token> tokens = getTokens(input);

        // Line 1: JUMP, TO, K_EOF, NEWLINE
        assertEquals(TextScriptLexer.JUMP_TO, tokens.get(0).getType());
        assertEquals(TextScriptLexer.K_EOF, tokens.get(1).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(2).getType());

        // Line 2: INSERT, STRING, NEWLINE
        assertEquals(TextScriptLexer.INSERT, tokens.get(3).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(4).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(5).getType());

        // Line 3: INSERT, STRING, NEWLINE
        assertEquals(TextScriptLexer.INSERT, tokens.get(6).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(7).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(8).getType());
    }

    @Test
    public void testExample3_MatchCat() {
        // Example 3: Find the first sequence of "CAT" and insert a new line after it
        String input = """
                LOOP UNTIL MATCH "CAT"
                END LOOP
                IF MATCH "CAT" THEN
                INSERT "\\n"
                END IF
                """;
        List<? extends Token> tokens = getTokens(input);

        // Line 1: LOOP UNTIL MATCH "CAT"
        // Expecting combined token LOOP_UNTIL, not separated LOOP + UNTIL
        assertEquals(TextScriptLexer.LOOP_UNTIL, tokens.get(0).getType());
        assertEquals(TextScriptLexer.MATCH, tokens.get(1).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(2).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(3).getType());

        // Line 2: END LOOP
        // Expecting combined token END_LOOP (defined in Default Mode)
        assertEquals(TextScriptLexer.END_LOOP, tokens.get(4).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(5).getType());

        // Line 3: IF MATCH "CAT" THEN
        assertEquals(TextScriptLexer.IF, tokens.get(6).getType());
        assertEquals(TextScriptLexer.MATCH, tokens.get(7).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(8).getType());
        assertEquals(TextScriptLexer.THEN, tokens.get(9).getType()); // the terminator for condition
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(10).getType());

        // Line 4: INSERT "\n"
        assertEquals(TextScriptLexer.INSERT, tokens.get(11).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(12).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(13).getType());

        // Line 5: END IF
        // Expecting combined token END_IF
        assertEquals(TextScriptLexer.END_IF, tokens.get(14).getType());
    }

    @Test
    public void testExample4_ReplacePeriods() {
        // Example 4: Replace all periods with commas
        String input = """
                LOOP UNTIL CURSOR = EOF
                IF MATCH "." THEN
                REPLACE ","
                END IF
                END LOOP
                """;
        List<? extends Token> tokens = getTokens(input);

        // Line 1: LOOP UNTIL CURSOR = EOF
        assertEquals(TextScriptLexer.LOOP_UNTIL, tokens.get(0).getType());
        assertEquals(TextScriptLexer.CURSOR, tokens.get(1).getType());
        assertEquals(TextScriptLexer.EQ, tokens.get(2).getType());
        assertEquals(TextScriptLexer.K_EOF, tokens.get(3).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(4).getType());

        // Line 2: IF MATCH "." THEN
        assertEquals(TextScriptLexer.IF, tokens.get(5).getType());
        assertEquals(TextScriptLexer.MATCH, tokens.get(6).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(7).getType()); // "."
        assertEquals(TextScriptLexer.THEN, tokens.get(8).getType());

        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(9).getType());

        // Line 3: REPLACE ","
        assertEquals(TextScriptLexer.REPLACE, tokens.get(10).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(11).getType()); // ","
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(12).getType());

        // Line 4: END IF
        assertEquals(TextScriptLexer.END_IF, tokens.get(13).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(14).getType());

        // Line 5: END LOOP
        assertEquals(TextScriptLexer.END_LOOP, tokens.get(15).getType());
    }

    @Test
    public void testExample5_CountVariableAndMath() {
        // Example 5: Replace only the first 3 "cat" with "CAT".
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
        List<? extends Token> tokens = getTokens(input);

        // Line 1: DECL count
        assertEquals(TextScriptLexer.DECL, tokens.get(0).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(1).getType());
        assertEquals("count", tokens.get(1).getText());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(2).getType());

        // Line 2: LET count, 0
        assertEquals(TextScriptLexer.LET, tokens.get(3).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(4).getType());
        assertEquals(TextScriptLexer.COMMA, tokens.get(5).getType());
        assertEquals(TextScriptLexer.NUM, tokens.get(6).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(7).getType());

        // Line 3: LOOP UNTIL count = 3
        assertEquals(TextScriptLexer.LOOP_UNTIL, tokens.get(8).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(9).getType());
        assertEquals(TextScriptLexer.EQ, tokens.get(10).getType());
        assertEquals(TextScriptLexer.NUM, tokens.get(11).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(12).getType());

        // Line 4: IF MATCH "cat" THEN
        assertEquals(TextScriptLexer.IF, tokens.get(13).getType());
        assertEquals(TextScriptLexer.MATCH, tokens.get(14).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(15).getType());
        assertEquals(TextScriptLexer.THEN, tokens.get(16).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(17).getType());

        // Line 5: REPLACE "CAT"
        assertEquals(TextScriptLexer.REPLACE, tokens.get(18).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(19).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(20).getType());

        // Line 6: LET count, count + 1
        assertEquals(TextScriptLexer.LET, tokens.get(21).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(22).getType()); // count
        assertEquals(TextScriptLexer.COMMA, tokens.get(23).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(24).getType()); // count
        assertEquals(TextScriptLexer.PLUS, tokens.get(25).getType());
        assertEquals(TextScriptLexer.NUM, tokens.get(26).getType()); // 1
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(27).getType());

        // Line 7: END IF
        assertEquals(TextScriptLexer.END_IF, tokens.get(28).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(29).getType());

        // Line 8: END LOOP
        assertEquals(TextScriptLexer.END_LOOP, tokens.get(30).getType());
    }

    @Test
    public void testExample6_RemoveWhitespace() {
        // Example 6: Remove all whitespaces in the file.
        String input = """
                LOOP UNTIL CURSOR = EOF
                IF MATCH " " THEN
                DELETE 1
                END IF
                END LOOP
                """;
        List<? extends Token> tokens = getTokens(input);

        // Line 1: LOOP_UNTIL, CURSOR, EQ, K_EOF, NEWLINE
        assertEquals(TextScriptLexer.LOOP_UNTIL, tokens.get(0).getType());

        // Line 2: IF MATCH " " THEN
        assertEquals(TextScriptLexer.IF, tokens.get(5).getType());
        assertEquals(TextScriptLexer.MATCH, tokens.get(6).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(7).getType());
        assertEquals("\" \"", tokens.get(7).getText());
        assertEquals(TextScriptLexer.THEN, tokens.get(8).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(9).getType()); // THEN -> Default Mode

        // Line 3: DELETE 1
        assertEquals(TextScriptLexer.DELETE, tokens.get(10).getType());
        assertEquals(TextScriptLexer.NUM, tokens.get(11).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(12).getType());

        // Line 4: END IF
        assertEquals(TextScriptLexer.END_IF, tokens.get(13).getType());
    }

    @Test
    public void testExample7_ComplexLogic() {
    // Example 7: Replace commas with semicolons and insert line breaks after every 3 commas.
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
        List<? extends Token> tokens = getTokens(input);

        int i = 0;

        // --- SETUP ---
        // Line 1: DECL count
        assertEquals(TextScriptLexer.DECL, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(i++).getType());

        // Line 2: LET count, 0
        assertEquals(TextScriptLexer.LET, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.COMMA, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NUM, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(i++).getType());

        // --- LOOP START ---
        // Line 3: LOOP UNTIL CURSOR = EOF
        assertEquals(TextScriptLexer.LOOP_UNTIL, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.CURSOR, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.EQ, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.K_EOF, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(i++).getType());

        // --- FIRST IF BLOCK ---
        // Line 4: IF MATCH "," THEN
        assertEquals(TextScriptLexer.IF, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.MATCH, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.THEN, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(i++).getType());

        // Line 5: REPLACE ";"
        assertEquals(TextScriptLexer.REPLACE, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(i++).getType());

        // Line 6: LET count, count + 1
        assertEquals(TextScriptLexer.LET, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(i++).getType()); // count
        assertEquals(TextScriptLexer.COMMA, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(i++).getType()); // count
        assertEquals(TextScriptLexer.PLUS, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NUM, tokens.get(i++).getType());  // 1
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(i++).getType());

        // Line 7: END IF
        assertEquals(TextScriptLexer.END_IF, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(i++).getType());

        // --- SECOND IF BLOCK ---
        // Line 8: IF count = 3 THEN
        assertEquals(TextScriptLexer.IF, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(i++).getType()); // count
        assertEquals(TextScriptLexer.EQ, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NUM, tokens.get(i++).getType()); // 3
        assertEquals(TextScriptLexer.THEN, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(i++).getType());

        // Line 9: INSERT "\n"
        assertEquals(TextScriptLexer.INSERT, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.STRING, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(i++).getType());

        // Line 10: LET count, 0  (Detailed checks filled in)
        assertEquals(TextScriptLexer.LET, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NAME, tokens.get(i++).getType()); // count
        assertEquals(TextScriptLexer.COMMA, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.NUM, tokens.get(i++).getType());  // 0
        assertEquals(TextScriptLexer.NEWLINE, tokens.get(i++).getType());

        // Line 11: END IF
        assertEquals(TextScriptLexer.END_IF, tokens.get(i++).getType());
        assertEquals(TextScriptLexer.STMT_NEWLINE, tokens.get(i++).getType());

        // --- LOOP END ---
        // Line 12: END LOOP
        assertEquals(TextScriptLexer.END_LOOP, tokens.get(i++).getType());
    }

    // test variable name and reserved keywords
    private void checkToken(String input, int expectedTokenType) {
        List<? extends Token> tokens = getTokens(input);
        assertEquals("Setup failed: First token must be DECL",
                TextScriptLexer.DECL, tokens.get(0).getType());
        Token actualToken = tokens.get(1);
        String tokenName = TextScriptLexer.VOCABULARY.getSymbolicName(actualToken.getType());

        assertEquals(
                String.format("Input '%s' failed. Expected token type %s but got %s",
                        input,
                        TextScriptLexer.VOCABULARY.getSymbolicName(expectedTokenType),
                        tokenName),
                expectedTokenType,
                actualToken.getType()
        );
    }
    @Test
    public void testReservedKeywords_InExpMode() {
        // These should ALL fail to be NAME tokens.
        // They must be recognized as their specific RESERVED_KEYWORD types.

        checkToken("DECL INSERT",  TextScriptLexer.RESERVED_KEYWORD_INSERT);
        checkToken("DECL REPLACE", TextScriptLexer.RESERVED_KEYWORD_REPLACE);
        checkToken("DECL DELETE",  TextScriptLexer.RESERVED_KEYWORD_DELETE);

        checkToken("DECL JUMP",    TextScriptLexer.RESERVED_KEYWORD_JUMP);
        checkToken("DECL TO",      TextScriptLexer.RESERVED_KEYWORD_TO);

        checkToken("DECL IF",      TextScriptLexer.RESERVED_KEYWORD_IF);
        checkToken("DECL LOOP",    TextScriptLexer.RESERVED_KEYWORD_LOOP);
        checkToken("DECL UNTIL",   TextScriptLexer.RESERVED_KEYWORD_UNTIL);
        checkToken("DECL END",     TextScriptLexer.RESERVED_KEYWORD_END);

        checkToken("DECL DECL",    TextScriptLexer.RESERVED_KEYWORD_DECL);
        checkToken("DECL LET",     TextScriptLexer.RESERVED_KEYWORD_LET);
    }

    @Test
    public void testDomainKeywords_InExpMode() {
        checkToken("DECL CURSOR", TextScriptLexer.CURSOR);
        checkToken("DECL EOF",    TextScriptLexer.K_EOF);
        checkToken("DECL MATCH",  TextScriptLexer.MATCH);
    }

    @Test
    public void testConnectionKeywords() {
        checkToken("DECL THEN", TextScriptLexer.THEN);
    }

    @Test
    public void testValidName_InExpMode() {
        checkToken("DECL myVar", TextScriptLexer.NAME);
        checkToken("DECL i",     TextScriptLexer.NAME);
        checkToken("DECL loop5", TextScriptLexer.NAME);
    }

}