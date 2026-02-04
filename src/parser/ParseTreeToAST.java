package parser;

import ast.*;
import ast.Node;
import ast.statements.Statement;

import java.util.ArrayList;
import java.util.List;

public class ParseTreeToAST extends TextScriptParserBaseVisitor<Node> {
    // make sure to generate ANTLR recognizers and set as generated sources root

    // Code has been referenced from https://github.students.cs.ubc.ca/CPSC410-2025W-T2/TinyVars
    @Override
    public Program visitProgram(TextScriptParser.ProgramContext ctx) {
        List<Statement> statements = new ArrayList<>();
        for(TextScriptParser.StatementContext s : ctx.statement()) {
            statements.add((Statement) s.accept(this));
        }
        return new Program(statements);
    }

    // TODO: add statement etc.
}
