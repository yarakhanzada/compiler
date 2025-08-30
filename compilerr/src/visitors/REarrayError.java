package visitors;

public class REarrayError extends BaseSemanticError {
    private final String variable;

    public REarrayError(String variable, int line) {
        super("REarrayError: " + variable, line);
        this.variable = variable;
    }

    public String getVariable() {
        return variable;
    }

    @Override
    public String getType() {
        return "REarrayError";
    }
}
