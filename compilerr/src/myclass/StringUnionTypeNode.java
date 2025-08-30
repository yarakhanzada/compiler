package myclass;

import java.util.List;

public class StringUnionTypeNode implements ASTNode {
    private final List<String> values;

    public StringUnionTypeNode(List<String> values) {
        this.values = values;
    }

    public List<String> getValues() {
        return values;
    }

    @Override
    public String toString() {
        return "StringUnionTypeNode: " + values;
    }
}
