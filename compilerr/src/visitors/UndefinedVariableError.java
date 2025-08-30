
package visitors;

public class UndefinedVariableError extends BaseSemanticError {
    private final String variable;

    public UndefinedVariableError(String variable, int line) {
        super(" UndefinedVariableError: " + variable, line);
        this.variable = variable;
    }

    public String getVariable() {
        return variable;
    }

    @Override
    public String getType() {
        return "UndefinedVariableError";
    }
}
