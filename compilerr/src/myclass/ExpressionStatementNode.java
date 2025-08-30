package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class ExpressionStatementNode extends StatementNode implements CodeGeneratable {
    private ASTNode expression;

    public ExpressionStatementNode(ASTNode expression) {
        this.expression = expression;
    }

    public ASTNode getExpression() { return expression; }

    @Override
    public String toString() {
        return expression.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
    	

        // تجاهل أي AssignNode
        if (expression instanceof AssignNode) {
            return;
        }
        if (expression != null) {
            if (expression instanceof CodeGeneratable cg) {
                cg.generate(ctx);
            } else {
                ctx.writeJs(expression.toString());
            }
            ctx.writeJs("");
        }
        
    }

}
