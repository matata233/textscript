package ast.statements;

import ast.expressions.Name;
import visitors.TextScriptVisitor;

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
}
