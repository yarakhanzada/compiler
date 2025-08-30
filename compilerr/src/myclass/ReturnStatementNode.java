package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class ReturnStatementNode implements ASTNode,CodeGeneratable {

    private ASTNode returnValue; // يمكن أن يكون null إذا لم يكن هناك قيمة

    public ReturnStatementNode() {
        this.returnValue = null;
    }

    public ReturnStatementNode(ASTNode returnValue) {
        this.returnValue = returnValue;
    }

    public ASTNode getReturnValue() {
        return returnValue;
    }

    @Override
    public String toString() {
        if (returnValue == null) {
            return "ReturnStatementNode";
        } else {
            return "ReturnStatementNode(" + returnValue + ")";
        }
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        ctx.writeJs("return");

        if (returnValue != null) {
            ctx.writeJs(" ");
            if (returnValue instanceof CodeGeneratable cg) {
                cg.generate(ctx); // توليد القيمة إذا هي AST قابلة للتوليد
            } else {
                ctx.writeJs(returnValue.toString()); // أو اطبعها كـ string مباشرة
            }
        }

        ctx.writeJs(";\n"); // نهاية statement
    }

}
