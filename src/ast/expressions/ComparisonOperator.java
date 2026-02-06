package ast.expressions;

public enum ComparisonOperator {
    EQ("="),
    LT("<"),
    LE("<="),
    GT(">"),
    GE(">=");

    private final String operation;

    ComparisonOperator(String operation) {
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }


}
