package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class PropertyAssignmentNode implements ASTNode,CodeGeneratable {
    private final String key;
    private final ASTNode value;

    public PropertyAssignmentNode(String key, ASTNode value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public ASTNode getValue() {
        return value;
    }

    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
    	// special case: إذا value عبارة عن AssignNode لنفس المفتاح
    	if (value instanceof AssignNode assign) {
    	    String assignTarget = assign.getTarget() != null ? assign.getTarget().toString() : "";
    	    if (assignTarget.equals(key)) {
    	        // اطبع key: ثم قيمة الـ AssignNode
    	        ctx.writeJs(key + ": ");
    	        ASTNode assignValue = assign.getValue();
    	        if (assignValue instanceof CodeGeneratable cg) {
    	            cg.generate(ctx);
    	        } else if (assignValue != null) {
    	            ctx.writeJs(assignValue.toString());
    	        } else {
    	            ctx.writeJs("null");
    	        }
    	        return;
    	    }
    	}


        // special case: key == "value"
        if ("value".equals(key)) {
            if (value instanceof CodeGeneratable cg) {
                cg.generate(ctx); // يولّد القيمة برا الـ object
            } else if (value != null) {
                ctx.writeJs(value.toString() + "\n");
            }
            return; // ما نطبع key:
        }

        // الحالة العادية
        ctx.writeJs(key + ": ");
        if (value instanceof SpreadNode spread) {
            ctx.writeJs("[...");
            if (spread.getExpression() instanceof CodeGeneratable cg) {
                cg.generate(ctx);
            } else {
                ctx.writeJs(spread.getExpression().toString());
            }
            ctx.writeJs("]");
        } else if (value instanceof CodeGeneratable cg) {
            cg.generate(ctx);
        } else if (value != null) {
            ctx.writeJs(value.toString());
        } else {
            ctx.writeJs("[]");
        }
    }



    @Override
    public String toString() {
        if (value == null) {
            // اطبع فقط المفتاح بدون القيمة
            return "PropertyAssignmentNode (\"" + key + "\")";
        }
        return "PropertyAssignmentNode (\"" + key + "\")\n  └── " + value.toString().replace("\n", "\n  ");
    }
   

}
