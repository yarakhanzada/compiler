package Main;

import antlr.AngularLexer;
import antlr.AngularParser;
import codegeneration.CodeGenerationContext;
import myclass.ProgramNode;
import visitors.ASTBuilderVisitor;
//import visitors.ASTPrintVisitor;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class AngularTest {
    public static void main(String[] args) throws Exception {
        String source = "G:\\AngularCode.txt";

        // التأكد من وجود الملف
        if (!Files.exists(Paths.get(source))) {
            System.err.println("Error: File not found at " + source);
            return;
        }


        // قراءة الملف
        CharStream charStream = CharStreams.fromFileName(source);

        // إنشاء lexer لتحليل المدخلات
        AngularLexer lexer = new AngularLexer(charStream);
        lexer.removeErrorListeners(); // إزالة مستمعي الأخطاء الافتراضيين
        lexer.addErrorListener(new DiagnosticErrorListener()); // إضافة مستمع خطأ مخصص

        // تحويل الرموز إلى CommonTokenStream
        CommonTokenStream tokens = new CommonTokenStream(lexer);

        // إنشاء parser لتحليل الرموز
        AngularParser parser = new AngularParser(tokens);
        parser.removeErrorListeners(); // إزالة مستمعي الأخطاء الافتراضيين
        parser.addErrorListener(new DiagnosticErrorListener()); // إضافة مستمع خطأ مخصص

        // تحليل البرنامج
        ParseTree tree = parser.program();

        System.out.println("=== Parsing Complete ===");

        // طباعة شجرة الـ ParseTree بشكل مسطح
        System.out.println("Tree Structure: ");
        printTreeNodes(tree, 0);


     // تحويل العقدة إلى ProgramContext
        AngularParser.ProgramContext programContext = (AngularParser.ProgramContext) tree;

        // إنشاء زائر لزيارة شجرة التحليل وتحويلها إلى AST
        ASTBuilderVisitor builderVisitor = new ASTBuilderVisitor();
        var programNode = builderVisitor.visitProgram(programContext);
        File setupDir = new File("setup");
        if (!setupDir.exists()) {
            setupDir.mkdirs();  // ينشئ المجلد والمجلدات الفرعية إذا لم توجد
        }
        // 2️⃣ إعداد سياق توليد الكود (HTML / CSS / JS)
        try (FileWriter htmlWriter = new FileWriter("setup/index.html");
             FileWriter cssWriter = new FileWriter("setup/styles.css");
             FileWriter jsWriter = new FileWriter("setup/page1.js")) {

            CodeGenerationContext ctx = new CodeGenerationContext(htmlWriter, cssWriter, jsWriter);
            ProgramNode program = (ProgramNode) programNode;
            program.generate(ctx);


            System.out.println("✅ Code generation completed. Check setup/ folder.");
        } catch (IOException e) {
            System.err.println("❌ Error writing files: " + e.getMessage());
        }



        System.out.println("=== Code Generation Complete ===");
        // طباعة الشجرة المجردة (AST)
        // طباعة الشجرة المجردة (AST)
        System.out.println("====AST============================================================");
        if (programNode != null) {
            System.out.println(programNode.toString());
        } else {
            System.err.println("Error: AST is null.");
        }



        builderVisitor.printSymbolTable();  // هذه السطر سيطبع جميع الرموز التي تمت إضافتها
    }

    // دالة لطباعة العقد بشكل تفصيلي مع المسافات البادئة
    private static void printTreeNodes(ParseTree tree, int level) {
        // طباعة النص الموجود في العقدة مع المسافات البادئة
        String indent = " ".repeat(level * 2); // مسافة بادئة بناءً على المستوى في الشجرة
        System.out.println(indent + tree.getClass().getSimpleName() + ": " + tree.getText());

        // إذا كانت العقدة تحتوي على أطفال (أي ليست ورقة)، نطبع عقدها
        for (int i = 0; i < tree.getChildCount(); i++) {
            printTreeNodes(tree.getChild(i), level + 1);
        }
    }

}
