package visitors;

import java.util.ArrayList;
import java.util.List;

public class SemanticErrorManager {
    private final List<RedefinitionError> redefinitionErrors = new ArrayList<>();
    private final List<UndefinedVariableError> undefinedVariableErrors = new ArrayList<>();
    private final List<ConstAssignError> constAssignErrors = new ArrayList<>();
    private final List<UnimportedDecoratorError> decoratorErrors = new ArrayList<>();
    private final List<TagError> tagErrors = new ArrayList<>();
    private final List<REfuntionError> functionRedefinitionErrors = new ArrayList<>();
    private final List<REarrayError> arrayRedefinitionErrors = new ArrayList<>();

    public void addError(BaseSemanticError error) {
        if (error instanceof RedefinitionError) redefinitionErrors.add((RedefinitionError) error);
        else if (error instanceof UndefinedVariableError) undefinedVariableErrors.add((UndefinedVariableError) error);
        else if (error instanceof ConstAssignError) constAssignErrors.add((ConstAssignError) error);
        else if (error instanceof UnimportedDecoratorError) decoratorErrors.add((UnimportedDecoratorError) error);
        else if (error instanceof TagError) tagErrors.add((TagError) error);
        else if (error instanceof REfuntionError) functionRedefinitionErrors.add((REfuntionError) error);
        else if (error instanceof REarrayError) arrayRedefinitionErrors.add((REarrayError) error);
    }

   

    public void printAllErrors() {
        if (redefinitionErrors.isEmpty() && undefinedVariableErrors.isEmpty() &&
            constAssignErrors.isEmpty() && decoratorErrors.isEmpty() && tagErrors.isEmpty()&& functionRedefinitionErrors.isEmpty()
            && arrayRedefinitionErrors.isEmpty()) {
            System.out.println("✅ لا توجد أخطاء.");
            return;
        }

      //  printTable("🛑 جدول أخطاء: تعريف متغير مرتين بنفس النطاق", "E_REDEF_VAR", "تعريف متغير مكرر", redefinitionErrors);
      //  printTable("🛑 جدول أخطاء: استخدام متغير غير معرف", "E_UNDEF_VAR", "استخدام متغير غير معرف", undefinedVariableErrors);
        printTable("🛑 جدول أخطاء: محاولة تعديل متغير ثابت", "E_CONST_ASSIGN", "محاولة تعديل متغير ثابت", constAssignErrors);
        printTable("🛑 جدول أخطاء: مشاكل في الوسوم (HTML Tags)", "E_TAG_MISMATCH", "عدم تطابق الوسوم", tagErrors);
        printTable("🛑 جدول أخطاء: مشاكل في الاستيراد", "E_UNIMPORTED_DECORATOR", "استخدام ديكوريتر دون استيراده", decoratorErrors);
        printTable("🛑 جدول أخطاء: تعريف دالة مرتين بنفس النطاق", 
                "E_REDEF_FUNC", "تعريف دالة مكررة", functionRedefinitionErrors);

     printTable("🛑 جدول أخطاء: تعريف مصفوفة مرتين بنفس النطاق", 
                "E_REDEF_ARRAY", "تعريف مصفوفة مكررة", arrayRedefinitionErrors);
    }

    private <T extends BaseSemanticError> void printTable(String title, String code, String readableType, List<T> errors) {
        if (errors.isEmpty()) return;

        System.out.println();
        System.out.println(title);
        System.out.printf("%-5s %-15s %-30s %-20s %-10s %-60s%n", 
            "No.", "Code", "Type", "Variable/Tag", "Line", "Message");
        System.out.println("=".repeat(140));

        int counter = 1;
        for (BaseSemanticError e : errors) {
            System.out.printf("%-5d %-15s %-40s %-20s %-10d %-60s%n",
                counter++, code, readableType, e.getVariable(), e.getLine(), e.getMessage());
        }
        System.out.println();
    }
}