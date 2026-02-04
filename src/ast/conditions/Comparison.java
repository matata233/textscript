package ast.conditions;

import ast.expressions.Exp;
import ast.expressions.MathOperator;
import visitors.TextScriptVisitor;

public class Comparison extends Condition {
    public final Exp left;
    public final MathOperator mathOperator; // Or use your Operator enum!
    public final Exp right;

    public Comparison(Exp left, MathOperator mathOperator, Exp right) {
        this.left = left;
        this.mathOperator = mathOperator;
        this.right = right;
    }

    @Override
    public <C, T> T accept(C context, TextScriptVisitor<C, T> v) {
        return v.visit(context, this);
    }
}
