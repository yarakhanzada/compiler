
package visitors;

public class TagError extends BaseSemanticError {
    private final String variable;

    public TagError(String variable, int line) {
        super(" TagError: " + variable, line);
        this.variable = variable;
    }

    public String getVariable() {
        return variable;
    }

    @Override
    public String getType() {
        return "TagError";
    }
}
