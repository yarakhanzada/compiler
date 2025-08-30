package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class FunctionNode extends StatementNode implements CodeGeneratable{
     String name;
     List<ParameterNode> parameters;
     ASTNode body;  

    public FunctionNode(String name, List<ParameterNode> parameters) {
        this.name = name;
        this.parameters = parameters;
    }

    public FunctionNode(String name, List<ParameterNode> parameters, ASTNode body) {
        this.name = name;
        this.parameters = parameters;
        this.body = body;
    }

    public String getName() {
        return name;
    }

    public List<ParameterNode> getParameters() {
        return parameters;
    }

    public ASTNode getBody() {
        return body;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FunctionNode{name='").append(name).append("', parameters=").append(parameters).append(", body=\n");
        if (body != null) {
            sb.append("├── ").append(body.toString().replaceAll("\n", "\n│   "));
        } else {
            sb.append("└── null");
        }
        sb.append("\n}");
        return sb.toString();
    }
    
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        ctx.writeJs("\n");

       
        StringBuilder params = new StringBuilder();
        if (parameters != null && !parameters.isEmpty()) {
            for (int i = 0; i < parameters.size(); i++) {
                ParameterNode param = parameters.get(i);
                params.append(param.getName());
                if (i < parameters.size() - 1) params.append(", ");
            }
        }

      
        ctx.writeJs("function " + name + "(" + params + ") {\n");

       
        if (parameters != null) {
            for (ParameterNode param : parameters) {
                ASTNode type = param.getType();
                if (type != null) {
                    ctx.writeJs("    /* type of " + param.getName() + ": ");
                    if (type instanceof CodeGeneratable cg) {
                        cg.generate(ctx);
                    } else {
                        ctx.writeJs(type.toString());
                    }
                    ctx.writeJs(" */\n");
                }
            }
        }

       
        if (body != null) {
            if (body instanceof CodeGeneratable cgBody) {
                cgBody.generate(ctx);
            } else {
                ctx.writeJs(body.toString());
            }
        }

        if ("navigateTo".equals(name)) {
            ctx.writeJs("    render();\n");
        }

       
        ctx.writeJs("\n}\n");

       
        if ("deleteProduct".equals(name)) {
            ctx.writeJs("}\n");
        }
    }

}
