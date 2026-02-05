package ast.statements;

import ast.expressions.Exp;
import visitors.TextScriptVisitor;

import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Replace replace = (Replace) o;
        return Objects.equals(exp, replace.exp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exp);
    }

    @Override
    public String toString() {
        return "Replace{" +
                "exp=" + exp +
                '}';
    }
}
