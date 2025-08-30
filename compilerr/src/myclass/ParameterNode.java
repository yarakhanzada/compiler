package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class ParameterNode implements ASTNode,CodeGeneratable {   // <- مهم
    private String name;
    private ASTNode type;

    public ParameterNode(String name, ASTNode type) {
        this.name = name;
        this.type = type;
    }

    public String getName() { return name; }
    public ASTNode getType() { return type; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ParameterNode{name='").append(name).append("'");
        if (type != null) {
            sb.append(", type=").append(type);
        }
        sb.append("}");
        return sb.toString();
    }
    
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        ctx.writeJs(name);
        if (type != null) {
          //  ctx.writeJs(" /* type: ");
            if (type instanceof CodeGeneratable cg) {
                cg.generate(ctx);
            } else {
                ctx.writeJs(type.toString());
            }
            ctx.writeJs(" */");
        }
    }

}
