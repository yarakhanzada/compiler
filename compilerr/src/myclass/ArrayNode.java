package myclass;

import java.util.List;

public class ArrayNode implements ASTNode {
    private List<String> elements;

    public ArrayNode(List<String> elements) {
        this.elements = elements;
    }

    public List<String> getElements() {
        return elements;
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}
