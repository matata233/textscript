package ast.statements;

import ast.expressions.Exp;
import ast.expressions.Name;
import visitors.TextScriptVisitor;

import java.util.Objects;

public class Let extends Statement {
    private final Name name;
    private final Exp exp;

    public Let(Name name, Exp exp) {
        this.name = name;
        this.exp = exp;
    }

    public Name getName() {
        return name;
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
        Let let = (Let) o;
        return Objects.equals(name, let.name) && Objects.equals(exp, let.exp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, exp);
    }

    @Override
    public String toString() {
        return "Let{" +
                "name=" + name +
                ", exp=" + exp +
                '}';
    }
}
