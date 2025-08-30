package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;
import myclass.ASTNode;

public class SpreadNode implements ASTNode,CodeGeneratable {
    private final ASTNode expression;

    public SpreadNode(ASTNode expression) {
        this.expression = expression;
    }

    public ASTNode getExpression() {
        return expression;
    }

    @Override
    public String toString() {
        return "SpreadNode{" + expression + "}";
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
    	
        ctx.writeJs("..."); // بداية spread
        if (expression instanceof CodeGeneratable cg) {
            cg.generate(ctx); // توليد التعبير الداخلي
        } else {
           ctx.writeJs(expression.toString()); // fallback لأي عقدة غير قابلة للتوليد
        }
    	
    }

}
