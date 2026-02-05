package ast.statements;

import ast.expressions.Exp;
import visitors.TextScriptVisitor;

import java.util.Objects;

public class JumpTo extends Statement {
    private final Exp exp;

    public JumpTo(Exp exp) {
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
        JumpTo jumpTo = (JumpTo) o;
        return Objects.equals(exp, jumpTo.exp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exp);
    }

    @Override
    public String toString() {
        return "JumpTo{" +
                "exp=" + exp +
                '}';
    }
}
