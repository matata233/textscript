package ast.conditions;

import ast.expressions.Exp;
import visitors.TextScriptVisitor;

public class LogicExp extends Condition{
    public final Exp exp;

    public LogicExp(Exp exp) {
        this.exp = exp;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
