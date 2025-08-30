package myclass;

public class DetailItemNode implements ASTNode {
    private final String text;

    public DetailItemNode(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return text;
    }
}
