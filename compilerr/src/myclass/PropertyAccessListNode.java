package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class PropertyAccessListNode implements ASTNode,CodeGeneratable {
    private List<ASTNode> identifiers;

    public PropertyAccessListNode(List<ASTNode> identifiers) {
        this.identifiers = identifiers;
    }

    public List<ASTNode> getIdentifiers() {
        return identifiers;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PropertyAccessListNode\n");
        for (ASTNode id : identifiers) {
            if (id != null) {  // فقط العناصر غير null
                sb.append("  └── ");
                sb.append(id.toString().replace("\n", "\n      "));
                sb.append("\n");
            }
        }
        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        if (identifiers == null || identifiers.isEmpty()) return;
        boolean first = true;
        for (ASTNode id : identifiers) {
            if (id == null) continue;
            if (!first) {
                ctx.writeJs(".");
            }
            if (id instanceof CodeGeneratable g) {
                g.generate(ctx);
            } else {
                ctx.writeJs(id.toString());
            }
            first = false;
        }
    }


}
