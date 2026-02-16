/*
 * Acknowledgement of AI Use:
 * This file and its subclasses contain code modified with the assistance of Gemini (Jan-Feb 2026).
 * AI was used across the file to support code refactoring, and to improve
 * code structure, library usage, and readability.
 */

package e2e;

import ast.Node;
import context.FileContext;
import org.antlr.v4.runtime.*;
import org.junit.Test;
import parser.ParseTreeToAST;
import parser.TextScriptLexer;
import parser.TextScriptParser;
import visitors.Evaluator;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.Assert.*;

public abstract class EndToEndTest {

    private static final String E2E_DIR = "test/e2e/resource/";

    public static class ThrowingErrorListener extends BaseErrorListener {
        public static final ThrowingErrorListener INSTANCE = new ThrowingErrorListener();
        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e)
                throws RuntimeException {
            throw new RuntimeException(msg, e);
        }
    }
    /**
     * The Master Test Helper
     * @param folder The subfolder, the name of the test
     * @param type The folder, the category name of the tests
     */
    protected void runE2E(String type, String folder) throws Exception {
        Path folderPath = Paths.get(E2E_DIR, type, folder);
        String scriptContent = new String(Files.readAllBytes(folderPath.resolve("ex.dsl")));
        String inputContent  = new String(Files.readAllBytes(folderPath.resolve("ex.in")));
        String expectedContent = new String(Files.readAllBytes(folderPath.resolve("ex.out")));

        TextScriptLexer lexer = new TextScriptLexer(CharStreams.fromString(scriptContent));
        lexer.reset();
        lexer.removeErrorListeners();
        lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
        TokenStream tokens = null;

        try {
            tokens = new CommonTokenStream(lexer);
        } catch (Exception e) {
            System.out.println("Error during lexing: \n" + e.getMessage());
            fail();
        }

        System.out.println("Done tokenizing");

        TextScriptParser parser = new TextScriptParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(ThrowingErrorListener.INSTANCE);

        Node parsedProgram = null;

        try {
            ParseTreeToAST visitor = new ParseTreeToAST();
            parsedProgram = parser.program().accept(visitor);
        } catch (Exception e) {
            System.out.println("Error during parsing: \n" + e.getMessage());
            fail();
        }

        System.out.println("Done parsing");

        FileContext context = new FileContext(inputContent);
        Evaluator eval = new Evaluator(context);

        StringBuilder errors = new StringBuilder();
        assert parsedProgram != null;
        parsedProgram.accept(errors, eval);
        if (errors.isEmpty()) {
            System.out.println("Evaluation finished successfully.");
        } else {
            System.out.println("Error during runtime: \n" + errors);
            fail();
        }

        // Handle Windows vs Mac newline differences (\r\n vs \n)
        String actual = context.getText().replace("\r\n", "\n");
        String expected = expectedContent.replace("\r\n", "\n");

        assertEquals("Failed test: " + folder, expected, actual);
    }

    /**
     * Helper for Negative Tests
     * Passes IF the script throws the expected error message.
     * Fails if the script runs successfully (which it shouldn't!).
     * @param folder The subfolder, the name of the test
     * @param type The folder, the category name of the tests
     * @param expectedErrorFragment important keywords from the error string
     */
    protected void runExpectError(String type, String folder, String expectedErrorFragment) throws Exception {
        Path folderPath = Paths.get(E2E_DIR, type, folder);
        String scriptContent = new String(Files.readAllBytes(folderPath.resolve("ex.dsl")));
        String inputContent  = new String(Files.readAllBytes(folderPath.resolve("ex.in")));
        String expectedContent = new String(Files.readAllBytes(folderPath.resolve("ex.out")));

        TextScriptLexer lexer = new TextScriptLexer(CharStreams.fromString(scriptContent));
        lexer.removeErrorListeners();
        lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
        CommonTokenStream tokens = new CommonTokenStream(lexer);

        TextScriptParser parser = new TextScriptParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(ThrowingErrorListener.INSTANCE);

        try {
            ParseTreeToAST visitor = new ParseTreeToAST();
            Node parsedProgram = parser.program().accept(visitor);

            FileContext context = new FileContext(inputContent);
            Evaluator eval = new Evaluator(context);
            StringBuilder errors = new StringBuilder();

            parsedProgram.accept(errors, eval);

            if (errors.length() > 0) {
                if (!errors.toString().contains(expectedErrorFragment)) {
                    fail("Wrong error message! Expected '" + expectedErrorFragment + "' but got: " + errors);
                }
                return;
            }

        } catch (RuntimeException e) {
            if (e.getMessage() != null && e.getMessage().contains(expectedErrorFragment)) {
                return;
            }
            throw new RuntimeException("Unexpected crash: " + e.getMessage(), e);
        }

        fail("Test failed: Script should have thrown an error containing '" + expectedErrorFragment + "', but it succeeded.");
    }
}