package ast;

public interface TextScriptVisitor<C,T> {
    T visit(C context, Program p);
//    T visit(C context, Decl d);
//    T visit(C context, Set s);
}
