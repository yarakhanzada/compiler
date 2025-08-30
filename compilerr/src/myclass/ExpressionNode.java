package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class ExpressionNode implements ASTNode,CodeGeneratable {
    private final String code;

    public ExpressionNode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return   code 
               ;
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        if (code != null && !code.isEmpty()) {
            ctx.writeJs("confirm(");
            ctx.writeJs(code);
            ctx.writeJs(")");
        }
    }

}
