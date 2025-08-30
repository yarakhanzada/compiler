package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class ArrayLiteralProductNode implements ASTNode,CodeGeneratable {
    private final List<ASTNode> items;

    public ArrayLiteralProductNode(List<ASTNode> items) {
        this.items = items;
    }

    public List<ASTNode> getItems() {
        return items;
    }

    @Override
    public String toString() {
        if (items == null || items.isEmpty()) {
            // فقط نطبع الأقواس للمصفوفة الفارغة
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ArrayLiteralProductNode {\n");
        int index = 0;
        for (ASTNode item : items) {
            if (item == null) continue; // تجاهل null
            sb.append("  [").append(index).append("] -> ");
            sb.append(item.toString().replace("\n", "\n    "));
            sb.append("\n");
            index++;
        }
        sb.append("}");
        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
    	
        ctx.writeJs("[\n");
        
        if (items != null) {
            for (ASTNode item : items) {
                if (item instanceof CodeGeneratable g) g.generate(ctx);
            }
        }
        ctx.writeJs("\n]");
        ctx.writeJs("\n};\n");


    }

}
