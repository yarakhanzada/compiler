package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class MemberExpressionNode  implements ASTNode,CodeGeneratable {
    private ASTNode object;   // الجهة اليسرى
    private ASTNode property; // الخاصية أو identifier

    public MemberExpressionNode(ASTNode object, ASTNode property) {
        this.object = object;
        this.property = property;
    }

    public ASTNode getObject() { return object; }
    public ASTNode getProperty() { return property; }

    @Override
    public String toString() {
        return object + "." + property;
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        if (object instanceof ThisExpressionNode) {
            if (property instanceof CodeGeneratable cg) {
                cg.generate(ctx);
            } else if (property != null) {
                ctx.writeJs(property.toString());
            }
            return;
        }

        if (object instanceof MemberExpressionNode mem) {
            mem.generate(ctx);
            if (property != null) {
                ctx.writeJs(".");
                if (property instanceof CodeGeneratable cg) {
                    cg.generate(ctx);
                } else {
                    ctx.writeJs(property.toString());
                }
            }
            return;
        }

        if (object instanceof CodeGeneratable cgObj) {
            cgObj.generate(ctx);
            if (property != null) {
                ctx.writeJs(".");
                if (property instanceof CodeGeneratable cgProp) {
                    cgProp.generate(ctx);
                } else {
                    ctx.writeJs(property.toString());
                }
            }
        } else if (object != null) {
            String objStr = object.toString();
            if (objStr.startsWith("this.")) {
                objStr = objStr.substring(5);
            } else if (objStr.equals("this")) {
                objStr = "";
            }

            ctx.writeJs(objStr);
            if (!objStr.isEmpty() && property != null) {
                ctx.writeJs(".");
            }
            if (property != null) {
                ctx.writeJs(property.toString());
            }
        } else if (property != null) {
            ctx.writeJs(property.toString());
        }
    }



}
