package ast.expressions;

import visitors.TextScriptVisitor;

public class Eof extends Exp {
    @Override
    public String toString() {
        return "EOF";
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
