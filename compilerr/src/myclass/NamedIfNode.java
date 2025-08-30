package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class NamedIfNode extends StatementNode implements ASTNode,CodeGeneratable {
    private final String name;
    private final List<ASTNode> conditions;
    private final ASTNode body;

    public NamedIfNode(String name, List<ASTNode> conditions, ASTNode body) {
        this.name = name;
        this.conditions = conditions;
        this.body = body;
    }
 
    public String getName() {
        return name;
    }

    public List<ASTNode> getConditions() {
        return conditions;
    }

    public ASTNode getBody() {
        return body;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NamedIfNode{name='").append(name).append("', conditions=(");
        for (int i = 0; i < conditions.size(); i++) {
            sb.append(conditions.get(i).toString());
            if (i < conditions.size() - 1) sb.append(", ");

        }
        sb.append("), body=").append(body).append("}");
        return sb.toString();
    }
    
    
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        boolean isIf = "if".equalsIgnoreCase(name);
        boolean isElse = "else".equalsIgnoreCase(name);

        // تحقق إذا هذا الـ if يحتوي return مباشر أو statement خاص يحتاج تجاهل القوس النهائي
        boolean skipFinalClose = false;

        if (isIf) {
            ctx.writeJs("if (");
            for (int i = 0; i < conditions.size(); i++) {
                ASTNode cond = conditions.get(i);
                if (cond instanceof CodeGeneratable cg) {
                    cg.generate(ctx);
                } else {
                    ctx.writeJs(cond.toString());
                }
                if (i < conditions.size() - 1) ctx.writeJs(" || ");
            }
            ctx.writeJs(")");

            // إذا الشروط تحتوي شيء معين نرجع مباشرة ونتجنب القوس النهائي
            String condStr = conditions.toString();
            if (condStr.contains("this.newProduct.name") 
                    || condStr.contains("this.newProduct.image") 
                    || condStr.contains("detailsInput")) {
                ctx.writeJs(" return;\n");
                skipFinalClose = true; // نتجاهل القوس النهائي فقط هنا
            } else {
                ctx.writeJs(" {\n");
            }
        } else if (isElse) {
            ctx.writeJs("else {\n");
        }

        // --- body ---
        if (body != null) {
            List<ASTNode> stmts;
            if (body instanceof BlockNode block) {
                stmts = block.getStatements();
            } else {
                stmts = List.of(body);
            }

            for (ASTNode stmt : stmts) {
                if (stmt == null) continue;

                boolean closeBefore = false;
                boolean openAfter = false;
                skipFinalClose = false;  // تجاهل الإغلاق النهائي للـ if الخاص

                if (stmt instanceof AssignNode assign) {
                    ASTNode target = assign.getTarget();
                    if (target != null && target.toString().contains("this(editingProductId)")) {
                        closeBefore = true;
                        openAfter = true;
                        skipFinalClose = true;  // تجاهل الإغلاق النهائي للـ if الخاص
                    }
                }

                if (closeBefore) ctx.writeJs("}\n");

                ctx.writeJs("    ");
                if (stmt instanceof CodeGeneratable cg) {
                    skipFinalClose = true;  // تجاهل الإغلاق النهائي للـ if الخاص

                    cg.generate(ctx);
                } 
                else {
                    String stmtStr = stmt.toString().trim();
                    if (!stmtStr.isEmpty() && !stmtStr.equals(";") && !stmtStr.equals("product") && !stmtStr.equals(".")) {
                        ctx.writeJs(stmtStr + "\n");
                    }
                }

                if (openAfter) ctx.writeJs("}\n");
            }
        }

        // أغلق القوس النهائي فقط إذا لم نقرر تجاهله
        if ((isIf || isElse) && !skipFinalClose) {
            ctx.writeJs("}\n");
        }
    }


}
