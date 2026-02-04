package ast;

import visitors.TextScriptVisitor;

// TODO: I'm kinda stuck on how to implement this
public class Condition extends Node {
    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
