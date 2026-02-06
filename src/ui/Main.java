package ui;

import ast.Node;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.TokenStream;
import parser.ParseTreeToAST;
import parser.TextScriptLexer;
import parser.TextScriptParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        Scanner s = new Scanner(System.in);
        System.out.println("Code file path (.txtscrpt):");
        String code = s.nextLine();

        if (!code.endsWith(".txtscrpt") || !Files.exists(Path.of(code))) {
            System.err.println("Error: Code file must exist and be type .txtscrpt");
            System.exit(1);
        }

        System.out.println("Target file path (.txt):");
        String target = s.nextLine();

        if (!target.endsWith(".txt") || !Files.exists(Path.of(target))) {
            System.err.println("Error: Target file must exist and be type .txt");
            System.exit(1);
        }

        TextScriptLexer lexer = new TextScriptLexer(CharStreams.fromFileName(code));
        lexer.reset();
        TokenStream tokens = new CommonTokenStream(lexer);
        System.out.println("Done tokenizing");

        TextScriptParser parser = new TextScriptParser(tokens);
        ParseTreeToAST visitor = new ParseTreeToAST();
        Node parsedProgram = parser.program().accept(visitor);
        System.out.println("Done parsing");

    }
}
