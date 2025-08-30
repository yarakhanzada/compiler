package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class VariableDeclarationNode extends StatementNode implements ASTNode,CodeGeneratable {
    private String name;                 // اسم المتغير
    private String type;                 // النوع (string, number, إلخ)
    private List<ParameterNode> parameters; // المعاملات إذا كان دالة أو مشابه
    private ASTNode valueNode;           // قيمة المتغير أو التعبير المعين له

    public VariableDeclarationNode(String name, String type, List<ParameterNode> parameters, ASTNode valueNode) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("VariableDeclarationNode requires a valid variable name.");
        }
        this.name = name;
        this.type = type;
        this.parameters = parameters;
        this.valueNode = valueNode;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public List<ParameterNode> getParameters() {
        return parameters;
    }

    public ASTNode getValueNode() {
        return valueNode;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VariableDeclarationNode (\"").append(name).append("\"");
        if (type != null) sb.append(" : ").append(type);
        sb.append(")\n");

        // طباعة المعاملات إذا وجدت
        if (parameters != null && !parameters.isEmpty()) {
            sb.append("  ├── Parameters:\n");
            for (ParameterNode param : parameters) {
                sb.append("  │   └── ").append(param.toString().replace("\n", "\n  │       ")).append("\n");
            }
        }

        // طباعة القيمة إذا وجدت
        if (valueNode != null) {
            sb.append("  └── Value:\n");
            sb.append("      ").append(valueNode.toString().replace("\n", "\n      "));
        }

        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        // بداية التصريح
        ctx.writeJs("const " + name + " = ");

        if (valueNode != null) {
            // إذا كان valueNode نفسه قابل للتوليد (مثلاً CallExpressionNode)
            if (valueNode instanceof CodeGeneratable cg) {
                // نمرر السياق، هو يتكفل بتوليد نفسه
                cg.generate(ctx);
            } else {
                ctx.writeJs(valueNode.toString());
            }
        }

        ctx.writeJs(";\n");
    }

}
