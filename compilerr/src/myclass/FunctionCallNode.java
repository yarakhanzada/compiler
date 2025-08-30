package myclass;

public class FunctionCallNode implements ASTNode {
    private ASTNode targetObject;  // مثل this.cart.items.add
    private ASTNode parameter;     // الوسيط داخل الأقواس، مثل newItem

    public FunctionCallNode(ASTNode targetObject, ASTNode parameter) {
        this.targetObject = targetObject;
        this.parameter = parameter;
    }

    public ASTNode getTargetObject() { return targetObject; }
    public ASTNode getParameter() { return parameter; }

    @Override
    public String toString() {
        String paramStr = (parameter != null) ? parameter.toString() : "";
        return targetObject + "(" + paramStr + ")";
    }
}
