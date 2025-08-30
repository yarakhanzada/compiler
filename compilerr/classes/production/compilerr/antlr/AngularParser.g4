parser grammar AngularParser;
@header {

}

// خيارات
options {
    tokenVocab = AngularLexer;  // تأكد من أنك تتصل بالـ lexer الصحيح
}

// الجملة الأساسية للبرنامج
program : moduleElement* EOF ;

// تعريف الجمل
moduleElement
    : functionStatement  #FUNCTIONSTAMT
    | componentStatement #COMPONENTSTAMT
    |importStatement    #IMPORTSTAMT
|full #FF
    | variableStatement  #VARIABLESTAMT
    | htmlElement        #HTMLELEM

    | classStatement     #CLASSSTAMT

    | angularDirective   #ANGULARDIREC
    | comment            #COMM
    | exportStatement    #EXPORTSTAMT
     | stateDeclaration       #STATEDEC
         | stateUpdate            #STATEUp
         | stateSelector          #STATESE
         | navigationDirective    #NAVIGATIONDIR
         | navigationCall         #NAVIGATIONCA
         | productAddStatement    #PRODUCTADDSTAT
         | productUpdateStatement #PRODUCTUPDA
         | productDeleteStatement #PRODUCTDELE
         |Comma                   #Comma
    ;
full:
thisExpression Dot Identifier OpenParen Identifier CloseParen methodBody?;
// جملة التصدير
exportStatement
    : Export (
        classBody
        | functionStatement
        | variableStatement
        | componentStatement
    );

// جملة الاستيراد
importStatement
    : Import OpenBrace importSpecifier (Comma importSpecifier)* CloseBrace From StringLiteral SemiColon  #ImportStmt
    | 'imports' ':' '[' importSpecifier (',' importSpecifier)* ']' #Importstmt2

   ;

// تعريف importSpecifier
importSpecifier
    : Identifier         #ImportIdentifier
    | StringLiteral      #ImportString
    ;

// جملة دالة
functionStatement
    :
Identefier OpenParen Colon Identefier CloseParen methodBody #funE

|    Identifier OpenParen CloseParen OpenBrace methodBody  CloseBrace? #Functiondef3

|methodBody #fun2
   | Function Identifier OpenParen parameterList? CloseParen methodBody #FunctionDef


      |P OpenParen Identifier Assign Close assignmentExpression Assign* assignmentExpression  #FunctionDef4
      |Identifier OpenParen StringLiteral ClodeParen #new
   ;

// جملة تعريف متغير
variableStatement
   :
    VarModifier Identifier Colon typeSingle Assign value SemiColon #Variablestatament1
     |elseru #Var34
     |pu  #P
     |push #PP
   |VarModifier Identifier Assign  OpenBrace( propertyAssignment) Comma((Identifier Colon|propertyAssignment) (thisExpression|assignmentExpression) Comma)* (propertyAssignment|Identifier Colon Identifier)? Comma CloseBrace SemiColon #ForConst


     |VarModifier Identifier Assign objectLiteral bodyiden objectLiteral #Likevar7
    | (Identifier Colon|propertyAssignment)? VarModifier?Identifier Assign value? thisExpression? Dot? SemiColon?CloseBrace? #Variablestatament7
    |(Identifier Colon)? Identifier Pipe (value Assign value?)? SemiColon #Variablestatament17
//    |propertyAssignment #varProp
|(VarModifier?Identifier Assign value? thisExpression? Dot? SemiColon?CloseBrace?)? ((thisExpression) Assign OpenBrace(propertyAssignment Comma)*)?   Identifier OpenParen HTMLTags Assign GT HTMLTags Dot Identifier EXCLAMATION? Assign* Identifier?thisExpression? CloseParen SemiColon #Conr

      |objectLiteral   #Variablestatament2
    |OpenBrace Identifier Dot VarModifier?Identifier Assign value? assignmentExpression? Dot? SemiColon?CloseBrace? Identifier #merge

     |ifstate #if

    | VarModifier Identifier Colon typeSingle SemiColon       #Variablestatament3         // تعريف فقط بدون قيمة
    | Identifier Colon typeSingle Assign value SemiColon #Variablestatament4
    | VarModifier Identifier Assign thisExpression Dot Identifier OpenParen StringLiteral CloseParen Dot Identifier OpenParen Identifier Assign GT Identifier Dot Identifier OpenParen CloseParen*SemiColon #Variablestatament5
    | VarModifier Identifier Assign thisExpression Dot Identifier Dot Identifier PLUS NumericLiteral? SemiColon #Variablestatament6
    | VarModifier Identifier SemiColon #Variablestatament8
    |VarModifier #Variablestatament9
    |Identifier?OpenParen EXCLAMATION assignmentExpression Dot Identifier  EXCLAMATION assignmentExpression Dot Identifier EXCLAMATION assignmentExpression CloseParen Return? #Variablestatament12
    | Identifier Colon typeSingle Comma CloseBrace SemiColon #Variablestatament13
   | Identifier SemiColon #Variablestatament14
//   | Identifier Dot Identifier Assign assignmentExpression Dot Identifier? SemiColon #Variablestatament15
    |Identifier Colon #Variablestatament18
    |Dot #Variablestatament19

     |Identifier CloseSquareBracket? #Variablestatament20
     |CloseBrace #Variablestatament21
     |CloseParen #Variablestatament22
    |Identifier Dot Identifier Assign assignmentExpression Dot Identifier SemiColon CloseBrace? #Variablestatament23
    |Identifier Colon Identifier #Variablestatament24
    |assignmentExpression     #Variablestatament25
    |assignmentExpression CloseBrace? #Variablestatament26
     |OpenParen StringLiteral CloseParen #Variablestatament27
//     |Identifier OpenParen CloseParen? #Variablestatament28
    |SemiColon #Variablestatament29
//    |Identifier OpenParen CloseParen #Variablestatament31



    ;

    bodyiden:
    propertyAssignment Comma propertyAssignment thisExpression Comma propertyAssignment thisExpression Comma propertyAssignment Comma CloseBrace #Bodiden;
//contentMeth
elseru:
Identifier OpenBrace variableStatement* moduleElement variableStatement* CloseBrace
;
ifstate:
    Identifier OpenParen Identifier CloseParen OpenBrace? methodBody? variableStatement* CloseBrace #if2
 |(Identifier  OpenParen)?Identifier OpenParen StringLiteral CloseParen methodBody#Condition


    |Identifier OpenParen   typeLiteral thisExpression EXCLAMATION Assign* NullLiteral CloseParen OpenBrace variableStatement* CloseBrace #Ifs
    ;
    ifbody:
     OpenBrace VarModifier?Identifier Assign value? assignmentExpression? Dot? SemiColon?CloseBrace?
     Identifier OpenParen HTMLTags Assign GT HTMLTags Dot Identifier EXCLAMATION? Assign* Identifier?assignmentExpression? CloseParen SemiColon #ifed;
pu:
Identifier OpenParen Identifier CloseParen ifstate
#iden1;


// نوع البيانات
typeLiteral
    :
   unionType                   #UnionTypeLabel
    |StringType     #StringTypeLabel
    | NumberType     #NumberTypeLabel
    | BooleanType    #BooleanTypeLabel
    | AnyType        #AnyTypeLabel
    | Identifier     #IdentifierTypeLabel
    |StringLiteral*  #StringLiter
        | Identifier OpenSquareBracket CloseSquareBracket #Idente
   ;
    unionType
        : StringLiteral (Pipe StringLiteral)+
        #Union
        ;
typeSingle
    : (typeLiteral | StringLiteral) (Pipe (typeLiteral | StringLiteral))* ;

// جسم الفئة
classBody
    : ClassKeyword Identifier OpenBrace (variableDeclaration |iff2| arrayLiteral | objectLiteral)* CloseBrace  #Classbod
     |(variableStatement )*  #Classbod2

   ;

// تعريف المتغيرات
variableDeclaration
    : Identifier
      (OpenParen parameterList OpenParen? CloseParen?CloseParen? Pipe* value CloseParen? assignmentExpression? Pipe* value CloseParen?
      | Colon typeLiteral
      | Assign value )|CloseBrace
      (Assign value | Null)? SemiColon?
    ;
    iff2:
    Identifier OpenParen parameterList OpenParen StringLiteral CloseParen CloseParen OpenBrace assignmentExpression variableStatement assignmentExpression CloseBrace
    ;

// تعريف القيمة
value
    : StringLiteral     #StringLiteralValue
    | NumericLiteral    #NumericLiteralValue
    | arrayLiteral      #ArrayLiteralValue
    | objectLiteral     #ObjectLiteralValue
    | detailsArray      #DetailsArrayValue
    | NullLiteral       #NullLiteralValue
    | Identifier Dot ? Identifier?       #IdentifierValue
    |  value AsKeyword typeLiteral    #Val

    ;

// تعريف المصفوفات
arrayLiteral
    : OpenSquareBracket (productItem (Comma productItem)*)? CloseSquareBracket #Arraylit
       | OpenSquareBracket (value (Comma value)*)? CloseSquareBracket #Arraylit2
     ;

// تعريف الكائنات
objectLiteral

   : OpenBrace (propertyAssignment | assignmentExpression) (Comma (propertyAssignment | assignmentExpression))* CloseBrace #Objectlit
     |propertyAssignment #obje4

    | OpenBrace (propertyAssignment | assignmentExpression*) (Comma (propertyAssignment | assignmentExpression))* (AS)? value*CloseBrace #Objectlit2
     |OpenBrace #Objectlit3
    ;
push:
Identifier OpenParen Identifier CloseParsen #Pushru;

// تعيين خصائص الكائن
propertyAssignment
    :Identifier Colon Identifier Dot Identifier #Propertyassi2
    |OpenSquareBracket SPREAD? Identifier Dot Identifier CloseSquareBracket? #Propertyassi4

    | OpenSquareBracket SPREAD?  CloseSquareBracket? #Propertyassi3
    | Identifier Colon (propertyAssignment|value)? #Propertyassi
;
ffun:
(thisExpression)OpenParen (StringLiteral|value) CloseParen SemiColon?
#Funs;
// تعبير تعيين (this.x = val)
assignmentExpression
      :(thisExpression) Assign OpenBrace(propertyAssignment Comma)*propertyAssignment?(variableStatement*)? #assignstatement4
    |(thisExpression) Assign Identifier Dot Identifier Dot methodBody #assignstatement7

    | (thisExpression) Assign (thisExpression|Identifier Dot Identifier|value)?SemiColon? (ffun)?variableStatement?  SemiColon? #assignStatement
      | (thisExpression)OpenParen value CloseParen SemiColon? #assignStatement2
      |(thisExpression) #assignStatement3
          ;

// الكائن المنتج
productObject
    : OpenBrace (productProperty (Comma productProperty)*)? CloseBrace #Productobje;

// خصائص المنتج
productProperty
    : (Identifier Colon value)? #Productprop;

// تفاصيل المنتجات
detailsArray
    : OpenSquareBracket (StringLiteral (Comma StringLiteral?)*)? CloseSquareBracket #Detailsarr;

detailsItem
    : StringLiteralWithColons #StringLiteralWithColonsItem
    | StringLiteral            #StringLiteralItem
    ;

// قائمة المعاملات
parameterList
    : (parameter (Comma parameter)*)? ;

parameter
    : Identifier Colon typeLiteral                          #TypedParameter
    | VarModifier? Identifier? Colon? typeLiteral           #OptionalTypedParameter
  ;
par:
Identefier Colon Identefier
#parMeth
;
thisfull:
thisExpression Assign objectLiteral
#Fullthis;
// جسم الدالة
methodBody
    : (Identifier OpenParen (Identifier Colon (Identifier|unionType|typeLiteral)?)? StringLiteral? (Pipe StringLiteral)* CloseParen)?
     CloseParen? OpenBrace ((thisfull (thisExpression|Identifier Dot Identifier|value)?SemiColon? ((thisExpression)OpenParen (StringLiteral|value) CloseParen SemiColon?)?variableStatement? elseru? SemiColon?)|assignmentExpression |(propertyAssignment? VarModifier?Identifier Assign value? thisExpression? Dot? SemiColon?CloseBrace?
)|iden)*
      CloseBrace
      #Methodbod

    |Identifier OpenParen (Identifier Colon (Identifier|unionType|typeLiteral)?)? StringLiteral? (Pipe StringLiteral)* CloseParen OpenBrace iff2 CloseBrace #methoddec
    | OpenBrace assignmentExpression CloseBrace #Methodbod2

    | Identifier? OpenParen EXCLAMATION assignmentExpression (Dot Identifier)?
      EXCLAMATION assignmentExpression (Dot Identifier)?
      EXCLAMATION assignmentExpression (Dot Identifier)?
      CloseParen (Return variableStatement*)?
      #Methodbod3


    ;
iden:Identifier Dot Identifier Assign variableStatement?;

// جملة التعليق
comment
    : Comment       #LineComment
    | BlockComment  #BlockCommentStatement;
button:
OpenTag OpenParen Identifier CloseParen Assign StringLiteral  OpenSquareBracket ClassKeyword Dot Identifier CloseSquareBracket Assign StringLiteral GT Identifier* CloseTag #Butt;
// عناصر HTML
htmlElement
    :
     classStatement  Assign StringLiteral GT Identifier* CloseTag   #NewP

    |OpenTag Close Identifier* CloseTag                                          #HTMLElementWithIds
| NgForKeyword Assign StringLiteral  OpenBrace* Identifier Closee CloseBrace* CloseTag #LI

    | OpenTag ClassKeyword Assign StringLiteral* Close pElement? CloseTag        #HTMLElementWithClass
    | OpenTag HTMLTags (htmlAttribute | angularDirective | bindingExpression)* CloseTag #HTMLElementComplex
    | SelfClosingTag                                                              #SelfClosingHTMLElement

    |  classStatement(Identifier*)? button*  htmlContent? CloseTag                                         #HTMLElementNormal

    | pElement                                                                    #PElementWrapper
    | ngTemplateDirective                                                         #NgTemplateWrapper
    |OpenTag ClassKeyword Assign StringLiteral Close   #Class2
    |OpenTag NgIfKeyword Assign StringLiteral ClassKeyword Assign StringLiteral GT #Ng
    |OpenTag GT Identifier* CloseTag #H2
    | OpenTag NgForKeyword Assign StringLiteral GT? bindingExpression CloseTag? (Assign StringLiteral ClassKeyword Assign StringLiteral Identifier Assign StringLiteral GT)? #NGfor
    |OpenTag OpenSquareBracket Identifier CloseSquareBracket Assign StringLiteral OpenSquareBracket Identifier CloseSquareBracket Assign StringLiteral Divide GT #Img
    |OpenTag OpenSquareBracket Identifier CloseSquareBracket Assign StringLiteral  OpenSquareBracket Identifier CloseSquareBracket Assign StringLiteral ClassKeyword Assign StringLiteral Closee  #Img2
    |CloseTag #CC
    |OpenTag OpenSquareBracket Identifier CloseSquareBracket Assign StringLiteral OpenSquareBracket Identifier CloseSquareBracket Assign StringLiteral Closee #NewIMG
 |OpenTag  Identifier Assign StringLiteral Identifier Assign StringLiteral OpenSquareBracket OpenParen AngularDirective CloseParen CloseSquareBracket Assign StringLiteral Identifier Assign StringLiteral Identifier Closee #INP2
|OpenTag Identifier Assign StringLiteral OpenSquareBracket OpenParen AngularDirective CloseParen CloseSquareBracket Assign StringLiteral Identifier Assign StringLiteral Identifier GT CloseTag #Textarea
    |OpenTag Identifier Assign StringLiteral GT OpenBrace* Identifier Q StringLiteral Colon StringLiteral CloseBrace* CloseTag #BUTBUT
    |OpenTag OpenParen Identifier CloseParen Assign StringLiteral(Hash Identifier Assign StringLiteral GT ) (GT Identifier CloseTag)? #IdetHtml
    |OpenTag OpenParen Identifier CloseParen Assign StringLiteral GT Identifier CloseTag #NewForEd
    |Open NgTemplate Hash Identifier GT #NGTEMpALo
    |OP NgTemplate GT #CloseeT
    |OpenTag GT OpenBrace* Identifier Q StringLiteral Colon StringLiteral CloseBrace* CloseTag #HEADD
    ;

pElement
    : OpenTag ClassKeyword Assign StringLiteral* Close Identifier? CloseTag #Pele;

// ng-template
ngTemplateDirective
    : OpenTag NgTemplate (Hash Identifier)? htmlContent CloseTag #NgtemplateDir;

// محتوى HTML
htmlContent
    : (htmlElement | bindingExpression  | comment | StringLiteral | TemplateLiteral)+ #HTMLCont;

// المكون
componentStatement
    : AT Identifier (OpenParen OpenBrace componentBody CloseBrace CloseParen)? #Componentmt
    | importsStatement #Componentmt2
        |templateStatement #Componentmt3
        |stylesStatement #Componentmt4

       ;

// imports داخل المكون
importsStatement
    : Identifier? 'imports'? Colon OpenSquareBracket importSpecifier (Comma importSpecifier)* (Comma)? CloseSquareBracket Comma #Importsmt;

// جسم المكون
componentBody
    : ( templateStatement
      | stylesStatement
      | importsStatement
      | htmlElement
      | angularDirective
      )* EOF                         #ComponentBodyRu

    | ( selectorStatement
      | standaloneStatement
      | importsStatement
      | variableStatement
      | templateStatement
      | stylesStatement
      | htmlElement
      | angularDirective
      )* EOF                         #ComponentBodyRu2
    ;

standaloneStatement
    : Standalone Colon BooleanLiteral Comma ;

// السمات داخل HTML
htmlAttribute
    : Attribute Assign StringLiteral       #HtmlAttrString
    | Attribute Assign BindingExpression   #HtmlAttrBinding;

// توجيهات Angular
angularDirective
    : ngIfElseDirective        #NgIfElsedir
    | ngForDirective           #NgFordir
    | angularDirectiveExpression #AngularDirExpr
    | ngForTrackByDirective    #NgForTrackBy;

// توجيه ngIf
ngIfElseDirective
    : NgIfKeyword BindingExpression (NgIfElseKeyword BindingExpression)? #NgIfEl
    |NgIfKeyword Colon BooleanLiteral Comma #NgIfEl2
    |importsStatement #Imp
    ;

// توجيه ngFor
ngForDirective
    : NgForKeyword BindingExpression #NgFo;

// الربط
bindingExpression
    : OpenBrace expression CloseBrace                 #BindingCurly
    | OpenSquareBracket expression CloseSquareBracket #BindingSquare
    | OpenParen expression CloseParen                 #BindingParen;
// التعبيرات
expression
    : Identifier         #ExprIdentifier
    | NumericLiteral     #ExprNumber
    | StringLiteral      #ExprString
    | BooleanLiteral     #ExprBoolean
    | arrayLiteral       #ExprArray
    | objectLiteral      #ExprObject
    | bindingExpression  #ExprBinding
    | thisExpression     #ExprThis
    ;

// جملة الكلاس
classStatement
    : ClassKeyword Identifier OpenBrace (classMember | propertyAssignment)* CloseBrace #Classstmt
    | OpenTag ClassKeyword Assign StringLiteral  GT #Classstmt2 ;

// أعضاء الكلاس
classMember
    : methodDefinition     #ClassMethod
    | propertyDefinition   #ClassProperty;

// دالة داخل كلاس
methodDefinition
    : Identifier OpenParen parameterList? CloseParen methodBody #MethodDef;

// خاصية داخل كلاس
propertyDefinition
    : Identifier typeLiteral? SemiColon                           #PropertyWithType
    | VarModifier? Identifier Assign? value? typeLiteral? SemiColon #PropertyWithOptional;

// سمات المكون
selectorStatement
    : Selector Colon StringLiteral Comma #Selectorstmt;

templateStatement
    : Template Colon Brackit htmlElement* Brackit   Comma                          #TemplateSimple
    | Template Colon StringLiteral templateContent Comma            #TemplateWithContent;
//   template1:
//     OpenTag classStatement(Identifier*)? button* htmlContent? CloseTag #MM
//     |OpenTag classStatement(Identifier*)? button* htmlContent? CloseTag #Norm
//      |OpenTag NgIfKeyword Assign StringLiteral ClassKeyword Assign StringLiteral GT #NNg
//           |OpenTag GT Identifier* CloseTag #HH2;

//template2:
// OpenTag classStatement(Identifier*)? button* htmlContent? CloseTag #Norm
// |OpenTag NgIfKeyword Assign StringLiteral ClassKeyword Assign StringLiteral GT #NNg
//      |OpenTag GT Identifier* CloseTag #HH2
//;

templateContent
    : (htmlElement | angularDirective | bindingExpression | comment | StringLiteral)+ #Templatecont;

stylesStatement
    : Styles Colon (Comma)? OpenSquareBracket (StringLiteral (Comma StringLiteral)*) CloseSquareBracket Comma? #Stylesstmt;

// توجيهات Angular تعبيرات
angularDirectiveExpression
    : NgForKeyword BindingExpression     #NgForExpr
    | NgIfKeyword BindingExpression      #NgIfExpr
    | NgSwitchKeyword BindingExpression  #NgSwitchExpr;

// ngForTrackBy
ngForTrackByDirective
    : NgForTrackByKeyword BindingExpression #NgForTrackByDir;

// مصفوفة منتجات
productsArray
    : OpenSquareBracket productItem (Comma productItem)* CloseSquareBracket #Productsarr
     |OpenSquareBracket productItem (Comma productItem)* CloseSquareBracket #Productsarr2;

// عنصر داخل المصفوفة
productItem
    : OpenBrace? productProperty (Comma productProperty)* CloseBrace? #Productit;

// this
thisExpression
    : iden? This Dot Identifier Dot Identifier #Thisexpr2
    | This Dot Identifier Dot functionStatement #newnewnewnew

    |This Dot Identifier #Thisexpr
    ;
    stateDeclaration
        : StateKeyword Identifier OpenBrace moduleElement* CloseBrace ;

    stateUpdate
        : UpdateKeyword Identifier OpenParen parameterList? CloseParen methodBody ;

    stateSelector
        : SelectorKeyword Identifier ;

    // التنقل
    navigationDirective
        : RouterLinkKeyword Assign StringLiteral ;

    navigationCall
        : RouterDot Navigate OpenParen parameterList? CloseParen SemiColon ;

    // إدارة المنتجات
    productAddStatement
        : AddProductKeyword productObject SemiColon ;

    productUpdateStatement
        : UpdateProductKeyword Identifier productObject SemiColon ;

    productDeleteStatement
        : DeleteProductKeyword Identifier SemiColon ;

