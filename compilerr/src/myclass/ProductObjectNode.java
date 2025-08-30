package myclass;

import java.util.List;

public class ProductObjectNode implements ASTNode {
    private List<PropertyAssignmentNode> properties;

    public ProductObjectNode(List<PropertyAssignmentNode> properties) {
        this.properties = properties;
    }

    public List<PropertyAssignmentNode> getProperties() {
        return properties;
    }

    @Override
    public String toString() {
        return "ProductObjectNode{" +
                "properties=" + properties +
                '}';
    }
}
