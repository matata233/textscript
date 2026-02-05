package ast.conditions;

import ast.conditions.Condition;
import ast.expressions.Exp;
import visitors.TextScriptVisitor;

import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Match match = (Match) o;
        return Objects.equals(exp, match.exp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exp);
    }

    @Override
    public String toString() {
        return "Match{" +
                "exp=" + exp +
                '}';
    }
}
