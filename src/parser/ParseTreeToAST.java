package parser;

import ast.*;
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
            statements.add((Statement) s.accept(this));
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

    // public visitEmpty(), not sure if we need this one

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
    public JumpTo visitJump_to(TextScriptParser.Jump_toContext ctx) {
        return new JumpTo((Exp) ctx.exp().accept(this));
    }

    @Override
    public IfThen visitIf_stmt(TextScriptParser.If_stmtContext ctx) {
        List<Statement> statements = new ArrayList<>();
        for(TextScriptParser.StatementContext s : ctx.statement()) {
            statements.add((Statement) s.accept(this));
        }
        return new IfThen((Condition) ctx.condition().accept(this), statements);
    }

    @Override
    public LoopUntil visitLoop_stmt(TextScriptParser.Loop_stmtContext ctx) {
        List<Statement> statements = new ArrayList<>();
        for(TextScriptParser.StatementContext s : ctx.statement()) {
            statements.add((Statement) s.accept(this));
        }
        return new LoopUntil((Condition) ctx.condition().accept(this), statements);
    }

    @Override
    public Exp visitExp(TextScriptParser.ExpContext ctx) {
        // TODO
        return null;
    }

    @Override
    public Name visitName(TextScriptParser.NameContext ctx) {
        return new Name(ctx.NAME().getText());
    }

    @Override
    public Condition visitCondition(TextScriptParser.ConditionContext ctx) {
        // TODO: not sure how condition is implemented
        return null;
    }
}
