package e2e;

import org.junit.Test;

public class InvalidExampleTest extends EndToEndTest{
    private static final String EDGE_DIR = "invalid_example/";

    @Test
    public void testError_UndeclaredVariable() throws Exception {
        // Run the "undefined_var.dsl" script
        // Expect error: "Variable 'x' not declared" (or whatever your Evaluator says)
        runExpectError("invalid_example", "declare_b4_use", "wasn't declared");
    }

    @Test
    public void testError_DeclInsideLoop() throws Exception {
        // Expect error: "DECL statements are only allowed at a global scope"
        runExpectError("invalid_example", "declare_in_loop", "global scope");
    }

    @Test
    public void testError_TypeMismatch() throws Exception {
        // Expect error: "Cannot add" or "Type mismatch"
        runExpectError("invalid_example", "type_mismatch", "Mismatched types");
    }

    @Test
    public void testError_RedefineVar() throws Exception {
        runExpectError("invalid_example", "redefine_var", "already defined");
    }

    @Test
    public void testError_DivideByZero() throws Exception {
        runExpectError("invalid_example", "div_zero", "division by zero");
    }

    @Test
    public void testError_UninitializedRead() throws Exception {
        runExpectError("invalid_example", "uninitialized_read", "wasn't assigned a value");
    }

    @Test
    public void testError_JumpOutOfBounds() throws Exception {
        runExpectError("invalid_example", "jump_oob", "out of bounds");
    }

    @Test
    public void testError_MatchNumber() throws Exception {
        runExpectError("invalid_example", "match_number", "not a string");
    }

    @Test
    public void testError_DeleteWrongType() throws Exception {
        runExpectError("invalid_example", "delete_wrong_type", "not a number");
    }

    @Test
    public void testError_DeleteNegative() throws Exception {
        runExpectError("invalid_example", "delete_negative", "is negative");
    }

    @Test
    public void testError_DeleteOutOfBounds() throws Exception {
        runExpectError("invalid_example", "delete_oob", "out of bounds");
    }

    @Test
    public void testError_StringComparison() throws Exception {
        runExpectError("invalid_example", "string_compare_invalid", "Only equality comparison");
    }

    @Test
    public void testError_StringSubtraction() throws Exception {
        runExpectError("invalid_example", "string_subtraction", "Only concatenation");
    }

    @Test
    public void testError_InsertWrongType() throws Exception {
        runExpectError("invalid_example", "insert_wrong_type", "not a string");
    }

    @Test
    public void testError_ReplaceWrongType() throws Exception {
        runExpectError("invalid_example", "replace_wrong_type", "not a string");
    }

    @Test
    public void testError_JumpWrongType() throws Exception {
        runExpectError("invalid_example", "jump_wrong_type", "not an integer");
    }

    @Test
    public void testError_IfConditionDynamicMismatch() throws Exception {
        runExpectError("invalid_example", "if_dynamic_check", "Mismatched types");
    }

    @Test
    public void testError_LoopConditionDynamicMismatch() throws Exception {
        runExpectError("invalid_example", "loop_dynamic_check", "Mismatched types");
    }

    @Test
    public void testError_DeclInsideIf() throws Exception {
        runExpectError("invalid_example", "declare_in_if", "global scope");
    }

    
}
