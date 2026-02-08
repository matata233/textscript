package evaluator;

import ast.Program;
import ast.expressions.Name;
import ast.statements.Decl;
import ast.statements.Statement;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class EvaluatorDeclTest extends EvaluatorTest {
    @Test
    public void testDecl_CreatesVariable() {
        Name varName = new Name("x");
        Decl declNode = new Decl(varName);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(declNode);
        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertTrue("Variable 'x' should be declared in context", this.evaluator.getFileContext().isDeclared(varName));
        assertNull("Variable 'x' should default to null", this.evaluator.getFileContext().get(varName));

        // no errors should be added
        assertNoErrors();
    }

    @Test
    public void testDecl_CreateDuplicateVariable() {
        Name varName = new Name("x");
        Decl declNode = new Decl(varName);
        Decl anotherDeclNode = new Decl(varName);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(declNode);
        stmts.add(anotherDeclNode);
        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertTrue("Variable 'x' should be declared in context", this.evaluator.getFileContext().isDeclared(varName));
        assertNull("Variable 'x' should default to null", this.evaluator.getFileContext().get(varName));

        // an errors should be added, duplicate variable
        assertFalse("Errors should not be empty", errors.isEmpty());
        // TODO: Decide on error format. Uncomment when ready.
//        String errorMsg = errors.toString();
//        assertTrue("Error message should mention the variable name", errorMsg.contains("x"));
//        assertTrue("Error message should mention 'already declared'", errorMsg.contains("already declared"));
    }

    @Test
    public void testDecl_MultipleVariables() {
        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(new Name("x")));
        stmts.add(new Decl(new Name("y"))); // Different name

        Program program = new Program(stmts);

        program.accept(errors, this.evaluator);

        assertTrue("Variable 'x' should be declared successfully",
                evaluator.getFileContext().isDeclared(new Name("x")));
        assertTrue("Variable 'y' should be declared successfully alongside 'x'",
                evaluator.getFileContext().isDeclared(new Name("y")));
        assertNoErrors();
    }

    // TODO: what about variable case sensitivity?
    @Test
    public void testDecl_CaseSensitivity() {
        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(new Name("x")));
        stmts.add(new Decl(new Name("X")));

        Program program = new Program(stmts);

        program.accept(errors, this.evaluator);

        assertTrue("Variable 'x' lowercase should be declared successfully",
                evaluator.getFileContext().isDeclared(new Name("x")));
        assertTrue("Variable 'X' uppercase should be declared successfully alongside 'X'",
                evaluator.getFileContext().isDeclared(new Name("X")));
        assertNoErrors();
    }



    // Duplicate DECL should not clear an existing value.
    @Test
    public void testDecl_DuplicateDoesNotResetValue() {

        Name x = new Name("x");

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(x));
        stmts.add(new ast.statements.Let(x, new ast.expressions.Number(7)));
        stmts.add(new Decl(x));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse(errors.isEmpty());
        assertTrue(this.evaluator.getFileContext().isDeclared(x));
        assertEquals(Integer.valueOf(7), this.evaluator.getFileContext().get(x));
    }

    // After an error, later statements should not run.
    @Test
    public void testDecl_ErrorStopsLaterStatements() {

        Name x = new Name("x");
        Name y = new Name("y");

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(x));
        stmts.add(new Decl(x));
        stmts.add(new Decl(y));

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse(errors.isEmpty());
        assertFalse(this.evaluator.getFileContext().isDeclared(y));
    }


}
