package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class NotExpressionNode implements ASTNode,CodeGeneratable {
    private ASTNode expression;

    public NotExpressionNode(ASTNode expression) {
        this.expression = expression;
    }

    public ASTNode getExpression() {
        return expression;
    }

    @Override
    public String toString() {
        return "Not(" + expression + ")";
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
     //   ctx.writeJs("if (");

        if (expression instanceof BlockNode block) {
            List<ASTNode> statements = block.getStatements();
            for (int i = 0; i < statements.size(); i++) {
                ASTNode stmt = statements.get(i);

                if (stmt instanceof AssignNode assign) {
                    // نأخذ فقط اسم المتغير (target) بدون القيمة
                    String varName = assign.getTarget().toString();

                    // إزالة this(...) إذا كان موجود
                    if (varName.startsWith("this(") && varName.endsWith(")")) {
                        varName = varName.substring(5, varName.length() - 1);
                    }

                    ctx.writeJs("!" + varName);
                } else if (stmt instanceof CodeGeneratable cg) {
                    ctx.writeJs("!");
                    cg.generate(ctx);
                } else {
                    ctx.writeJs("!" + stmt.toString());
                }

                if (i < statements.size() - 1) {
                    ctx.writeJs(" || "); // ربط جميع العناصر بالـ OR
                }
            }
        } else if (expression instanceof AssignNode assign) {
            String varName = assign.getTarget().toString();
            if (varName.startsWith("this(") && varName.endsWith(")")) {
                varName = varName.substring(5, varName.length() - 1);
            }
            ctx.writeJs("!" + varName);
        } else if (expression instanceof CodeGeneratable cg) {
            ctx.writeJs("!");
            cg.generate(ctx);
        } else {
            ctx.writeJs("!" + expression.toString());
        }

      //  ctx.writeJs(") return;\n");
    }

}
