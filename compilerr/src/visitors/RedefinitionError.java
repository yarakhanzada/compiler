package visitors;

public class RedefinitionError extends BaseSemanticError {
    private final String variable;

    public RedefinitionError(String variable, int line) {
        super("Redefinition of variable: " + variable, line);
        this.variable = variable;
    }

    public String getVariable() {
        return variable;
    }

    @Override
    public String getType() {
        return "Redefinition";
    }
}
