package myclass;

import java.util.List;

/**
 * Represents an imports list node in the AST,
 * holding a list of imported module names.
 */
public class ImportsNode extends StatementNode {
    private final List<String> imports;

    public ImportsNode(List<String> imports) {
        this.imports = imports;
    }

    /**
     * Returns the list of imported module names.
     * @return List of imports
     */
    public List<String> getImports() {
        return imports;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Imports: [");
        for (int i = 0; i < imports.size(); i++) {
            sb.append("\"").append(imports.get(i)).append("\"");
            if (i < imports.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
