package ast.expressions;

import visitors.TextScriptVisitor;

public class Cursor extends Exp{
    @Override
    public String toString() {
        return "CURSOR";
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }

    @Override
    public int hashCode() {
        return 37;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return true;
    }
}
