package visitors;

import ast.*;
import ast.expressions.Name;
import ast.expressions.Number;
import ast.expressions.Text;
import ast.statements.Decl;
import ast.statements.Let;
import ast.statements.Match;

// Code referenced from https://github.students.cs.ubc.ca/CPSC410-2025W-T2/TinyVars
public interface TextScriptVisitor<C,T> {
    T visit(C context, Program p);

    T visit(C context, Decl d);
    T visit(C context, Let l);
    T visit(C context, Match m);

    T visit(C context, Name n);
    T visit(C context, Number n);
    T visit(C context, Text t);
}
