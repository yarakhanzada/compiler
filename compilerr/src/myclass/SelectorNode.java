package myclass;
public class SelectorNode implements ASTNode {
    private String selector;

    public SelectorNode(String selector) {
        this.selector = selector;
    }

    public String getSelector() {
        return selector;
    }

    @Override
    public String toString() {
        return "SelectorNode{selector='" + selector + "'}";
    }
}
