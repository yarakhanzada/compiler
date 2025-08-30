package myclass;

public class TypedValueNode implements ASTNode {
    private final ASTNode value;
    private final TypeLiteralNode typeLiteral;

    public TypedValueNode(ASTNode value, TypeLiteralNode typeLiteral) {
        this.value = value;
        this.typeLiteral = typeLiteral;
    }

    public ASTNode getValue() {
        return value;
    }

    public TypeLiteralNode getTypeLiteral() {
        return typeLiteral;
    }

    @Override
    public String toString() {
        return "TypedValueNode(value=" + value + ", typeLiteral=" + typeLiteral + ")";
    }
}
