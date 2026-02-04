package visitors;

import ast.Program;
import ast.conditions.Comparison;
import ast.conditions.LogicExp;
import ast.conditions.Match;
import ast.expressions.Cursor;
import ast.expressions.Eof;
import ast.expressions.Exp;
import ast.expressions.MathOperation;
import ast.expressions.Name;
import ast.expressions.Number;
import ast.expressions.Text;
import ast.statements.*;

import context.FileContext;

public class Evaluator implements TextScriptVisitor<StringBuilder, Object> {

    private final FileContext fileContext;

    public Evaluator(FileContext fileContext) {
        this.fileContext = fileContext;
    }

    // Comparison
    @Override
    public Object visit(StringBuilder errors, Comparison comparison) {
        errors.append("comparison not implemented\n");
        return null;

    }

    // LogicExp
    @Override
    public Object visit(StringBuilder errors, LogicExp logicExp) {
        errors.append("logicexp not implemented\n");
        return null;

    }

    // Match
    @Override
    public Object visit(StringBuilder errors, Match match) {
        errors.append("match not implemented\n");
        return null;

    }

    // Cursor
    @Override
    public Object visit(StringBuilder errors, Cursor cursor) {
        errors.append("cursor not implemented\n");
        return null;

    }

    // Eof
    @Override
    public Object visit(StringBuilder errors, Eof eof) {
        errors.append("eof not implemented\n");
        return null;

    }


    // MathOperation
    @Override
    public Object visit(StringBuilder errors, MathOperation m) {
        errors.append("mathoperation not implemented\n");
        return null;

    }

    // Name
    @Override
    public Object visit(StringBuilder errors, Name n) {
        errors.append("name not implemented\n");
        return null;

    }

    // Number
    @Override
    public Object visit(StringBuilder errors, Number n) {
        errors.append("number not implemented\n");
        return null;

    }

    // Text
    @Override
    public Object visit(StringBuilder errors, Text t) {
        errors.append("text not implemented\n");
        return null;

    }

    // Decl
    @Override
    public Object visit(StringBuilder errors, Decl d) {
        errors.append("decl not implemented\n");
        return null;

    }

    // IfThen
    @Override
    public Object visit(StringBuilder errors, IfThen i) {
        errors.append("ifthen not implemented\n");
        return null;

    }

    // Insert
    @Override
    public Object visit(StringBuilder errors, Insert i) {
        errors.append("insert not implemented\n");
        return null;

    }

    // JumpTo
    @Override
    public Object visit(StringBuilder errors, JumpTo j) {
        errors.append("jumpto not implemented\n");
        return null;

    }

    // Let
    @Override
    public Object visit(StringBuilder errors, Let l) {
        errors.append("let not implemented\n");
        return null;

    }

    // LoopUntil
    @Override
    public Object visit(StringBuilder errors, LoopUntil l) {
        errors.append("loopuntil not implemented\n");
        return null;

    }

    // Replace
    @Override
    public Object visit(StringBuilder errors, Replace r) {
        errors.append("replace not implemented\n");
        return null;

    }

    // Program
    @Override
    public Object visit(StringBuilder errors, Program p) {

        for (Statement s : p.getStatements()) {
            s.accept(errors, this);

            if (!errors.isEmpty()) {
                break;
            }
        }
        return null;
    }


    public FileContext getFileContext() {
        return fileContext;
    }


}
