package parser;

import ast.*;
import ast.expressions.Number;
import ast.statements.*;
import ast.expressions.*;
import ast.conditions.*;
import ast.Node;

import java.util.ArrayList;
import java.util.List;

public class ParseTreeToAST extends TextScriptParserBaseVisitor<Node> {
    // make sure to generate ANTLR recognizers and set as generated sources root

    // Code has been referenced from https://github.students.cs.ubc.ca/CPSC410-2025W-T2/TinyVars
    @Override
    public Program visitProgram(TextScriptParser.ProgramContext ctx) {
        List<Statement> statements = new ArrayList<>();
        for(TextScriptParser.StatementContext s : ctx.statement()) {
            Statement statement = (Statement) s.accept(this);
            // FIX: Only add if valid (skips empty)
            if (statement != null) {
                statements.add(statement);
            }
        }
        return new Program(statements);
    }

    @Override
    public Statement visitStatement(TextScriptParser.StatementContext ctx) {
        return (Statement) visitChildren(ctx);
    }

    @Override
    public Decl visitDeclare(TextScriptParser.DeclareContext ctx) {
        return new Decl((Name) ctx.name().accept(this));
    }

    // Don't need to build a node for this, but we need to let AST to skip this one on parsed tree from ANTLR
    // For example, if user does not write any statement in a loop or if block
    @Override
    public Statement visitEmpty(TextScriptParser.EmptyContext ctx) {
        return null;
    }

    @Override
    public Let visitAssign(TextScriptParser.AssignContext ctx) {
        return new Let((Name) ctx.name().accept(this), (Exp) ctx.exp().accept(this));
    }

    @Override
    public Insert visitInsert(TextScriptParser.InsertContext ctx) {
        return new Insert((Exp) ctx.exp().accept(this));
    }

    @Override
    public Replace visitReplace(TextScriptParser.ReplaceContext ctx) {
        return new Replace((Exp) ctx.exp().accept(this));
    }

    @Override
    public Delete visitDelete(TextScriptParser.DeleteContext ctx) {
        return new Delete((Exp) ctx.exp().accept(this));
    }

    @Override
    public JumpTo visitJump_to(TextScriptParser.Jump_toContext ctx) {
        return new JumpTo((Exp) ctx.exp().accept(this));
    }

    @Override
    public IfThen visitIf_stmt(TextScriptParser.If_stmtContext ctx) {
        List<Statement> statements = new ArrayList<>();
        for(TextScriptParser.StatementContext s : ctx.statement()) {
            Statement statement = (Statement) s.accept(this);
            // FIX: Only add if valid (skips empty)
            if (statement != null) {
                statements.add(statement);
            }
        }
        return new IfThen((Condition) ctx.condition().accept(this), statements);
    }

    @Override
    public LoopUntil visitLoop_stmt(TextScriptParser.Loop_stmtContext ctx) {
        List<Statement> statements = new ArrayList<>();
        for(TextScriptParser.StatementContext s : ctx.statement()) {
            Statement statement = (Statement) s.accept(this);
            // FIX: Only add if valid (skips empty)
            if (statement != null) {
                statements.add(statement);
            }
        }
        return new LoopUntil((Condition) ctx.condition().accept(this), statements);
    }

    @Override
    public Exp visitExp(TextScriptParser.ExpContext ctx) {
        if (ctx.STRING() != null) {
            String rawText = ctx.STRING().getText();
            // remove the quotation
            String cleanText = rawText.substring(1, rawText.length() - 1);
            // handle escape char
            cleanText = cleanText.replace("\\n", "\n")  // specific replace for newline
                                 .replace("\\t", "\t")  // tabs
                                 .replace("\\\"", "\"") // escaped double quotes
                                 .replace("\\\\", "\\") // escaped backslashes
                                 .replace("\\\'", "\'"); // escaped single quotes
            return new Text(cleanText);
        }
        else if (ctx.NUM() != null) {
            return new Number(Integer.parseInt(ctx.NUM().getText()));
        }
        else if (ctx.CURSOR() != null) {
            // Just return the node.
            return new Cursor();
        }
        else if (ctx.K_EOF() != null) {
            // Just return the node.
            return new Eof();
        }
        else if (ctx.name() != null) {
            return (Exp) ctx.name().accept(this);
        }
        // ctx.exp() will return a list and never be null
        else if (!ctx.exp().isEmpty()) {
            // Context can only have one of add, subtract, multiply, or divide
            MathOperator ctx_math_operator = MathOperator.ADD;
            if (ctx.MINUS() != null) ctx_math_operator = MathOperator.SUBTRACT;
            if (ctx.MULT() != null) ctx_math_operator = MathOperator.MULTIPLY;
            if (ctx.DIV() != null) ctx_math_operator = MathOperator.DIVIDE;
            return new MathOperation(
                    // change to use index like how alias example works from tinyVars
                    (Exp) ctx.exp(0).accept(this),
                    (Exp) ctx.exp(1).accept(this),
                    ctx_math_operator);
        } else {
            throw new RuntimeException("Expression parse tree with invalid context information");
        }
    }

    @Override
    public Name visitName(TextScriptParser.NameContext ctx) {
        return new Name(ctx.NAME().getText());
    }

    @Override
    public Condition visitCondition(TextScriptParser.ConditionContext ctx) {
        if (ctx.exp() != null && ctx.exp().toArray().length > 1) {
            ComparisonOperator ctx_comparison_operator = ComparisonOperator.EQ;
            if (ctx.LT() != null) ctx_comparison_operator = ComparisonOperator.LT;
            if (ctx.LE() != null) ctx_comparison_operator = ComparisonOperator.LE;
            if (ctx.GT() != null) ctx_comparison_operator = ComparisonOperator.GT;
            if (ctx.GE() != null) ctx_comparison_operator = ComparisonOperator.GE;
            return new Comparison(
                    // change to use index like how alias example works from tinyVars
                    (Exp) ctx.exp(0).accept(this),
                    ctx_comparison_operator,
                    (Exp) ctx.exp(1).accept(this));
        } else if (ctx.MATCH() != null) {
            // FIX: a typo here, should pass ctx.exp not ctx.MATCH
            return new Match((Exp) ctx.exp(0).accept(this));
        } else if (ctx.exp() != null && ctx.exp().toArray().length == 1) {
            return new LogicExp((Exp) ctx.exp().get(0).accept(this));
        } else {
            throw new RuntimeException("Expression parse tree with invalid context information");
        }
    }
}
