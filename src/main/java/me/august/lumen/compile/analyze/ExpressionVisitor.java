package me.august.lumen.compile.analyze;

import me.august.lumen.compile.parser.ast.expr.*;

// java pls
public interface ExpressionVisitor extends ASTVisitor {

    @Override
    default void visitExpression(Expression expr) {
        if (expr instanceof OwnedExpr ownedExpr)
            visitOwnedExpression(ownedExpr);
        if (expr instanceof BinaryExpression expression)
            visitBinaryExpression(expression);
        if (expr instanceof TerminalExpression expression1)
            visitTerminalExpression(expression1);

        if (expr instanceof CastExpr castExpr)
            visitCastExpression(castExpr);
        else if (expr instanceof StaticMethodCall call)
            visitStaticMethodCallExpression(call);
        else if (expr instanceof TrueExpr trueExpr)
            visitTrueExpression(trueExpr);
        else if (expr instanceof FalseExpr falseExpr)
            visitFalseExpression(falseExpr);
        else if (expr instanceof NumExpr numExpr)
            visitNumberExpression(numExpr);
        else if (expr instanceof IdentExpr identExpr)
            visitIdentExpression(identExpr);
        else if (expr instanceof NullExpr nullExpr)
            visitNullExpression(nullExpr);
        else if (expr instanceof ArrayAccessExpr accessExpr)
            visitArrayAccessExpression(accessExpr);
        else if (expr instanceof StaticField field)
            visitStaticFieldExpression(field);
        else if (expr instanceof NotExpr notExpr)
            visitNotExpression(notExpr);
        else if (expr instanceof ConstructorCallExpr callExpr1)
            visitConstructorExpression(callExpr1);
        else if (expr instanceof MethodCallExpr callExpr)
            visitMethodCallExpression(callExpr);
        else if (expr instanceof AndExpr andExpr1)
            visitAndExpression(andExpr1);
        else if (expr instanceof EqExpr eqExpr)
            visitEqExpression(eqExpr);
        else if (expr instanceof OrExpr orExpr1)
            visitOrExpression(orExpr1);
        else if (expr instanceof AssignmentExpr assignmentExpr)
            visitAssignmentExpression(assignmentExpr);
        else if (expr instanceof RangeExpr rangeExpr)
            visitRangeExpression(rangeExpr);
        else if (expr instanceof ShiftExpr shiftExpr)
            visitShiftExpression(shiftExpr);
        else if (expr instanceof AddExpr addExpr)
            visitAddExpression(addExpr);
        else if (expr instanceof RelExpr relExpr)
            visitRelExpression(relExpr);
        else if (expr instanceof BitXorExpr xorExpr)
            visitBitXorExpression(xorExpr);
        else if (expr instanceof BitOrExpr orExpr)
            visitBitOrExpression(orExpr);
        else if (expr instanceof MultExpr multExpr)
            visitMultExpression(multExpr);
        else if (expr instanceof BitAndExpr andExpr)
            visitBitAndExpression(andExpr);
        else if (expr instanceof ArrayInitializerExpr initializerExpr)
            visitArrayInitializerExpression(initializerExpr);
        else if (expr instanceof IncrementExpr incrementExpr)
            visitIncrementExpression(incrementExpr);
        else if (expr instanceof RescueExpr rescueExpr)
            visitRescueExpression(rescueExpr);
        else if (expr instanceof TernaryExpr ternaryExpr)
            visitTernaryExpression(ternaryExpr);
        else if (expr instanceof BitwiseComplementExpr complementExpr)
            visitBitwiseComplementExpression(complementExpr);
        else if (expr instanceof UnaryMinusExpr minusExpr)
            visitUnaryMinusExpression(minusExpr);
    }

    default void visitCastExpression(CastExpr expr) {}
    default void visitStaticMethodCallExpression(StaticMethodCall expr) {}
    default void visitTrueExpression(TrueExpr expr) {}
    default void visitFalseExpression(FalseExpr expr) {}
    default void visitNumberExpression(NumExpr expr) {}
    default void visitIdentExpression(IdentExpr expr) {}
    default void visitNullExpression(NullExpr expr) {}
    default void visitArrayAccessExpression(ArrayAccessExpr expr) {}
    default void visitStaticFieldExpression(StaticField expr) {}
    default void visitOwnedExpression(OwnedExpr expr) {}
    default void visitNotExpression(NotExpr expr) {}
    default void visitConstructorExpression(ConstructorCallExpr expr) {}
    default void visitMethodCallExpression(MethodCallExpr expr) {}
    default void visitBinaryExpression(BinaryExpression expr) {}
    default void visitAndExpression(AndExpr expr) {}
    default void visitEqExpression(EqExpr expr) {}
    default void visitOrExpression(OrExpr expr) {}
    default void visitAssignmentExpression(AssignmentExpr expr) {}
    default void visitRangeExpression(RangeExpr expr) {}
    default void visitShiftExpression(ShiftExpr expr) {}
    default void visitAddExpression(AddExpr expr) {}
    default void visitRelExpression(RelExpr expr) {}
    default void visitBitXorExpression(BitXorExpr expr) {}
    default void visitBitOrExpression(BitOrExpr expr) {}
    default void visitMultExpression(MultExpr expr) {}
    default void visitBitAndExpression(BitAndExpr expr) {}
    default void visitArrayInitializerExpression(ArrayInitializerExpr expr) {}
    default void visitIncrementExpression(IncrementExpr expr) {}
    default void visitRescueExpression(RescueExpr expr) {}
    default void visitTernaryExpression(TernaryExpr expr) {}
    default void visitBitwiseComplementExpression(BitwiseComplementExpr expr) {}
    default void visitUnaryMinusExpression(UnaryMinusExpr expr) {}
    default void visitTerminalExpression(TerminalExpression expr) {}
}
