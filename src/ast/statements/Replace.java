package ast.statements;

import ast.expressions.Exp;
import visitors.TextScriptVisitor;

public class Replace extends Statement{
    private final Exp exp;

    public Replace(Exp exp) {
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
