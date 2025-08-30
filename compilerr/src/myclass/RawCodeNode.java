package myclass;
public class RawCodeNode implements ASTNode {
    private final String code;

    public RawCodeNode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return "RawCodeNode{" +
                "code='" + code + '\'' +
                '}';
    }
}
