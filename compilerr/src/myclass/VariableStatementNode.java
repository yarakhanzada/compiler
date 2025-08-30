package myclass;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class VariableStatementNode extends StatementNode implements ASTNode,CodeGeneratable {
    private String identifier;
    private ASTNode type;
    private ASTNode value;
    private ASTNode objectLiteral;
    private List<AssignNode> assignments = new ArrayList<>();
    private List<ASTNode> extraChildren = new ArrayList<>(); // لأي عقد إضافية

    // اسم العقدة
    private final String nodeName = "VariableStatement";

    public VariableStatementNode() {}

    // ---------------- setters ----------------س
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public void setType(ASTNode type) {
        this.type = type;
    }

    public void setValue(ASTNode value) {
        this.value = value;
    }

    public void setObjectLiteral(ASTNode objectLiteral) {
        this.objectLiteral = objectLiteral;
    }

    public void addAssignment(AssignNode assignNode) {
        if (assignNode != null) {
            assignments.add(assignNode);
        }
    }

    public void addChild(ASTNode node) {
        if (node != null) {
            extraChildren.add(node);
        }
    }

    // ---------------- getters ----------------
    public String getIdentifier() {
        return identifier;
    }

    public ASTNode getType() {
        return type;
    }

    public ASTNode getValue() {
        return value;
    }

    public ASTNode getObjectLiteral() {
        return objectLiteral;
    }

    public List<AssignNode> getAssignments() {
        return assignments;
    }

    public List<ASTNode> getExtraChildren() {
        return extraChildren;
    }

    public String getNodeName() {
        return nodeName;
    }

    // ---------------- toString ----------------
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nodeName).append("\n"); // اسم العقدة

        // Identifier
        if (identifier != null) {
            sb.append("  ├── Identifier: ").append(identifier).append("\n");
        }

        // Type
        if (type != null) {
            sb.append("  ├── Type:\n");
            appendIndented(sb, type, "  │   ");
        }

        // Value
        if (value != null) {
            sb.append("  ├── Value:\n");
            appendIndented(sb, value, "  │   ");
        }

        // ObjectLiteral
        if (objectLiteral != null) {
            sb.append("  ├── ObjectLiteral:\n");
            appendIndented(sb, objectLiteral, "  │   ");
        }

        // Assignments
        if (!assignments.isEmpty()) {
            sb.append("  ├── Assignments:\n");
            for (AssignNode assign : assignments) {
                appendIndented(sb, assign, "  │   ");
            }
        }

        // Extra children
        if (!extraChildren.isEmpty()) {
            sb.append("  └── ExtraChildren:\n");
            for (ASTNode child : extraChildren) {
                appendIndented(sb, child, "      ");
            }
        }

        return sb.toString();
    }

    private void appendIndented(StringBuilder sb, ASTNode node, String indent) {
        if (node != null) {
            String[] lines = node.toString().split("\n");
            for (String line : lines) {
                sb.append(indent).append(line).append("\n");
            }
        }
        // لا شيء يُطبَع إذا node == null
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        if (identifier == null) return;

        ctx.writeJs("let " + identifier);

        if (!extraChildren.isEmpty()) {
            ctx.writeJs(" = ");
            ASTNode lastChild = extraChildren.get(extraChildren.size() - 1);

            if (lastChild instanceof CodeGeneratable cg) {
                cg.generate(ctx);
            } else {
                ctx.writeJs(lastChild.toString());
            }
        } 
        else if (value != null) {
            ctx.writeJs(" = ");
            if (value instanceof CodeGeneratable cg) {
                cg.generate(ctx);
            } else {
                ctx.writeJs(value.toString());
            }
        } 
        else if (objectLiteral != null) {
            ctx.writeJs(" = ");
            if (objectLiteral instanceof CodeGeneratable cg) {
                cg.generate(ctx);
            } else {
                ctx.writeJs(objectLiteral.toString());
            }
        } 
        else if (!assignments.isEmpty()) {
            ctx.writeJs(" = ");
            for (int i = 0; i < assignments.size(); i++) {
                assignments.get(i).generate(ctx);
                if (i < assignments.size() - 1) {
                    ctx.writeJs(", ");
                }
            }
        }

        ctx.writeJs(";\n");
        if ("activeTab".equals(identifier)) {
            ctx.writeJs("navigateTo(" + identifier + ");\n");
        }
    }

}
