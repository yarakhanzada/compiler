package myclass;


import java.util.List;

public class ParameterListNode implements ASTNode {
    private final List<ParameterNode> parameters;

    public ParameterListNode(List<ParameterNode> parameters) {
        this.parameters = parameters;
    }

    public List<ParameterNode> getParameters() {
        return parameters;
    }

    @Override
    public String toString() {
        return "ParameterListNode{parameters=" + parameters + "}";
    }
}
