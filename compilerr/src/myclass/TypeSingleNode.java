package myclass;

import java.util.List;

public class TypeSingleNode implements ASTNode {
    private List<String> types;

    public TypeSingleNode(List<String> types) {
        this.types = types;
    }

    public List<String> getTypes() {
        return types;
    }

    @Override
    public String toString() {
        return "TypeSingleNode" + types;
    }
}
