package myclass;

public class ImportItem implements ASTNode {
    private String value;
    private String label; // "ImportIdentifier" أو "ImportString"

    public ImportItem(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label + ": " + value;
    }
}
