package ui;

import ast.Node;
import context.FileContext;
import org.antlr.v4.runtime.*;
import parser.ParseTreeToAST;
import parser.TextScriptLexer;
import parser.TextScriptParser;
import visitors.Evaluator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static class ThrowingErrorListener extends BaseErrorListener {
        public static final ThrowingErrorListener INSTANCE = new ThrowingErrorListener();
        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e)
                throws RuntimeException {
            throw new RuntimeException(msg, e);
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner s = new Scanner(System.in);
        System.out.println("Code file path (Default: input.txtscrpt):");
        String code = s.nextLine();
        if (code.isEmpty()) code = "input.txtscrpt";

        if (!code.endsWith(".txtscrpt") || !Files.exists(Path.of(code))) {
            System.err.println("Error: Code file must exist and be type .txtscrpt");
            System.exit(1);
        }

        System.out.println("Target file path (Default: target.txt):");
        String target = s.nextLine();
        if (target.isEmpty()) target = "target.txt";

        Path targetPath = Path.of(target);

        if (!target.endsWith(".txt") || !Files.exists(targetPath)) {
            System.err.println("Error: Target file must exist and be type .txt");
            System.exit(1);
        }

        TextScriptLexer lexer = new TextScriptLexer(CharStreams.fromFileName(code));
        lexer.reset();
        lexer.removeErrorListeners();
        lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
        TokenStream tokens = null;
        
        try {
            tokens = new CommonTokenStream(lexer);
        } catch (Exception e) {
            System.out.println("Error during lexing: \n" + e.getMessage());
            System.exit(1);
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
            System.exit(1);
        }

        System.out.println("Done parsing");

        String initialText = Files.readString(targetPath);
        FileContext context = new FileContext(initialText);
        Evaluator eval = new Evaluator(context);

        StringBuilder errors = new StringBuilder();
        assert parsedProgram != null;
        parsedProgram.accept(errors, eval);
        if (errors.isEmpty()) {
            System.out.println("Evaluation finished successfully.");
        } else {
            System.out.println("Error during runtime: \n" + errors);
            System.exit(1);
        }
        Files.writeString(targetPath, context.getText());
    }
}
