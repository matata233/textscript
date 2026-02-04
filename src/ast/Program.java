package ast;

import ast.statements.Statement;
import visitors.TextScriptVisitor;

import java.util.List;

// Most AST code has been referenced from https://github.students.cs.ubc.ca/CPSC410-2025W-T2/TinyVars
public class Program extends Node {
    private final List<Statement> statements;

    public List<Statement> getStatements() {
        return statements;
    }

    public Program(List<Statement> statements) {
        this.statements = statements;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
