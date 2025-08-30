package myclass;
public class ArrayTypeNode implements ASTNode {
    private final String elementType;

    public ArrayTypeNode(String elementType) {
        this.elementType = elementType;
    }

    public String getElementType() {
        return elementType;
    }

    @Override
    public String toString() {
        return "ArrayTypeNode: " + elementType + "[]";
    }
}
