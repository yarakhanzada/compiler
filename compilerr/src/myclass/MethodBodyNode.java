package myclass;

import java.util.List;

public class MethodBodyNode implements ASTNode {
    private List<ASTNode> statements;

    public MethodBodyNode(List<ASTNode> statements) {
        this.statements = statements;
    }

    public List<ASTNode> getStatements() {
        return statements;
    }

    @Override
    public String toString() {
        return "MethodBodyNode{" +
                "statements=" + statements +
                '}';
    }
}
