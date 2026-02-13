package evaluator;

import ast.Program;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.*;
import context.FileContext;
import org.junit.Before;
import org.junit.Test;
import visitors.Evaluator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class EvaluatorDeleteTest extends EvaluatorTest {

    @Override
    @Before
    public void init() {
        this.context = new FileContext("World");
        this.evaluator = new Evaluator(context);
        this.errors = new StringBuilder();
    }

    @Test
    public void testDelete_Nothing() {
        // DELETE 0

        Delete delete = new Delete(new Number(0));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("World", context.getText());
        assertEquals("File length should stay the same.", 5, context.getText().length());
        assertNoErrors();
    }

    @Test
    public void testDelete_Negative() {
        // DELETE -1   -> throws error

        Delete delete = new Delete(new Number(-1));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error when given negative number.", errors.isEmpty());
        assertEquals("File has not been modified.", "World", context.getText());
    }

    @Test
    public void testDelete_Many() {
        // DELETE 3

        Delete delete = new Delete(new Number(3));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("ld", context.getText());
        assertEquals("File length should be 3 less.", 2, context.getText().length());
        assertNoErrors();
    }

    @Test
    public void testDelete_All() {
        // DELETE EOF       (ie delete all characters, since eof = length)

        Delete delete = new Delete(new Number(context.getEof()));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("", context.getText());
        assertEquals("File length should be 0.", 0, context.getText().length());
        assertNoErrors();
    }

    @Test
    public void testDelete_TooMany() {
        // DELETE EOF + 1  -> throws error

        Delete delete = new Delete(new Number(context.getEof() + 1));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error when given number that is out of bounds.", errors.isEmpty());
        assertEquals("File has not been modified.", "World", context.getText());
    }

    @Test
    public void testDelete_MathOperation() {
        // DELETE 10 * 2 - 18     (deletes 2)

        MathOperation tenTimesTwo = new MathOperation(new Number(10), new Number(2), MathOperator.MULTIPLY);
        MathOperation minusEighteen = new MathOperation(tenTimesTwo, new Number(18), MathOperator.SUBTRACT);

        Delete delete = new Delete(minusEighteen);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("rld", context.getText());
        assertEquals("File length should be 3.", 3, context.getText().length());
        assertNoErrors();
    }

    @Test
    public void testDelete_FromVariable() {
        // DECL x; LET x, 3; DELETE x
        // DELETE x

        Name x = new Name("x");
        Delete delete = new Delete(x);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(x));
        stmts.add(new Let(x, new Number(1)));
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("orld", context.getText());
        assertNoErrors();
    }

    @Test
    public void testDelete_FromMiddle() {
        // Delete in the middle
        // Context: "ABCDEFG" -> Cursor to 2 -> DELETE 3 -> Expect "ABFG"

        this.context = new FileContext("ABCDEFG");
        this.evaluator = new Evaluator(context);

        context.setCursor(2);

        Delete delete = new Delete(new Number(3));
        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("ABFG", context.getText());
        assertNoErrors();
    }

    @Test
    public void testInsert_FailOnNonNumber() {
        // DELETE "12" (String)

        Delete delete = new Delete(new Text("12"));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error when given non-number argument", errors.isEmpty());
    }

    @Test
    public void testDelete_DeleteNewInsertion() {
        // context: "Hi"
        // Cursor = EOF -> INSERT " Friend!" -> cursor = 2 -> DELETE 7
        // final: "Hi!"

        this.context = new FileContext("Hi");
        this.evaluator = new Evaluator(context);
        context.setCursor(context.getEof());

        List<Statement> stmts = new ArrayList<>();

        Insert insert = new Insert(new Text(" Friend!"));
        stmts.add(insert);

        JumpTo jumpTo = new JumpTo(new Number(2));
        stmts.add(jumpTo);

        Delete delete = new Delete(new Number(7));
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Hi!", context.getText());
        assertEquals("Cursor should not move", 2, context.getCursor());
        assertNoErrors();
    }
}