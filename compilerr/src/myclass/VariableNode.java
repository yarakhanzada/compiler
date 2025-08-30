package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class VariableNode extends StatementNode implements ASTNode,CodeGeneratable {
    String name;
    String type;
    String value;

    public VariableNode(String name, String type, String value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    // getters
    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return toFormattedString("");
    }

    // دالة طباعة شجرية مع استدعاء بالـ indent (مسافة بادئة)
    public String toFormattedString(String indent) {
        StringBuilder sb = new StringBuilder();
        sb.append(indent).append("VariableNode:\n");
        sb.append(indent).append("  ├── name = ").append(name).append("\n");
        sb.append(indent).append("  ├── type = ").append(type).append("\n");

        if (value != null) {  // نتحقق أولاً إذا لم تكن القيمة null
            if ("Array".equalsIgnoreCase(type)) {
                sb.append(indent).append("  └── value = Visiting Array Node\n");
                sb.append(indent).append("      ").append(value).append("\n");
            } else if ("Object".equalsIgnoreCase(type)) {
                sb.append(indent).append("  └── value = Visiting Object Node\n");
                sb.append(indent).append("      ").append(value).append("\n");
            } else {
                sb.append(indent).append("  └── value = ").append(value).append("\n");
            }
        }

        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        if ("state".equals(name) && "object".equalsIgnoreCase(type)) {

            ctx.writeJs("let state =" + value + "\n");
            ctx.writeJs("  products : ");
       
        } else {
        }
    }

}
