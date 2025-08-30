package myclass;

public class MethodCallAssignNode implements ASTNode {
    private ASTNode target; // thisExpression
    private ASTNode argument; // value داخل الأقواس

    public MethodCallAssignNode(ASTNode target, ASTNode argument) {
        this.target = target;
        this.argument = argument;
    }

    public ASTNode getTarget() {
        return target;
    }

    public ASTNode getArgument() {
        return argument;
    }

    @Override
    public String toString() {
        return "MethodCallAssignNode(" + target + "(" + argument + "))";
    }
}
