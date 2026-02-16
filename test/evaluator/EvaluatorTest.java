/*
 * Acknowledgement of AI Use:
 * This file and its subclasses contain code modified with the assistance of Gemini (Jan-Feb 2026).
 * AI was used across the file to support code refactoring, and to improve
 * code structure, library usage, and readability.
 */

package evaluator;

import ast.Program;
import ast.expressions.Name;
import ast.statements.Decl;
import ast.statements.Statement;
import context.FileContext;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Token;
import org.junit.Before;
import org.junit.Test;
import parser.TextScriptLexer;
import visitors.Evaluator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.*;

public abstract class EvaluatorTest {
    protected FileContext context;
    protected Evaluator evaluator;
    protected StringBuilder errors;

    @Before
    public void init() {
        this.context = new FileContext();
        this.evaluator = new Evaluator(context);
        this.errors = new StringBuilder();
    }

    protected void assertNoErrors() {
        assertEquals("Expected no errors", "", errors.toString());
    }

}
