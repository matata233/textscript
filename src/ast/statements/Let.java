package ast.statements;

import ast.expressions.Exp;
import ast.expressions.Name;
import visitors.TextScriptVisitor;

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
}
