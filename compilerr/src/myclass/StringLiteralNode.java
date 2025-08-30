package myclass;
public class StringLiteralNode implements ASTNode {
    private String text;

    public StringLiteralNode(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "'" + text + "'";
    }
    public String getText() {
		return text ;
	}

}

