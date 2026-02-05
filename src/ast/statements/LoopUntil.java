package ast.statements;

import ast.conditions.Condition;
import visitors.TextScriptVisitor;

import java.util.List;
import java.util.Objects;

public class LoopUntil extends Statement {
    private final Condition condition;
    private final List<Statement> statements;

    public LoopUntil(Condition condition, List<Statement> statements) {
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
        LoopUntil loopUntil = (LoopUntil) o;
        return Objects.equals(condition, loopUntil.condition) && Objects.equals(statements, loopUntil.statements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(condition, statements);
    }

    @Override
    public String toString() {
        return "LoopUntil{" +
                "condition=" + condition +
                ", statements=" + statements +
                '}';
    }
}
