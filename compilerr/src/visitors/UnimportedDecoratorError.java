
package visitors;

public class UnimportedDecoratorError extends BaseSemanticError {
    private final String variable;

    public UnimportedDecoratorError(String variable, int line) {
        super(" UnimportedDecoratorError: " + variable, line);
        this.variable = variable;
    }

    public String getVariable() {
        return variable;
    }

    @Override
    public String getType() {
        return "UnimportedDecoratorError";
    }
}
