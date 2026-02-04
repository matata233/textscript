package ast.statements;

import ast.conditions.Condition;
import visitors.TextScriptVisitor;

import java.util.List;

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
}
