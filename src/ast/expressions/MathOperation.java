package ast.expressions;

import visitors.TextScriptVisitor;

public class MathOperation extends Exp {
    private final Exp left;
    private final Exp right;
    private final Operator op;

    public MathOperation(Exp left, Exp right, Operator op) {
        this.left = left;
        this.right = right;
        this.op = op;
    }

    public Exp getLeft() {
        return left;
    }

    public Exp getRight() {
        return right;
    }

    public Operator getOp() {
        return op;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
