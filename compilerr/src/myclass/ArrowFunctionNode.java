package myclass;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import codegeneration.CodeGenerationContext;

public class ArrowFunctionNode implements ASTNode,CodeGeneratable {
    private List<ParameterNode> parameters;
    private ASTNode body;

    public ArrowFunctionNode(List<ParameterNode> parameters, ASTNode body) {
        this.parameters = parameters;
        this.body = body;
    }

    @Override
    public String toString() {
        String paramsStr = parameters.stream()
                .map(Object::toString)
                .collect(Collectors.joining(", "));
        return "(" + paramsStr + ") => " + body;
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        ctx.writeJs("");
        for (int i = 0; i < parameters.size(); i++) {
            ctx.writeJs(parameters.get(i).getName());
            if (i < parameters.size() - 1) ctx.writeJs(", ");
        }
        
        ctx.writeJs(" => ");
        if (body instanceof BlockNode block) {
            ctx.writeJs("{\n");
            for (ASTNode stmt : block.getStatements()) {
                if (stmt instanceof CodeGeneratable cg) cg.generate(ctx);
                ctx.writeJs("\n");
            }
            ctx.writeJs("}");
        } else if (body instanceof CodeGeneratable cg) {
            cg.generate(ctx);
        } else {
            ctx.writeJs(body.toString());
        }
    }
}
