package myclass;

import java.util.List;

public class ImportNode extends StatementNode {
    private final List<ImportItem> importSpecifiers;
    private final String from;

    public ImportNode(List<ImportItem> importSpecifiers, String from) {
        this.importSpecifiers = importSpecifiers;
        this.from = from;
    }

    public List<ImportItem> getImportSpecifiers() {
        return importSpecifiers;
    }

    public String getFrom() {
        return from;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Visiting Import node:\n");
        sb.append("    ├── ImportSpecifiers:\n");
        if (importSpecifiers.isEmpty()) {
            sb.append("    │    └── (none)\n");
        } else {
            for (int i = 0; i < importSpecifiers.size(); i++) {
                ImportItem item = importSpecifiers.get(i);
                String prefix = (i == importSpecifiers.size() - 1) ? "    │    └── " : "    │    ├── ";
                sb.append(prefix).append(item.toString()).append("\n");
            }
        }
        sb.append("    └── From: ").append(stripQuotes(from)).append("\n");
        return sb.toString();
    }

    private String stripQuotes(String text) {
        if (text != null && text.length() >= 2 &&
                ((text.startsWith("\"") && text.endsWith("\"")) ||
                        (text.startsWith("'") && text.endsWith("'")))) {
            return text.substring(1, text.length() - 1);
        }
        return text;
    }
}
