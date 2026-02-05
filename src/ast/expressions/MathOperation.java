package ast.expressions;

import visitors.TextScriptVisitor;

import java.util.Objects;

public class MathOperation extends Exp {
    private final Exp left;
    private final Exp right;
    private final MathOperator op;

    public MathOperation(Exp left, Exp right, MathOperator op) {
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

    public MathOperator getOp() {
        return op;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MathOperation that = (MathOperation) o;
        return Objects.equals(left, that.left) && Objects.equals(right, that.right) && op == that.op;
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right, op);
    }

    @Override
    public String toString() {
        return "MathOperation{" +
                "left=" + left +
                ", right=" + right +
                ", op=" + op +
                '}';
    }
}
