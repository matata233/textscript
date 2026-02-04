package ast.conditions;

import ast.conditions.Condition;
import ast.expressions.Exp;
import visitors.TextScriptVisitor;

public class Match extends Condition {
    private final Exp exp;

    public Match(Exp exp) {
        this.exp = exp;
    }

    public Exp getExp() {
        return exp;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
