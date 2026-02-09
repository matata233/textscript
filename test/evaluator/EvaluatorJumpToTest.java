package evaluator;

import ast.Program;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.JumpTo;
import ast.statements.Statement;
import context.FileContext;
import org.junit.Before;
import org.junit.Test;
import visitors.Evaluator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class EvaluatorJumpToTest extends EvaluatorTest {

    @Override
    @Before
    public void init() {
        // Context: "Hello" (Indices 0, 1, 2, 3, 4. Length 5)
        this.context = new FileContext("Hello");
        this.evaluator = new Evaluator(context);
        this.errors = new StringBuilder();
    }

    @Test
    public void testJumpTo_LiteralNumber() {
        // JUMP TO 3
        // Initial cursor is 0. After jump, should be 3.

        JumpTo jump = new JumpTo(new Number(3));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(jump);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Cursor should be at index 3", 3, context.getCursor());
        assertNoErrors();
    }

    @Test
    public void testJumpTo_VariableAndMath() {
        // JUMP TO EOF - 1
        // EOF is 5. Target is 4.

        MathOperation target = new MathOperation(
                new Eof(),
                new Number(1),
                MathOperator.SUBTRACT
        );

        JumpTo jump = new JumpTo(target);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(jump);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Cursor should be at index 4 (last char)", 4, context.getCursor());
        assertNoErrors();
    }

    @Test
    public void testJumpTo_FailOutOfBounds() {
        // JUMP TO 99 (File is only length 5)
        // Should report Runtime Error.

        JumpTo jump = new JumpTo(new Number(99));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(jump);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error for out of bounds jump", errors.isEmpty());

        //TODO
    }

    @Test
    public void testJumpTo_UserVariable() {
        // JUMP TO count
        // 1. DECL count; LET count, 2;
        // 2. JUMP TO count

        context.decl(new Name("count"));
        context.let(new Name("count"), 2);

        JumpTo jump = new JumpTo(new Name("count"));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(jump);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Should jump to value stored in variable 'count'",
                2, context.getCursor());
        assertNoErrors();
    }

    @Test
    public void testJumpTo_FailOnString() {
        // JUMP TO "Start" (Invalid Type)
        // Should report error because Index must be a Number.

        JumpTo jump = new JumpTo(new Text("Start")); // Assuming you have Text node

        List<Statement> stmts = new ArrayList<>();
        stmts.add(jump);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error for non-numeric jump index", errors.isEmpty());

        //TODO
    }

    @Test
    public void testJumpTo_Negative() {
        JumpTo jump = new JumpTo(new Number(-1));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(jump);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error for out of bounds jump",errors.isEmpty());
        assertEquals(0, context.getCursor());
        //TODO
        //should we do something about Jump to negative value?
    }

}