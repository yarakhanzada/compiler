package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class CallExpressionNode extends StatementNode implements CodeGeneratable{
    private ASTNode callee;
    private List<ASTNode> arguments;

    public CallExpressionNode(ASTNode callee, List<ASTNode> arguments) {
        this.callee = callee;
        this.arguments = arguments;
    }
    public ASTNode getCallee() {
        return callee;
    }

    public List<ASTNode> getArguments() {
        return arguments;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(callee);
        if (!arguments.isEmpty()) {
            for (ASTNode arg : arguments) {
                sb.append("\n  └── ").append(arg);
            }
        } else {
            sb.append("()");
        }
        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        // -------- callee --------
        if (callee instanceof CodeGeneratable cgCallee) {
            String calleeStr = cgCallee.toString();

            // تجاهل "this." إلا إذا كانت this.detailsInput
            if (calleeStr.startsWith("this.") && !calleeStr.startsWith("this.detailsInput")) {
                calleeStr = calleeStr.substring(5); // إزالة "this."
                ctx.writeJs(calleeStr);
            } else if (calleeStr.startsWith("this.detailsInput")) {
                ctx.writeJs("document.getElementById(\"details-input\").value");
            } else {
                cgCallee.generate(ctx);
            }

        } else {
            String raw = callee.toString();

            if (raw.startsWith("this.") && !raw.startsWith("this.detailsInput")) {
                raw = raw.substring(5);
            }

            if (raw.startsWith("this.detailsInput")) {
                ctx.writeJs("document.getElementById(\"details-input\").value");
            } else {
                ctx.writeJs(raw);
            }
        }

        // -------- arguments --------
        ctx.writeJs("(");
        if (arguments != null && !arguments.isEmpty()) {
            for (int i = 0; i < arguments.size(); i++) {
                ASTNode arg = arguments.get(i);

                if (arg instanceof ExpressionNode expr) {
                    expr.generate(ctx); // توليد مباشر لمحتوى الكود
                } else if (arg instanceof StringLiteralNode strNode) {
                    ctx.writeJs( strNode.getText()); // نضع النص داخل ""
                } else if (arg instanceof IdentifierNode id) {
                    ctx.writeJs(id.getName());
                } else if (arg instanceof CodeGeneratable cgArg) {
                    cgArg.generate(ctx);
                } else {
                    ctx.writeJs(arg.toString());
                }

                if (i < arguments.size() - 1) ctx.writeJs(", ");
            }

        }
        ctx.writeJs(")"); // أغلق القوس والفاصلة المنقوطة
    }

}
