package ast.expressions;

import visitors.TextScriptVisitor;

import java.util.Objects;

public class Name extends Exp {
    private final String text;

    public Name(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || !(o instanceof Name)) return false;

        Name name = (Name) o;

        return Objects.equals(text, name.text);
    }

    @Override
    public int hashCode() {
        return text != null ? text.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Name{" +
                "text='" + text + '\'' +
                '}';
    }
}
