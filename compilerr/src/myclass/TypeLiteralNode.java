package myclass;

public class TypeLiteralNode implements ASTNode {
    private final String typeName;

    public TypeLiteralNode(String typeName) {
        this.typeName = typeName;
    }

    public String getTypeName() {
        return typeName;
    }

    @Override
    public String toString() {
        return "TypeLiteralNode: " + typeName;
    }
}
