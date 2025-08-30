
package visitors;

public class ConstAssignError extends BaseSemanticError {
    private final String variable;

    public ConstAssignError(String variable, int line) {
        super(" ConstAssignError: " + variable, line);
        this.variable = variable;
    }

    public String getVariable() {
        return variable;
    }

    @Override
    public String getType() {
        return "ConstAssignError";
    }
}
