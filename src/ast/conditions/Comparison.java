package ast.conditions;

import ast.expressions.ComparisonOperator;
import ast.expressions.Exp;
import ast.expressions.MathOperator;
import visitors.TextScriptVisitor;

import javax.swing.*;

public class Comparison extends Condition {
    public final Exp left;
    public final ComparisonOperator comparisonOperator;
    public final Exp right;

    public Comparison(Exp left, ComparisonOperator comparisonOperator, Exp right) {
        this.left = left;
        this.comparisonOperator = comparisonOperator;
        this.right = right;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
