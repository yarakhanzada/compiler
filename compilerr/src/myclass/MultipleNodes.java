package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class MultipleNodes implements ASTNode,CodeGeneratable {
    private final List<ASTNode> nodes;

    public MultipleNodes(List<ASTNode> nodes) {
        this.nodes = nodes;
    }

    public List<ASTNode> getNodes() {
        return nodes;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MultipleNodes{\n");
        for (ASTNode node : nodes) {
            sb.append("  ").append(node).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        for (ASTNode node : nodes) {
            if (node instanceof CodeGeneratable cg) {
                cg.generate(ctx);
                ctx.writeJs("\n");  // نزّل سطر بعد كل نود
            }
            else {
                // fallback: إذا ما بيطبّق CodeGeneratable
                ctx.writeJs(node.toString());
                ctx.writeJs("\n");
            }
        }
}
}
