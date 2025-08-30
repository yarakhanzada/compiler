package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class UnionTypeNode implements ASTNode,CodeGeneratable {
    private List<String> types;

    public UnionTypeNode(List<String> types) {
        this.types = types;
    }

    public List<String> getTypes() {
        return types;
    }

    @Override
    public String toString() {
        return "UnionTypeNode{types=" + types + "}";
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        // هذا النوع عبارة عن قائمة من القيم المسموح بها
    	  // طباعة الأنواع مفصولة بفواصل داخل تعليق
        if (types != null && !types.isEmpty()) {
            for (int i = 0; i < types.size(); i++) {
                ctx.writeJs("\"" + types.get(i) + "\"");
                if (i < types.size() - 1) {
                    ctx.writeJs(", ");
                }
            }
        }
        
    }
}
