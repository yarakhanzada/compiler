package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class ProductItemNode implements ASTNode,CodeGeneratable {
    private final List<ASTNode> properties;

    public ProductItemNode(List<ASTNode> properties) {
        this.properties = properties;
    }

    public List<ASTNode> getProperties() {
        return properties;
    }

    @Override
    public String toString() {
        return "ProductItemNode{properties=" + properties + "}";
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        String id = "";
        String name = "";
        String image = "";
        java.util.List<String> details = new java.util.ArrayList<>();

        // قراءة القيم من الخصائص
        if (properties != null) {
            for (ASTNode prop : properties) {
                if (prop instanceof PropertyAssignmentNode pa) {
                    String key = pa.getKey();
                    ASTNode valNode = pa.getValue();

                    if ("id".equals(key)) id = valNode.toString();
                    else if ("name".equals(key)) name = valNode.toString().replace("\"", "");
                    else if ("image".equals(key)) image = valNode.toString().replace("\"", "");
                    else if ("details".equals(key) && valNode instanceof ArrayNode  arr) {
                    	  for (String detailItem : arr.getElements()) {
                              details.add(detailItem.toString().replace("'", "").replace("\"", ""));
                          }
                    }
                }
            }
        }

        // توليد JS للكائن
        ctx.writeJs("{\n");
        ctx.writeJs("  id: " + id + ",\n");
        ctx.writeJs("  name: " + name + ",\n");
        ctx.writeJs("  image: " + image + ",\n");

        // توليد مصفوفة details
        ctx.writeJs("  details: [\n");
        
        for (int i = 0; i < details.size(); i++) {
            ctx.writeJs("    \"" + details.get(i) + "\"");
            if (i < details.size() - 1) ctx.writeJs(",");
            ctx.writeJs("\n");
        }
        ctx.writeJs("  ]\n");
        ctx.writeJs("},");
    }

}
