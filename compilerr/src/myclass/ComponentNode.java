package myclass;

import java.io.IOException;
import java.util.List;

import codegeneration.CodeGenerationContext;

public class ComponentNode extends StatementNode implements ASTNode,CodeGeneratable {
    private String selector;
    private boolean standalone;
    private List<String> imports;
    private TemplateNode templateNode;   // بدلاً من String
    // private StylesNode stylesNode;   // إزالة تخزين الـ styles

    public ComponentNode(String selector, boolean standalone, List<String> imports, TemplateNode templateNode /*, StylesNode stylesNode */) {
        this.selector = selector;
        this.standalone = standalone;
        this.imports = imports;
        this.templateNode = templateNode;
        // this.stylesNode = stylesNode;
    }

    public String getSelector() {
        return selector;
    }

    public boolean isStandalone() {
        return standalone;
    }

    public List<String> getImports() {
        return imports;
    }

    public TemplateNode getTemplateNode() {
        return templateNode;
    }

    // لم نعد نحتاج getter للـ stylesNode
    /*
    public StylesNode getStylesNode() {
        return stylesNode;
    }
    */

    @Override
    public String toString() {
        return "ComponentNode{" +
                "selector='" + selector + '\'' +
                ", standalone=" + standalone +
                ", imports=" + imports +
                ", template=" + templateNode +
                // ", styles=" + stylesNode +  // تجاهل الـ styles
                '}';
    }
    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        // افتح عنصر الـ component باستخدام selector

        if (templateNode != null) {
            templateNode.generate(ctx); // توليد محتوى الـ template
        }

    }
}
