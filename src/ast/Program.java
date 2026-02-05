package ast;

import ast.statements.Statement;
import visitors.TextScriptVisitor;

import java.util.List;
import java.util.Objects;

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
