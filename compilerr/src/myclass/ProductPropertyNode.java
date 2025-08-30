package myclass;

import java.util.List;

public class ProductPropertyNode implements ASTNode {
    private String name;
    private Object value;
    private List<ProductPropertyNode> properties;
    private List<String> details;

    // كونستركتور كلاس ProductPropertyNode
    public ProductPropertyNode(String name, Object value) {
        this.name = name;
        this.value = value;
    }

    // (يمكنك إضافة كونستركتور آخر إذا تريد)

    public String getName() {
        return name;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Property: " + name + " = " + value;
    }
}
