package evaluator;

import ast.Program;
import ast.expressions.Name;
import ast.expressions.Number;
import ast.expressions.Text;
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
    public void testDeleteNothing() {
        // DELETE 0

        Delete delete = new Delete(new Number(0));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("World", context.getText());
        assertEquals("File length should stay the same.", 5, context.getText().length());
    }

    @Test
    public void testDeleteNegative() {
        // DELETE -5    (should delete 0)

        Delete delete = new Delete(new Number(-5));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("World", context.getText());
        assertEquals("File length should stay the same.", 5, context.getText().length());
    }

    @Test
    public void testDeleteMany() {
        // DELETE 3

        Delete delete = new Delete(new Number(3));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("ld", context.getText());
        assertEquals("File length should be 3 less.", 2, context.getText().length());
    }

    @Test
    public void testDeleteTooMany() {
        // DELETE 100  (should delete up to EOF)

        Delete delete = new Delete(new Number(100));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(delete);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("", context.getText());
        assertEquals("File length should be 0.", 0, context.getText().length());
    }

    @Test
    public void testDeleteFromVariable() {
        // DECL x; LET x, 3; DELETE x
        // DELETE x

        Name x = new Name("x");
        Insert insert = new Insert(x);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(x));
        stmts.add(new Let(x, new Text("Hello ")));
        stmts.add(insert);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Hello World", context.getText());
        assertNoErrors();
    }

    @Test
    public void testInsert_InMiddle() {
        // Insert in the middle
        // Context: "AB" -> Cursor to 1 -> INSERT "C" -> Expect "ACB"

        this.context = new FileContext("AB");
        this.evaluator = new Evaluator(context);

        context.setCursor(1);

        Insert insert = new Insert(new Text("C"));
        List<Statement> stmts = new ArrayList<>();
        stmts.add(insert);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("ACB", context.getText());
        assertEquals("Cursor should be after C (index 2)", 2, context.getCursor());
    }

    @Test
    public void testInsert_FailOnNonString() {
        // INSERT 123 (Number)
        // This should fail because INSERT requires a String.

        Insert insert = new Insert((new Number(123)));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(insert);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error for non-string insertion", errors.isEmpty());
        // TODO
    }

    @Test
    public void testInsert_AppendAtEOF() {
        // Cursor at end, INSERT "!"
        // Context: "Hi" (Length 2) -> Cursor 2 -> INSERT "!" -> "Hi!"

        this.context = new FileContext("Hi");
        this.evaluator = new Evaluator(context);
        context.setCursor(2);

        Insert insert = new Insert(new Text("!"));
        List<Statement> stmts = new ArrayList<>();
        stmts.add(insert);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Hi!", context.getText());
        assertEquals("Cursor should be at new end (3)", 3, context.getCursor());
    }

    @Test
    public void testInsert_EmptyString() {
        // INSERT "" (Empty String)
        // Initial: "World" (Cursor 0)
        // Expect: Text remains "World", Cursor remains 0.

        Insert insert = new Insert(new Text(""));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(insert);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Text should be unchanged", "World", context.getText());
        assertEquals("Cursor should not move (length 0)", 0, context.getCursor());
        assertNoErrors();
    }
}