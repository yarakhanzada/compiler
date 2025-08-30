package myclass;
public class DeclarationAssignNode implements ASTNode {
    private final String modifier;
    private final ASTNode left;
    private final ASTNode right;

    public DeclarationAssignNode(String modifier, ASTNode left, ASTNode right) {
        this.modifier = modifier;
        this.left = left;
        this.right = right;
    }

    @Override
    public String toString() {
        return "DeclarationAssignNode{" + modifier + " " + left + " = " + right;
    }
}
