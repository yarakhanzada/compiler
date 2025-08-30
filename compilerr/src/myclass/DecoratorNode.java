package myclass;

public class DecoratorNode {
    private final String name;
    private final int line;

    public DecoratorNode(String name, int line) {
        this.name = name;
        this.line = line;
    }

    public String getName() {
        return name;
    }

    public int getLine() {
        return line;
    }
}
