package ast.expressions;

public enum Operator {
    ADD("+"),
    SUBTRACT("-"),
    MULTIPLY("*"),
    DIVIDE("/");

    private final String operation;

    Operator(String operation) {
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }
}
