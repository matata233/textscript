package evaluator;

import ast.Program;
import ast.conditions.Comparison;
import ast.conditions.LogicExp;
import ast.conditions.Match;
import ast.expressions.ComparisonOperator;
import ast.expressions.Text;
import ast.expressions.Number;
import ast.expressions.Name;
import ast.statements.IfThen;
import ast.statements.Let;
import ast.statements.Statement;
import ast.statements.Decl;
import context.FileContext;
import org.junit.Before;
import org.junit.Test;
import visitors.Evaluator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class EvaluatorIfThenTest extends EvaluatorTest {

    @Override
    @Before
    public void init() {
        this.context = new FileContext("Hello World");
        this.evaluator = new Evaluator(context);
        this.errors = new StringBuilder();
    }

    @Test
    public void testIf_TrueCondition_ExecutesBlock() {
        // DECL x; LET x, 0;
        // IF MATCH "Hello" THEN  <-- Condition is TRUE ("Hello" matches "Hello World")
        //    LET x, 1
        // END IF
        Name x = new Name("x");

        List<Statement> ifBlock = new ArrayList<>();
        ifBlock.add(new Let(x, new Number(1)));

        Match condition = new Match(new Text("Hello"));
        IfThen ifNode = new IfThen(condition, ifBlock);

        List<Statement> progStmts = new ArrayList<>();
        progStmts.add(new Decl(x));
        progStmts.add(new Let(x, new Number(0)));
        progStmts.add(ifNode);

        Program program = new Program(progStmts);
        program.accept(errors, this.evaluator);

        assertEquals("Block should execute when condition is true, x should be 1",
                1, evaluator.getFileContext().get(x));
    }

    @Test
    public void testIf_FalseCondition_SkipsBlock() {
        // DECL x; LET x, 0;
        // IF MATCH "Z" THEN      <-- Condition is FALSE
        //    LET x, 1
        // END IF
        Name x = new Name("x");

        List<Statement> ifBlock = new ArrayList<>();
        ifBlock.add(new Let(x, new Number(1)));

        // Condition: MATCH "Z" (False)
        Match condition = new Match(new Text("Z"));
        IfThen ifNode = new IfThen(condition, ifBlock);

        List<Statement> progStmts = new ArrayList<>();
        progStmts.add(new Decl(x));
        progStmts.add(new Let(x, new Number(0)));
        progStmts.add(ifNode);

        Program program = new Program(progStmts);
        program.accept(errors, this.evaluator);

        assertEquals("Block should be SKIPPED when condition is false, x should be 0",
                0, evaluator.getFileContext().get(x));
    }

    @Test
    public void testIf_Nested() {
        // DECL x; LET x, 0;
        // IF MATCH "Hello" THEN      (TRUE)
        //    LET x, 1
        //    IF MATCH "He" THEN      (TRUE)
        //       LET x, 2
        //    END IF
        // END IF
        Name x = new Name("x");

        List<Statement> innerBlock = new ArrayList<>();
        innerBlock.add(new Let(x, new Number(2)));

        Match innerCondition = new Match(new Text("He"));
        IfThen innerIf = new IfThen(innerCondition, innerBlock);

        List<Statement> outerBlock = new ArrayList<>();
        outerBlock.add(new Let(x, new Number(1)));
        outerBlock.add(innerIf);

        Match outerCondition = new Match(new Text("Hello"));
        IfThen outerIf = new IfThen(outerCondition, outerBlock);

        List<Statement> progStmts = new ArrayList<>();
        progStmts.add(new Decl(x));
        progStmts.add(new Let(x, new Number(0)));
        progStmts.add(outerIf);

        Program program = new Program(progStmts);
        program.accept(errors, this.evaluator);

        assertEquals("Nested block should execute and update x to 2",
                2, evaluator.getFileContext().get(x));
    }

    @Test
    public void testIf_WithComparisonVariable() {
        // DECL count; LET count, 3;
        // IF count = 3 THEN          (TRUE)
        //    LET count, 100
        // END IF
        Name count = new Name("count");

        Comparison condition = new Comparison(
                count,
                ast.expressions.ComparisonOperator.EQ,
                new Number(3)
        );

        List<Statement> ifBlock = new ArrayList<>();
        ifBlock.add(new Let(count, new Number(100)));

        IfThen ifNode = new IfThen(condition, ifBlock);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(count));
        stmts.add(new Let(count, new Number(3)));
        stmts.add(ifNode);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertEquals("If count==3, code should run and set count to 100",
                100, evaluator.getFileContext().get(count));
    }

    @Test
    public void testIf_FailOnNonBooleanCondition() {
        // IF <Not a boolean condition> THEN ...
        // This is syntactically valid (it's an expression), but semantically wrong.

        List<Statement> ifBlock = new ArrayList<>();

        // Bad Condition: A Text node, not a Condition node
        IfThen ifNode = new IfThen(new LogicExp(new Text("Not Boolean")), ifBlock);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(ifNode);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertFalse("Should report error for non-boolean IF condition", errors.isEmpty());
        // TODO
    }

    @Test
    public void testIf_withoutStatement(){
        // empty if block
        List<Statement> ifBlock = new ArrayList<>();

        IfThen ifNode = new IfThen(new Comparison(new Number(1), ComparisonOperator.EQ, new Number(1)), ifBlock);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(ifNode);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);
    }
}