package myclass;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import codegeneration.CodeGenerationContext;

public class TemplateNode implements ASTNode, CodeGeneratable {
    private String tagName;
    private Map<String, String> attributes;
    private List<ASTNode> children;
    private String textContent;
    private String directive;
    private boolean selfClosing = false;

    public TemplateNode(String tagName) {
        this.tagName = tagName;
        this.attributes = new LinkedHashMap<>();
        this.children = new ArrayList<>();
    }

    public void setTextContent(String textContent) { this.textContent = textContent; }
    public String getTextContent() { return textContent; }
    public void addChild(ASTNode child) { if (child != null) children.add(child); }
    public void addAttribute(String key, String value) { if (key != null && value != null) attributes.put(key, value); }
    public void setDirective(String directive) { this.directive = directive; }
    public String getDirective() { return directive; }
    public void setSelfClosing(boolean selfClosing) { this.selfClosing = selfClosing; }
    public boolean isSelfClosing() { return selfClosing; }
    public String getTagName() { return tagName; }
    public Map<String, String> getAttributes() { return attributes; }
    public List<ASTNode> getChildren() { return children; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TemplateNode(").append(tagName);

        if (directive != null) sb.append(", directive=").append(directive);

        if (!attributes.isEmpty()) {
            sb.append(", attributes={");
            for (Map.Entry<String,String> e : attributes.entrySet()) {
                sb.append("\n  └── ").append(e.getKey()).append(" = ").append(e.getValue());
            }
            sb.append("\n}");
        }

        if (textContent != null && !textContent.isEmpty())
            sb.append(", textContent=\"").append(textContent).append("\"");

        if (!children.isEmpty()) {
            sb.append(", children={");
            for (ASTNode child : children)
                sb.append("\n └── ").append(child.toString().replaceAll("(?m)^", "  "));
            sb.append("\n}");
        }

        sb.append(")");
        return sb.toString();
    }

    private static boolean isSyntheticLabel(String tag) {
        if (tag == null) return false;
        tag = tag.trim();
        return tag.equals("Product List")
            || tag.equals("Product Details")
            || tag.equals("Add Product");
    }


    private static boolean isIgnoredTag(String tag) {
        if (tag == null) return true;
        tag = tag.trim().toLowerCase();
        return tag.isEmpty() || tag.equals("close-tag") || tag.equals("ng-template")|| tag.equals("product");
    }

    private static boolean isTransparentTag(String tag) {
        if (tag == null) return true;
        tag = tag.trim().toLowerCase();
        return tag.equals("group")
            || tag.equals("root")
            || tag.equals("text")
            || tag.equals("content-inside")
            || tag.equals("template"); // ✅ يعامل template كحاوية شفافة
    }

    private static String sanitizeTagName(String t) {
        if (t == null) return "";
        t = t.trim().replaceAll("^<+", "").replaceAll(">+$", "");

        int space = t.indexOf(' ');
        int bracket = t.indexOf('[');
        int paren = t.indexOf('(');
        int cut = -1;
        if (space > 0) cut = space;
        if (bracket > 0 && (cut == -1 || bracket < cut)) cut = bracket;
        if (paren > 0 && (cut == -1 || paren < cut)) cut = paren;
        if (cut > 0) t = t.substring(0, cut);

        int star = t.indexOf('*');
        if (star > 0) t = t.substring(0, star);

        return t;
    }

    private static void hoistStructuralDirectives(String cleanTag, Map<String,String> attrs, String directive) {
        if (directive != null && directive.startsWith("ngIf:")) {
            String expr = directive.substring("ngIf:".length()).trim();
            attrs.put("data-if", expr);
            attrs.putIfAbsent("style","display:none;");
        }
        for (String k : new ArrayList<>(attrs.keySet())) {
            if (k.startsWith("*ngIf")) {
                String v = attrs.remove(k);
                attrs.put("data-if", v);
                attrs.putIfAbsent("style","display:none;");
            }
            if (k.startsWith("*ngFor")) {
                attrs.put("data-for", attrs.remove(k));
            }
        }
    }

    private static void normalizeAngularAttributes(Map<String,String> attrs) {
        Map<String,String> out = new LinkedHashMap<>();
        for (Map.Entry<String,String> e : new ArrayList<>(attrs.entrySet())) {
            String k = e.getKey();
            String v = e.getValue();
            if (k == null) continue;
            String key = k.trim();
            if (key.equals("click") || key.equals("(click)")) key = "onclick";
            if (key.equals("ngSubmit") || key.equals("(ngSubmit)")) key = "onsubmit";
            if (key.startsWith("[") && key.endsWith("]")) key = key.substring(1,key.length()-1);
            if (key.equals("[(ngModel)]")) {
                String id = toKebabId(v);
                out.put("id", id);
                out.put("data-model", v);
                continue;
            }
            if (key.equals("class.active")) {
                out.put("data-active-condition", v);
                continue;
            }
            if (key.equals("text") && v != null && v.contains("{{")) {
                out.put("data-text-bind", v);
                continue;
            }
            out.put(key,v);
        }
        attrs.clear();
        attrs.putAll(out);
    }

    private static String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;");
    }

    private static String toKebabId(String modelName) {
        if (modelName == null) return "input";
        String base = modelName.replaceAll("[^A-Za-z0-9]+", "-").toLowerCase();
        if (!base.endsWith("-input")) base += "-input";
        return base;
    }

    @Override
    public void generate(CodeGenerationContext ctx) throws IOException {
        generate(ctx, 0);
    }
    private void generate(CodeGenerationContext ctx, int indent) throws IOException {
        String indentStr = "    ".repeat(indent);
        String cleanTag = sanitizeTagName(tagName);
        if (tagName != null && (tagName.contains("<li") || tagName.contains("<pclass") || tagName.contains("<img") || tagName.contains("</p></ng-template>")|| tagName.contains("<div*ngIf"))) {
            parseAndGenerateHtmlJs(tagName, ctx, indent);
            return;
        }


        // Synthetic labels
        if (isSyntheticLabel(tagName)) {
            ctx.writeHtml(indentStr + escapeHtml(tagName) + "\n");
            return;
        }

        if (isIgnoredTag(cleanTag)) return;

        // التعامل مع click
        if (cleanTag.equalsIgnoreCase("click")) {
            for (Map.Entry<String,String> e : attributes.entrySet()) {
                String label = e.getKey();
                String action = e.getValue();
                ctx.writeHtml(indentStr + "<button onclick=\"" + escapeHtml(action) + "\">" + escapeHtml(label) + "</button>\n");
                ctx.writeJs(indentStr + "// JS event registered: " + action + "\n");
            }
            return;
        }
        

        // رفع directives
        Map<String,String> attrs = new LinkedHashMap<>(attributes);
        hoistStructuralDirectives(cleanTag, attrs, directive);
        normalizeAngularAttributes(attrs);

        boolean isContainer = isTransparentTag(cleanTag);
        boolean openTag = !isContainer;

        if (openTag) {
            ctx.writeHtml(indentStr + "<" + cleanTag);
            for (Map.Entry<String,String> e : attrs.entrySet())
                ctx.writeHtml(" " + e.getKey() + "=\"" + escapeHtml(e.getValue()) + "\"");
            ctx.writeHtml(">\n");
        }

        if (textContent != null && !textContent.isEmpty() && !"text".equalsIgnoreCase(cleanTag)) {
            ctx.writeHtml(indentStr + escapeHtml(textContent) + "\n");
        }

        if (children != null) {
            for (ASTNode child : children) {
                if (child instanceof TemplateNode t) t.generate(ctx, indent + 1);
                else if (child instanceof CodeGeneratable cg) cg.generate(ctx);
                else if (child != null) ctx.writeHtml(indentStr + child.toString() + "\n");
            }
        }

        if (openTag) ctx.writeHtml(indentStr + "</" + cleanTag + ">\n");

        // توليد JS لأي data-if أو data-for
        if (attrs.containsKey("data-if")) {
            String condition = attrs.get("data-if");
            ctx.writeJs(indentStr + "document.querySelector('#" + attrs.getOrDefault("id", cleanTag) + "').style.display = (" + condition + ") ? '' : 'none';\n");
        }
        if (attrs.containsKey("data-for")) {
            String expr = attrs.get("data-for");
            ctx.writeJs(indentStr + "// JS loop for: " + expr + "\n");
        }
    }
    private void parseAndGenerateHtmlJs(String rawHtml, CodeGenerationContext ctx, int indent) throws IOException {
        String indentStr = "    ".repeat(indent);

        // إصلاح العناصر المدموجة
        rawHtml = rawHtml
                .replaceAll("<pclass", "<p class")
                .replaceAll("<inputtype", "<input type")
                .replaceAll("<ulclass", "<ul class")
                .replaceAll("<div\\*ngIf", "<div data-if")
                .replaceAll("<textareaplaceholder", "<textarea placeholder")
                .replaceAll("<buttontype", "<button type")
                .replaceAll(" <divclass", " <ul class")
                .replaceAll("form\\(ngSubmit\\)", "<form onsubmit");

        // تقسيم العناصر على أساس "<" و ">"
        String[] parts = rawHtml.split("(?=<)|(?<=>)");

        // هنا نجمع كل JS داخل renderJs
        StringBuilder renderJs = new StringBuilder();

        for (String part : parts) {
            part = part.trim();
            if (part.isEmpty()) continue;

            // التعامل مع *ngFor
            if (part.contains("*ngFor")) {
                int start = part.indexOf("*ngFor=");
                int quoteStart = part.indexOf("\"", start);
                int quoteEnd = part.indexOf("\"", quoteStart + 1);
                String expr = part.substring(quoteStart + 1, quoteEnd);
                ctx.writeHtml(indentStr + "<li data-for=\"" + escapeHtml(expr) + "\">\n");
                renderJs.append(indentStr).append("// JS loop for: ").append(expr).append("\n");
                ctx.writeHtml(indentStr + "</li>\n");
                continue;
            }

            // التعامل مع data-if
            if (part.contains("data-if")) {
                int start = part.indexOf("data-if=");
                int quoteStart = part.indexOf("\"", start);
                int quoteEnd = part.indexOf("\"", quoteStart + 1);
                String condition = part.substring(quoteStart + 1, quoteEnd);
                ctx.writeHtml(indentStr + part.replace("*ngIf", "data-if") + " style=\"display:none;\">\n");

                renderJs.append(indentStr)
                        .append("document.querySelectorAll('[data-if]').forEach(el => {\n")
                        .append(indentStr).append("    const expr = el.getAttribute('data-if');\n")
                        .append(indentStr).append("    try { el.style.display = eval(expr) ? '' : 'none'; } catch {}\n")
                        .append(indentStr).append("});\n");
                continue;
            }

            // التعامل مع img [src] / [alt]
            if (part.startsWith("<img")) {
                String src = "", alt = "";
                if (part.contains("[src]")) {
                    int srcStart = part.indexOf("[src]=");
                    int qStart = part.indexOf("\"", srcStart);
                    int qEnd = part.indexOf("\"", qStart + 1);
                    src = part.substring(qStart + 1, qEnd);
                }
                if (part.contains("[alt]")) {
                    int altStart = part.indexOf("[alt]=");
                    int qStart = part.indexOf("\"", altStart);
                    int qEnd = part.indexOf("\"", qStart + 1);
                    alt = part.substring(qStart + 1, qEnd);
                }
                ctx.writeHtml(indentStr + "<img data-src=\"" + src + "\" data-alt=\"" + alt + "\" />\n");

                renderJs.append(indentStr)
                        .append("document.querySelectorAll('img[data-src]').forEach(el => {\n")
                        .append(indentStr).append("    const expr = el.getAttribute('data-src');\n")
                        .append(indentStr).append("    try { el.src = eval(expr); } catch{}\n")
                        .append(indentStr).append("});\n")
                        .append(indentStr)
                        .append("document.querySelectorAll('img[data-alt]').forEach(el => {\n")
                        .append(indentStr).append("    const expr = el.getAttribute('data-alt');\n")
                        .append(indentStr).append("    try { el.alt = eval(expr); } catch{}\n")
                        .append(indentStr).append("});\n");
                continue;
            }

            // التعامل مع p/span مع {{binding}}
            if ((part.startsWith("<p") || part.startsWith("<span")) && part.contains("{{")) {
                String binding = part.replaceAll(".*\\{\\{(.+?)\\}\\}.*", "$1");
                String className = "";
                if (part.contains("class=")) {
                    int cStart = part.indexOf("class=\"") + 7;
                    int cEnd = part.indexOf("\"", cStart);
                    className = part.substring(cStart, cEnd);
                }
                ctx.writeHtml(indentStr + "<p class=\"" + className + "\" data-bind=\"" + binding + "\"></p>\n");

                renderJs.append(indentStr)
                        .append("document.querySelectorAll('[data-bind]').forEach(el => {\n")
                        .append(indentStr).append("    const expr = el.getAttribute('data-bind');\n")
                        .append(indentStr).append("    try { el.innerText = eval(expr); } catch{}\n")
                        .append(indentStr).append("});\n");
                continue;
            }

            // التعامل مع input / textarea مع [(ngModel)]
            if ((part.startsWith("<input") || part.startsWith("<textarea")) && part.contains("[(ngModel)]")) {
                int mStart = part.indexOf("[(ngModel)]=");
                int qStart = part.indexOf("\"", mStart);
                int qEnd = part.indexOf("\"", qStart + 1);
                String model = part.substring(qStart + 1, qEnd);
                String id = toKebabId(model);
                ctx.writeHtml(indentStr + part.replace("[(ngModel)]=\"" + model + "\"", "id=\"" + id + "\" data-model=\"" + model + "\"") + "\n");

                renderJs.append(indentStr)
                        .append("document.querySelector('#").append(id).append("').value = ").append(model).append(";\n");
                continue;
            }

            // العناصر العادية
            if (part.startsWith("<") && part.endsWith(">")) {
                ctx.writeHtml(indentStr + part + "\n");
            } else {
                ctx.writeHtml(indentStr + escapeHtml(part) + "\n");
            }
        }

        // كتابة كل JS مرة واحدة داخل دالة render()
        ctx.writeJs("function render() {\n");
        ctx.writeJs(renderJs.toString());
        ctx.writeJs("}\n");
    }



}
