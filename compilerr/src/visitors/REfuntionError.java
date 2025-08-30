package visitors;

public class REfuntionError extends BaseSemanticError {
    private final String variable;

    public REfuntionError(String variable, int line) {
        super(" REfuntionError: " + variable, line);
        this.variable = variable;
    }

    public String getVariable() {
        return variable;
    }

    @Override
    public String getType() {
        return "REfuntionError";
    }
}
