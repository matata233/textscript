package evaluator;

import ast.Program;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.Decl;
import ast.statements.Let;
import ast.statements.Statement;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class EvaluatorMathTest extends EvaluatorTest {

    @Test
    public void testMath_Addition() {
        // Setup: LET x, 10 + 5
        MathOperation add = new MathOperation(new Number(10), new Number(5), MathOperator.ADD);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(new Name("x")));
        stmts.add(new Let(new Name("x"), add));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("10 + 5 should be 15",
                15, evaluator.getFileContext().get(new Name("x")));
        assertNoErrors();
    }

    @Test
    public void testMath_OrderOfOperations() {
        MathOperation mult = new MathOperation(new Number(2), new Number(3), MathOperator.MULTIPLY);
        MathOperation add = new MathOperation(new Number(1), mult, MathOperator.ADD);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(new Name("res")));
        stmts.add(new Let(new Name("res"), add));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("1 + 2 * 3 should be 7",
                7, evaluator.getFileContext().get(new Name("res")));
        assertNoErrors();
    }

    @Test
    public void testMath_FailDivisionByZero() {
        // Setup: LET x, 10 / 0
        MathOperation div = new MathOperation(new Number(10), new Number(0), MathOperator.DIVIDE);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(new Name("x")));
        stmts.add(new Let(new Name("x"), div));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        // Assert
        assertFalse("Should report error for division by zero", errors.isEmpty());
        // TODO
    }

    @Test
    public void testMath_FailTypeMismatch() {
        // LET x, 5 + "hello"
        MathOperation badMath = new MathOperation(
                new Number(5),
                new Text("hello"),
                MathOperator.ADD
        );

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(new Name("x")));
        stmts.add(new Let(new Name("x"), badMath));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        // Assert
        assertFalse("Should report error for Number + String", errors.isEmpty());
        // TODO: Check for "type" or "mismatch" in error message
    }
}