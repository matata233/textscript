package ast.statements;

import ast.conditions.Condition;
import visitors.TextScriptVisitor;

import java.util.List;
import java.util.Objects;

public class IfThen extends Statement {
    private final Condition condition;
    private final List<Statement> statements; // "then" block

    public IfThen(Condition condition, List<Statement> statements) {
        this.condition = condition;
        this.statements = statements;
    }

    public Condition getCondition() {
        return condition;
    }

    public List<Statement> getStatements() {
        return statements;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IfThen ifThen = (IfThen) o;
        return Objects.equals(condition, ifThen.condition) && Objects.equals(statements, ifThen.statements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(condition, statements);
    }

    @Override
    public String toString() {
        return "IfThen{" +
                "condition=" + condition +
                ", statements=" + statements +
                '}';
    }
}
