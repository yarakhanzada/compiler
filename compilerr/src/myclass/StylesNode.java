package myclass;

import java.util.List;
public class StylesNode implements ASTNode {
    private final List<String> styles;

    public StylesNode(List<String> styles) {
        this.styles = styles;
    }

    public List<String> getStyles() {
        return styles;
    }

    @Override
    public String toString() {
        return "StylesNode" + styles.toString();
    }
}

