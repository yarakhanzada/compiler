package myclass;

public class SimpleValueNode implements ASTNode {
    private String value;

    public SimpleValueNode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        // ترجع النص كما هو بين علامات التنصيص
        return "\"" + value + "\"";

    }
}
