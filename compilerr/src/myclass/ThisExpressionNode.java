package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class ThisExpressionNode implements ASTNode,CodeGeneratable {
    private ASTNode thisExpr;

    // كونستركتور بدون معاملات
    public ThisExpressionNode() {
        this.thisExpr = null;
    }

    // كونستركتور مع معامل (اختياري)
    public ThisExpressionNode(ASTNode thisExpr) {
        this.thisExpr = thisExpr;
    }

    public ASTNode getThisExpr() {
        return thisExpr;
    }

    @Override
    public String toString() {
        if (thisExpr == null) {
            return "this";
        }
        return "this(" + thisExpr + ")";
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        // إذا لم يكن هناك معامل، تجاهل "this" فقط
        if (thisExpr != null) {
            if (thisExpr instanceof CodeGeneratable cg) {
                cg.generate(ctx); // توليد العقدة الداخلية مباشرة
            } else {
                ctx.writeJs(thisExpr.toString()); // fallback
            }
        }
        ctx.writeCss("""
    	        .tabs {
    	            display: flex;
    	            justify-content: center;
    	            margin-top: 20px;
    	            gap: 10px;
    	        }

    	        .tabs button {
    	            padding: 10px 20px;
    	            font-size: 16px;
    	            cursor: pointer;
    	        }

    	        .tabs .active {
    	            background-color: #007acc;
    	            color: white;
    	        }

    	        .tab-content {
    	            padding: 20px;
    	        }

    	        form {
    	            display: flex;
    	            flex-direction: column;
    	            gap: 10px;
    	            max-width: 400px;
    	        }

    	        form input, form textarea {
    	            padding: 10px;
    	            font-size: 16px;
    	        }

    	        form button {
    	            padding: 10px;
    	            font-size: 16px;
    	            background-color: green;
    	            color: white;
    	            border: none;
    	        }

    	        button {
    	            margin-right: 10px;
    	            padding: 8px 12px;
    	            font-size: 14px;
    	        }
    	    """);
        // إذا thisExpr == null، لا يطبع شيء (يتجاهل "this")
    }
}
