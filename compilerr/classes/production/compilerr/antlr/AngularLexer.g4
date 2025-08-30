lexer grammar AngularLexer;
@header {

}
// تعريف الكلمات المحجوزة (توجيهات Angular)
NgIfKeyword : '*ngIf'|'standalone';
NgForKeyword : '*ngFor';
NgIfElseKeyword : '*ngIfElse';
NgTemplate : 'ng-template';
NgForTrackByKeyword : '*ngForTrackBy';
Dot : '.';
This:'this';
GT: '>';
NgSub:'ngsubmit';

VarModifier
    : LetKeyword
    | Const
    | VAR;
StringLiteralWithColons
    : '\'' 'Point' [0-9]+ ':' ~['\r\n']* '\'';  // يسمح فقط بالنصوص مثل 'Point 1: ....'
// الكلمات المفتاحية الخاصة بالكلاس والمكونات
    CONST   : 'const';
    VAR     : 'var';

ClassKeyword : 'class';
LetKeyword : 'let';
OfKeyword : 'of';
AngularDirective : NgIfKeyword | NgForKeyword | '*ngClass' | '*ngModel' | '*ngSwitch'|'ngModel'
                 | '*ngSwitchCase' | '*ngSwitchDefault' | '*ngStyle' | NgIfElseKeyword
                 | NgForTrackByKeyword;

// الرموز الأساسية (HTMLTags)
HTMLTags : 'div' | 'p' | 'ul' | 'li' | 'h2' | 'img' | 'ng-container' | 'ng-content'
          | 'app-root' | 'app-product-list' | 'input' | 'button'|'textarea'
          | 'span' | 'form' | 'section' | 'article' | 'header' | 'footer';
Open:'<';
// فتح الوسم مع السمات
OpenTag : '<' HTMLTags ;
// غلق الوسم
Close:'>';
CloseTag :  '</' HTMLTags'>';
// الوسوم ذاتية الإغلاق
SelfClosingTag : '<' HTMLTags  '/>';
Closee:'/>';
OP:'</';
Q:'?';
// الأقواس والرموز
OpenParen : '(';
CloseParen : ')';
OpenBrace : '{';
CloseBrace : '}';
OpenSquareBracket : '[';
CloseSquareBracket : ']';

// الكلمات المفتاحية
Export : 'export';
Import : 'import';
Imports: 'imports';
From : 'from';
Return : 'return';
Const : 'const';
Function : 'function';
//VarModifier : 'var';  // لتعريف المتغيرات
BooleanLiteral : 'true' | 'false';
NullLiteral : 'null';  // إضافة تعريف 'null'
PLUS: '+';
SPREAD: '...';


// تعريفات مكون Angular
AT        : '@';
//Component : '@'Identifier;
Selector : 'selector';
Template : 'template';
Styles : 'styles';
AS : 'as' ;
// معرفات
Identifier : [a-zA-Z_][a-zA-Z0-9_]*;

// تعريف StringLiteral
Brackit:'`';
StringLiteral
    : '\'' (~['\\] | '\\' . )* '\''
//      | '`' (~[`\\] | '\\' . )* '`'// علامات تنصيص مفردة
    | '"' (~["\\] | '\\' . )* '"'
    | '\'' (~['\r\n'])* '\''// علامات تنصيص مزدوجة
    ;
// أرقام
NumericLiteral : [0-9]+;
Divide : '/';

// المشغلات
Assign : '='; // إشارة التعيين
Colon : ':'; // الفاصلة المنقوطة
SemiColon : ';';
Comma : ',';
Hash : '#';
EXCLAMATION: '!';
// تعريف الأنواع (String, Number, Boolean, Any)
StringType : 'string';
NumberType : 'number';
BooleanType : 'boolean';
AnyType : 'any';  // التعريف الخاص بـ any
Pipe:'|';


// السمات داخل HTML (Attribute)
Attribute : [a-zA-Z_][a-zA-Z0-9_-]*;  // تعريف عام لجميع السمات

// الفراغات والتعليقات
Whitespace : [ \t\r\n]+ -> skip;
Comment : '//' ~[\r\n]* -> skip;
BlockComment : '/*' .*? '*/' -> skip;
StateKeyword : 'state';
 UpdateKeyword : 'update';
 SelectorKeyword : 'select';
 RouterLinkKeyword : 'routerLink';
 RouterDot : 'router.';
 Navigate : 'navigate';
 AddProductKeyword : 'addProduct';
 UpdateProductKeyword : 'updateProduct';
 DeleteProductKeyword : 'deleteProduct';