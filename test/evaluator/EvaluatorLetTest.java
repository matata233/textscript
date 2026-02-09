package evaluator;

import ast.Program;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.Decl;
import ast.statements.Let;
import ast.statements.Statement;
import context.FileContext;
import org.junit.Test;
import visitors.Evaluator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class EvaluatorLetTest extends EvaluatorTest{
    @Test
    public void testLet_FailIfUndeclared() {
        Name varName = new Name("x");
        Let letNode = new Let(varName, new Number(10));

        List<Statement> stmts = new ArrayList<>();
        stmts.add(letNode);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Variable 'x' should not exist in context",
                evaluator.getFileContext().isDeclared(varName));

        assertFalse("Should report error for undeclared variable", errors.isEmpty());
        // TODO
//        assertTrue("Error message should mention 'x'", errors.toString().contains("x"));
    }

    @Test
    public void testLet_AssignLiteral() {
        Name varName = new Name("x");
        Name varNum = new Name("y");

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(varName));
        stmts.add(new Decl(varNum));
        stmts.add(new Let(varName, new Number(100)));
        stmts.add(new Let(varNum, new Text("100")));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertTrue("Variable 'x' should be declared",
                evaluator.getFileContext().isDeclared(varName));
        assertTrue("variable 'y' should be declared",
                evaluator.getFileContext().isDeclared(varNum));
        assertEquals("Variable 'x' should have value 100",
                100, evaluator.getFileContext().get(varName));
        assertEquals("variable 'y' should have value \"100\"",
                "100", evaluator.getFileContext().get(varNum));
        assertNoErrors();
    }

    @Test
    public void testLet_AssignFromVariable() {
        //    DECL a
        //    LET a, 50
        //    DECL b
        //    LET b, a  // b should be 50,  only copy by value, not alias. so that count = count + 1 make senses?
        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(new Name("a")));
        stmts.add(new Let(new Name("a"), new Number(50)));
        stmts.add(new Decl(new Name("b")));
        stmts.add(new Let(new Name("b"), new Name("a")));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Variable 'b' should copy the value 50 from 'a'",
                50, evaluator.getFileContext().get(new Name("b")));
        assertNoErrors();
    }

    @Test
    public void testLet_FailIfReadingUninitialized() {
        //    LET y, x
        Name x = new Name("x");
        Name y = new Name("y");

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(x));
        stmts.add(new Decl(y));
        stmts.add(new Let(y, x)); // x is declared but NULL

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error when reading an uninitialized variable",
                errors.isEmpty());
        // TODO
    }
    @Test
    public void testLet_AssignMathExp() {
        Name varName = new Name("x");
        MathOperation addExpr = new MathOperation(new Number(10), new Number(5), MathOperator.ADD);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(varName));
        stmts.add(new Let(varName, addExpr));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals(15, evaluator.getFileContext().get(varName));
        assertNoErrors();
    }

    @Test
    public void testLet_IncrementVariable() {
        // DECL count
        // LET count, 0
        // LET count, count + 1
        Name count = new Name("count");
        List<Statement> stmts = new ArrayList<>();

        stmts.add(new Decl(count));
        stmts.add(new Let(count, new Number(0)));

        // The Increment: count = count + 1
        MathOperation add = new MathOperation(count, new Number(1), MathOperator.ADD);
        stmts.add(new Let(count, add));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals(1, evaluator.getFileContext().get(count));
        assertNoErrors();
    }

    @Test
    public void testLet_AssignCursorAndEOF() {
        this.context = new FileContext("ABC");
        this.evaluator = new Evaluator(context);

        // DECL pos
        // LET pos, CURSOR
        // DECL end
        // LET end, EOF

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(new Name("pos")));
        stmts.add(new Let(new Name("pos"), new ast.expressions.Cursor()));

        stmts.add(new Decl(new Name("end")));
        stmts.add(new Let(new Name("end"), new ast.expressions.Eof()));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals(0, evaluator.getFileContext().get(new Name("pos"))); // Starts at 0
        assertEquals(3, evaluator.getFileContext().get(new Name("end"))); // Length of "ABC"
        assertNoErrors();
    }

    @Test
    public void testLet_ReassignDifferentType() {
        //    DECL x
        //    LET x, 100    (Number)
        //    LET x, "Text" (String)
        Name x = new Name("x");
        List<Statement> stmts = new ArrayList<>();

        stmts.add(new Decl(x));
        stmts.add(new Let(x, new Number(100)));
        stmts.add(new Let(x, new ast.expressions.Text("Text")));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("Text", evaluator.getFileContext().get(x));
        assertNoErrors();
    }
}
