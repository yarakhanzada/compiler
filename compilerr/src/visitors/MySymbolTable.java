package visitors;

import java.util.HashMap;
import java.util.Map;

public class MySymbolTable {
    private Map<String, String> symbols;  // يحتوي على اسم المتغير ونوعه

    public MySymbolTable() {
        this.symbols = new HashMap<>();
    }

    // إضافة رمز إلى جدول الرموز
    public void addSymbol(String name, String type) {
        symbols.put(name, type);
    }

    // الحصول على نوع الرمز
    public String getType(String name) {
        return symbols.get(name);
    }

    // التحقق مما إذا كان الرمز موجود في الجدول
    public boolean containsSymbol(String name) {
        return symbols.containsKey(name);
    }

    // طباعة جميع الرموز في جدول الرموز
    public void printSymbols() {
        System.out.println(" Symbol Table:");
        for (Map.Entry<String, String> entry : symbols.entrySet()) {
            System.out.println("Name: " + entry.getKey() +  " ,        Type: " + entry.getValue());
        }
    }
}
