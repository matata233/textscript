package visitors;

import ast.Program;
import ast.conditions.Comparison;
import ast.conditions.LogicExp;
import ast.conditions.Match;
import ast.expressions.*;
import ast.expressions.Number;
import ast.statements.*;

import context.FileContext;

import java.util.List;

public class Evaluator implements TextScriptVisitor<StringBuilder, Object> {

    private final FileContext fileContext;

    public Evaluator(FileContext fileContext) {
        this.fileContext = fileContext;
    }

    // Comparison
    @Override
    public Object visit(StringBuilder errors, Comparison comparison) {
        Object left = comparison.getLeft().accept(errors, this);
        Object right = comparison.getRight().accept(errors, this);
        ComparisonOperator op = comparison.getComparisonOperator();

        if (left instanceof Integer leftInt && right instanceof Integer rightInt) {
            switch (op) {
                case EQ:
                    return leftInt.equals(rightInt);
                case LT:
                    return leftInt < rightInt;
                case LE:
                    return leftInt <= rightInt;
                case GT:
                    return leftInt > rightInt;
                case GE:
                    return leftInt >= rightInt;
            }
        }

        else if (left instanceof String leftString && right instanceof String rightString) {
            if (op.equals(ComparisonOperator.EQ)) {
                return leftString.equals(rightString);
            } else {
                errors.append("Invalid operation \"")
                        .append(leftString).append("\" ").append(op.getOperation()).append(" \"").append(rightString)
                        .append("\". Only equality comparison of strings via '").append(ComparisonOperator.EQ.getOperation())
                        .append("' is supported\n");
            }
        }

        else {
            errors.append("Invalid operation ")
                    .append(left).append(" ").append(op.getOperation()).append(" ").append(right)
                    .append(". Mismatched types.\n");
        }

        return null;

    }

    // LogicExp
    @Override
    public Object visit(StringBuilder errors, LogicExp logicExp) {
        errors.append("logicexp not implemented\n");
        // TODO: Seems redundant to have a LogicExp when MATCH is our only non-comparison condition, right?
        return null;

    }

    // Match
    @Override
    public Object visit(StringBuilder errors, Match match) {
        Object value = match.getExp().accept(errors, this);

        if (!(value instanceof  String)) {
            errors.append("MATCH was given argument ").append(value).append(" which is not a string.\n");
        }

        if (errors.isEmpty()) {
            assert value instanceof String;
            return fileContext.match((String) value);
        }

        return null;

    }

    // Cursor
    @Override
    public Object visit(StringBuilder errors, Cursor cursor) {
        return fileContext.getCursor();
    }

    // Eof
    @Override
    public Object visit(StringBuilder errors, Eof eof) {
        return fileContext.getEof();
    }


    // MathOperation
    @Override
    public Object visit(StringBuilder errors, MathOperation m) {
        Object left = m.getLeft().accept(errors, this);
        Object right = m.getRight().accept(errors, this);
        MathOperator op = m.getOp();

        if (left instanceof Integer leftInt && right instanceof Integer rightInt) {
            switch (op) {
                case ADD:
                    return leftInt + rightInt;
                case SUBTRACT:
                    return leftInt - rightInt;
                case MULTIPLY:
                    return leftInt * rightInt;
                case DIVIDE:
                    if (rightInt == 0) {
                        errors.append("Invalid operation, division by zero.\n");
                        return null;
                    }

                    return leftInt / rightInt;
            }
        }

        else if (left instanceof String leftString && right instanceof String rightString) {
            if (op.equals(MathOperator.ADD)) {
                return leftString + rightString;
            } else {
                errors.append("Invalid operation \"")
                        .append(leftString).append("\" ").append(op.getOperation()).append(" \"").append(rightString)
                        .append("\". Only concatenation of strings via '").append(MathOperator.ADD.getOperation())
                        .append("' is supported\n");
            }
        }

        // So no errors are appended for MathOperation
        else if ((left instanceof String && right instanceof Integer)
                || (left instanceof Integer && right instanceof String)) {
            errors.append("Invalid operation ")
                    .append(left).append(" ").append(op.getOperation()).append(" ").append(right)
                    .append(". Mismatched types.\n");
        }

        return null;

    }

    // Name
    @Override
    public Object visit(StringBuilder errors, Name n) {
        if(!fileContext.isDeclared(n)) {
            errors.append("Attempt to use variable ").append(n).append(" that wasn't declared.\n");
        } else {
            if(fileContext.get(n) == null) {
                errors.append("Attempt to use (read) variable ").append(n).append(" that wasn't assigned a value.\n");
            } else {
                return fileContext.get(n);
            }
        }
        return null;
    }

    // Number
    @Override
    public Object visit(StringBuilder errors, Number n) {
        return n.getValue();
    }

    // Text
    @Override
    public Object visit(StringBuilder errors, Text t) {
        return t.getValue();
    }

    // Decl
    @Override
    public Object visit(StringBuilder errors, Decl d) {
        Name name = d.getName();
        if (fileContext.isDeclared(d.getName())) {
            errors.append("Attempt to redefine variable ").append(name.getText()).append(" that was already defined.\n");
        }

        fileContext.decl(name);
        return null;

    }

    // IfThen
    @Override
    public Object visit(StringBuilder errors, IfThen i) {
        Object condition = i.getCondition().accept(errors, this);
        List<Statement> statements = i.getStatements();

        if (!(condition instanceof Boolean)) {
            errors.append("IF was not given a true or false value.\n");
        } else if (!(boolean) condition) {
           return null;
        }

        if (errors.isEmpty()) {
            for (Statement s : statements) {
                if (s instanceof Decl) {
                    errors.append("DECL statements are only allowed at a global scope.\n");
                    // NOT execute the bad statement!
                    break;
                }
                s.accept(errors, this);
                if (!errors.isEmpty()) break;
            }
        }

        return null;

    }

    // Insert
    @Override
    public Object visit(StringBuilder errors, Insert i) {
        Object value = i.getExp().accept(errors, this);

        if (!(value instanceof  String)) {
            errors.append("INSERT was given argument ").append(value).append(" which is not a string.\n");
        }

        if (errors.isEmpty()) {
            assert value instanceof String;
            fileContext.insert((String) value);
        }

        return null;
    }

    // JumpTo
    @Override
    public Object visit(StringBuilder errors, JumpTo j) {
        Object value = j.getExp().accept(errors, this);

        if (!(value instanceof  Integer)) {
            errors.append("JUMP TO was given argument ").append(value).append(" which is not an integer.\n");
        } else if ((Integer) value < 0 || (Integer) value > fileContext.getEof()) {
            errors.append("JUMP TO was given argument ").append(value).append(" which is out of bounds.\n");
        }

        if (errors.isEmpty()) {
            assert value instanceof Integer;
            fileContext.setCursor((Integer) value);
        }

        return null;

    }

    // Let
    @Override
    public Object visit(StringBuilder errors, Let l) {
        Name name = l.getName();
        Object exp = l.getExp().accept(errors, this);
        if (!fileContext.isDeclared(name)) {
            errors.append("Attempt to assign variable ").append(name.getText()).append(" that wasn't declared.\n");
        }
        if (errors.isEmpty()) {
            fileContext.let(name, exp);
        }
        return null;
    }

    // LoopUntil
    @Override
    public Object visit(StringBuilder errors, LoopUntil l) {
        Object condition = l.getCondition().accept(errors, this);
        List<Statement> statements = l.getStatements();

        if (!(condition instanceof Boolean)) {
            errors.append("LOOP UNTIL was not given a true or false value.\n");
        }

        if (errors.isEmpty()) {
            while (fileContext.getCursor() + 1 <= fileContext.getEof()) {
                assert condition instanceof Boolean;
                if ((Boolean) condition) break;
                for (Statement s : statements) {
                    if (s instanceof Decl) {
                        errors.append("DECL statements are only allowed at a global scope.\n");
                        // NOT execute the bad statement!
                        break;
                    }
                    s.accept(errors, this);
                    if (!errors.isEmpty()) break;
                }
                fileContext.setCursor(fileContext.getCursor() + 1);
                condition = l.getCondition().accept(errors, this);
                if (!errors.isEmpty()) break; // also break the outer loop when error occur in statement
            }
        }

        return null;
    }

    // Replace
    @Override
    public Object visit(StringBuilder errors, Replace r) {
        Object value = r.getExp().accept(errors, this);

        if (!(value instanceof  String)) {
            errors.append("REPLACE was given argument ").append(value).append(" which is not a string.\n");
        }

        if (errors.isEmpty()) {
            assert value instanceof String;
            fileContext.replace((String) value);
        }

        return null;

    }

    @Override
    public Object visit(StringBuilder errors, Delete d) {
        Object value = d.getExp().accept(errors, this);

        if (!(value instanceof Integer)) {
            errors.append("DELETE was given argument ").append(value).append(" which is not a number.\n");
        } else {
            int i = (Integer) value;
            if (i < 0) {
                errors.append("DELETE was given number ").append(i).append(" which is negative.\n");
            } else if (fileContext.getCursor() + i > fileContext.getEof()) {
                errors.append("DELETE was given number ").append(i).append(" which is out of bounds: ")
                        .append(fileContext.getCursor()).append(" (cursor) + ")
                        .append(i).append(" > ").append(fileContext.getEof()).append(" (EOF)");
            }
        }

        if (errors.isEmpty()) {
            assert value instanceof Integer;
            fileContext.delete((Integer) value);
        }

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
