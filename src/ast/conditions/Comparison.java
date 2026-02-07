package ast.conditions;

import ast.expressions.ComparisonOperator;
import ast.expressions.Exp;
import ast.expressions.MathOperator;
import visitors.TextScriptVisitor;

import javax.swing.*;
import java.util.Objects;

public class Comparison extends Condition {
    public final Exp left;
    public final ComparisonOperator comparisonOperator;
    public final Exp right;

    public Comparison(Exp left, ComparisonOperator comparisonOperator, Exp right) {
        this.left = left;
        this.comparisonOperator = comparisonOperator;
        this.right = right;
    }

    public Exp getLeft() {
        return left;
    }

    public Exp getRight() {
        return right;
    }

    public ComparisonOperator getComparisonOperator() {
        return comparisonOperator;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Comparison that = (Comparison) o;
        return Objects.equals(left, that.left) && comparisonOperator == that.comparisonOperator && Objects.equals(right, that.right);
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, comparisonOperator, right);
    }

    @Override
    public String toString() {
        return "Comparison{" +
                "left=" + left +
                ", comparisonOperator=" + comparisonOperator +
                ", right=" + right +
                '}';
    }
}
