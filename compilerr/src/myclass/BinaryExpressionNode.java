package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class BinaryExpressionNode implements ASTNode,CodeGeneratable {
    private ASTNode left;
    private String operator; // مثلاً "!==", "==", "+", إلخ
    private ASTNode right;

    public BinaryExpressionNode(ASTNode left, String operator, ASTNode right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public ASTNode getLeft() { return left; }
    public String getOperator() { return operator; }
    public ASTNode getRight() { return right; }

    @Override
    public String toString() {
        return "BinaryExpressionNode(" + left + " " + operator + " " + right + ")";
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        boolean needParensLeft = left instanceof BinaryExpressionNode;
        boolean needParensRight = right instanceof BinaryExpressionNode;

        if (needParensLeft) ctx.writeJs("(");
        if (left instanceof CodeGeneratable) {
            ((CodeGeneratable) left).generate(ctx);
        } else {
            ctx.writeJs(left.toString());
        }
        if (needParensLeft) ctx.writeJs(")");

        ctx.writeJs(" " + operator + " ");

        if (needParensRight) ctx.writeJs("(");
        if (right instanceof CodeGeneratable) {
            ((CodeGeneratable) right).generate(ctx);
        } else {
            ctx.writeJs(right.toString());
        }
        if (needParensRight) ctx.writeJs(")");
    }
}
