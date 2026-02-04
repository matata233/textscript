package visitors;

import ast.*;
import ast.Condition;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.*;

// Code referenced from https://github.students.cs.ubc.ca/CPSC410-2025W-T2/TinyVars
public interface TextScriptVisitor<C,T> {
    T visit(C context, Program p);
    T visit(C context, Condition c);

    T visit(C context, Decl d);
    T visit(C context, Let l);
    T visit(C context, Match m);
    T visit(C context, Insert i);
    T visit(C context, Replace r);
    T visit(C context, JumpTo j);
    T visit(C context, IfThen i);
    T visit(C context, LoopUntil l);

    T visit(C context, Name n);
    T visit(C context, Number n);
    T visit(C context, Text t);
    T visit(C context, MathOperation m);
}
