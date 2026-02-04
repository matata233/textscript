    package ast.expressions;

    public enum MathOperator {
        ADD("+"),
        SUBTRACT("-"),
        MULTIPLY("*"),
        DIVIDE("/");

        private final String operation;

        MathOperator(String operation) {
            this.operation = operation;
        }

        public String getOperation() {
            return operation;
        }
    }
