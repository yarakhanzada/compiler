package myclass;

public class SimpleTypeLiteralNode extends TypeLiteralNode {
    private String typeName;

    public SimpleTypeLiteralNode(String typeName) {
        super(typeName); // استدعاء constructor الأب
        this.typeName = typeName;
    }

    public String getTypeName() {
        return typeName;
    }

    @Override
    public String toString() {
        return "TypeLiteral: " + typeName;
    }
}
