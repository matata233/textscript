package evaluator;

import ast.conditions.Comparison;
import ast.conditions.Match;
import ast.expressions.ComparisonOperator;
import ast.expressions.Number;
import ast.expressions.Text;
import ast.expressions.Name;
import context.FileContext;
import org.junit.Test;
import visitors.Evaluator;

import static org.junit.Assert.*;

public class EvaluatorConditionTest extends EvaluatorTest {
    @Test
    public void testComparison_Boundary() {
        Comparison le = new Comparison(new Number(5), ComparisonOperator.LE, new Number(5));
        assertEquals("5 <= 5 should be true", true, le.accept(errors, evaluator));

        Comparison lt = new Comparison(new Number(5), ComparisonOperator.LT, new Number(5));
        assertEquals("5 < 5 should be false", false, lt.accept(errors, evaluator));
    }

    @Test
    public void testComparison_LessThan_True() {
        // Setup: 5 < 10
        Comparison lessThan = new Comparison(new Number(5), ComparisonOperator.LE, new Number(10));
        Object result = lessThan.accept(errors, evaluator);
        assertEquals(true, result);
    }

    @Test
    public void testComparison_Equality_False() {
        // Setup: 5 = 99
        Comparison eq = new Comparison(new Number(5),  ComparisonOperator.EQ, new Number(99));
        Object result = eq.accept(errors, evaluator);
        assertEquals(false, result);
    }

    @Test
    public void testComparison_TypeMismatch() {
        // Setup: 5 < "hello" (Should Error)
        Comparison bad = new Comparison(new Number(5), ComparisonOperator.GE , new Text("hello"));
        Object result = bad.accept(errors, evaluator);

        // Should return null (failure), AND report error
        assertNull(result);
        assertFalse("Errors should not be empty", errors.isEmpty());
        // TODO
    }
    @Test
    public void testMatch_Success() {
        this.context = new FileContext("Hello World");
        this.evaluator = new Evaluator(context);

        Match matchNode = new Match(new Text("Hello"));

        Object result = matchNode.accept(errors, evaluator);

        assertEquals(true, result);
    }

    @Test
    public void testMatch_Fail_WrongText() {
        this.context = new FileContext("Hello World");
        this.evaluator = new Evaluator(context);

        Match matchNode = new Match(new Text("World"));

        Object result = matchNode.accept(errors, evaluator);

        assertEquals("False because at index 0, it sees \"Hello\", not \"World\"",false, result);
    }

    @Test
    public void testMatch_Fail_OutOfBounds() {
        this.context = new FileContext("Hi");
        this.evaluator = new Evaluator(context);

        Match matchNode = new Match(new Text("Hello"));

        Object result = matchNode.accept(errors, evaluator);

        // TODO: should we do error or false in this case?
        assertEquals(false, result);
        assertTrue(errors.isEmpty());
    }

    @Test
    public void testMatch_WithVariable() {
        this.context = new FileContext("Hello");
        this.evaluator = new Evaluator(context);

        context.decl(new Name("target"));
        context.let(new Name("target"), "Hell");

        Match matchNode = new Match(new Name("target"));

        Object result = matchNode.accept(errors, evaluator);

        assertEquals("Should match variable content 'Hell'", true, result);
    }

    // MATCH is a 'Peek'
    @Test
    public void testMatch_DoesNotMoveCursor() {
        this.context = new FileContext("Hello");
        this.evaluator = new Evaluator(context);

        Match matchNode = new Match(new Text("He"));

        matchNode.accept(errors, evaluator);

        // Verify Cursor is STILL 0
        assertEquals("MATCH command should not advance cursor", 0, context.getCursor());
    }
}