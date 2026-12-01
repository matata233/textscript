package ast;

import ast.statements.Statement;
import visitors.TextScriptVisitor;

import java.util.List;
import java.util.Objects;

// Most AST code is adapted from TinyVars, an in-class example from UBC CPSC 410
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Program program = (Program) o;
        return Objects.equals(statements, program.statements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(statements);
    }

    @Override
    public String toString() {
        return "Program{" +
                "statements=" + statements +
                '}';
    }
}
