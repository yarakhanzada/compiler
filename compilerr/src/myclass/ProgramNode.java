package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class ProgramNode implements ASTNode,CodeGeneratable {
    private final List<StatementNode> statements;
    private final List<VariableStatementNode> variableStatements;

    public ProgramNode(List<StatementNode> statements, List<VariableStatementNode> variableStatements) {
        this.statements = statements;
        this.variableStatements = variableStatements;
    }

    // getters ...
    public List<StatementNode> getStatements() {
        return statements;
    }

    public List<VariableStatementNode> getVariableStatements() {
        return variableStatements;
    }

    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        // HTML HEAD
        ctx.writeHtml("<!DOCTYPE html>\n<html>\n<head>\n<meta charset='UTF-8'>\n");
        ctx.writeHtml("<link rel='stylesheet' href='styles.css'>\n");
        ctx.writeHtml("<title>Generated App</title>\n");
        ctx.writeHtml("</head>\n<body>\n");

        // يمكن إضافة header بسيط
        ctx.writeHtml("<h1>Generated Angular → HTML/JS/CSS</h1>\n");

        // توليد جميع العُقد (Statements)
        if (statements != null) {
            for (StatementNode s : statements) {
                if (s instanceof CodeGeneratable g) g.generate(ctx);
            }
        }

        // تضمين ملف JS الناتج
        ctx.writeHtml("<script src='page1.js'></script>\n");
        ctx.writeHtml("</body>\n</html>\n");

        // JS bootstrap بسيط
        ctx.writeJs("// bootstrap\n");
        ctx.writeJs("window.state = window.state || {};\n");
        ctx.writeJs("document.addEventListener('DOMContentLoaded', function(){ /* TODO: wire dynamic bindings */ });\n");
        
    
      
    }


    @Override
    public String toString() {
        return "ProgramNode{" +
                "statements=" + statements +
//                ", variableStatements=" + variableStatements +
                '}';
    }
}
