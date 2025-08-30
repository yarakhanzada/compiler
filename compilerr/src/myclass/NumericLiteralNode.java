package myclass;

public class NumericLiteralNode implements ASTNode {
    private final String value;

    public NumericLiteralNode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
