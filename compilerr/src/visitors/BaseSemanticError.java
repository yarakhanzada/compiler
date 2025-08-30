package visitors;

public abstract class BaseSemanticError {
    protected String message;
    protected int line;

    public BaseSemanticError(String message, int line) {
        this.message = message;
        this.line = line;
    }

    public String getMessage() {
        return message;
    }

    public int getLine() {
        return line;
    }

    public String getVariable() {
        return null; // الافتراضي إذا لم يكن هنالك متغير
    }

    public abstract String getType();
}
