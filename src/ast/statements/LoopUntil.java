package ast.statements;

import ast.conditions.Condition;
import visitors.TextScriptVisitor;

import java.util.List;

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
}
