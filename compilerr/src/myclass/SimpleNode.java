package myclass;

public class SimpleNode implements ASTNode {
    private String text;

    public SimpleNode(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return text != null ? text : "null";
    }
}
