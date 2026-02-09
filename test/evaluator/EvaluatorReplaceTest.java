package evaluator;

import ast.Program;
import ast.expressions.Name;
import ast.expressions.Number;
import ast.expressions.Text;
import ast.statements.Decl;
import ast.statements.Let;
import ast.statements.Replace;
import ast.statements.Statement;
import context.FileContext;
import org.junit.Before;
import org.junit.Test;
import visitors.Evaluator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class EvaluatorReplaceTest extends EvaluatorTest {

    @Override
    @Before
    public void init() {
        this.context = new FileContext("Hello World");
        this.evaluator = new Evaluator(context);
        this.errors = new StringBuilder();
    }

    @Test
    public void testReplace_SameLength() {
        // Overwrite with same length
        // "Hello" -> REPLACE "Jello"

        Replace replace = new Replace(new Text("Jello"));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(replace);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Jello World", context.getText());
        // Cursor should move by length of "Jello" (5)
        assertEquals(5, context.getCursor());
    }

    @Test
    public void testReplace_ShorterString() {
        // Overwrite with shorter string (Partial Replace)
        // "Hello" -> REPLACE "Hi"

        Replace replace = new Replace(new Text("Hi"));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(replace);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Hillo World", context.getText());
        assertEquals(2, context.getCursor());
    }

    @Test
    public void testReplace_LongerString() {
        // Overwrite with longer string (Extend)
        // File: "Hi" -> REPLACE "Hello"

        this.context = new FileContext("Hi");
        this.evaluator = new Evaluator(context);

        Replace replace = new Replace(new Text("Hello"));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(replace);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Hello", context.getText());
        assertEquals(5, context.getCursor());
    }

    @Test
    public void testReplace_WithVariable() {
        //  REPLACE using a variable
        // DECL x; LET x, "Bye"; REPLACE x

        Name x = new Name("x");
        Replace replace = new Replace(x);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(x));
        stmts.add(new Let(x, new Text("Bye")));
        stmts.add(replace);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Byelo World", context.getText());
        assertEquals(3, context.getCursor());
    }

    @Test
    public void testReplace_FailOnNonString() {
        // REPLACE 123 (Error)
        Replace replace = new Replace(new Number(123));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(replace);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error for non-string replacement", errors.isEmpty());
        // TODO
    }

    @Test
    public void testReplace_EmptyString() {
        // REPLACE ""
        Replace replace = new Replace(new Text(""));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(replace);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Text should be unchanged", "Hello World", context.getText());
        assertEquals("Cursor should not move", 0, context.getCursor());
        assertNoErrors();
    }

    @Test
    public void testReplace_OvershootEOF() {
        // Replace extends past end of file
        // File: "ABC" (Length 3)
        // Cursor: 2 (At 'C')
        // REPLACE "XYZ"
        // 'C' is overwritten by 'X'. 'Y' and 'Z' are appended.
        // Result: "ABXYZ"

        this.context = new FileContext("ABC");
        this.evaluator = new Evaluator(context);
        context.setCursor(2);

        Replace replace = new Replace(new Text("XYZ"));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(replace);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("ABXYZ", context.getText());
        assertEquals("Cursor should be at end (5)", 5, context.getCursor());
    }
}