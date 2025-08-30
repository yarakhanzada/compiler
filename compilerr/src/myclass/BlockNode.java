package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class BlockNode extends StatementNode implements CodeGeneratable{ // ✅ هنا الوراثة من StatementNode
    private final List<ASTNode> statements;

    public BlockNode(List<ASTNode> statements) {
        this.statements = statements;
    }
    public void addStatement(ASTNode stmt) {
        statements.add(stmt);
    }
    public List<ASTNode> getStatements() {
        return statements;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BlockNode{statements=\n");
        for (int i = 0; i < statements.size(); i++) {
            ASTNode stmt = statements.get(i);
            String prefix = (i == statements.size() - 1) ? "└── " : "├── ";
            sb.append(prefix).append(stmt.toString().replaceAll("\n", "\n│   ")).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {

    	    generateBlock(statements, ctx, "    "); // توليد المحتوى مع إزاحة


    }

    private void generateBlock(List<ASTNode> stmts, CodeGenerationContext ctx, String indent) throws IOException {
    	
        for (ASTNode stmt : stmts) {
            if (stmt instanceof CodeGeneratable cg) {
            	
                ctx.writeJs(indent);
                cg.generate(ctx);
                ctx.writeJs("\n");
            } 

            else if (stmt != null) {
                ctx.writeJs(indent);
                ctx.writeJs(stmt.toString());
                ctx.writeJs("\n");
            }
        }
    }

}
