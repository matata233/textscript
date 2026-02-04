package ast.expressions;

import visitors.TextScriptVisitor;

public class Text extends Exp {
    private final String value;

    public Text(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
