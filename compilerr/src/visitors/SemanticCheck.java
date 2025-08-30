package visitors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import myclass.DecoratorNode;


public class SemanticCheck {
    private final SemanticErrorManager errorManager;
     final Map<String, String> definedVariables = new HashMap<>();
    private final Map<String, Boolean> constVariables = new HashMap<>();
    private final List<String> importedDecorators = new ArrayList<>();
    private final Map<String, String> definedFunctions = new HashMap<>(); 
    private final Map<String, String> definedArrays = new HashMap<>();  

    public SemanticCheck(SemanticErrorManager errorManager) {
        this.errorManager = errorManager;
    }

    public void defineVariable(String name, String type, boolean isConst, int line) {
        if (definedVariables.containsKey(name)) {
            errorManager.addError(new RedefinitionError(name, line));
        } else {
            definedVariables.put(name, type);
            constVariables.put(name, isConst);
        }
    }
    

    public void checkVariableUsage(String name, int line) {
        if (!definedVariables.containsKey(name)) {
            errorManager.addError(new UndefinedVariableError(name, line));
        }
    }
    public void defineFunction(String name, String returnType, int line) {
        if (definedFunctions.containsKey(name)) {
            // خطأ: تعريف مكرر
            errorManager.addError(new REfuntionError("Function " + name, line));
        } else {
            definedFunctions.put(name, returnType);
        }
    }
    public void defineArray(String name, String elementType, boolean isConst, int line) {
        String arrayKey = "arr_" + name;  // بادئة لتمييز المصفوفات

        if (definedArrays.containsKey(arrayKey)) {
            errorManager.addError(new REarrayError("Array " + name, line));
        } else {
            definedArrays.put(arrayKey, elementType + "[]");
            
        }
    }

   
    public void checkAssignToConst(String name, int line) {
        if (!definedVariables.containsKey(name)) {
            errorManager.addError(new UndefinedVariableError(name, line));
        } else if (constVariables.getOrDefault(name, false)) {
            errorManager.addError(new ConstAssignError(name, line));
        }
    }

    public void registerImport(String name, String source) {
        importedDecorators.add(name);
    }

    public void checkAllDecoratorUsages(List<DecoratorNode> usedDecorators) {
        for (DecoratorNode decorator : usedDecorators) {
            if (!importedDecorators.contains(decorator.getName())) {
                errorManager.addError(new UnimportedDecoratorError(decorator.getName(), decorator.getLine()));
            }
        }
    }    public void validateHtmlTags(String template, int startLineInSource) {
        Stack<String> tagStack = new Stack<>();

        Set<String> selfClosingTags = new HashSet<>(Arrays.asList(
                "area", "base", "br", "col", "embed", "hr", "img", "input",
                "link", "meta", "param", "source", "track", "wbr"
            ));


        Pattern tagPattern = Pattern.compile("<\\s*(/)?\\s*([a-zA-Z0-9\\-]+)([^>]*)>");
        Matcher matcher = tagPattern.matcher(template);

        while (matcher.find()) {
            String slash = matcher.group(1);
            String tagName = matcher.group(2).toLowerCase();
            String rest = matcher.group(3);

            int errorLine = startLineInSource + countLinesInString(template, matcher.start()) - 1;

            if (slash != null && slash.equals("/")) {
                if (tagStack.isEmpty()) {
                    // وسم مغلق دون افتتاح
                    errorManager.addError(new TagError(tagName, errorLine));
                } else {
                    String lastTag = tagStack.pop();
                    if (!lastTag.equals(tagName)) {
                        // عدم تطابق الوسوم
                        errorManager.addError(new TagError(tagName, errorLine));
                    }
                }
            } else {
                boolean isSelfClosing = rest.trim().endsWith("/");
                if (!isSelfClosing && !selfClosingTags.contains(tagName)) {
                    tagStack.push(tagName);
                }
            }
        }

        // وسوم غير مغلقة
        if (!tagStack.isEmpty()) {
            int errorLine = startLineInSource;
            for (String unclosedTag : tagStack) {
                errorManager.addError(new TagError(unclosedTag, errorLine));
            }
        }
    }



    private int countLinesInString(String text, int pos) {
        int lines = 1;
        for (int i = 0; i < pos && i < text.length(); i++) {
            if (text.charAt(i) == '\n') {
                lines++;
            }
        }
        return lines;
    }
}