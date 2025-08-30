package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class StatementsBlockNode implements ASTNode, CodeGeneratable {
    private final List<ASTNode> statements;

    public StatementsBlockNode(List<ASTNode> statements) {
        this.statements = statements;
    }

    public List<ASTNode> getStatements() {
        return statements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("StatementsBlockNode\n");

        if (statements != null && !statements.isEmpty()) {
            for (ASTNode stmt : statements) {
                if (stmt != null) {
                    // طباعة العقدة بالكامل بدون أي إخفاء
                    String[] lines = stmt.toString().split("\n");
                    for (String line : lines) {
                        sb.append("  ├── ").append(line).append("\n");
                    }
                } else {
                    sb.append("  ├── null\n");
                }
            }
        } else {
            sb.append("  └── (empty)\n");
        }

        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        if (statements != null) {
            for (ASTNode stmt : statements) {
                if (stmt instanceof CodeGeneratable g) {
                    g.generate(ctx);
                }
            }
        }
    }
}
