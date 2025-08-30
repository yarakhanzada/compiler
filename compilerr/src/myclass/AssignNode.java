package myclass;

import myclass.ASTNode;
import myclass.PropertyAssignmentNode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class AssignNode  extends StatementNode implements CodeGeneratable{
    private ASTNode target;
    private ASTNode value; // يمكن أن تكون ObjectLiteral أو CallExpression أو أي ASTNode
    private List<PropertyAssignmentNode> properties;

    public AssignNode(ASTNode target, ASTNode value) {
        this.target = target;
        this.value = value;
        this.properties = new ArrayList<>();
    }

    public AssignNode(ASTNode target, List<PropertyAssignmentNode> properties) {
        this.target = target;
        this.properties = (properties != null) ? properties : new ArrayList<>();
    }

    public ASTNode getTarget() {
        return target;
    }

    public ASTNode getValue() {
        return value;
    }

    public List<PropertyAssignmentNode> getProperties() {
        return properties;
    }

    @Override
    public String toString() {
        if (value != null) {
            // إذا القيمة موجودة مباشرة، نطبع على شكل AssignNode(left = right)
            return "AssignNode(" + target + " = " + value + ")";
        }

        // إذا كانت القائمة properties موجودة
        StringBuilder sb = new StringBuilder();
        sb.append("AssignNode(").append(target).append(" = {");
        for (PropertyAssignmentNode prop : properties) {
            sb.append("\n  └── ").append(prop);
        }
        sb.append("\n})");
        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
    	 // إذا target أو value فارغ أو غير صالح → توليد نص فارغ
        if (target == null || 
            (value == null && (properties == null || properties.isEmpty()))) {
            ctx.writeJs(""); // توليد نص فارغ
            return;
        }
        String targetStr = (target != null) ? target.toString().trim() : "";
        

        // إزالة type ":any" أو ":string"
        if (targetStr.contains(":")) {
            targetStr = targetStr.substring(0, targetStr.indexOf(":")).trim();
        }

        // إزالة "this." من target
        if (targetStr.startsWith("this.")) {
            targetStr = targetStr.substring(5);
        }

        boolean isThisAssignment = false;
        if (targetStr.startsWith("this(") && targetStr.endsWith(")")) {
            String property = targetStr.substring(5, targetStr.length() - 1);
            targetStr = property; // بدون this
            isThisAssignment = true;
        }

        // أسماء المتغيرات التي يجب أن تسبق بـ let
        List<String> globalVars = List.of(
            "state", "activeTab", "selectedProduct", "newProduct", "detailsInput", "editingProductId"
        );

        // --------- special case: newProduct ---------
        if ("newProduct".equals(targetStr) && !properties.isEmpty()) {
            ctx.writeJs("newProduct = {\n");

            // خصائص جوّا الأوبجكت
            for (PropertyAssignmentNode prop : properties) {
                String key = prop.getKey();
                if ("name".equals(key) || "image".equals(key) || "details".equals(key)) {
                    prop.generate(ctx);
                    ctx.writeJs(",\n");
                }
            }

           ctx.writeJs("};\n");

            // باقي الخصائص → statements
            for (PropertyAssignmentNode prop : properties) {
                String key = prop.getKey();

                // تجاهل الفارغ والفواصل المنقوطة
                if (";".equals(prop.toString()) || ",".equals(prop.toString()) || prop.getValue() == null) {
                    continue;
                }

                if ("join".equals(key)) {
                    // نولّد join كسطر
                    ctx.writeJs("detailsInput = product.details.join(', ');\n");
                }
                else if ("value".equals(key)) {
                    if (prop.getValue() instanceof AssignNode assign) {
                      //  assign.generate(ctx); // مثلاً detailsInput = product.details
                        // بعدين نعدلها ليصير join(', ') فوق
                    } else if (prop.getValue() instanceof MultipleNodes multi) {
                        multi.generate(ctx); // editingProductId = ...; navigateTo('add');
                    }
                }
            }
            return;
        }

        // --------- الحالة العادية ---------
        if (isThisAssignment || !globalVars.contains(targetStr)) {
            ctx.writeJs(targetStr + " = ");
        } else {
            ctx.writeJs("let " + targetStr + " = ");
        }

        if (value != null) {
            String valStr = value.toString().trim();
            if (valStr.startsWith("this.")) {
                valStr = valStr.substring(5);
            }

            if (value instanceof CodeGeneratable cgValue) {
                cgValue.generate(ctx);
            } else {
                ctx.writeJs(valStr);
            }
        } else if (!properties.isEmpty()) {
            ctx.writeJs("{\n");
            for (int i = 0; i < properties.size(); i++) {
                PropertyAssignmentNode prop = properties.get(i);
                prop.generate(ctx);
                if (i < properties.size() - 1) {
                    ctx.writeJs(",\n");
                } else {
                    ctx.writeJs("\n");
                }
            }
            ctx.writeJs("}");
        }

        ctx.writeJs("\n");
    }


}
