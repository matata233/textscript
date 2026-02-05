package ast.conditions;

import ast.expressions.Exp;
import visitors.TextScriptVisitor;

import java.util.Objects;

public class LogicExp extends Condition{
    public final Exp exp;

    public LogicExp(Exp exp) {
        this.exp = exp;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LogicExp logicExp = (LogicExp) o;
        return Objects.equals(exp, logicExp.exp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exp);
    }

    @Override
    public String toString() {
        return "LogicExp{" +
                "exp=" + exp +
                '}';
    }
}
