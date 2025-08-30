package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class ObjectLiteralNode implements ASTNode,CodeGeneratable {
    private List<ASTNode> properties;

    public ObjectLiteralNode(List<ASTNode> properties) {
        // تنظيف القائمة: إزالة أي خاصية null أو باسم "null" وقيمتها null
        if (properties != null) {
            properties.removeIf(node ->
                    node instanceof PropertyAssignmentNode pa &&
                            "null".equals(pa.getKey()) &&
                            pa.getValue() == null
            );
        }
        this.properties = properties;
    }


    public List<ASTNode> getProperties() {
        return properties;
    }
    @Override
    public String toString() {
        if (properties == null || properties.isEmpty()) {
            return ""; // تجاهل العقدة الفارغة كليًا
        }
        StringBuilder sb = new StringBuilder("ObjectLiteralNode{\n");
        for (ASTNode node : properties) {
            if (node != null) {
                sb.append("  ").append(node.toString().replace("\n", "\n  ")).append("\n");
            }
        }
        sb.append("}");
        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        ctx.writeJs("{\n"); // بداية الكائن

        if (properties != null && !properties.isEmpty()) {
            for (int i = 0; i < properties.size(); i++) {
                ASTNode prop = properties.get(i);

                if (prop instanceof PropertyAssignmentNode pa) {
                    pa.generate(ctx);

                } else if (prop instanceof AssignNode assign) {
                    // استخراج اسم المتغير من التارغت
                    String targetStr = (assign.getTarget() != null) ? assign.getTarget().toString().trim() : "";

                    // شيل أي type annotation
                    if (targetStr.contains(":")) {
                        targetStr = targetStr.substring(0, targetStr.indexOf(":")).trim();
                    }

                    // اطبع كـ property
                    ctx.writeJs(targetStr + ": ");

                    // اطبع القيمة
                    if (assign.getValue() != null) {
                        if (assign.getValue() instanceof CodeGeneratable cgValue) {
                            cgValue.generate(ctx);
                        } else {
                            ctx.writeJs(assign.getValue().toString());
                        }

                    } else if (!assign.getProperties().isEmpty()) {
                        // عندو خصائص → اطبع object
                        ctx.writeJs("{\n");
                        for (int j = 0; j < assign.getProperties().size(); j++) {
                            PropertyAssignmentNode subProp = assign.getProperties().get(j);
                            subProp.generate(ctx);
                            if (j < assign.getProperties().size() - 1) {
                                ctx.writeJs(",\n");
                            } else {
                                ctx.writeJs("\n");
                            }
                        }
                        ctx.writeJs("}");

                    } else {
                        // فاضي → اعتبرو مصفوفة
                        ctx.writeJs("[]");
                    }

                } else if (prop instanceof CodeGeneratable cg) {
                    cg.generate(ctx);

                } else {
                    ctx.writeJs(prop.toString());
                }

                if (i < properties.size() - 1) {
                    ctx.writeJs(",\n"); // فاصلة بين الخصائص
                } else {
                    ctx.writeJs("\n"); // نهاية آخر خاصية
                }
            }
        }

        ctx.writeJs("}"); // نهاية الكائن
    }

}
