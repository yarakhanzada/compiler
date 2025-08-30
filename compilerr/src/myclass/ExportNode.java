package myclass;

import java.io.IOException;

import codegeneration.CodeGenerationContext;

public class ExportNode extends StatementNode implements CodeGeneratable {
    private ASTNode exportedNode;

    public ExportNode(ASTNode exportedNode) {
        this.exportedNode = exportedNode;
    }

    public ASTNode getExportedNode() {
        return exportedNode;
    }

    @Override
    public String toString() {
        return "Visiting Export Node :   \n" +
                "     └── Exported Node  \n" + exportedNode  +"\n"
                ;
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {

        if (exportedNode != null) {
            if (exportedNode instanceof CodeGeneratable g) {
                g.generate(ctx);
            } 
        } 

        // JS placeholder لتوضيح أن التصدير تم
        ctx.writeJs("// ExportNode generated\n");
    }
}
