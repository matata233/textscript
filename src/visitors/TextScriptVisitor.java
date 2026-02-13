package visitors;

import ast.*;
import ast.conditions.Comparison;
import ast.conditions.Condition;
import ast.conditions.LogicExp;
import ast.conditions.Match;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.*;

// Code referenced from https://github.students.cs.ubc.ca/CPSC410-2025W-T2/TinyVars
public interface TextScriptVisitor<C,T> {
    T visit(C context, Program p);

    T visit(C context, Decl d);
    T visit(C context, Let l);
    T visit(C context, Insert i);
    T visit(C context, Replace r);
    T visit(C context, Delete d);
    T visit(C context, JumpTo j);
    T visit(C context, IfThen i);
    T visit(C context, LoopUntil l);

    T visit(C context, Name n);
    T visit(C context, Number n);
    T visit(C context, Text t);
    T visit(C context, MathOperation m);

    T visit(C context, Cursor cursor);
    T visit(C context, Eof eof);

    T visit(C context, Comparison comparison);
    T visit(C context, Match match);
    T visit(C context, LogicExp logicExp);
}
