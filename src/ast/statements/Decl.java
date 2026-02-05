package ast.statements;

import ast.expressions.Name;
import visitors.TextScriptVisitor;

import java.util.Objects;

public class Decl extends Statement {
    private final Name name;

    public Decl(Name name) {
        this.name = name;
    }

    public Name getName() {
        return this.name;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Decl decl = (Decl) o;
        return Objects.equals(name, decl.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Decl{" +
                "name=" + name +
                '}';
    }
}
