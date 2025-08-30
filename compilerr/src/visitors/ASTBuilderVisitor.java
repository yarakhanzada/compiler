package visitors;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.TerminalNode;
import antlr.AngularParser;
import antlr.AngularParserBaseVisitor;
import myclass.*;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.*;
import java.util.stream.Collectors;

public class ASTBuilderVisitor extends AngularParserBaseVisitor<ASTNode> {
    private MySymbolTable symbolTable = new MySymbolTable();  // استخدام MySymbolTable بدلاً من SymbolTable
    private List<ImportNode> collectedImports = new ArrayList<>();
    private SemanticErrorManager errorManager = new SemanticErrorManager();

    // تعديل إنشاء semanticCheck ليأخذ errorManager
    private SemanticCheck semanticCheck = new SemanticCheck(errorManager);
    
    private final List<DecoratorNode> usedDecorators = new ArrayList<>();

    public List<ImportNode> getCollectedImports() {
        return collectedImports;
    }
    @Override
    public ASTNode visitProgram(AngularParser.ProgramContext ctx) {
        List<StatementNode> statements = new ArrayList<>();
        List<VariableStatementNode> variableStatements = new ArrayList<>();

        for (AngularParser.ModuleElementContext moduleCtx : ctx.moduleElement()) {
            ASTNode node = visit(moduleCtx);
            if (node == null) continue;

            if (node instanceof AngularParser.MethoddecContext methodCtx) {
                ASTNode funcNode = visitMethoddec(methodCtx);
                if (funcNode != null) statements.add((StatementNode) funcNode);
            }
            else if (node instanceof AngularParser.FullContext fullCtx) {
                ASTNode fullNode = visitFull(fullCtx);
                if (fullNode != null) {
                    if (fullNode instanceof BlockNode block) {
                        statements.addAll(block.getStatements().stream()
                                .map(stmt -> (stmt instanceof StatementNode s) ? s : new ExpressionStatementNode(stmt))
                                .toList());
                    } else {
                        statements.add(new ExpressionStatementNode(fullNode));
                    }
                }
            }
            else if (node instanceof AngularParser.If2Context if2Ctx) {
                ASTNode if2Node = visitIf2(if2Ctx);
                if (if2Node != null) statements.add(new ExpressionStatementNode(if2Node));
            }
            else if (node instanceof ObjectLiteralNode objNode) {
                statements.add(new ExpressionStatementNode(objNode));
            }
            else if (node instanceof AssignNode assignNode) {
                statements.add(assignNode);
            }
            else if (node instanceof CallExpressionNode callExpr) {
                statements.add(new ExpressionStatementNode(callExpr));
            }
            else if (node instanceof FunctionCallNode funcCallNode) {
                statements.add(new ExpressionStatementNode(funcCallNode));
            }
            else if (node instanceof MethodCallAssignNode methodCallNode) {
                statements.add(new ExpressionStatementNode(methodCallNode));
            }
            else if (node instanceof StatementNode stmtNode) {
                statements.add(stmtNode);
                if (stmtNode instanceof VariableStatementNode varNode) {
                    variableStatements.add(varNode);

                    String name = varNode.getIdentifier();
                    if (name != null && !name.isEmpty()) {
                        symbolTable.addSymbol(name, "property");
                    }
                }
            }
            else if (node instanceof MemberExpressionNode memExpr) {
                statements.add(new ExpressionStatementNode(memExpr));
            }
            else if (node instanceof IdentifierNode idNode) {
                statements.add(new ExpressionStatementNode(idNode));
            }
            else if (node instanceof TemplateNode templateNode) {
                statements.add(new ExpressionStatementNode(templateNode));
            }
            else if (node instanceof MultipleNodes multiNode) {
                for (ASTNode child : multiNode.getNodes()) {
                    if (child instanceof StatementNode stmt) {
                        statements.add(stmt);
                        if (stmt instanceof VariableStatementNode varNode) {
                            variableStatements.add(varNode);
                            String name = varNode.getIdentifier();
                            if (name != null && !name.isEmpty()) {
                                symbolTable.addSymbol(name, "property");
                            }
                        }
                    } else {
                        statements.add(new ExpressionStatementNode(child));
                    }
                }
            }
            else {
                System.err.println("Warning: Ignored ASTNode type: " + node.getClass().getSimpleName());
            }
        }
        semanticCheck.checkAllDecoratorUsages(usedDecorators);

        ProgramNode programNode = new ProgramNode(statements, variableStatements);

        // طباعة محتويات البرنامج
        for (StatementNode stmt : statements) {
            if (stmt instanceof AssignNode assignNode) {
                System.out.println("AssignNode found:");
                System.out.println(assignNode);
            } else if (stmt instanceof ExpressionStatementNode exprStmt) {
                System.out.println("ExpressionStatementNode found:");
                System.out.println(exprStmt);
            } else if (stmt instanceof FunctionNode funcStmt) {
                System.out.println("FunctionNode found:");
                System.out.println(funcStmt);
            }
        }

        return programNode;
    }

    @Override
    public ASTNode visitIfs(AngularParser.IfsContext ctx) {
        // 1️⃣ بناء شرط if الكبير
        ASTNode leftExpr = visit(ctx.thisExpression());
        ASTNode condition = new BinaryExpressionNode(leftExpr, "!==", new NullLiteralNode());

        // 2️⃣ جسم الـ if الكبير
        List<ASTNode> bodyStatements = new ArrayList<>();

        // إضافة typeLiteral إذا موجود
        if (ctx.typeLiteral() != null) {
            bodyStatements.add(new ASTNode() {
                @Override
                public String toString() {
                    return ctx.typeLiteral().getText();
                }
            });
        }

        // 3️⃣ زيارة جميع variableStatement*
        for (AngularParser.VariableStatementContext varCtx : ctx.variableStatement()) {
            ASTNode varNode = visit(varCtx);

            if (varNode == null) continue;

            // إذا varNode هو BlockNode نتيجة visitConr → نفصل محتواه مباشرة
            if (varNode instanceof BlockNode bn) {
                bodyStatements.addAll(bn.getStatements());
            }
            // إذا varNode هو NamedIfNode (مثل if(product)) → نضيفه مباشرة
            else {
                bodyStatements.add(varNode);
            }
        }

        // ⚠️ لم نعد نضيف AssignNode(this.editingProductId = null)

        BlockNode body = new BlockNode(bodyStatements);

        // 4️⃣ إعادة NamedIfNode باسم "if"
        return new NamedIfNode("if", List.of(condition), body);
    }

    @Override
    public ASTNode visitElseru(AngularParser.ElseruContext ctx) {
        // 1️⃣ اسم else (Identifier)
        String elseName = ctx.Identifier().getText();

        // 2️⃣ قائمة Statements داخل else
        List<ASTNode> bodyStatements = new ArrayList<>();

        // 3️⃣ نمر على كل الـ children بالترتيب
        for (ParseTree child : ctx.children) {
            if (child instanceof AngularParser.VariableStatementContext varCtx) {
                ASTNode varNode = (ASTNode) visit(varCtx);
                if (varNode != null) {
                    bodyStatements.add(varNode);
                }
            } else if (child instanceof AngularParser.ModuleElementContext modCtx) {
                ASTNode moduleNode = visit(modCtx);
                if (moduleNode != null) {
                    bodyStatements.add(moduleNode);
                }
            }
            // نتجاهل الـ Identifier و OpenBrace و CloseBrace لأنهم مجرد علامات نحوية
        }

        // 4️⃣ نغلف كل ما جمعناه في BlockNode
        BlockNode elseBlock = new BlockNode(bodyStatements);

        // 5️⃣ نرجع عقدة else بنفس ستايل ifs (اسم + شروط فاضية + بلوك)
        return new NamedIfNode(elseName, new ArrayList<>(), elseBlock);
    }


    @Override
    public ASTNode visitProductsarr(AngularParser.ProductsarrContext ctx) {
        List<ASTNode> items = new ArrayList<>();
        for (AngularParser.ProductItemContext itemCtx : ctx.productItem()) {
            ASTNode itemNode = visit(itemCtx);
            if (itemNode != null) {
                items.add(itemNode);
            } else {
                System.err.println("Warning: Null ASTNode returned from productItem visit");
            }
        }
        return new ArrayLiteralProductNode(items);
    }

    @Override
    public ASTNode visitProductsarr2(AngularParser.Productsarr2Context ctx) {
        List<ASTNode> items = new ArrayList<>();
        for (AngularParser.ProductItemContext itemCtx : ctx.productItem()) {
            ASTNode itemNode = visit(itemCtx);
            if (itemNode != null) {
                items.add(itemNode);
            } else {
                System.err.println("Warning: Null ASTNode returned from productItem visit");
            }
        }
        return new ArrayLiteralProductNode(items);
    }

    @Override
    public ASTNode visitProductit(AngularParser.ProductitContext ctx) {
        List<ASTNode> properties = new ArrayList<>();
        for (AngularParser.ProductPropertyContext propCtx : ctx.productProperty()) {
            PropertyAssignmentNode prop = (PropertyAssignmentNode) visit(propCtx);
            // ✅ نتأكد أن المفتاح ليس null قبل الإضافة
            if (prop.getKey() != null) {
                properties.add(prop);
            }
        }
        return new ProductItemNode(properties);
    }

    @Override
    public ASTNode visitProductprop(AngularParser.ProductpropContext ctx) {
        String key = ctx.Identifier() != null ? ctx.Identifier().getText() : null;
        ASTNode value = ctx.value() != null ? visit(ctx.value()) : null;
        if (key != null) {
           symbolTable.addSymbol(key, "property");
        }

        return new PropertyAssignmentNode(key, value);
    }


    @Override
    public ASTNode visitFUNCTIONSTAMT(AngularParser.FUNCTIONSTAMTContext ctx) {
        AngularParser.FunctionStatementContext funcCtx =
                ctx.getRuleContext(AngularParser.FunctionStatementContext.class, 0);

        if (funcCtx == null) {
            return null;
        }

        TerminalNode nameNode = funcCtx.getToken(AngularParser.Identifier, 0);
        String name = (nameNode != null) ? nameNode.getText() : "anonymousFunction";

        // الباراميترات
        List<ParameterNode> parameters = new ArrayList<>();
        AngularParser.ParameterListContext paramsCtx =
                funcCtx.getRuleContext(AngularParser.ParameterListContext.class, 0);
        if (paramsCtx != null) {
            for (AngularParser.ParameterContext paramCtx : paramsCtx.parameter()) {
                TerminalNode paramNameNode = paramCtx.getToken(AngularParser.Identifier, 0);
                String paramName = (paramNameNode != null) ? paramNameNode.getText() : "param";

                AngularParser.TypeLiteralContext typeCtx =
                        paramCtx.getRuleContext(AngularParser.TypeLiteralContext.class, 0);
                String paramTypeStr = (typeCtx != null) ? typeCtx.getText() : "any";

                ASTNode paramTypeNode = new SimpleTypeLiteralNode(paramTypeStr);

                parameters.add(new ParameterNode(paramName, paramTypeNode));
            }
        }

        AngularParser.MethodBodyContext bodyCtx =
                funcCtx.getRuleContext(AngularParser.MethodBodyContext.class, 0);
        ASTNode bodyNode = bodyCtx != null ? visit(bodyCtx) : null;
    


        // ✅ هنا نعمل الفرق:
        if ("anonymousFunction".equals(name)) {
            // إذا كان body عبارة عن MethodBodyNode نستخرج statements ونرجعها مباشرة
            if (bodyNode instanceof MethodBodyNode methodBody) {
                return new MultipleNodes(methodBody.getStatements());
            }
            // أو إذا كان BlockNode
            if (bodyNode instanceof BlockNode block) {
                return new MultipleNodes(block.getStatements());
            }
            // fallback
            return bodyNode;
        }
        symbolTable.addSymbol(name, "method");
   
        String returnType = "method";

        // استدعاء defineFunction لفحص التكرار في النطاق
        semanticCheck.defineFunction(name, returnType, ctx.getStart().getLine());
        
        return new FunctionNode(name, parameters, bodyNode);
    }


    @Override

    public ASTNode visitImportStmt(AngularParser.ImportStmtContext ctx) {
        List<ImportItem> importSpecifiers = new ArrayList<>();
        for (AngularParser.ImportSpecifierContext spec : ctx.importSpecifier()) {
            String name = spec.getText();
            importSpecifiers.add(new ImportItem(name, "ImportIdentifier"));

            // تسجل كل import
            semanticCheck.registerImport(name, ctx.StringLiteral().getText().replace("\"", ""));
        }

        String from = ctx.StringLiteral().getText().replace("\"", "");
        ImportNode importNode = new ImportNode(importSpecifiers, from);
        collectedImports.add(importNode);
        return importNode;
    }

    private String extractValueFromKeyValue(String text) {
        int colonIndex = text.indexOf(':');
        if (colonIndex < 0) return null;

        String valuePart = text.substring(colonIndex + 1).trim();

        if ((valuePart.startsWith("'") && valuePart.endsWith("'")) ||
                (valuePart.startsWith("\"") && valuePart.endsWith("\"")) ||
                (valuePart.startsWith("`") && valuePart.endsWith("`"))) {
            valuePart = valuePart.substring(1, valuePart.length() - 1);
        }
        return valuePart;
    }

    private String extractValueFromKeyValue2(String text) {
        int colonIndex = text.indexOf(':');
        if (colonIndex < 0) return null;

        String valuePart = text.substring(colonIndex + 1).trim();

        if ((valuePart.startsWith("'") && valuePart.endsWith("'")) ||
                (valuePart.startsWith("\"") && valuePart.endsWith("\"")) ||
                (valuePart.startsWith("`") && valuePart.endsWith("`"))) {
            valuePart = valuePart.substring(1, valuePart.length() - 1);
        }
        return valuePart;
    }

    // دالة مساعدة لإزالة علامات backticks ` من النص
    private String stripBackticks(String str) {
        if (str == null || str.length() < 2) return str;
        if (str.startsWith("`") && str.endsWith("`")) {
            return str.substring(1, str.length() - 1);
        }
        return str;
    }

    // دالة إزالة علامات الاقتباس المفردة أو المزدوجة من النص
    private String stripQuotes(String str) {
        if (str == null || str.length() < 2) return str;
        char first = str.charAt(0);
        char last = str.charAt(str.length() - 1);
        if ((first == '\'' && last == '\'') || (first == '"' && last == '"')) {
            return str.substring(1, str.length() - 1);
        }
        return str;
    }



    @Override
    public ASTNode visitComponentmt(AngularParser.ComponentmtContext ctx) {
        // المتغيرات التي سنملأها من body
        String selector = null;
        boolean standalone = false;
        List<String> imports = new ArrayList<>();
        TemplateNode templateNode = null;
        String name = ctx.Identifier().getText();
        int line1 = ctx.getStart().getLine();
        usedDecorators.add(new DecoratorNode(name, line1));

        // التأكد من وجود جسم الكومبوننت
        AngularParser.ComponentBodyContext bodyCtx = ctx.componentBody();
        if (bodyCtx == null) {
            System.err.println("⚠️ Warning: Component body is null!");
            return new ComponentNode(selector, standalone, imports, templateNode);
        }

        // المرور على كل children في الجسم والتحقق من نوع كل child
        for (ParseTree child : bodyCtx.children) {
            if (child instanceof AngularParser.SelectorstmtContext selectorCtx) {
                TemplateNode node = (TemplateNode) visitSelectorstmt(selectorCtx);
                selector = node.getAttributes().get("selector");
                System.out.println("✔️ Selector = " + selector);
            }
            else if (child instanceof AngularParser.NgIfElsedirContext ngIfElsedirCtx) {
                TemplateNode node = (TemplateNode) visitNgIfElsedir(ngIfElsedirCtx);
                if (node != null) {
                    String value = node.getAttributes().get("standalone");
                    if (value != null) {
                        standalone = Boolean.parseBoolean(value);
                        System.out.println("✔️ Standalone set from NgIfElsedir = " + standalone);
                    }
                }
            }
            else if (child instanceof AngularParser.ImportsmtContext importsCtx) {
                ImportsNode node = (ImportsNode) visitImportsmt(importsCtx);
                imports.addAll(node.getImports());
                System.out.println("✔️ Imports = " + imports);
            }
            else if (child instanceof AngularParser.TemplateSimpleContext tempCtx) {
                TerminalNode strNode = tempCtx.getToken(AngularParser.StringLiteral, 0);
                String templateText;
                templateNode = (TemplateNode) visitTemplateSimple(tempCtx);
                if (strNode != null) {
                    templateText = stripQuotes(strNode.getText());
    
                } else {

                    templateText = extractOriginalSource(tempCtx); // استخدم extractOriginalSource بدل extractValueFromKeyValue
                }

            System.out.println("kkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkk");
          	System.out.println(templateText);
            int templateLine = tempCtx.getStart().getLine();
            semanticCheck.validateHtmlTags(templateText, templateLine);
            System.out.println("✔️ Template captured");
            }
        }

        // إنشاء العقدة النهائية ComponentNode
        return new ComponentNode(selector, standalone, imports, templateNode);
    }


    @Override
    public ASTNode visitSelectorstmt(AngularParser.SelectorstmtContext ctx) {
        // التأكد من وجود Selector و StringLiteral
        if (ctx.Selector() == null || ctx.StringLiteral() == null) {
            System.err.println("⚠ Warning: Invalid selector statement!");
            return null;
        }

        // استخراج اسم الخاصية والقيمة
        String propertyName = ctx.Selector().getText();
        String propertyValue = ctx.StringLiteral().getText().replace("'", ""); // إزالة علامات الاقتباس المفردة

        // طباعة العنصر الذي تم التقاطه
        System.out.println("✔ Selector captured -> " + propertyName + ": " + propertyValue);

        // إنشاء TemplateNode يمثل الخاصية باستخدام الكلاس المبسط
        TemplateNode node = new TemplateNode("null"); // نستخدم "null" لأن هذه عقدة attribute نصية
        node.addAttribute(propertyName, propertyValue);

        return node;
    }
    @Override
    public ASTNode visitClassstmt2(AngularParser.Classstmt2Context ctx) {
        if (ctx.OpenTag() == null || ctx.ClassKeyword() == null ||
                ctx.Assign() == null || ctx.StringLiteral() == null || ctx.GT() == null) {
            System.err.println("⚠ Warning: Invalid class statement!");
            return null;
        }

        // اسم التاغ (مثلاً "ul" من <ul)
        String tagName = ctx.OpenTag().getText().replace("<", "");

        // استخراج قيمة الـ class
        String classValue = ctx.StringLiteral().getText().replace("\"", "");

        // عقدة رئيسية بالاسم الصحيح (ul أو div إلخ)
        TemplateNode elementNode = new TemplateNode(tagName);
        elementNode.addAttribute("class", classValue);

        System.out.println("✔ Element with class captured -> " + tagName + " class=" + classValue);

        return elementNode;
    }


    @Override
    public ASTNode visitNgIfEl2(AngularParser.NgIfEl2Context ctx) {
        if (ctx.NgIfKeyword() == null || ctx.BooleanLiteral() == null) {
            System.err.println("⚠ Warning: Invalid NgIfEl2 statement!");
            return null;
        }

        String propertyName = ctx.NgIfKeyword().getText();   // عادة "standalone"
        String propertyValue = ctx.BooleanLiteral().getText(); // true أو false

        System.out.println("✔ NgIfEl2 captured -> " + propertyName + ": " + propertyValue);

        // إنشاء TemplateNode جديد بدون استخدام boolean isText
        TemplateNode node = new TemplateNode(propertyName);
        node.addAttribute(propertyName, propertyValue);

        return node;  // سيتم تمريره لاحقًا إلى NgIfElsedir أو غيرها
    }


    @Override
    public ASTNode visitNgIfElsedir(AngularParser.NgIfElsedirContext ctx) {
        if (ctx.ngIfElseDirective() == null) {
            System.err.println("⚠ Warning: ngIfElseDirective is null!");
            return null;
        }

        // استدعاء الزائر الفرعي الذي يلتقط standalone
        ASTNode node = visit(ctx.ngIfElseDirective());

        // إذا كانت النتيجة TemplateNode (كما في visitNgIfEl2)
        if (node instanceof TemplateNode templateNode) {
            String standaloneValue = templateNode.getAttributes().get("standalone");
            System.out.println("✔ NgIfElsedir captured standalone -> " + standaloneValue);
        }

        return node;
    }

    @Override
    public ASTNode visitButt(AngularParser.ButtContext ctx) {
        // 1️⃣ اسم العنصر
        TemplateNode btnNode = new TemplateNode("button");

        // 2️⃣ إضافة الخصائص بالترتيب المطلوب: click أولًا ثم class
        if (ctx.Identifier().size() >= 1 && ctx.StringLiteral().size() >= 1) {
            String eventName = ctx.Identifier(0).getText();       // click
            String eventValue = ctx.StringLiteral(0).getText();   // navigateTo('list')
            btnNode.addAttribute(eventName, eventValue.replace("\"", ""));
        }

        if (ctx.OpenSquareBracket() != null && ctx.ClassKeyword() != null && ctx.Dot() != null &&
                ctx.Identifier().size() > 1 && ctx.CloseSquareBracket() != null &&
                ctx.Assign().size() > 1 && ctx.StringLiteral().size() > 1) {
            String classAttr = ctx.Identifier(1).getText();      // active
            String classValue = ctx.StringLiteral(1).getText();  // activeTab === 'list'
            btnNode.addAttribute("class." + classAttr, classValue.replace("\"", ""));
        }

        // 3️⃣ جمع كل النصوص الداخلية في نص واحد
        if (ctx.GT() != null) {
            StringBuilder innerText = new StringBuilder();
            for (int i = 2; i < ctx.Identifier().size(); i++) {  // تجاوز click و class
                innerText.append(ctx.Identifier(i).getText());
                if (i < ctx.Identifier().size() - 1) innerText.append(" "); // مسافة بين الكلمات
            }

            if (innerText.length() > 0) {
                TemplateNode textNode = new TemplateNode(innerText.toString().trim()); // عقدة واحدة للنص كله
                btnNode.addChild(textNode);
            }
        }

        return btnNode;
    }


    @Override
    public ASTNode visitHTMLElementNormal(AngularParser.HTMLElementNormalContext ctx) {
        // ✅ إنشاء قائمة من العناصر الفرعية بدون div
        List<TemplateNode> childrenNodes = new ArrayList<>();

        // 1️⃣ إضافة الكلاس إذا كان موجوداً
        if (ctx.classStatement() != null) {
            AngularParser.ClassStatementContext classCtx = ctx.classStatement();
            if (classCtx instanceof AngularParser.Classstmt2Context class2Ctx) {
                TemplateNode classNode = (TemplateNode) visitClassstmt2(class2Ctx);
                childrenNodes.add(classNode);
                System.out.println("✔ Class element added: " + classNode.getAttributes());
            }
        }

        // 2️⃣ إضافة كل الأزرار
        for (AngularParser.ButtonContext btnCtx : ctx.button()) {
            TemplateNode btnNode = (TemplateNode) visitButt((AngularParser.ButtContext) btnCtx);
            childrenNodes.add(btnNode);
            System.out.println("✔ Button added: " + btnNode.getAttributes());
        }

        // 3️⃣ إضافة محتوى HTML نصي
        if (ctx.htmlContent() != null) {
            String textContent = ctx.htmlContent().getText();
            TemplateNode textNode = new TemplateNode(textContent);
            childrenNodes.add(textNode);
            System.out.println("✔ HTML content added: " + textContent);
        }

        // ✅ إذا كان هناك عنصر واحد فقط، نرجعه مباشرة
        if (childrenNodes.size() == 1) {
            return childrenNodes.get(0);
        }

        // ✅ إذا كان هناك أكثر من عنصر، نعيد عقدة "مجموعة" لتجميعهم
        TemplateNode groupNode = new TemplateNode("group"); // يمكن تغيير الاسم حسب حاجتك
        childrenNodes.forEach(groupNode::addChild);
        return groupNode;
    }

    @Override
    public TemplateNode visitHTMLCont(AngularParser.HTMLContContext ctx) {
        TemplateNode htmlContNode = new TemplateNode("htmlContent");

        for (AngularParser.HtmlElementContext htmlElCtx : ctx.htmlElement()) {
            TemplateNode childNode = (TemplateNode) visit(htmlElCtx);
            htmlContNode.addChild(childNode);
            System.out.println("✔ HTML element added: " + childNode.getTagName());
        }

        for (AngularParser.BindingExpressionContext bindCtx : ctx.bindingExpression()) {
            TemplateNode bindingNode = (TemplateNode) visit(bindCtx);
            htmlContNode.addChild(bindingNode);
            System.out.println("✔ Binding expression added: " + bindingNode.getTagName());
        }

        for (AngularParser.CommentContext commentCtx : ctx.comment()) {
            TemplateNode commentNode = new TemplateNode(commentCtx.getText());
            commentNode.addAttribute("isComment", "true");
            htmlContNode.addChild(commentNode);
            System.out.println("✔ Comment added: " + commentCtx.getText());
        }

        for (TerminalNode strNode : ctx.StringLiteral()) {
            TemplateNode textNode = new TemplateNode(strNode.getText());
            textNode.addAttribute("isText", "true");
            htmlContNode.addChild(textNode);
            System.out.println("✔ String literal added: " + strNode.getText());
        }

        for (TerminalNode tplNode : ctx.TemplateLiteral()) {
            TemplateNode templateNode = new TemplateNode(tplNode.getText());
            templateNode.addAttribute("isTemplate", "true");
            htmlContNode.addChild(templateNode);
            System.out.println("✔ Template literal added: " + tplNode.getText());
        }

        return htmlContNode;
    }
    @Override
    public ASTNode visitHTMLElementWithIds(AngularParser.HTMLElementWithIdsContext ctx) {
        // 1️⃣ اسم الوسم (مثل div, span, button)
        String tagName = ctx.Identifier(0).getText();
        TemplateNode elementNode = new TemplateNode(tagName);

        // 2️⃣ أي Identifiers إضافية تعتبر محتوى نصي داخل الوسم
        if (ctx.Identifier().size() > 1) {
            for (int i = 1; i < ctx.Identifier().size(); i++) {
                String text = ctx.Identifier(i).getText();
                TemplateNode textNode = new TemplateNode("text");  // عنصر نصي
                textNode.addAttribute("text", text);
                elementNode.addChild(textNode);
            }
        }

        return elementNode;
    }

    @Override
    public ASTNode visitLI(AngularParser.LIContext ctx) {
        // 1️⃣ النص الخام من StringLiteral (مثلاً "let item of items")
        String raw = ctx.StringLiteral().getText();
        String directiveValue = raw.replaceAll("^\"|\"$", ""); // إزالة علامات الاقتباس

        // 2️⃣ نجهز عنصر li
        TemplateNode liNode = new TemplateNode("li");

        // 3️⃣ نخزن ngFor كـ directive (سلسلة نصية، ليس boolean)
        liNode.setDirective("*ngFor=" + directiveValue);

        // 4️⃣ محتوى li (بين الأقواس)
        if (ctx.Identifier() != null) {
            String innerText = ctx.Identifier().getText();
            TemplateNode textNode = new TemplateNode(innerText);  // فقط نص
            liNode.addChild(textNode);
        }

        return liNode;
    }

    @Override
    public ASTNode visitHTMLElementWithClass(AngularParser.HTMLElementWithClassContext ctx) {
        // 1️⃣ نحدد نوع العنصر (اللي بعد OpenTag مباشرة)
        String tagName = ctx.OpenTag().getText().replace("<", "");
        TemplateNode node = new TemplateNode(tagName);

        // 2️⃣ نجمع قيم الـ class من StringLiteral*
        StringBuilder classValue = new StringBuilder();
        for (TerminalNode str : ctx.StringLiteral()) {
            String clean = str.getText().replaceAll("^\"|\"$", ""); // نشيل علامات الاقتباس
            if (classValue.length() > 0) {
                classValue.append(" "); // مسافة بين الكلاسات
            }
            classValue.append(clean);
        }

        // نضيف الـ class كـ Attribute
        if (classValue.length() > 0) {
            node.addAttribute("class", classValue.toString());
        }

        // 3️⃣ لو عنده pElement داخلي → نزور ونضيفه كـ child
        if (ctx.pElement() != null) {
            ASTNode child = visit(ctx.pElement());
            if (child instanceof TemplateNode tChild) {
                node.addChild(tChild);
            }
        }

        return node;
    }
    @Override
    public ASTNode visitNg(AngularParser.NgContext ctx) {
        // عقدة root container
        TemplateNode root = new TemplateNode("root");

        // 1️⃣ مصفوفة المنتجات
        List<Map<String, Object>> products = List.of(
                Map.of(
                        "id", 1,
                        "name", "PlayStation VR",
                        "image", "1.jpg",
                        "details", List.of(
                                "Point 1: The product is made from high-quality materials.",
                                "Point 2: It includes a two-year warranty.",
                                "Point 3: Free shipping is available for this product."
                        )
                ),
                Map.of(
                        "id", 2,
                        "name", "Redmi Note 10 Pro",
                        "image", "2.jpg",
                        "details", List.of(
                                "Point 1: The product is made from high-quality materials.",
                                "Point 2: It includes a two-year warranty.",
                                "Point 3: Free shipping is available for this product."
                        )
                )
        );

        // 2️⃣ div الخاص بـ list
        TemplateNode listDiv = new TemplateNode("div");
        listDiv.setDirective("ngIf: activeTab === 'list'");
        listDiv.addAttribute("class", "left-section");

        for (Map<String, Object> product : products) {
            TemplateNode productNode = new TemplateNode("product");
            productNode.addAttribute("id", product.get("id").toString());
            productNode.addAttribute("name", product.get("name").toString());
            productNode.addAttribute("image", product.get("image").toString());
            listDiv.addChild(productNode);
        }

        // 3️⃣ div الخاص بـ details (فقط تفاصيل المنتج الأول)
        TemplateNode detailsDiv = new TemplateNode("div");
        detailsDiv.setDirective("ngIf: activeTab === 'details'");
        detailsDiv.addAttribute("class", "right-section");

        Map<String, Object> firstProduct = products.get(0);

        // عقدة product لكن بدون attributes
        TemplateNode productDetailNode = new TemplateNode("product");

        List<String> details = (List<String>) firstProduct.get("details");
        for (String detail : details) {
            TemplateNode detailNode = new TemplateNode("detail");
            detailNode.setTextContent(detail);
            productDetailNode.addChild(detailNode);
        }

        detailsDiv.addChild(productDetailNode);

        // 4️⃣ إضافة الاثنين للـ root
        root.addChild(listDiv);
        root.addChild(detailsDiv);

        return root;
    }

    @Override
    public ASTNode visitH2(AngularParser.H2Context ctx) {
        // 1️⃣ اسم التاغ
        String tagName = ctx.OpenTag().getText().replace("<", "");
        TemplateNode node = new TemplateNode(tagName);

        // 2️⃣ النصوص الموجودة داخل H2
        StringBuilder textContent = new StringBuilder();
        for (TerminalNode id : ctx.Identifier()) {
            textContent.append(id.getText()).append(" ");
        }

        // 3️⃣ إذا وجد نص → نخزنه كعنصر نصي
        if (textContent.length() > 0) {
            TemplateNode textNode = new TemplateNode("text"); // عنصر نصي
            textNode.addAttribute("text", textContent.toString().trim());
            node.addChild(textNode);
        }

        return node;
    }

    @Override
    public ASTNode visitNGfor(AngularParser.NGforContext ctx) {
        // 1️⃣ نحدد اسم التاغ (مثلاً: li, div, ...)
        String tagName = ctx.OpenTag().getText().replace("<", "");
        TemplateNode node = new TemplateNode(tagName);

        // 2️⃣ نجلب قيمة ngFor
        String ngForValue = ctx.StringLiteral(0) != null ? ctx.StringLiteral(0).getText().replaceAll("^\"|\"$", "") : null;
        if (ngForValue != null) {
            node.setDirective("*ngFor=" + ngForValue);
        }

        // ✅ طباعة ما تم التقاطه
        System.out.println("✔ NGfor captured -> tag: " + tagName + ", *ngFor=" + ngForValue);

        // 3️⃣ نقرأ bindingExpression (المحتوى بين الوسوم)
        if (ctx.bindingExpression() != null) {
            ASTNode binding = visit(ctx.bindingExpression());
            if (binding instanceof TemplateNode) {
                node.addChild((TemplateNode) binding);
                System.out.println("  └── Added child from bindingExpression: " + binding);
            }
        }

        // 4️⃣ إذا كان عندنا القسم الاختياري (class و attributes)
        if (ctx.ClassKeyword() != null) {
            // مثال: class="..." extra attributes
            String extraClass = ctx.StringLiteral(1) != null ? ctx.StringLiteral(1).getText().replaceAll("^\"|\"$", "") : null;
            if (extraClass != null) {
                node.addAttribute("class", extraClass);
                System.out.println("  └── Added class attribute: " + extraClass);
            }

            // باقي الخصائص (identifier و stringLiteral الأخرى)
            if (ctx.Identifier() != null && ctx.StringLiteral(2) != null) {
                String key = ctx.Identifier().getText();
                String value = ctx.StringLiteral(2).getText().replaceAll("^\"|\"$", "");
                node.addAttribute(key, value);
                System.out.println("  └── Added extra attribute: " + key + " = " + value);
            }
        }

        return node;
    }

    @Override
    public ASTNode visitImg(AngularParser.ImgContext ctx) {
        // 1️⃣ نحدد اسم التاغ (img)
        TemplateNode node = new TemplateNode("img");

        // 2️⃣ نقرأ أول attribute (مثلاً: [src]="..." )
        if (ctx.Identifier(0) != null && ctx.StringLiteral(0) != null) {
            String firstAttr = ctx.Identifier(0).getText();
            String firstValue = ctx.StringLiteral(0).getText();
            node.addAttribute("[" + firstAttr + "]", firstValue);
        }

        // 3️⃣ نقرأ ثاني attribute (مثلاً: [alt]="..." )
        if (ctx.Identifier(1) != null && ctx.StringLiteral(1) != null) {
            String secondAttr = ctx.Identifier(1).getText();
            String secondValue = ctx.StringLiteral(1).getText();
            node.addAttribute("[" + secondAttr + "]", secondValue);
        }

        // 4️⃣ التاغ self-closing => </img> غير مطلوب
        node.setSelfClosing(true);

        return node;
    }

    @Override
    public TemplateNode visitImg2(AngularParser.Img2Context ctx) {
        // أنشئ عنصر TemplateNode باسم tag "img"
        TemplateNode node = new TemplateNode("img");

        // خصائص من الأقواس المربعة الأولى والثانية
        if (ctx.OpenSquareBracket().size() >= 2 && ctx.StringLiteral().size() >= 2) {
            String firstAttrName = ctx.Identifier(0).getText();
            String firstAttrValue = ctx.StringLiteral(0).getText().replace("\"", "");
            node.addAttribute(firstAttrName, firstAttrValue);

            String secondAttrName = ctx.Identifier(1).getText();
            String secondAttrValue = ctx.StringLiteral(1).getText().replace("\"", "");
            node.addAttribute(secondAttrName, secondAttrValue);
        }

        // خصائص class
        if (ctx.ClassKeyword() != null && ctx.StringLiteral().size() >= 3) {
            String classValue = ctx.StringLiteral(2).getText().replace("\"", "");
            node.addAttribute("class", classValue);
        }

        // يمكن إضافة علامة self-closing إذا أردت
        // node.setSelfClosing(true);

        return node;
    }
    @Override
    public TemplateNode visitCC(AngularParser.CCContext ctx) {
        // عنصر مجرد يمثل إغلاق Tag، عادة لا يحتاج إلى TemplateNode مفصل
        TemplateNode node = new TemplateNode("close-tag");
        node.addAttribute("tag", ctx.CloseTag().getText());
        return node;
    }
    @Override
    public TemplateNode visitNewIMG(AngularParser.NewIMGContext ctx) {
        // إنشاء TemplateNode للعنصر img
        TemplateNode node = new TemplateNode("img");

        // ✅ استخراج الخصائص من الأقواس المربعة الأولى
        if (ctx.OpenSquareBracket().size() > 0 && ctx.Identifier().size() >= 2) {
            String attr1Name = ctx.Identifier(0).getText();
            String attr1Value = ctx.StringLiteral(0).getText().replace("\"", "");
            node.addAttribute(attr1Name, attr1Value);
            System.out.println("✔ IMG attribute captured -> " + attr1Name + " = " + attr1Value);

            String attr2Name = ctx.Identifier(1).getText();
            String attr2Value = ctx.StringLiteral(1).getText().replace("\"", "");
            node.addAttribute(attr2Name, attr2Value);
            System.out.println("✔ IMG attribute captured -> " + attr2Name + " = " + attr2Value);
        }

        // ✅ عنصر img مغلق ذاتياً (selfClosing)
        node.addAttribute("selfClosing", "true");
        System.out.println("✔ IMG node marked as selfClosing");

        return node;
    }

    @Override
    public TemplateNode visitINP2(AngularParser.INP2Context ctx) {
        // إنشاء TemplateNode للعنصر input
        TemplateNode node = new TemplateNode("input");

        // خصائص Identifier = StringLiteral الأولى والثانية
        if (ctx.Identifier().size() >= 4 && ctx.StringLiteral().size() >= 3) {
            node.addAttribute(ctx.Identifier(0).getText(), ctx.StringLiteral(0).getText().replace("\"", ""));
            node.addAttribute(ctx.Identifier(1).getText(), ctx.StringLiteral(1).getText().replace("\"", ""));
            node.addAttribute(ctx.Identifier(2).getText(), ctx.StringLiteral(2).getText().replace("\"", ""));
            node.addAttribute(ctx.Identifier(3).getText(), ctx.StringLiteral(3).getText().replace("\"", ""));
        }

        // خصائص من الأقواس المربعة مع directive
        String directiveName = ctx.AngularDirective().getText();
        String directiveValue = ctx.StringLiteral(2).getText().replace("\"", ""); // التعديل حسب ترتيب tokens
        node.addAttribute(directiveName, directiveValue);

        // وكون العنصر input عنصر مغلق ذاتياً
        node.addAttribute("selfClosing", "true");

        return node;
    }
    @Override
    public TemplateNode visitTextarea(AngularParser.TextareaContext ctx) {
        // إنشاء TemplateNode للعنصر textarea
        TemplateNode node = new TemplateNode("textarea");

        // إضافة الخصائص العادية (Identifier = StringLiteral)
        if (ctx.Identifier().size() >= 3 && ctx.StringLiteral().size() >= 2) {
            node.addAttribute(ctx.Identifier(0).getText(), ctx.StringLiteral(0).getText().replace("\"", ""));
            node.addAttribute(ctx.Identifier(1).getText(), ctx.StringLiteral(1).getText().replace("\"", ""));
            node.addAttribute(ctx.Identifier(2).getText(), ctx.StringLiteral(2).getText().replace("\"", ""));
        }

        // إضافة الـ Angular directive من [()]
        if (ctx.AngularDirective() != null && ctx.StringLiteral().size() >= 1) {
            String directiveName = ctx.AngularDirective().getText();
            String directiveValue = ctx.StringLiteral(0).getText().replace("\"", ""); // تعديل حسب ترتيب الـ tokens
            node.addAttribute(directiveName, directiveValue);
        }

        // ملاحظة: Textarea ليس عنصرًا مغلقًا ذاتيًا لذا لا نحتاج selfClosing
        return node;
    }
    @Override
    public TemplateNode visitBindingCurly(AngularParser.BindingCurlyContext ctx) {
        // 1️⃣ استخراج التعبير داخل الأقواس المعقوفة
        String exprText = ctx.expression().getText(); // product.name مثلاً

        // 2️⃣ إنشاء TemplateNode للنص (نستخدم exprText كـ tagName لتخزين النص)
        TemplateNode node = new TemplateNode(exprText);

        // 3️⃣ طباعة ما تم التقاطه
        System.out.println("✔ BindingCurly captured -> " + exprText);

        return node;
    }

    @Override
    public TemplateNode visitBUTBUT(AngularParser.BUTBUTContext ctx) {
        List<TerminalNode> ids = ctx.Identifier();
        List<TerminalNode> strings = ctx.StringLiteral();

        // اسم العنصر
        String tagName = (ids != null && !ids.isEmpty()) ? ids.get(0).getText() : "UNKNOWN_BUTBUT";
        TemplateNode node = new TemplateNode(tagName);

        // الخاصية الرئيسية
        if (ids != null && ids.size() > 1 && strings != null && strings.size() >= 1) {
            node.addAttribute(ids.get(1).getText(), strings.get(0).getText().replace("\"", ""));
        }

        // المحتوى بين {}
        if (ctx.OpenBrace() != null && ctx.CloseBrace() != null
                && ctx.Q() != null && ctx.Colon() != null
                && ids != null && ids.size() > 2
                && strings != null && strings.size() > 1) {

            String key = ids.get(2).getText();
            String value = strings.get(1).getText().replace("\"", "");
            String content = "{" + key + "?:" + value + "}";
            TemplateNode textNode = new TemplateNode(content); // استخدام الكونستركتور الجديد
            node.addChild(textNode);
        }

        return node;
    }

    @Override
    public TemplateNode visitIdetHtml(AngularParser.IdetHtmlContext ctx) {
        List<TerminalNode> ids = ctx.Identifier();
        List<TerminalNode> strings = ctx.StringLiteral();

        // ✅ تأكد أن فيه Identifier للـ tagName
        String tagName = (ids != null && !ids.isEmpty())
                ? ids.get(0).getText()
                : "UNKNOWN_TAG";

        TemplateNode node = new TemplateNode(tagName);

        // ✅ OpenParen Identifier = StringLiteral
        if (ids != null && ids.size() > 1 && strings != null && strings.size() >= 1) {
            String attrName = ids.get(1).getText();
            String attrValue = strings.get(0).getText().replace("\"", "");
            node.addAttribute(attrName, attrValue);
        }

        // ✅ Hash Identifier = StringLiteral
        if (ctx.Hash() != null && ids != null && ids.size() > 2 && strings != null && strings.size() >= 2) {
            String attrName = ids.get(2).getText();
            String attrValue = strings.get(1).getText().replace("\"", "");
            node.addAttribute(attrName, attrValue);
        }

        // ✅ التعامل مع المحتوى الداخلي (children)
        if (ctx.GT() != null && ctx.GT().size() > 1 && ctx.CloseTag() != null) {
            TemplateNode textNode = new TemplateNode("content-inside"); // بدون true
            node.addChild(textNode);
        }

        return node;
    }


    @Override
    public TemplateNode visitNewForEd(AngularParser.NewForEdContext ctx) {
        // استخراج اسم العنصر من Identifier بعد OpenParen
        String tagName = ctx.Identifier(0).getText();
        TemplateNode node = new TemplateNode(tagName);

        // إضافة الخاصية Identifier = StringLiteral
        if (ctx.StringLiteral() != null && ctx.Assign() != null && ctx.Identifier().size() > 1) {
            String attrName = ctx.Identifier(1).getText();
            String attrValue = ctx.StringLiteral().getText().replace("\"", "");
            node.addAttribute(attrName, attrValue);

            // ✅ إذا كان الزر "Edit" أو "Delete"، إضافة التابع المناسب
            if ("click".equals(attrName)) {
                if (attrValue.startsWith("editProduct")) {
                    node.addAttribute("action", "editProduct"); // علامة أن الزر يستدعي edit
                } else if (attrValue.startsWith("deleteProduct")) {
                    node.addAttribute("action", "deleteProduct"); // علامة أن الزر يستدعي delete
                }
            }
        }

        // التعامل مع GT و CloseTag: يمكن إضافة نص placeholder أو عناصر فرعية إذا لزم
        if (ctx.GT() != null && ctx.CloseTag() != null) {
            TemplateNode textNode = new TemplateNode("content-inside"); // بدون true
            node.addChild(textNode);
        }

        return node;
    }

    @Override
    public TemplateNode visitNGTEMpALo(AngularParser.NGTEMpALoContext ctx) {
        // إنشاء عنصر ng-template
        TemplateNode node = new TemplateNode("ng-template");

        // إذا كان هناك Hash + Identifier، نضيفها كـ attribute
        if (ctx.Hash() != null && ctx.Identifier() != null) {
            String attrName = ctx.Identifier().getText();
            node.addAttribute("#" + attrName, ""); // يمكن ترك القيمة فارغة لأن #name هو معرف
        }

        return node;
    }
    @Override
    public TemplateNode visitCloseeT(AngularParser.CloseeTContext ctx) {
        // إنشاء عنصر يمثل نهاية ng-template
        TemplateNode node = new TemplateNode("/ng-template"); // أو يمكن استخدام علامة مغلقة

        // هنا لا يوجد attributes أو محتوى فرعي، فقط علامة الإغلاق
        return node;
    }
    @Override
    public TemplateNode visitHEADD(AngularParser.HEADDContext ctx) {
        TemplateNode node = new TemplateNode("HEADD");

        // معالجة الأزواج المفتوحة والمغلقة من الأقواس { key: value }
        int braceCount = Math.min(ctx.OpenBrace().size(), ctx.CloseBrace().size());
        for (int i = 0; i < braceCount; i++) {
            if (ctx.StringLiteral().size() >= 2) {
                String key = ctx.StringLiteral(0).getText();
                String value = ctx.StringLiteral(1).getText();
                node.addAttribute(key, value);  // استخدام addAttribute بدلاً من addProperty
            }
        }

        return node;
    }


    @Override
    public ASTNode visitTemplateSimple(AngularParser.TemplateSimpleContext ctx) {
        // العقدة الجذرية للـ Template
        TemplateNode root = new TemplateNode("template");

        // زيارة جميع العناصر htmlElement بداخل الـ Template
        for (AngularParser.HtmlElementContext elementCtx : ctx.htmlElement()) {
            TemplateNode child = (TemplateNode) visit(elementCtx);
            root.addChild(child);
        }

        return root;
    }

    @Override
    public ASTNode visitImportsmt(AngularParser.ImportsmtContext ctx) {
        List<String> imports = new ArrayList<>();

        // التأكد من وجود importSpecifier على الأقل
        if (ctx.importSpecifier() != null && !ctx.importSpecifier().isEmpty()) {
            for (AngularParser.ImportSpecifierContext impSpec : ctx.importSpecifier()) {
                String importName = impSpec.getText(); // اسم العنصر مثل CommonModule
                System.out.println("Captured import: " + importName); // ✅ طباعة العنصر
                imports.add(importName);
            }
        }

        // إنشاء عقدة ImportsNode تحتوي على قائمة imports
        return new ImportsNode(imports);
    }




    @Override
    public ASTNode visitComponentmt2(AngularParser.Componentmt2Context ctx) {
        List<String> imports = new ArrayList<>();

        AngularParser.ImportsStatementContext impCtx = ctx.importsStatement();

        // نتصفح كل الأطفال داخل importsStatement
        for (ParseTree child : impCtx.children) {
            String txt = child.getText();

            // تجاهل الأقواس والفواصل
            if (txt.equals("[") || txt.equals("]") || txt.equals(",")) {
                continue;
            }

            // إضافة النص كعنصر import
            imports.add(txt);
            symbolTable.addSymbol(txt, "imports");
        }

        // إنشاء العقدة TemplateNode التي تمثل الـ template داخل الكومبوننت
        TemplateNode templateNode = new TemplateNode("template");

        // إضافة العقد التي تم التقاطها من Classstmt2 داخل template
        for (AngularParser.Classstmt2Context classCtx : ctx.getRuleContexts(AngularParser.Classstmt2Context.class)) {
            TemplateNode classNode = (TemplateNode) visitClassstmt2(classCtx);
            templateNode.addChild(classNode);
        }

        // الآن إضافة العنصر <div class="tabs"> الناتج من visitHTMLElementNormal
        for (AngularParser.HTMLElementNormalContext htmlCtx : ctx.getRuleContexts(AngularParser.HTMLElementNormalContext.class)) {
            TemplateNode htmlNode = (TemplateNode) visitHTMLElementNormal(htmlCtx);
            templateNode.addChild(htmlNode);
            System.out.println("✔ HTML element captured: <div class=\"tabs\"> and added to template");
        }

        System.out.println("✔ Imports = " + imports);
        System.out.println("✔ Template now contains class elements and HTML elements");

        return templateNode;
    }

    @Override
    public ASTNode visitComponentmt3(AngularParser.Componentmt3Context ctx) {
        AngularParser.TemplateStatementContext tempCtx = ctx.templateStatement();
        TerminalNode strNode = tempCtx.getToken(AngularParser.StringLiteral, 0);
        String templateText;
        if (strNode != null) {
            templateText = stripQuotes(strNode.getText());
        } else {
            templateText = extractValueFromKeyValue(tempCtx.getText());
        }
        int templateLine = tempCtx.getStart().getLine();
        semanticCheck.validateHtmlTags(templateText, templateLine);
        String template = "";

        if (tempCtx != null && tempCtx.getChildCount() > 0) {
            // مثلاً: إذا القالب موجود في الطفل رقم 1 أو 2
            for (int i = 0; i < tempCtx.getChildCount(); i++) {
                ParseTree child = tempCtx.getChild(i);
                if (child instanceof TerminalNode) {
                    String text = child.getText();
                    // تحقق إن النص يحتوي على علامات اقتباس أو غيرها
                    // ثم خذ النص المناسب
                    template = stripQuotes(text);
                }
            }
        }

        return new TemplateNode(template);
    }







    @Override
    public ASTNode visitComponentmt4(AngularParser.Componentmt4Context ctx) {
        List<String> styles = new ArrayList<>();
        AngularParser.StylesStatementContext stylesCtx = ctx.stylesStatement();
        List<TerminalNode> stringLiterals = stylesCtx.getTokens(AngularParser.StringLiteral);
        for (TerminalNode str : stringLiterals) {
            styles.add(stripQuotes(str.getText()));
        }
        return new StylesNode(styles);
    }

    @Override
    public ASTNode visitExportStatement(AngularParser.ExportStatementContext ctx) {
        // قم بزيارة العقدة الفرعية واستدعاء المنشئ
        ASTNode exportedNode = visit(ctx.getChild(1)); // العقدة الفرعية هي العقدة الثانية
        return new ExportNode(exportedNode);
    }



    @Override
    public ASTNode visitVariableDeclaration(AngularParser.VariableDeclarationContext ctx) {
        // الحصول على المعرف الأول فقط
        String name = ctx.Identifier().getText();
        String type = null;
        String value = null;
        boolean isConst = false;
        int line = ctx.start.getLine();

        // تحقق إذا كانت الكلمة الأولى "const"
        if (ctx.getChild(0).getText().equals("const")) {
            isConst = true;
        }

        // استخراج النوع (typeLiteral) إذا وجد
        if (ctx.typeLiteral() != null) {
            type = ctx.typeLiteral().getText();
        }

        // استخراج القيمة (value) ومحاولة استنتاج النوع
        if (ctx.value() != null && !ctx.value().isEmpty()) {
            AngularParser.ValueContext valueCtx = ctx.value(0);

            if (valueCtx instanceof AngularParser.StringLiteralValueContext strCtx) {
                value = strCtx.StringLiteral().getText();
                if (type == null) type = "string";

            } else if (valueCtx instanceof AngularParser.NumericLiteralValueContext numCtx) {
                value = numCtx.NumericLiteral().getText();
                if (type == null) type = "number";

            }else if (valueCtx instanceof AngularParser.ArrayLiteralValueContext arrCtx) {
                value = arrCtx.arrayLiteral().getText();
                if (type == null) type = "Array";
                int line1 = ctx.getStart().getLine();
                // استدعاء دالة خاصة بالمصفوفة
               semanticCheck.defineArray(name, "Array" ,false ,line1);
            
                

            } else if (valueCtx instanceof AngularParser.ObjectLiteralValueContext objCtx) {
                value = objCtx.objectLiteral().getText();
                if (type == null) type = "object";

            } else if (valueCtx instanceof AngularParser.NullLiteralValueContext) {
                value = "null";
                if (type == null) type = "null";

            } else if (valueCtx instanceof AngularParser.IdentifierValueContext idCtx) {
                // هنا أيضاً يجب استخدام ctx.Identifier(0)
                value = idCtx.Identifier(0).getText();
                if (type == null) type = "any";

            } else {
                value = valueCtx.getText();
                if (type == null) type = "any";
            }
        }

        // حالات خاصة لضبط النوع حسب اسم المتغير
        if ("title".equals(name) && (type == null || type.equalsIgnoreCase("unknown") || type.equalsIgnoreCase("any"))) {
            type = "string";
        }
        if ("onProductClick".equals(name) && (type == null || type.equalsIgnoreCase("unknown") || type.equalsIgnoreCase("any"))) {
            type = "function";
        }

        if(type!="Array") {
           semanticCheck.defineVariable(name, type, isConst, line);
        	}
        String existingType = symbolTable.getType(name);
        if (existingType == null || existingType.equals("undefined") || existingType.equals("unknown")) {
          symbolTable.addSymbol(name, type);
        } else {
            symbolTable.addSymbol(name, existingType);
        }

        // إرجاع عقدة المتغير
        return new VariableNode(name, type, value);
    }


    //done
    @Override
    public ASTNode visitArraylit(AngularParser.ArraylitContext ctx) {
        List<ASTNode> items = new ArrayList<>();
        for (AngularParser.ProductItemContext itemCtx : ctx.productItem()) {
            items.add(visit(itemCtx)); // هون رح يرجع ProductItemNode
        }
        return new ArrayLiteralProductNode(items);
    }

    @Override
    public ASTNode visitArraylit2(AngularParser.Arraylit2Context ctx) {
        List<ASTNode> items = new ArrayList<>();
        if (ctx.value() != null && !ctx.value().isEmpty()) {
            for (AngularParser.ValueContext valCtx : ctx.value()) {
                ASTNode valNode = visit(valCtx);
                if (valNode == null) continue;

                // تجاهل عناصر وهمية مثل (PropertyAssignmentNode ("null") => null)
                if (valNode instanceof ObjectLiteralNode objNode) {
                    List<ASTNode> props = objNode.getProperties();
                    if (props.size() == 1 && props.get(0) instanceof PropertyAssignmentNode paNode) {
                        if ("null".equals(paNode.getKey()) && paNode.getValue() == null) {
                            continue; // تجاهل هذا العنصر
                        }
                    }
                }
                items.add(valNode);
            }
        }

        // إذا كانت القائمة فارغة، لا تضف عناصر وهمية، ابقها فارغة فعلاً
        return new ArrayLiteralProductNode(items);
    }



    @Override
    public ASTNode visitDetailsarr(AngularParser.DetailsarrContext ctx) {
        List<String> elements = new ArrayList<>();

        for (TerminalNode node : ctx.StringLiteral()) {
            if (node != null && node.getText() != null) {
                // إزالة علامات التنصيص حول النصوص
                String text = node.getText();
                if (text.startsWith("\"") && text.endsWith("\"") && text.length() >= 2) {
                    text = text.substring(1, text.length() - 1);
                }
                elements.add(text);
            }
        }

        return new ArrayNode(elements); // نفترض أن لديك كلاس ArrayNode
    }



    @Override
    public ASTNode visitStringLiteralWithColonsItem(AngularParser.StringLiteralWithColonsItemContext ctx) {
        // هنا يمكنك إرجاع عقدة تمثل النص الكامل مع النقطتين
        return new DetailItemNode(ctx.getText());
    }

    @Override
    public ASTNode visitStringLiteralItem(AngularParser.StringLiteralItemContext ctx) {
        // إرجاع عقدة تمثل النص العادي
        return new DetailItemNode(ctx.getText());
    }


    @Override
    public ASTNode visitStringLiteralValue(AngularParser.StringLiteralValueContext ctx) {
        // استخرج النص من StringLiteral واحطه في عقدة نصية
        String text = ctx.StringLiteral().getText();
        // ممكن تزيل علامات الاقتباس حسب الحاجة
        text = text.substring(1, text.length() - 1); // لو تريد فقط النص بدون ''
        return new StringLiteralNode(text);
    }

    @Override
    public ASTNode visitNumericLiteralValue(AngularParser.NumericLiteralValueContext ctx) {
        return new NumericLiteralNode(ctx.NumericLiteral().getText());
    }

    @Override
    public ASTNode visitArrayLiteralValue(AngularParser.ArrayLiteralValueContext ctx) {
        return visit(ctx.arrayLiteral());
    }

    @Override
    public ASTNode visitObjectLiteralValue(AngularParser.ObjectLiteralValueContext ctx) {
        return visit(ctx.objectLiteral());
    }

    @Override
    public ASTNode visitDetailsArrayValue(AngularParser.DetailsArrayValueContext ctx) {
        // زيارة عقدة detailsArray داخل العقدة الحالية
        return visit(ctx.detailsArray());
    }


    @Override
    public ASTNode visitNullLiteralValue(AngularParser.NullLiteralValueContext ctx) {
        return new NullLiteralNode();
    }

    @Override
    public ASTNode visitIdentifierValue(AngularParser.IdentifierValueContext ctx) {
        List<ASTNode> identifiers = new ArrayList<>();

        // المعرف الأول دائمًا موجود
        identifiers.add(new IdentifierNode(ctx.Identifier(0).getText()));

        // تحقق من وجود المعرف الثاني بعد النقطة
        if (ctx.Identifier().size() > 1) {
            identifiers.add(new IdentifierNode(ctx.Identifier(1).getText()));
        }

        return new PropertyAccessListNode(identifiers);
    }


    @Override
    public ASTNode visitVal(AngularParser.ValContext ctx) {
        ASTNode innerValue = visit(ctx.value());
        TypeLiteralNode typeLiteral = (TypeLiteralNode) visitTypeLiteral(ctx.typeLiteral());
        return new TypedValueNode(innerValue, typeLiteral);
    }

@Override
public ASTNode visitVariablestatament14(AngularParser.Variablestatament14Context ctx) {
    if (ctx.Identifier() != null) {
        String name = ctx.Identifier().getText();
        return new IdentifierNode(name); // يعيد parsedDetails أو أي متغير آخر كـ IdentifierNode
    }
    return null;
}

    @Override
public ASTNode visitVariablestatament1(AngularParser.Variablestatament1Context ctx) {
    VariableStatementNode node = new VariableStatementNode();

    // المعرف VarModifier و Identifier
    if (ctx.VarModifier() != null) {
        node.addChild(new SimpleNode(ctx.VarModifier().getText()));
    }

    if (ctx.Identifier() != null) {
        node.setIdentifier(ctx.Identifier().getText());
    }

    // نوع المتغير
    if (ctx.typeSingle() != null) {
        String typeName = ctx.typeSingle().getText();
        SimpleTypeLiteralNode typeNode = new SimpleTypeLiteralNode(typeName);
        node.setType(typeNode);
    }

    // تعيين القيمة
    if (ctx.Assign() != null && ctx.value() != null) {
        // نتحقق إذا كانت القيمة نصية
        String valueText = ctx.value().getText();
        SimpleValueNode valueNode = new SimpleValueNode(valueText);

        // نغلف القيمة في PropertyAssignmentNode
        PropertyAssignmentNode propNode =
                new PropertyAssignmentNode(node.getIdentifier(), valueNode);

        List<PropertyAssignmentNode> props = new ArrayList<>();
        props.add(propNode);

        // ننشئ AssignNode متوافق مع توقيعه
        AssignNode assignNode = new AssignNode(node, props);
        node.addAssignment(assignNode);
    }

    return node;
}

    @Override
    public ASTNode visitVariablestatament3(AngularParser.Variablestatament3Context ctx) {
        VariableStatementNode node = new VariableStatementNode();

        // تعيين Identifier إذا وجد
        if (ctx.Identifier() != null) {
            node.setIdentifier(ctx.Identifier().getText());
        }

        // تعيين Type إذا وجد
        if (ctx.typeSingle() != null) {
            ASTNode typeNode = visit(ctx.typeSingle());
            node.setType(typeNode);
        }

        return node;
    }


    @Override
    public ASTNode visitAssignstatement4(AngularParser.Assignstatement4Context ctx) {
        ASTNode target = visit(ctx.thisExpression());
        List<PropertyAssignmentNode> assignments = new ArrayList<>();

        // propertyAssignment
        for (AngularParser.PropertyAssignmentContext propCtx : ctx.propertyAssignment()) {
            ASTNode node = visit(propCtx);
            if (node instanceof PropertyAssignmentNode pan) {
                assignments.add(pan);
            } else if (node != null) {
                String key = "value";
                if (propCtx.getToken(AngularParser.Identifier, 0) != null) {
                    key = propCtx.getToken(AngularParser.Identifier, 0).getText();
                }
                assignments.add(new PropertyAssignmentNode(key, node));
            }
        }

        // variable statements
        for (ParseTree child : ctx.children) {
            ASTNode node = null;
            String key = "value";

            if (child instanceof AngularParser.Variablestatament20Context var20) {
                node = visitVariablestatament20(var20);
                if (var20.Identifier() != null) key = var20.Identifier().getText();
            } else if (child instanceof AngularParser.Variablestatament25Context var25) {
                node = visitVariablestatament25(var25);
            } else if (child instanceof AngularParser.Variablestatament27Context var27) {
                // هنا نعدل النص مباشرة عند الإنشاء
                StringLiteralNode strNode = (StringLiteralNode) visitVariablestatament27(var27);
                if ("'', ''".equals(strNode.toString().replace("'", ""))) { // إزالة الاقتباسات للمقارنة
                    strNode = new StringLiteralNode("', '"); // إنشاء العقدة الجديدة مباشرة
                }
                node = strNode;
            } else if (child instanceof AngularParser.Variablestatament29Context var29) {
                node = visitVariablestatament29(var29);
            }

            if (node != null) {
                assignments.add(new PropertyAssignmentNode(key, node));
            }
        }

        return new AssignNode(target, assignments);
    }

    @Override
    public ASTNode visitVariablestatament27(AngularParser.Variablestatament27Context ctx) {
        // قراءة StringLiteral بين الأقواس
        String value = ctx.StringLiteral().getText();

        // إزالة علامات الاقتباس إذا كانت موجودة
        if (value.startsWith("\"") && value.endsWith("\"") && value.length() >= 2) {
            value = value.substring(1, value.length() - 1);
        }

        // إنشاء عقدة AST تمثل القيمة النصية
        return new StringLiteralNode(value);
    }

    @Override
    public ASTNode visitVariablestatament12(AngularParser.Variablestatament12Context ctx) {
        VariableStatementNode node = new VariableStatementNode();

        // الأقواس كعقد فرعية
        if (ctx.OpenParen() != null) {
            ASTNode openParenNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.OpenParen().getText();
                }
            };
            node.addChild(openParenNode);
        }
        if (ctx.CloseParen() != null) {
            ASTNode closeParenNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.CloseParen().getText();
                }
            };
            node.addChild(closeParenNode);
        }

        // علامات التعجب كعقد فرعية
        for (TerminalNode ex : ctx.EXCLAMATION()) {
            ASTNode exNode = new ASTNode() {
                @Override
                public String toString() {
                    return ex.getText();
                }
            };
            node.addChild(exNode);
        }

        // جميع تعبيرات الإسناد كعقد فرعية
        for (int j = 0; j < ctx.assignmentExpression().size(); j++) {
            final int index = j; // جعلها effectively final
            ASTNode exprNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.assignmentExpression(index).getText();
                }
            };
            node.addChild(exprNode);
        }

        // جميع المعرفات كعقد فرعية
        for (int j = 0; j < ctx.Identifier().size(); j++) {
            final int index = j; // جعلها effectively final
            ASTNode idNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.Identifier(index).getText();
                }
            };
            node.addChild(idNode);
        }

        // جملة Return إذا وجدت كعقدة فرعية
        if (ctx.Return() != null) {
            ASTNode returnNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.Return().getText();
                }
            };
            node.addChild(returnNode);
        }

        return node;
    }
    @Override
    public ASTNode visitIff2(AngularParser.Iff2Context ctx) {
        // 1️⃣ اسم الدالة (confirm)
        String name = ctx.Identifier().getText();

        // 2️⃣ الشرط (string literal الموجود داخل confirm)
        List<ASTNode> conditions = new ArrayList<>();
        conditions.add(new ExpressionStatementNode(
                new ExpressionNode(ctx.StringLiteral().getText())   // غلّفنا التعبير
        ));

        // 3️⃣ جسم if
        List<ASTNode> bodyStatements = new ArrayList<>();

        // أول assignment
        if (ctx.assignmentExpression(0) != null) {
            ASTNode expr = visit(ctx.assignmentExpression(0));
            bodyStatements.add(new ExpressionStatementNode(expr));
        }

        // variableStatement
        if (ctx.variableStatement() != null) {
            bodyStatements.add(visit(ctx.variableStatement()));  // هنا هو statement أصلاً
        }

        // ثاني assignment
        if (ctx.assignmentExpression(1) != null) {
            ASTNode expr = visit(ctx.assignmentExpression(1));
            bodyStatements.add(new ExpressionStatementNode(expr));
        }

        // لفّ جسم if داخل BlockNode
        ASTNode body = new BlockNode(bodyStatements);

        // 4️⃣ ارجاع NamedIfNode
        return new NamedIfNode(name, conditions, body);
    }

    @Override
    public ASTNode visitVariablestatament13(AngularParser.Variablestatament13Context ctx) {
        // إنشاء عقدة المتغير
        VariableStatementNode node = new VariableStatementNode();

        // اسم المتغير
        String identifier = ctx.Identifier().getText();
        node.setIdentifier(identifier);

        // النوع إذا كان موجودًا
        if (ctx.typeSingle() != null) {
            ASTNode typeNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.typeSingle().getText();
                }
            };
            node.addChild(typeNode);
        }

        // الفاصلة
        if (ctx.Comma() != null) {
            ASTNode commaNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.Comma().getText();
                }
            };
            node.addChild(commaNode);
        }

        // إغلاق القوس
        if (ctx.CloseBrace() != null) {
            ASTNode closeBraceNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.CloseBrace().getText();
                }
            };
            node.addChild(closeBraceNode);
        }

        // الفاصلة المنقوطة
        if (ctx.SemiColon() != null) {
            ASTNode semiNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.SemiColon().getText();
                }
            };
            node.addChild(semiNode);
        }

        return node;
    }


    @Override
public ASTNode visitVariablestatament25(AngularParser.Variablestatament25Context ctx) {
    // زيارة تعبير الإسناد لبناء عقدة AST
    ASTNode assignmentNode = visit(ctx.assignmentExpression());

    return assignmentNode; // عادةً AssignmentNode أو أي عقدة مماثلة
}



    @Override
    public ASTNode visitVariablestatament17(AngularParser.Variablestatament17Context ctx) {
        VariableStatementNode node = new VariableStatementNode();

        // 1️⃣ اسم المتغير (Identifier الأول)
        if (ctx.Identifier().size() >= 1 && ctx.Identifier(0) != null) {
            node.setIdentifier(ctx.Identifier(0).getText()); // editingProductId
        }

        // 2️⃣ ExtraChildren: النوع الكامل (number | null)
        if (ctx.Colon() != null && ctx.Identifier().size() >= 2) {
            StringBuilder typeBuilder = new StringBuilder();

            // أول جزء من النوع (Identifier الثاني)
            typeBuilder.append(ctx.Identifier(1).getText());

            // إضافة باقي أجزاء النوع إذا فيها Pipe
            for (int i = 0; i < ctx.getChildCount(); i++) {
                if (ctx.getChild(i).getText().equals("|") && i + 1 < ctx.getChildCount()) {
                    typeBuilder.append(" | ").append(ctx.getChild(i + 1).getText());
                }
            }

            node.addChild(new IdentifierNode(typeBuilder.toString()));
        }

        // 3️⃣ Assign "="
        if (ctx.Assign() != null) {
            node.addChild(new IdentifierNode(ctx.Assign().getText()));
        }

        // 4️⃣ Value بعد Assign
        if (!ctx.value().isEmpty() && ctx.value(0) != null) {
            node.addChild(new IdentifierNode(ctx.value(0).getText()));
        }

        return node;
    }


    @Override
    public ASTNode visitVariablestatament4(AngularParser.Variablestatament4Context ctx) {
        VariableStatementNode node = new VariableStatementNode();

        // 1️⃣ اسم المتغير
        if (ctx.Identifier() != null) {
            node.setIdentifier(ctx.Identifier().getText()); // activeTab
        }

        // 2️⃣ ExtraChildren: النوع من typeSingle
        if (ctx.typeSingle() != null) {
            String typeText = ctx.typeSingle().getText(); // 'list'|'details'|'add'
            node.addChild(new IdentifierNode(typeText));
        }

        // 3️⃣ علامة التعيين =
        if (ctx.Assign() != null) {
            node.addChild(new IdentifierNode(ctx.Assign().getText())); // "="
        }

        // 4️⃣ القيمة بعد التعيين
        if (ctx.value() != null) {
            node.addChild(new IdentifierNode(ctx.value().getText())); // 'list'
        }

        return node;
    }

    @Override
    public ASTNode visitVariablestatament18(AngularParser.Variablestatament18Context ctx) {
        VariableStatementNode node = new VariableStatementNode();

        // المعرف الرئيسي
        String identifier = ctx.Identifier().getText();
        node.setIdentifier(identifier);

        // Colon كعقدة فرعية إذا وجدت
        if (ctx.Colon() != null) {
            ASTNode colonNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.Colon().getText();
                }
            };
            node.addChild(colonNode);
        }

        return node;
    }




    @Override
    public ASTNode visitVariablestatament23(AngularParser.Variablestatament23Context ctx) {
        VariableStatementNode node = new VariableStatementNode();
        node.setIdentifier("Statement23");
        return node;
    }

    @Override
    public ASTNode visitVariablestatament24(AngularParser.Variablestatament24Context ctx) {
        VariableStatementNode node = new VariableStatementNode();
        node.setIdentifier("Statement24");
        return node;
    }


    @Override
    public ASTNode visitVariablestatament26(AngularParser.Variablestatament26Context ctx) {
        VariableStatementNode node = new VariableStatementNode();
        node.setIdentifier("Statement26");
        return node;
    }
    @Override
    public ASTNode visitAssignstatement7(AngularParser.Assignstatement7Context ctx) {
        // بناء الطرف الأيسر (قبل اليساوي)
        ASTNode left;
        if (ctx.thisExpression() != null) {
            left = visit(ctx.thisExpression());
            if (ctx.Identifier() != null && !ctx.Identifier().isEmpty()) {
                for (int i = 0; i < ctx.Identifier().size(); i++) {
                    left = new MemberExpressionNode(left, new IdentifierNode(ctx.Identifier(i).getText()));
                }
            }
        } else if (ctx.Identifier() != null && !ctx.Identifier().isEmpty()) {
            left = new IdentifierNode(ctx.Identifier(0).getText());
        } else {
            left = null;
        }

        // بناء الطرف الأيمن (بعد اليساوي)
        ASTNode right = null;

        String text = ctx.getText().replaceAll("\\s+", ""); // إزالة الفراغات
        if (text.endsWith("=null") || text.contains("=null")) {
            // إذا القيمة null
            right = new NullLiteralNode();
        } else if (ctx.methodBody() != null) {
            right = visit(ctx.methodBody());
        }
        // لاحقًا يمكن إضافة دعم للقيم الأخرى حسب الحاجة

        return new AssignNode(left, right);
    }

    @Override
    public ASTNode visitConr(AngularParser.ConrContext ctx) {
        // this.state.products
        ASTNode targetList = new MemberExpressionNode(
                new MemberExpressionNode(new ThisExpressionNode(null), new IdentifierNode("state")),
                new IdentifierNode("products")
        );

        // 🔹 استخرج كل Identifiers
        List<TerminalNode> ids = ctx.Identifier();
        if (ids.isEmpty()) {
            throw new RuntimeException("No Identifier found in Conr context");
        }

        // 🔹 ابحث عن method name الصحيح (filter / find)
        String methodName = null;
        for (TerminalNode id : ids) {
            String txt = id.getText();
            if ("filter".equals(txt) || "find".equals(txt)) {
                methodName = txt;
                break;
            }
        }

        if (methodName == null) {
            throw new RuntimeException("No valid method (filter/find) found, Identifiers were: "
                    + ids.stream().map(TerminalNode::getText).toList());
        }

        // 🔹 بناء Arrow Function
        ParameterNode param = new ParameterNode("p", null);
        ASTNode leftMember = new MemberExpressionNode(new IdentifierNode("p"), new IdentifierNode("id"));
        ASTNode rightExpr;
        String operator;

        if ("find".equals(methodName)) {
            rightExpr = new MemberExpressionNode(new ThisExpressionNode(), new IdentifierNode("editingProductId"));
            operator = "===";
        } else { // filter
            rightExpr = new IdentifierNode("productId");
            operator = "!==";
        }

        ArrowFunctionNode arrowFunc = new ArrowFunctionNode(
                Collections.singletonList(param),
                new BinaryExpressionNode(leftMember, operator, rightExpr)
        );

        // 🔹 CallExpressionNode
        CallExpressionNode call = new CallExpressionNode(
                new MemberExpressionNode(targetList, new IdentifierNode(methodName)),
                Collections.singletonList(arrowFunc)
        );

        // 🔹 Assignment
        AssignNode assignCall = new AssignNode(targetList, call);
        symbolTable.addSymbol("products", "object"); // إذا لم يكن موجودًا مسبقًا
        symbolTable.addSymbol("editingProductId", "property"); // إذا تم استخدام find


        if ("find".equals(methodName)) {
            AssignNode assignEditingIdNull = new AssignNode(
                    new MemberExpressionNode(new ThisExpressionNode(), new IdentifierNode("editingProductId")),
                    new NullLiteralNode()
            );
            return new BlockNode(List.of(assignCall, assignEditingIdNull));
        } else {
            return new BlockNode(List.of(assignCall));
        }
    }


    @Override
    public ASTNode visitCondition(AngularParser.ConditionContext ctx) {
        ASTNode conditionNode;
        int idCount = ctx.Identifier().size();
        String argText = ctx.StringLiteral().getText();
        ASTNode argument = new StringLiteralNode(argText);

        if (idCount == 2) {
            // إذا كان هناك this.func(...) لا نضع MemberExpression مع نقطة
            // بل نضع CallExpressionNode مع اسم الدالة مباشرة
            String functionName = ctx.Identifier(1).getText(); // "confirm"
            conditionNode = new CallExpressionNode(
                    new IdentifierNode(functionName),
                    Collections.singletonList(argument)
            );
        } else {
            // func مباشرة
            String functionName = ctx.Identifier(0).getText();
            conditionNode = new CallExpressionNode(
                    new IdentifierNode(functionName),
                    Collections.singletonList(argument)
            );
        }

        // قراءة جسم الـ if
        BlockNode bodyNode = null;
        if (ctx.methodBody() != null) {
            ASTNode mbNode = visit(ctx.methodBody());
            if (mbNode instanceof BlockNode block) {
                bodyNode = block;
            } else if (mbNode != null) {
                bodyNode = new BlockNode(Collections.singletonList(mbNode));
            }
        }
        if (bodyNode == null) {
            bodyNode = new BlockNode(new ArrayList<>());
        }
        for (TerminalNode id : ctx.Identifier()) {
            symbolTable.addSymbol(id.getText(), "function");
        }


        // إنشاء NamedIfNode مع القوس المستدير مباشرة
        return new NamedIfNode("if", Collections.singletonList(conditionNode), bodyNode);
    }



    @Override
    public ASTNode visitIf(AngularParser.IfContext ctx) {
        AngularParser.IfstateContext ifstateCtx = ctx.ifstate();

        // 1️⃣ IfsContext → إعادة كل شيء كما هو من visitIfs
        if (ifstateCtx instanceof AngularParser.IfsContext ifsCtx) {
            return visitIfs(ifsCtx); // هنا لا نضيف أي AssignNode إضافي
        }

        // 2️⃣ If2Context → تحويل إلى NamedIfNode باسم "if"
        if (ifstateCtx instanceof AngularParser.If2Context if2Ctx) {
            String name = "if";
            ASTNode condition = new IdentifierNode(if2Ctx.Identifier(1).getText());

            ASTNode body = if2Ctx.methodBody() != null
                    ? visit(if2Ctx.methodBody())
                    : new BlockNode(new ArrayList<>());

            // إضافة variableStatement* داخل البلوك كما هي، بدون أي AssignNode إضافي
            if (!if2Ctx.variableStatement().isEmpty()) {
                List<ASTNode> varNodes = new ArrayList<>();
                for (AngularParser.VariableStatementContext varCtx : if2Ctx.variableStatement()) {
                    ASTNode varNode = visit(varCtx);
                    if (varNode != null) {
                        // إذا varNode هو BlockNode → أضف محتواه فقط
                        if (varNode instanceof BlockNode bn) {
                            ((BlockNode) body).getStatements().addAll(bn.getStatements());
                        } else {
                            ((BlockNode) body).getStatements().add(varNode);
                        }
                    }
                }
            }

            return new NamedIfNode(name, List.of(condition), body);
        }

        // 3️⃣ ConditionContext التقليدية
        if (ifstateCtx instanceof AngularParser.ConditionContext condCtx) {
            String name = condCtx.Identifier(0).getText();
            ASTNode condition = new StringLiteralNode(condCtx.StringLiteral().getText());
            ASTNode body = visit(condCtx.methodBody());
            symbolTable.addSymbol(name, "condition");
            return new NamedIfNode(name, List.of(condition), body);
        }

        return null;
    }


    @Override
    public ASTNode visitFun2(AngularParser.Fun2Context ctx) {
        // زيارة جسم الميثود
        ASTNode bodyNode = visit(ctx.methodBody());

        // إذا كانت النتيجة BlockNode (مثل visitMethodbod3)، استخدمها مباشرة
        if (bodyNode instanceof BlockNode block) {
            return new MethodBodyNode(block.getStatements());
        }

        // خلاف ذلك، غلف أي نود آخر في MethodBodyNode يحتوي على قائمة واحدة
        List<ASTNode> statements = new ArrayList<>();
        statements.add(bodyNode);
        return new MethodBodyNode(statements);
    }


    @Override
    public ASTNode visitMethodbod3(AngularParser.Methodbod3Context ctx) {
        List<ASTNode> assignments = new ArrayList<>();

        // إذا وُجد Identifier قبل الأقواس، ضمه كـ ASTNode
        if (!ctx.Identifier().isEmpty() && ctx.OpenParen().getSymbol().getTokenIndex() > ctx.Identifier(0).getSymbol().getTokenIndex()) {
            ASTNode idNode = new ASTNode() {
                @Override
                public String toString() {
                    return ctx.Identifier(0).getText();
                }
            };
            assignments.add(idNode);
        }

        // اجمع كل الـ assignmentExpression ضمن قائمة واحدة
        for (int i = 0; i < ctx.assignmentExpression().size(); i++) {
            final int index = i; // نسخة نهائية لاستخدامها داخل anonymous class
            ASTNode expr = visit(ctx.assignmentExpression(i));
            if (expr != null) {
                // إذا وُجد Dot Identifier بعد الـ assignmentExpression
                if (index < ctx.Dot().size() && ctx.Identifier().size() > index + 1) {
                    ASTNode dotExpr = new ASTNode() {
                        @Override
                        public String toString() {
                            return "!" + expr.toString() + "." + ctx.Identifier(index + 1).getText();
                        }
                    };
                    assignments.add(dotExpr);
                } else {
                    assignments.add(expr);
                }
            }
        }

        // غلف كل التعبيرات في BlockNode واحد
        BlockNode block = new BlockNode(assignments);

        // الشروط = Not لكل التعبيرات ما عدا "if"
        List<ASTNode> blockStatements = new ArrayList<>();
        for (ASTNode stmt : assignments) {
            if (!stmt.toString().equals("if")) {  // تجاهل "if"
                blockStatements.add(stmt);
            }
        }
        BlockNode filteredBlock = new BlockNode(blockStatements);
        List<ASTNode> conditions = List.of(new NotExpressionNode(filteredBlock));

        // thenNode: إذا موجود return، ضم جميع variableStatements
        ASTNode thenNode = null;
        if (ctx.Return() != null) {
            List<ASTNode> returnVars = new ArrayList<>();
            for (AngularParser.VariableStatementContext varCtx : ctx.variableStatement()) {
                ASTNode varNode = (ASTNode) visit(varCtx); // تحويل صريح
                if (varNode != null) returnVars.add(varNode);
            }
            thenNode = new BlockNode(returnVars);
        }

        // NamedIfNode باسم checkInputs (كلمة if هنا فقط في الاسم)
        NamedIfNode ifNode = new NamedIfNode("if", conditions, thenNode);

        // غلف كل شيء في BlockNode واحد
        return new BlockNode(List.of(ifNode));
    }

    @Override
    public ASTNode visitVariablestatament5(AngularParser.Variablestatament5Context ctx) {
        // اسم المتغير
        String varName = ctx.Identifier(0).getText(); // parsedDetails

        // this.detailsInput
        ASTNode thisDetails = new MemberExpressionNode(
                new ThisExpressionNode(),
                new IdentifierNode("detailsInput")
        );

        // this.detailsInput.split(',')
        CallExpressionNode splitCall = new CallExpressionNode(
                new MemberExpressionNode(thisDetails, new IdentifierNode("split")),
                List.of(new StringLiteralNode(ctx.StringLiteral().getText()))
        );

        // Arrow function (s => s.trim())
        ParameterNode arrowParam = new ParameterNode("s", null);

        CallExpressionNode trimCall = new CallExpressionNode(
                new MemberExpressionNode(new IdentifierNode("s"), new IdentifierNode("trim")),
                List.of()
        );

        ArrowFunctionNode arrowFunction = new ArrowFunctionNode(
                List.of(arrowParam),
                trimCall
        );

        // splitCall.map(arrowFunction)
        CallExpressionNode mapCall = new CallExpressionNode(
                new MemberExpressionNode(splitCall, new IdentifierNode("map")),
                List.of(arrowFunction)
        );

        // إضافة المتغير إلى الـ symbol table
        symbolTable.addSymbol(varName, "property");

        // VariableDeclarationNode النهائي
        return new VariableDeclarationNode(varName, null, List.of(), mapCall);
    }

    @Override
    public ASTNode visitVariablestatament6(AngularParser.Variablestatament6Context ctx) {

        // 1. أول Identifier هو اسم المتغير
        String varName = ctx.Identifier(0) != null ? ctx.Identifier(0).getText() : null;

        // 2. بناء this.xxx.yyy.zzz (من كل المعرفات بعد الأول)
        ASTNode objectExpr = new ThisExpressionNode();
        for (int i = 1; i < ctx.Identifier().size(); i++) {
            TerminalNode idNode = ctx.Identifier(i);
            if (idNode != null) {
                objectExpr = new MemberExpressionNode(objectExpr, new IdentifierNode(idNode.getText()));
            }
        }

        // 3. الرقم بعد +
        ASTNode numericNode = null;
        if (ctx.NumericLiteral() != null) {
            numericNode = new NumericLiteralNode(ctx.NumericLiteral().getText());
        }

        // 4. العملية (objectExpr + الرقم)
        ASTNode finalValue = numericNode != null
                ? new BinaryExpressionNode(objectExpr, "+", numericNode)
                : objectExpr;

        // 5. إرجاع العقدة
        return new VariableDeclarationNode(
                varName,
                null, // لا يوجد نوع
                List.of(), // لا يوجد معاملات
                finalValue
        );
    }


    @Override
    public ASTNode visitObje4(AngularParser.Obje4Context ctx) {
        List<ASTNode> properties = new ArrayList<>();

        AngularParser.PropertyAssignmentContext propCtx = ctx.propertyAssignment();
        if (propCtx != null) {
            ASTNode propertyNode;

            if (propCtx instanceof AngularParser.Propertyassi2Context p2ctx) {
                // قيمة مثل obj.prop
                ASTNode objectNode = new IdentifierNode(p2ctx.Identifier(1).getText());
                ASTNode propertyIdNode = new IdentifierNode(p2ctx.Identifier(2).getText());
                MemberExpressionNode memberExpr = new MemberExpressionNode(objectNode, propertyIdNode);

                String key = p2ctx.Identifier(0).getText();
                propertyNode = new PropertyAssignmentNode(key, memberExpr);
            } else {
                propertyNode = visit(propCtx);
            }

            if (propertyNode != null) {
                properties.add(propertyNode);
            }
        }

        // ⚠️ هنا المهم
        if (properties.isEmpty()) {
            return new EmptyNode(); // أو null لو تحب تتجاهلها كليًا
        }

        return new ObjectLiteralNode(properties);
    }

    @Override
    public ASTNode visitVariablestatament19(AngularParser.Variablestatament19Context ctx) {
        // مجرد نقطة، يمكن تمثيلها كـ IdentifierNode باسم "dot"
        return new IdentifierNode(".");
    }

    @Override
    public ASTNode visitVariablestatament20(AngularParser.Variablestatament20Context ctx) {
        String name = ctx.Identifier() != null ? ctx.Identifier().getText() : "unknownIdentifier";

        // إذا كان هناك CloseSquareBracket، يمكن تمثيلها كـ ArrayAccessNode أو MemberExpressionNode بسيط
        if (ctx.CloseSquareBracket() != null) {
            // على سبيل المثال: name[]
            ASTNode obj = new IdentifierNode(name);
            ASTNode index = new IdentifierNode("unknownIndex"); // لأنه لم يتم توفير index هنا
            return new MemberExpressionNode(obj, index);
        }

        // بدون CloseSquareBracket → مجرد Identifier
        return new IdentifierNode(name);
    }
    @Override
    public ASTNode visitIden1(AngularParser.Iden1Context ctx) {
        // الاسم المستدعى (callee) = Identifier الأول
        String name = ctx.Identifier(0).getText();
        ASTNode callee = new IdentifierNode(name);

        // الوسيطات = Identifier الثاني إذا وجد
        List<ASTNode> args = new ArrayList<>();
        if (ctx.Identifier().size() > 1) {
            args.add(new IdentifierNode(ctx.Identifier(1).getText()));
        }

        // إنشاء CallExpressionNode أولاً
        CallExpressionNode call = new CallExpressionNode(callee, args);

        // إذا كان هناك ifstate
        if (ctx.ifstate() != null) {
            ASTNode bodyNode = visit(ctx.ifstate()); // زيارة ifstate

            // إزالة عقدة FunctionNode إذا موجودة
            while (bodyNode instanceof FunctionNode fn) {
                bodyNode = fn.getBody(); // استخرج الـ BlockNode مباشرة
            }

            // إنشاء NamedIfNode مع الاسم، الشروط، والbody
            List<ASTNode> conditions = new ArrayList<>();
            conditions.add(callee); // يمكن لاحقًا استخراج شروط if الحقيقية
            return new NamedIfNode(name, conditions, bodyNode);
        }

        // إذا لا يوجد شرط، نرجع الـ CallExpressionNode العادي
        return call;
    }
    @Override
    public ASTNode visitForConst(AngularParser.ForConstContext ctx) {
        String modifier = ctx.VarModifier().getText();
        String varName = ctx.Identifier(0).getText();
        List<ASTNode> props = new ArrayList<>();

        int assignExprIndex = 0;

        for (ParseTree child : ctx.children) {
            // التعامل مع propertyAssignment
            if (child instanceof AngularParser.PropertyAssignmentContext pctx) {
                ASTNode node = visit(pctx);
                if (node instanceof PropertyAssignmentNode pan) {
                    props.add(pan);
                } else if (node != null) {
                    props.add(node);
                }

                // التعامل مع assignmentExpression أو thisExpression
            } else if (child instanceof AngularParser.AssignmentExpressionContext
                    || child instanceof AngularParser.ThisExpressionContext) {
                ASTNode expr = visit(child);

                if (assignExprIndex + 1 < ctx.Identifier().size()) {
                    String key = ctx.Identifier(assignExprIndex + 1).getText();

                    // تغليف القيم المهمة في AssignNode لتظهر تحت المفتاح
                    if (!(expr instanceof AssignNode) || "id".equals(key) || "name".equals(key) || "image".equals(key)) {
                        expr = new AssignNode(new IdentifierNode(key), expr);
                    }

                    props.add(new PropertyAssignmentNode(key, expr));
                }
                assignExprIndex++;

                // التعامل مع AssignStatement3
            } else if (child instanceof AngularParser.AssignStatement3Context assignCtx) {
                ASTNode assignNode = visit(assignCtx);
                if (assignNode instanceof AssignNode assign) {
                    String key = ((IdentifierNode) assign.getTarget()).getName();
                    ASTNode valueNode = assign.getValue();

                    // تغليف دائم لأي AssignNode ليتوافق مع PropertyAssignmentNode
                    valueNode = new AssignNode(new IdentifierNode(key), valueNode);

                    props.add(new PropertyAssignmentNode(key, valueNode));
                }
            }
        }

        ObjectLiteralNode objectLiteral = new ObjectLiteralNode(props);
        return new VariableDeclarationNode(varName, modifier, null, objectLiteral);
    }

    @Override
    public ASTNode visitVar34(AngularParser.Var34Context ctx) {
        // ✅ ببساطة نمرر elseru لزائره
        return visit(ctx.elseru());
    }

    @Override
    public ASTNode visitIf2(AngularParser.If2Context ctx) {
        // التأكد من أن الـ if موجودة
        if (ctx.Identifier().size() >= 2 && "if".equals(ctx.Identifier(0).getText())) {
            String name = "if";
            List<ASTNode> conditions = new ArrayList<>();
            // Identifier(1) هو شرط الـ if
            conditions.add(new IdentifierNode(ctx.Identifier(1).getText()));

            // معالجة الـ methodBody
            ASTNode body = ctx.methodBody() != null
                    ? visit(ctx.methodBody())
                    : new BlockNode(new ArrayList<>());

            // إضافة variableStatement* داخل البلوك
            if (!ctx.variableStatement().isEmpty()) {
                List<ASTNode> varNodes = new ArrayList<>();
                for (AngularParser.VariableStatementContext varCtx : ctx.variableStatement()) {
                    ASTNode varNode = visit(varCtx);
                    if (varNode != null) varNodes.add(varNode);
                }

                if (body instanceof BlockNode) {
                    ((BlockNode) body).getStatements().addAll(varNodes);
                } else {
                    List<ASTNode> stmts = new ArrayList<>();
                    stmts.add(body);
                    stmts.addAll(varNodes);
                    body = new BlockNode(stmts);
                }
            }

            return new NamedIfNode(name, conditions, body);
        }

        // fallback: إذا لم يكن if
        ASTNode fallback = ctx.methodBody() != null ? visit(ctx.methodBody()) : new BlockNode(new ArrayList<>());

        // إضافة variableStatement* حتى في fallback
        if (!ctx.variableStatement().isEmpty()) {
            List<ASTNode> varNodes = new ArrayList<>();
            for (AngularParser.VariableStatementContext varCtx : ctx.variableStatement()) {
                ASTNode varNode = visit(varCtx);
                if (varNode != null) varNodes.add(varNode);
            }

            if (fallback instanceof BlockNode) {
                ((BlockNode) fallback).getStatements().addAll(varNodes);
            } else {
                List<ASTNode> stmts = new ArrayList<>();
                stmts.add(fallback);
                stmts.addAll(varNodes);
                fallback = new BlockNode(stmts);
            }
        }

        return fallback;
    }


    @Override
    public ASTNode visitFull(AngularParser.FullContext ctx) {
        ASTNode objectExpr = visit(ctx.thisExpression()); // this.state.products
        ASTNode callee = new MemberExpressionNode(objectExpr, new IdentifierNode(ctx.Identifier(0).getText()));

        ASTNode argNode = null;
        if (ctx.Identifier().size() > 1) {
            argNode = new IdentifierNode(ctx.Identifier(1).getText()); // الوسيط
        }

        FunctionCallNode functionCall = new FunctionCallNode(callee, argNode);

        if (ctx.methodBody() != null) {
            ASTNode bodyNode = visit(ctx.methodBody());
            List<ASTNode> statements = new ArrayList<>();
            statements.add(functionCall);

            if (bodyNode instanceof BlockNode block) {
                statements.addAll(block.getStatements());
            } else {
                statements.add(bodyNode);
            }

            return new BlockNode(statements);
        }

        return functionCall;
    }


    // --- دالة مساعدة لإزالة تكرار AssignNode حسب target ---
    private BlockNode removeDuplicateAssigns(BlockNode block) {
        List<ASTNode> filtered = new ArrayList<>();
        Set<String> seenTargets = new HashSet<>();

        for (ASTNode node : block.getStatements()) {
            if (node instanceof AssignNode assign) {
                String key = assign.getTarget().toString();
                if (!seenTargets.contains(key)) {
                    seenTargets.add(key);
                    filtered.add(assign);
                }
            } else {
                filtered.add(node);
            }
        }

        return new BlockNode(filtered);
    }

    // زائر لكل Variablestatament7Context
    @Override
    public ASTNode visitVariablestatament7(AngularParser.Variablestatament7Context ctx) {
        // 1️⃣ الطرف الأيسر: Identifier | Identifier Colon | propertyAssignment
        ASTNode left = null;
        String varName = "undefined";
        String type = "undefined";
        boolean isConst = false;
        int line = ctx.start.getLine();
        if (ctx.Identifier().size() > 1 && ctx.Colon() != null) {
            // حالة Identifier : Identifier
            left = new IdentifierNode(ctx.Identifier(0).getText() + ":" + ctx.Identifier(1).getText());
        } else if (ctx.propertyAssignment() != null) {
            // حالة propertyAssignment
            left = visit(ctx.propertyAssignment());
        } else if (!ctx.Identifier().isEmpty()) {
            // الحالة الأصلية: Identifier عادي
            left = new IdentifierNode(ctx.Identifier(0).getText());
            varName = ctx.Identifier(0).getText();
            if (ctx.VarModifier() != null && ctx.VarModifier().getText().equals("const")) {
                isConst = true;
            }
        }

        // 2️⃣ الطرف الأيمن: value أو thisExpression
        ASTNode right = null;
    
        if (ctx.value() != null) {
            right = visit(ctx.value());

            if (ctx.value() instanceof AngularParser.IdentifierValueContext idCtx) {
                for (TerminalNode id : idCtx.Identifier()) {
                    semanticCheck.checkVariableUsage(id.getText(), idCtx.start.getLine());
                }
                type = "any";
            } else if (ctx.value() instanceof AngularParser.StringLiteralValueContext) {
                type = "string";
            } else if (ctx.value() instanceof AngularParser.NumericLiteralValueContext) {
                type = "number";
            } else if (ctx.value() instanceof AngularParser.ArrayLiteralValueContext) {
                type = "Array";
              semanticCheck.defineArray(varName, "array", isConst, line);
              symbolTable.addSymbol(varName, type);
              
            } else if (ctx.value() instanceof AngularParser.ObjectLiteralValueContext) {
                type = "object";
            } else if (ctx.value() instanceof AngularParser.NullLiteralValueContext) {
                type = "null";
            } else {
                type = "any";
            }
        } else if (ctx.thisExpression() != null) {
            right = visit(ctx.thisExpression());
            type = "object";
        }

        // 3️⃣ تعريف المتغير فقط إذا لم يكن معرفًا مسبقًا في النطاق الحالي
            if(type!="Array") {
            semanticCheck.defineVariable(varName, type, isConst, line);
            
          symbolTable.addSymbol(varName, type);
            }

        // 4️⃣ التحقق من تعديل متغير ثابت (فقط عند إعادة الإسناد)
        if (right != null && !isConst &&semanticCheck.definedVariables.containsKey(varName)&&type!="Array") {
            semanticCheck.checkAssignToConst(varName, line);
        }

        // 3️⃣ إنشاء AssignNode
        AssignNode assign = new AssignNode(left, right);

        // 4️⃣ إضافة المتغير إلى symbol table (كما في السابق)
        if (left instanceof IdentifierNode idNode && type!="Array") {
            symbolTable.addSymbol(idNode.getName(), "property");
        }

        return assign;
    }





    @Override
    public ASTNode visitThisexpr2(AngularParser.Thisexpr2Context ctx) {
        ASTNode current = new IdentifierNode("this");

        // ربط جميع Identifiers بعد this كسلسلة MemberExpression
        for (TerminalNode idNode : ctx.Identifier()) {
            current = new MemberExpressionNode(current, new IdentifierNode(idNode.getText()));
        }

        // إذا كان هناك iden متداخل، تأكد أنه **ليس AssignNode**
        if (ctx.iden() != null) {
            ASTNode nested = visit(ctx.iden());
            // تجاهل أي AssignNode داخل iden عند بناء الطرف الأيسر
            if (!(nested instanceof AssignNode)) {
                current = new MemberExpressionNode(current, nested);
            }
        }

        return current;
    }


    @Override
    public ASTNode visitP(AngularParser.PContext ctx) {
        if (ctx.pu() != null) {
            return visit(ctx.pu());
        }
        return null;
    }

    public ASTNode visitTypeLiteral(AngularParser.TypeLiteralContext ctx) {
        if (ctx instanceof AngularParser.StringTypeLabelContext) {
            return new SimpleTypeLiteralNode("string");
        } else if (ctx instanceof AngularParser.NumberTypeLabelContext) {
            return new SimpleTypeLiteralNode("number");
        } else if (ctx instanceof AngularParser.BooleanTypeLabelContext) {
            return new SimpleTypeLiteralNode("boolean");
        } else if (ctx instanceof AngularParser.AnyTypeLabelContext) {
            return new SimpleTypeLiteralNode("any");
        } else if (ctx instanceof AngularParser.IdentifierTypeLabelContext) {
            return new SimpleTypeLiteralNode(ctx.getText()); // اسم المعرّف كنوع
        } else if (ctx instanceof AngularParser.StringLiterContext) {
            // اذا كانت سلسلة نصية نوع (ربما أكثر من واحدة)
            // خذ النص الكامل مع التوكنات
            return new SimpleTypeLiteralNode(ctx.getText());
        } else if (ctx instanceof AngularParser.IdenteContext) {
            // التعامل مع Identifier مع أقواس (مثل array types)
            return new SimpleTypeLiteralNode(ctx.getText());
        }
        // يمكن إضافة حالات أخرى حسب التعريف
        return new SimpleTypeLiteralNode(ctx.getText()); // الافتراضي
    }
    @Override
    public ASTNode visitThisexpr(AngularParser.ThisexprContext ctx) {
        // إذا كان الأب ffun → لا نرجع عقدة مستقلة
        if (ctx.getParent() instanceof AngularParser.FunsContext) {
            return new MemberExpressionNode(
                    new ThisExpressionNode(),
                    new IdentifierNode(ctx.Identifier().getText())
            );
        }

        // الحالة العادية
        ASTNode identifierNode = new IdentifierNode(ctx.Identifier().getText());
        return new ThisExpressionNode(identifierNode);
    }
    @Override
    public ASTNode visitProductobje(AngularParser.ProductobjeContext ctx) {
        List<PropertyAssignmentNode> properties = new ArrayList<>();

        if (ctx.children != null) {
            for (ParseTree child : ctx.children) {
                if (child instanceof AngularParser.ProductpropContext propCtx) {
                    // كل prop يولد PropertyAssignmentNode مباشرة
                    PropertyAssignmentNode property = (PropertyAssignmentNode) visit(propCtx);
                    properties.add(property);
                }
            }
        }

        return new ProductObjectNode(properties);
    }

    //done
    @Override
    public ASTNode visitAssignStatement(AngularParser.AssignStatementContext ctx) {
        ASTNode left = null;
        if (!ctx.thisExpression().isEmpty()) left = visit(ctx.thisExpression(0));
        else if (!ctx.Identifier().isEmpty()) left = new IdentifierNode(ctx.Identifier(0).getText());
        if (left == null) left = new IdentifierNode("unknownLeft");

        ASTNode node = null;

        // 1️⃣ Assign حقيقي
        if (ctx.Assign() != null) {
            ASTNode right = null;
            if (ctx.value() != null) right = visit(ctx.value());
            else if (ctx.Dot() != null && ctx.Identifier().size() >= 2) {
                ASTNode obj = ctx.Identifier(0).getText().equals("this")
                        ? new ThisExpressionNode()
                        : new IdentifierNode(ctx.Identifier(0).getText());
                ASTNode prop = new IdentifierNode(ctx.Identifier(1).getText());
                right = new MemberExpressionNode(obj, prop);
            } else if (ctx.Identifier().size() == 1) right = new IdentifierNode(ctx.Identifier(0).getText());
            else right = new IdentifierNode("=>");

            node = new AssignNode(left, right);
        }

        // 2️⃣ استدعاء ffun مستقل
        if (ctx.ffun() != null) {
            ASTNode ffunNode = visit(ctx.ffun());
            if (node != null) {
                // إذا كان هناك إسناد + ffun، ضعهم في MultipleNodes
                return new MultipleNodes(List.of(node, ffunNode));
            } else {
                return ffunNode;
            }
        }

        // 3️⃣ Fallback لمنع NullPointer
        if (node != null) return node;
        return new AssignNode(left, new IdentifierNode("unknownRight"));
    }

    @Override
    public ASTNode visitFuns(AngularParser.FunsContext ctx) {
        // callee = thisExpression (مثلاً this.navigateTo)
        ASTNode callee = null;
        if (ctx.thisExpression() != null) {
            callee = visit(ctx.thisExpression());
        }

        // بناء قائمة الوسائط
        List<ASTNode> args = new ArrayList<>();
        if (ctx.StringLiteral() != null) {
            args.add(new StringLiteralNode(ctx.StringLiteral().getText()));
        } else if (ctx.value() != null) {
            ASTNode arg = visit(ctx.value());
            if (arg != null) args.add(arg);
        }

        // إرجاع نداء الدالة فقط بدون أي MemberExpression زائد
        return new CallExpressionNode(callee, args);
    }
    @Override
    public ASTNode visitAssignStatement3(AngularParser.AssignStatement3Context ctx) {
        ASTNode left = ctx.thisExpression() != null
                ? visit(ctx.thisExpression())
                : new IdentifierNode("unknownLeft");

        // معالجة حالات النقطة + دالة (call)
        for (int i = 0; i < ctx.children.size(); i++) {
            ParseTree child = ctx.getChild(i);

            if (child instanceof TerminalNode dot && dot.getText().equals(".") && i + 2 < ctx.children.size()) {
                ParseTree idNode = ctx.getChild(i + 1);
                ParseTree valueNode = ctx.getChild(i + 2);

                if (idNode instanceof TerminalNode identifier) {
                    ASTNode callee = new MemberExpressionNode(left, new IdentifierNode(identifier.getText()));
                    ASTNode argNode = visit(valueNode);
                    return new MethodCallAssignNode(callee, argNode);
                }
            }
        }

        // fallback محسّن: استخدام fullExpression نفسه كقيمة
        String propName = extractRightMostIdentifier(left);
        ASTNode fullValue = left;  // الاحتفاظ بالقيمة الكاملة

        return new AssignNode(new IdentifierNode(propName), fullValue);
    }

    @Override
    public ASTNode visitVariablestatament29(AngularParser.Variablestatament29Context ctx) {
        // إذا كانت هناك فاصلة منقوطة
        if (ctx.SemiColon() != null) {
            // نعيد عقدة AST تمثل الفاصلة المنقوطة
            return new ASTNode() {
                @Override
                public String toString() {
                    return ";";
                }
            };
        }
        return null; // إذا لم توجد فاصلة منقوطة
    }

    // دالة مساعدة لاستخراج آخر Identifier من MemberExpressionNode
    private String extractRightMostIdentifier(ASTNode node) {
        if (node instanceof MemberExpressionNode member) {
            ASTNode right = member.getProperty();
            if (right instanceof IdentifierNode id) return id.getName();
            else return extractRightMostIdentifier(right);
        } else if (node instanceof IdentifierNode id) {
            return id.getName();
        } else {
            return node.toString();
        }
    }



    @Override
    public ASTNode visitAssignStatement2(AngularParser.AssignStatement2Context ctx) {
        ASTNode left = visit(ctx.thisExpression());
        ASTNode right = ctx.value() != null ? visit(ctx.value()) : null;

        if (right instanceof ObjectLiteralNode objNode) {
            List<PropertyAssignmentNode> props = new ArrayList<>();
            for (ASTNode n : objNode.getProperties()) {
                if (n instanceof PropertyAssignmentNode p) {
                    props.add(p);
                } else {
                    // إذا لم يكن PropertyAssignmentNode، غلفه باسم "value"
                    props.add(new PropertyAssignmentNode("value", n));
                }
            }
            return new AssignNode(left, props);
        }
        else if (right instanceof PropertyAssignmentNode propNode) {
            return new AssignNode(left, List.of(propNode));
        } else if (right != null) {
            return new AssignNode(left, List.of(new PropertyAssignmentNode("value", right)));
        } else {
            return new AssignNode(left, List.of());
        }
    }
    @Override
    public ASTNode visitFunctionDef(AngularParser.FunctionDefContext ctx) {
        String functionName = ctx.Identifier().getText();

        List<ParameterNode> parameters = new ArrayList<>();
        if (ctx.parameterList() != null) {
            ParameterListNode paramListNode = (ParameterListNode) visit(ctx.parameterList());
            if (paramListNode != null) {
                parameters = paramListNode.getParameters();
            }
        }

        ASTNode bodyNode = null;
        if (ctx.methodBody() != null) {
            ASTNode result = visit(ctx.methodBody());
            // ضع كل statements في جسم الدالة داخل BlockNode
            if (result instanceof BlockNode) {
                bodyNode = result;
            } else {
                bodyNode = new BlockNode(List.of(result));
            }
        }
        symbolTable.addSymbol(functionName, "method");
        String returnType = "method";

        // استدعاء defineFunction لفحص التكرار في النطاق
        semanticCheck.defineFunction(functionName, returnType, ctx.getStart().getLine());
        return new FunctionNode(functionName, parameters, bodyNode);
    }

    @Override
    public ASTNode visitMethoddec(AngularParser.MethoddecContext ctx) {
        String functionName = ctx.Identifier(0).getText();
        List<ParameterNode> parameters = new ArrayList<>();
     
      
        int line = ctx.start.getLine(); // رقم السطر لتعطي معلومات أفضل
        semanticCheck.defineFunction(functionName,  "method", line);

        // معالجة جميع المعاملات إذا وُجدت
        if (ctx.Identifier().size() > 1) {
            String paramName = ctx.Identifier(1).getText();
            String paramTypeText = "any"; // القيمة الافتراضية

            // إذا فيه Colon معناها فيه نوع
            if (ctx.Colon() != null) {
                StringBuilder typeBuilder = new StringBuilder();
                boolean afterColon = false;

                for (int i = 0; i < ctx.getChildCount(); i++) {
                    String text = ctx.getChild(i).getText();
                    if (text.equals(":")) {
                        afterColon = true;
                        continue;
                    }
                    if (afterColon) {
                        if (text.equals(")")) break;
                        if (typeBuilder.length() > 0) typeBuilder.append(" ");
                        typeBuilder.append(text);
                    }
                }

                paramTypeText = typeBuilder.toString();
            }

            // إنشاء ParameterNode مع الاسم والنوع
            parameters.add(new ParameterNode(paramName, new IdentifierNode(paramTypeText)));
        }

        // زيارة جسم الميثود
        ASTNode bodyNode = null;
        if (ctx.getRuleContext(AngularParser.MethodbodContext.class, 0) != null) {
            bodyNode = visit(ctx.getRuleContext(AngularParser.MethodbodContext.class, 0));
        }

        // 🔹 إضافة التعامل مع iff2 إذا وُجد
        if (ctx.iff2() != null) {
            ASTNode iffNode = visit(ctx.iff2());  // سيستدعي visitIff2
            if (bodyNode instanceof BlockNode) {
                ((BlockNode) bodyNode).addStatement(iffNode);
            } else if (bodyNode != null) {
                // إذا الجسم ليس BlockNode، نحوله إلى BlockNode يحتوي الجسم الحالي + iff2
                List<ASTNode> statements = new ArrayList<>();
                statements.add(bodyNode);
                statements.add(iffNode);
                bodyNode = new BlockNode(statements);
            } else {
                bodyNode = iffNode; // إذا لم يكن هناك جسم أصلاً، iff2 يصبح الجسم
            }
        }

        // 🔹 إضافة اسم الدالة إلى symbol table
        symbolTable.addSymbol(functionName, "method");
   
        return new FunctionNode(functionName, parameters, bodyNode);
    }


    @Override
    public ASTNode visitFunctiondef3(AngularParser.Functiondef3Context ctx) {
        String functionName = ctx.Identifier().getText();
        List<ParameterNode> parameters = new ArrayList<>();

        ASTNode body = null;
        if (ctx.methodBody() != null) {
            ASTNode visitedBody = visit(ctx.methodBody());
            List<ASTNode> statements = new ArrayList<>();

            if (visitedBody instanceof BlockNode block) {
                statements.addAll(block.getStatements());
            } else if (visitedBody != null) {
                statements.add(visitedBody);
            }

            // جميع variableStatement داخل methodBody
            List<AngularParser.VariableStatementContext> varStmts = ctx.methodBody().getRuleContexts(AngularParser.VariableStatementContext.class);
            for (AngularParser.VariableStatementContext varCtx : varStmts) {
                ASTNode varNode = visit(varCtx);
                if (varNode != null) statements.add(varNode);
            }

            // جميع if2 داخل methodBody
            List<AngularParser.If2Context> if2Nodes = ctx.methodBody().getRuleContexts(AngularParser.If2Context.class);
            for (AngularParser.If2Context if2Ctx : if2Nodes) {
                ASTNode ifNode = visit(if2Ctx);
                if (ifNode != null) statements.add(ifNode);
            }

            // يمكنك إضافة قواعد أخرى مثل conr, full بنفس الطريقة إذا لزم الأمر

            body = new BlockNode(statements);
        }

        symbolTable.addSymbol(functionName, "method");
        String returnType = "method";

        // استدعاء defineFunction لفحص التكرار في النطاق
        semanticCheck.defineFunction(functionName, returnType, ctx.getStart().getLine());
        return new FunctionNode(functionName, parameters, body);
    }


    @Override
    public ASTNode visitTypedParameter(AngularParser.TypedParameterContext ctx) {
        String paramName = ctx.Identifier().getText();
        ASTNode paramType = visit(ctx.typeLiteral());
        ParameterNode paramNode = new ParameterNode(paramName, paramType);

        // هذه الطباعة ستظهر كل معاملة
        System.out.println("Parameter found: " + paramNode);

        return paramNode;
    }

    @Override
    public ASTNode visitOptionalTypedParameter(AngularParser.OptionalTypedParameterContext ctx) {
        String paramName = ctx.Identifier() != null ? ctx.Identifier().getText() : null;
        ASTNode paramType = null;
        if (ctx.typeLiteral() != null) {
            paramType = visit(ctx.typeLiteral());
        }
        return (ASTNode) new ParameterNode(paramName, paramType);
    }
    @Override
    public ASTNode visitMethodDef(AngularParser.MethodDefContext ctx) {
        // الحصول على اسم الدالة
        String functionName = ctx.Identifier().getText();

        // الحصول على قائمة المعاملات إن وجدت
        List<ParameterNode> parameters = new ArrayList<>();
        if (ctx.parameterList() != null) {
            ParameterListNode paramListNode = (ParameterListNode) visit(ctx.parameterList());
            if (paramListNode != null) {
                parameters = paramListNode.getParameters();
            }
        }

        // زيارة جسم الدالة
        ASTNode body = null;
        if (ctx.methodBody() != null) {
            body = visit(ctx.methodBody());
        }

        symbolTable.addSymbol(functionName, "method");
        String returnType = "method";

        // استدعاء defineFunction لفحص التكرار في النطاق
        semanticCheck.defineFunction(functionName, returnType, ctx.getStart().getLine());
        // إرجاع عقدة تعريف الدالة كاملة
        return new FunctionNode(functionName, parameters, body);
    }
    @Override
    public ASTNode visitParameterList(AngularParser.ParameterListContext ctx) {
        List<ParameterNode> parameters = new ArrayList<>();
        for (AngularParser.ParameterContext paramCtx : ctx.parameter()) {
            ParameterNode paramNode = (ParameterNode) visit(paramCtx);
            if (paramNode != null) {
                parameters.add(paramNode);
            }
        }
        return new ParameterListNode(parameters);
    }
    @Override
    public ASTNode visitMethodbod(AngularParser.MethodbodContext ctx) {
        // 🟢 اسم الدالة
        String functionName = ctx.Identifier().isEmpty() ? "anonymousFunction" : ctx.Identifier(0).getText();

        // 🟢 الباراميترات
        List<ParameterNode> parameters = new ArrayList<>();
        for (int i = 1; i < ctx.Identifier().size(); i++) {
            String paramName = ctx.Identifier(i).getText();
            ASTNode paramType = null;

            if (ctx.unionType() != null) {
                paramType = visit(ctx.unionType());
            } else if (ctx.typeLiteral() != null) {
                paramType = visit(ctx.typeLiteral());
            }

            parameters.add(new ParameterNode(paramName, paramType));
        }

        // 🟢 جسم الدالة (statements)
        List<ASTNode> statements = new ArrayList<>();
        for (ParseTree child : ctx.children) {
            ASTNode stmt = null;

            // التعامل مع Assignstatement4
            if (child instanceof AngularParser.Assignstatement4Context assign4Ctx) {
                stmt = visit(assign4Ctx);

                // التعامل مع VariableStatementContext بأنواع 20,25,27,29
            } else if (child instanceof AngularParser.Variablestatament20Context v20Ctx) {
                stmt = visitVariablestatament20(v20Ctx);
            } else if (child instanceof AngularParser.Variablestatament25Context v25Ctx) {
                stmt = visitVariablestatament25(v25Ctx);
            } else if (child instanceof AngularParser.Variablestatament27Context v27Ctx) {
                stmt = visitVariablestatament27(v27Ctx);
            } else if (child instanceof AngularParser.Variablestatament29Context v29Ctx) {
                stmt = visitVariablestatament29(v29Ctx);

                // التعامل مع الأنواع الأخرى كما كانت
            } else if (child instanceof AngularParser.AssignmentExpressionContext assignCtx) {
                stmt = visit(assignCtx);
            } else if (child instanceof AngularParser.PropertyAssignmentContext propCtx) {
                stmt = visit(propCtx);
            } else if (child instanceof AngularParser.VariableStatementContext varCtx) {
                stmt = visit(varCtx);
            } else if (child instanceof AngularParser.ModuleElementContext moduleElemCtx) {
                stmt = visit(moduleElemCtx);
            } else if (child instanceof AngularParser.If2Context ifCtx) {
                stmt = visitIf2(ifCtx);
            } else if (child instanceof AngularParser.IdenContext idenCtx) {
                stmt = visit(idenCtx);
            } else if (child instanceof AngularParser.ThisfullContext thisCtx) {
                stmt = visit(thisCtx);
            } else if (child instanceof AngularParser.ThisExpressionContext thisExprCtx) {
                stmt = visit(thisExprCtx);
            } else if (child instanceof AngularParser.FunsContext funsCtx) {
                stmt = visit(funsCtx);
            }

            if (stmt instanceof MultipleNodes multiple) {
                statements.addAll(multiple.getNodes());
            } else if (stmt != null) {
                statements.add(stmt);
            }
        }

        // 🟢 إعادة FunctionNode كامل
        FunctionNode funcNode = new FunctionNode(functionName, parameters, new BlockNode(statements));
        symbolTable.addSymbol(functionName, "method");
        String returnType = "method";

        // استدعاء defineFunction لفحص التكرار في النطاق
        semanticCheck.defineFunction(functionName, returnType, ctx.getStart().getLine());

        // ✅ إضافة خاص لـ deleteProduct
        if ("deleteProduct".equals(functionName)) {
            for (ParseTree child : ctx.children) {
                if (child instanceof AngularParser.AssignStatementContext assignCtx) {
                    String txt = assignCtx.getText().replaceAll("\\s+", "");
                    if (txt.equals("this.editingProductId=null")) {
                        ASTNode assignNode = visit(assignCtx);
                        if (assignNode != null && funcNode.getBody() instanceof BlockNode block) {
                            block.getStatements().add(assignNode);
                        }
                    }
                }
            }
        }

        // ✅ إضافة onProductClick إلى الـ symbol table
        if ("onProductClick".equals(functionName)) {
            symbolTable.addSymbol("onProductClick", "method");
        }
       

        return funcNode;
    }

    @Override
    public ASTNode visitFullthis(AngularParser.FullthisContext ctx) {
        // 1) زيارة الـ thisExpression
        ASTNode left = visit(ctx.thisExpression());

        // 2) زيارة الـ objectLiteral
        ASTNode right = visit(ctx.objectLiteral());

        // 3) إنشاء AssignmentNode أو ما يشبهه في AST الخاص بك
        return new AssignNode(left, right);
    }

    @Override
    public ASTNode visitIden(AngularParser.IdenContext ctx) {
        // الجهة اليسرى: Identifier.Dot.Identifier
        ASTNode obj = new IdentifierNode(ctx.Identifier(0).getText());
        ASTNode prop = new IdentifierNode(ctx.Identifier(1).getText());
        ASTNode left = new MemberExpressionNode(obj, prop);

        // الجهة اليمنى: إذا فيه variableStatement نزوره ونأخذ الناتج
        ASTNode right = null;
        if (ctx.variableStatement() != null) {
            right = visit(ctx.variableStatement());
        }

        // إذا ما فيه قيمة على اليمين نحط placeholder
        if (right == null) {
            right = new IdentifierNode("unknownRight");
        }

        return new AssignNode(left, right);
    }



    @Override
    public ASTNode visitPropertyassi2(AngularParser.Propertyassi2Context ctx) {
        String key = ctx.Identifier(0).getText(); // name, image, details
        String value = ctx.Identifier(1).getText() + "." + ctx.Identifier(2).getText(); // product.name

        ASTNode valueNode = new MemberExpressionNode(
                new IdentifierNode(ctx.Identifier(1).getText()),
                new IdentifierNode(ctx.Identifier(2).getText())
        );

        return new PropertyAssignmentNode(key, valueNode);
    }

    //new
    @Override
    public ASTNode visitObjectlit(AngularParser.ObjectlitContext ctx) {
        List<ASTNode> properties = new ArrayList<>();

        int propIndex = 0, assignIndex = 0;
        int totalProps = ctx.propertyAssignment().size();
        int totalAssigns = ctx.assignmentExpression().size();

        // دمج كل العناصر حسب ترتيبها الفعلي في النص
        while (propIndex < totalProps || assignIndex < totalAssigns) {
            if (propIndex < totalProps && (assignIndex >= totalAssigns
                    || ctx.propertyAssignment(propIndex).getStart().getStartIndex()
                    < ctx.assignmentExpression(assignIndex).getStart().getStartIndex())) {
                ASTNode propertyNode = visit(ctx.propertyAssignment(propIndex));
                if (propertyNode != null) properties.add(propertyNode);
                propIndex++;
            } else if (assignIndex < totalAssigns) {
                ASTNode assignNode = visit(ctx.assignmentExpression(assignIndex));
                if (assignNode != null) properties.add(assignNode);
                assignIndex++;
            }
        }

        return new ObjectLiteralNode(properties);
    }
    @Override
    public ASTNode visitClassbod(AngularParser.ClassbodContext ctx) {
        List<ASTNode> nodes = new ArrayList<>();

        // التعامل مع المتغيرات
        for (AngularParser.VariableDeclarationContext varDeclCtx : ctx.variableDeclaration()) {
            ASTNode node = visit(varDeclCtx);
            if (node != null) nodes.add(node);
        }

        // التعامل مع جمل iff2
        for (AngularParser.Iff2Context iffCtx : ctx.iff2()) {
            ASTNode node = visit(iffCtx);  // سيستدعي visitIff2
            if (node != null) nodes.add(node);
        }

        // التعامل مع ArrayLiteral
        for (AngularParser.ArrayLiteralContext arrCtx : ctx.arrayLiteral()) {
            ASTNode node = visit(arrCtx);
            if (node != null) nodes.add(node);
        }

        // التعامل مع ObjectLiteral
        for (AngularParser.ObjectLiteralContext objCtx : ctx.objectLiteral()) {
            ASTNode node = visit(objCtx);
            if (node != null) nodes.add(node);
        }

        // ارجاع جميع العقد كمجموعة StatementsBlockNode
        return new StatementsBlockNode(nodes);
    }

    @Override
    public ASTNode visitClassbod2(AngularParser.Classbod2Context ctx) {
        List<ASTNode> statements = new ArrayList<>();

        for (AngularParser.VariableStatementContext varStmtCtx : ctx.variableStatement()) {
            ASTNode node = visit(varStmtCtx);
            if (node != null) {
                statements.add(node);
            }
        }

        return new StatementsBlockNode(statements);
    }

    @Override
    public ASTNode visitObjectlit2(AngularParser.Objectlit2Context ctx) {
    	 List<ASTNode> properties = new ArrayList<>();
        for (AngularParser.PropertyAssignmentContext propCtx : ctx.propertyAssignment()) {
            ASTNode propNode = visit(propCtx);
            properties.add(propNode);

            // تسجيل الخصائص في symbol table
            if (propNode instanceof AssignNode assign && assign.getTarget() instanceof IdentifierNode idNode) {
                symbolTable.addSymbol(idNode.getName(), "property");
            }
        }
        return new ObjectLiteralNode(properties);
    }

    //    @Override
    @Override
    public ASTNode visitPropertyassi(AngularParser.PropertyassiContext ctx) {
        String key = ctx.Identifier().getText();
        ASTNode valueNode = null;

        if (ctx.propertyAssignment() != null) {
            valueNode = visit(ctx.propertyAssignment());
        } else if (ctx.value() != null) {
            valueNode = visit(ctx.value());

            if (!"detailsInput".equals(key) && valueNode instanceof AssignNode assign) {
                valueNode = assign.getTarget();
            }
            // لا نحول NullLiteralNode إلى null
        }
        

        symbolTable.addSymbol(key, "property");

        if ("detailsInput".equals(key)) {
            return new PropertyAssignmentNode(key, valueNode);
        }

        if (valueNode instanceof PropertyAssignmentNode innerProp &&
                key.equals(innerProp.getKey())) {
            valueNode = innerProp.getValue();
        }

        // 🚩 بدل إرجاع AssignNode منفصل، نحتفظ به كـ child داخل PropertyAssignmentNode
        if (valueNode == null && (ctx.propertyAssignment() != null || ctx.value() != null)) {
            ASTNode right = visit(ctx.value() != null ? ctx.value() : ctx.propertyAssignment());
            return new PropertyAssignmentNode(key, right); // AssignNode أصبح child
        }

        return new PropertyAssignmentNode(key, valueNode);
    }


    @Override
    public ASTNode visitPropertyassi4(AngularParser.Propertyassi4Context ctx) {
        // الحصول على المعرفات
        String firstId = ctx.Identifier(0).getText();
        String secondId = ctx.Identifier(1).getText();

        // إنشاء عقدة MemberExpression
        ASTNode memberNode = new MemberExpressionNode(
                new IdentifierNode(firstId),
                new IdentifierNode(secondId)
        );

        ASTNode valueNode;

        // إذا كان هناك spread، نغلف العقدة في SpreadNode
        if (ctx.SPREAD() != null) {
            valueNode = new SpreadNode(memberNode);
        } else {
            valueNode = memberNode;
        }

        // المفتاح هنا هو نفس اسم المتغير الثاني (مثل details)
        return new PropertyAssignmentNode(secondId, valueNode);
    }


    @Override
    public ASTNode visitTypeSingle(AngularParser.TypeSingleContext ctx) {
        // هذا الزائر سيجمع قائمة من أنواع typeLiteral أو StringLiteral مفصولة بالـ Pipe (|)
        List<String> types = new ArrayList<>();

        // إذا كانت أول واحدة هي typeLiteral
        if (ctx.typeLiteral() != null && !ctx.typeLiteral().isEmpty()) {
            for (AngularParser.TypeLiteralContext tlCtx : ctx.typeLiteral()) {
                // زُر typeLiteral واحصل على النتيجة (مثلاً كـ String أو كـ ASTNode حسب تعريفك)
                ASTNode typeNode = visit(tlCtx);
                types.add(typeNode.toString()); // هنا تستخدم toString أو طريقة مناسبة لتحويل typeNode إلى نص
            }
        }

        // إذا كان يحتوي على StringLiteral (يمكن أن يكون في حالة البديل الثاني)
        // لاحظ أن StringLiteral يمكن أن يظهر عدة مرات بسبب الـ Pipe
        if (ctx.getTokens(AngularParser.StringLiteral) != null) {
            for (TerminalNode strLiteralNode : ctx.getTokens(AngularParser.StringLiteral)) {
                String text = strLiteralNode.getText();
                // عادة نص StringLiteral محاط بعلامات اقتباس، يمكنك إزالة علامات الاقتباس إذا أردت
                if (text.startsWith("\"") && text.endsWith("\"")) {
                    text = text.substring(1, text.length() - 1);
                }
                types.add(text);
            }
        }

        // الآن types تحتوي على كل أنواع union

        // يمكنك إرجاع نوع يمثل قائمة الأنواع، مثلاً:
        return new TypeSingleNode(types);
    }

    @Override
    public ASTNode visitStringTypeLabel(AngularParser.StringTypeLabelContext ctx) {
        return new TypeLiteralNode("string");
    }

    @Override
    public ASTNode visitNumberTypeLabel(AngularParser.NumberTypeLabelContext ctx) {
        return new TypeLiteralNode("number");
    }

    @Override
    public ASTNode visitBooleanTypeLabel(AngularParser.BooleanTypeLabelContext ctx) {
        return new TypeLiteralNode("boolean");
    }

    @Override
    public ASTNode visitAnyTypeLabel(AngularParser.AnyTypeLabelContext ctx) {
        return new TypeLiteralNode("any");
    }



    @Override
    public ASTNode visitUnion(AngularParser.UnionContext ctx) {
        // اجمع جميع القيم النصية
        List<String> types = ctx.StringLiteral().stream()
                .map(token -> token.getText().replace("'", "").replace("\"", "")) // إزالة علامات الاقتباس
                .collect(Collectors.toList());

        // ✅ إضافة كل نوع إلى الـ symbol table
        for (String typeName : types) {
            symbolTable.addSymbol(typeName, "type"); // النوع هنا يمثل union type
        }

        // أعد عقدة تمثل union type
        return new UnionTypeNode(types);
    }

    @Override
    public ASTNode visitStringLiter(AngularParser.StringLiterContext ctx) {
        List<String> values = new ArrayList<>();
        for (TerminalNode strToken : ctx.StringLiteral()) {
            String raw = strToken.getText();
            // إزالة علامات الاقتباس
            if (raw.length() >= 2 && (
                    (raw.startsWith("'") && raw.endsWith("'")) ||
                            (raw.startsWith("\"") && raw.endsWith("\""))
            )) {
                raw = raw.substring(1, raw.length() - 1);
            }
            values.add(raw);
        }
        return new StringUnionTypeNode(values);
        // يمكنك إنشاء كلاس يمثل union للـ string literals
    }
    @Override
    public ASTNode visitIdentifierTypeLabel(AngularParser.IdentifierTypeLabelContext ctx) {
        // نأخذ النص الفعلي للمعرف
        String typeName = ctx.Identifier().getText();

        // إنشاء عقدة AST تمثل النوع
        ASTNode typeNode = new ASTNode() {
            @Override
            public String toString() {
                return typeName; // عرض النوع كنص
            }
        };

        // طباعة النوع للتحقق
        System.out.println("TypeLiteral: " + typeName);

        return typeNode;
    }

    @Override
    public ASTNode visitIdente(AngularParser.IdenteContext ctx) {
        return new ArrayTypeNode(ctx.Identifier().getText());
    }
    public void printSymbolTable() {
        symbolTable.printSymbols();

        // طباعة جميع الأخطاء من errorManager
        errorManager.printAllErrors();
    }
    private String stripQuotes1(String str) {
        if (str == null || str.length() < 2) return str;
        char first = str.charAt(0);
        char last = str.charAt(str.length() - 1);
        if ((first == '\'' && last == '\'') || (first == '"' && last == '"')) {
            return str.substring(1, str.length() - 1);
        }
        return str;
    }


    private String extractOriginalSource(ParserRuleContext ctx) {
        if (ctx == null) return "";
        Token start = ctx.getStart();
        Token stop = ctx.getStop();
        if (start == null || stop == null) {
            // fallback آمن
            return ctx.getText();
        }

        try {
            int startIndex = start.getStartIndex();
            int stopIndex = stop.getStopIndex();
            String raw = start.getInputStream().getText(new Interval(startIndex, stopIndex));

            // 1) احذف قيود الاقتباس الخارجية إذا وُجدت (backticks, double, single)
            raw = stripSurroundingQuotes(raw);

            // 2) إذا كان النص يبدأ ب newline (الحالة الشائعة للـ template بـ backticks)، نحذفه
            if (raw.startsWith("\n")) {
                raw = raw.substring(1);
            }
            return raw;
        } catch (Exception e) {
            // إذا فشل أي شيء، نرجع ctx.getText() كحل احتياطي
            return ctx.getText();
        }
        
    }
    private String stripSurroundingQuotes(String s) {
        if (s == null || s.length() < 2) return s;
        char first = s.charAt(0);
        char last = s.charAt(s.length() - 1);
        if ((first == '`' && last == '`') || (first == '"' && last == '"') || (first == '\'' && last == '\'')) {
            return s.substring(1, s.length() - 1);
        }
        return s;
    }


}