package evaluator;

import ast.Program;
import ast.conditions.Comparison;
import ast.conditions.Match;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.Decl;
import ast.statements.Let;
import ast.statements.LoopUntil;
import ast.statements.Statement;
import context.FileContext;
import org.junit.Before;
import org.junit.Test;
import visitors.Evaluator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class EvaluatorLoopUntilTest extends EvaluatorTest {

    @Override
    @Before
    public void init() {
        this.context = new FileContext("Hello World");
        this.evaluator = new Evaluator(context);
        this.errors = new StringBuilder();
    }

    @Test
    public void testLoop_CountToThree() {
        // Standard Counter Loop
        // DECL i; LET i, 0;
        // LOOP UNTIL i = 3
        //    LET i, i + 1
        // END LOOP

        Name i = new Name("i");

        Comparison condition = new Comparison(
                i,
                ComparisonOperator.EQ,
                new Number(3)
        );

        MathOperation add = new MathOperation(i, new Number(1), MathOperator.ADD);
        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(new Let(i, add));

        LoopUntil loop = new LoopUntil(condition, loopBody);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(i));
        stmts.add(new Let(i, new Number(0)));
        stmts.add(loop);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertNoErrors();
        assertEquals("Loop should run 3 times, ending with i=3",
                3, evaluator.getFileContext().get(i));
    }

    @Test
    public void testLoop_ConditionMet_NeverRuns() {
        // Condition is false initially
        // DECL i; LET i, 10;
        // LOOP UNTIL i = 10  (End condition met)
        //    LET i, 99      (Should NOT happen)
        // END LOOP

        Name i = new Name("i");

        Comparison condition = new Comparison(
                i,
                ComparisonOperator.EQ,
                new Number(10)
        );

        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(new Let(i, new Number(99)));

        LoopUntil loop = new LoopUntil(condition, loopBody);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(i));
        stmts.add(new Let(i, new Number(10)));
        stmts.add(loop);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertNoErrors();
        assertEquals("Loop body should be skipped entirely",
                10, evaluator.getFileContext().get(i));
    }

    @Test
    public void testLoop_ReplaceFirstThree() {
        // DECL i
        // LET i = 0
        // LOOP UNTIL i = 3
        //    REPLACE "dog"
        //    LET i, i + 1
        // LOOP END

        this.context = new FileContext("cat cat cat cat"); // 4 cats
        this.evaluator = new Evaluator(context);

        Name i = new Name("i");

        // 2. Condition: UNTIL i = 3
        Comparison condition = new Comparison(
                i,
                ComparisonOperator.EQ,
                new Number(3)
        );

        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(new ast.statements.Replace(new ast.expressions.Text("dog")));

        MathOperation add = new MathOperation(i, new Number(1), MathOperator.ADD);
        loopBody.add(new Let(i, add));

        LoopUntil loop = new LoopUntil(condition, loopBody);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(i));
        stmts.add(new Let(i, new Number(0)));
        stmts.add(loop);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertNoErrors();
        assertEquals("Should replace first 3 cats",
                "dog dog dog cat", context.getText());
    }

    @Test
    public void testLoop_Nested() {
        // DECL i
        // DECL j
        // DECL total
        // LOOP UNTIL i = 2
        //    LOOP UNTIL j = 2
        //       j++
        //    END LOOP
        //    i++
        // END LOOP

        this.context = new FileContext("A long enough file for the loops to not break.");
        this.evaluator = new Evaluator(context);

        Name i = new Name("i");
        Name j = new Name("j");
        Name total = new Name("total");

        // Inner Loop Body: j++, total++
        List<Statement> innerBody = new ArrayList<>();
        innerBody.add(new Let(j, new MathOperation(j, new Number(1), MathOperator.ADD)));
        innerBody.add(new Let(total, new MathOperation(total, new Number(1), MathOperator.ADD)));

        // Inner Loop: UNTIL j = 2
        LoopUntil innerLoop = new LoopUntil(
                new Comparison(j, ComparisonOperator.EQ, new Number(2)),
                innerBody
        );

        // Outer Loop Body: Reset j=0, Run Inner, i++
        List<Statement> outerBody = new ArrayList<>();
        outerBody.add(new Let(j, new Number(0))); // Reset j for next run
        outerBody.add(innerLoop);
        outerBody.add(new Let(i, new MathOperation(i, new Number(1), MathOperator.ADD)));

        LoopUntil outerLoop = new LoopUntil(
                new Comparison(i, ComparisonOperator.EQ, new Number(2)),
                outerBody
        );

        // Program
        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(i)); stmts.add(new Let(i, new Number(0)));
        stmts.add(new Decl(j)); stmts.add(new Let(j, new Number(0)));
        stmts.add(new Decl(total)); stmts.add(new Let(total, new Number(0)));
        stmts.add(outerLoop);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertNoErrors();
        assertEquals("Total inner loop executions should be 4",
                4, evaluator.getFileContext().get(total));
    }

    @Test
    public void testLoop_AutoScanUntilMatch() {
        this.context = new FileContext("No No Target");
        this.evaluator = new Evaluator(context);

        ast.conditions.Match matchTarget = new ast.conditions.Match(new ast.expressions.Text("Target"));

        // Body: Empty!
        List<Statement> loopBody = new ArrayList<>();

        LoopUntil loop = new LoopUntil(matchTarget, loopBody);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(loop);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertNoErrors();
        assertEquals("Cursor should auto-advance to the start of 'Target'",
                6, context.getCursor());
    }

    @Test
    public void testLoop_ScanToEndNoMatches() {
        // DECL i
        // LET i, 0
        // LOOP UNTIL MATCH "cat"
        //     LET i, i + 1
        // END LOOP

        this.context = new FileContext("dog dog bird cow");
        this.evaluator = new Evaluator(context);

        Name i = new Name("i");
        Decl decl_i = new Decl(i);
        Let let_i = new Let(i, new Number(0));
        Match matchCat = new Match(new Text("cat"));

        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(new Let(i, new MathOperation(i, new Number(1), MathOperator.ADD)));
        LoopUntil loopUntil = new LoopUntil(matchCat, loopBody);

        List<Statement> statements = new ArrayList<>();
        statements.add(decl_i);
        statements.add(let_i);
        statements.add(loopUntil);

        Program program = new Program(statements);
        program.accept(errors, this.evaluator);

        assertNoErrors();
        assertEquals("Cursor should advance to EOF",
                this.context.getEof(), this.context.getCursor());
    }

    @Test
    public void testLoop_ConditionNeverTrue() {
        // Cursor advances by 1 each loop, should exit loop at cursor = EOF
        // DECL i
        // LET i, 0
        // LOOP UNTIL 1 = 2  (Never true, never breaks loop)
        //    LET i, i + 1
        // END LOOP

        this.context = new FileContext("oaiwdjaofhawoidjoaw");
        this.evaluator = new Evaluator(context);

        Name i = new Name("i");

        Comparison condition = new Comparison(
                new Number(1),
                ComparisonOperator.EQ,
                new Number(2)
        );

        MathOperation add = new MathOperation(i, new Number(1), MathOperator.ADD);
        List<Statement> loopBody = new ArrayList<>();
        loopBody.add(new Let(i, add));

        LoopUntil loop = new LoopUntil(condition, loopBody);

        List<Statement> stmts = new ArrayList<>();
        stmts.add(new Decl(i));
        stmts.add(new Let(i, new Number(0)));
        stmts.add(loop);

        Program program = new Program(stmts);
        program.accept(errors, this.evaluator);

        assertNoErrors();
        assertEquals("Cursor should continue to advance until EOF",
                this.context.getEof(), this.context.getCursor());
        assertEquals("i should continue to increment until it equals EOF",
                this.context.getEof(), this.context.get(i));
    }


}