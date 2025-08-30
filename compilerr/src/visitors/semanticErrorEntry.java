package visitors;

public class semanticErrorEntry {
    String code;
    String errorType;
    String variableOrTag;
    int line;
    String message;

    public semanticErrorEntry(String code, String errorType, String variableOrTag, int line, String message) {
        this.code = code;
        this.errorType = errorType;
        this.variableOrTag = variableOrTag;
        this.line = line;
        this.message = message;
    }
}
