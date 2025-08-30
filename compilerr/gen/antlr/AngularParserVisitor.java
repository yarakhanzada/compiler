// Generated from C:/Users/LENOVO/Desktop/compilerrlana/compilerr/compilerr/src/antlr/AngularParser.g4 by ANTLR 4.13.2
package antlr;



import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link AngularParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AngularParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link AngularParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(AngularParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FUNCTIONSTAMT}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFUNCTIONSTAMT(AngularParser.FUNCTIONSTAMTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code COMPONENTSTAMT}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCOMPONENTSTAMT(AngularParser.COMPONENTSTAMTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IMPORTSTAMT}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIMPORTSTAMT(AngularParser.IMPORTSTAMTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FF}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFF(AngularParser.FFContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VARIABLESTAMT}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVARIABLESTAMT(AngularParser.VARIABLESTAMTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HTMLELEM}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHTMLELEM(AngularParser.HTMLELEMContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CLASSSTAMT}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCLASSSTAMT(AngularParser.CLASSSTAMTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ANGULARDIREC}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitANGULARDIREC(AngularParser.ANGULARDIRECContext ctx);
	/**
	 * Visit a parse tree produced by the {@code COMM}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCOMM(AngularParser.COMMContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EXPORTSTAMT}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEXPORTSTAMT(AngularParser.EXPORTSTAMTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code STATEDEC}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSTATEDEC(AngularParser.STATEDECContext ctx);
	/**
	 * Visit a parse tree produced by the {@code STATEUp}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSTATEUp(AngularParser.STATEUpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code STATESE}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSTATESE(AngularParser.STATESEContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NAVIGATIONDIR}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNAVIGATIONDIR(AngularParser.NAVIGATIONDIRContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NAVIGATIONCA}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNAVIGATIONCA(AngularParser.NAVIGATIONCAContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PRODUCTADDSTAT}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPRODUCTADDSTAT(AngularParser.PRODUCTADDSTATContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PRODUCTUPDA}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPRODUCTUPDA(AngularParser.PRODUCTUPDAContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PRODUCTDELE}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPRODUCTDELE(AngularParser.PRODUCTDELEContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Comma}
	 * labeled alternative in {@link AngularParser#moduleElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComma(AngularParser.CommaContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#full}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFull(AngularParser.FullContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#exportStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportStatement(AngularParser.ExportStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportStmt}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStmt(AngularParser.ImportStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Importstmt2}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportstmt2(AngularParser.Importstmt2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportIdentifier}
	 * labeled alternative in {@link AngularParser#importSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportIdentifier(AngularParser.ImportIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportString}
	 * labeled alternative in {@link AngularParser#importSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportString(AngularParser.ImportStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code funE}
	 * labeled alternative in {@link AngularParser#functionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunE(AngularParser.FunEContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Functiondef3}
	 * labeled alternative in {@link AngularParser#functionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctiondef3(AngularParser.Functiondef3Context ctx);
	/**
	 * Visit a parse tree produced by the {@code fun2}
	 * labeled alternative in {@link AngularParser#functionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFun2(AngularParser.Fun2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionDef}
	 * labeled alternative in {@link AngularParser#functionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDef(AngularParser.FunctionDefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionDef4}
	 * labeled alternative in {@link AngularParser#functionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDef4(AngularParser.FunctionDef4Context ctx);
	/**
	 * Visit a parse tree produced by the {@code new}
	 * labeled alternative in {@link AngularParser#functionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNew(AngularParser.NewContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament1}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament1(AngularParser.Variablestatament1Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Var34}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar34(AngularParser.Var34Context ctx);
	/**
	 * Visit a parse tree produced by the {@code P}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitP(AngularParser.PContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PP}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPP(AngularParser.PPContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForConst}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForConst(AngularParser.ForConstContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Likevar7}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLikevar7(AngularParser.Likevar7Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament7}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament7(AngularParser.Variablestatament7Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament17}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament17(AngularParser.Variablestatament17Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Conr}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConr(AngularParser.ConrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament2}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament2(AngularParser.Variablestatament2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code merge}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMerge(AngularParser.MergeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code if}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf(AngularParser.IfContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament3}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament3(AngularParser.Variablestatament3Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament4}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament4(AngularParser.Variablestatament4Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament5}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament5(AngularParser.Variablestatament5Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament6}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament6(AngularParser.Variablestatament6Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament8}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament8(AngularParser.Variablestatament8Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament9}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament9(AngularParser.Variablestatament9Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament12}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament12(AngularParser.Variablestatament12Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament13}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament13(AngularParser.Variablestatament13Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament14}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament14(AngularParser.Variablestatament14Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament18}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament18(AngularParser.Variablestatament18Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament19}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament19(AngularParser.Variablestatament19Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament20}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament20(AngularParser.Variablestatament20Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament21}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament21(AngularParser.Variablestatament21Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament22}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament22(AngularParser.Variablestatament22Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament23}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament23(AngularParser.Variablestatament23Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament24}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament24(AngularParser.Variablestatament24Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament25}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament25(AngularParser.Variablestatament25Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament26}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament26(AngularParser.Variablestatament26Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament27}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament27(AngularParser.Variablestatament27Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Variablestatament29}
	 * labeled alternative in {@link AngularParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariablestatament29(AngularParser.Variablestatament29Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Bodiden}
	 * labeled alternative in {@link AngularParser#bodyiden}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodiden(AngularParser.BodidenContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#elseru}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseru(AngularParser.ElseruContext ctx);
	/**
	 * Visit a parse tree produced by the {@code if2}
	 * labeled alternative in {@link AngularParser#ifstate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf2(AngularParser.If2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Condition}
	 * labeled alternative in {@link AngularParser#ifstate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(AngularParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Ifs}
	 * labeled alternative in {@link AngularParser#ifstate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfs(AngularParser.IfsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ifed}
	 * labeled alternative in {@link AngularParser#ifbody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfed(AngularParser.IfedContext ctx);
	/**
	 * Visit a parse tree produced by the {@code iden1}
	 * labeled alternative in {@link AngularParser#pu}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIden1(AngularParser.Iden1Context ctx);
	/**
	 * Visit a parse tree produced by the {@code UnionTypeLabel}
	 * labeled alternative in {@link AngularParser#typeLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnionTypeLabel(AngularParser.UnionTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringTypeLabel}
	 * labeled alternative in {@link AngularParser#typeLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringTypeLabel(AngularParser.StringTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumberTypeLabel}
	 * labeled alternative in {@link AngularParser#typeLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberTypeLabel(AngularParser.NumberTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BooleanTypeLabel}
	 * labeled alternative in {@link AngularParser#typeLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanTypeLabel(AngularParser.BooleanTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AnyTypeLabel}
	 * labeled alternative in {@link AngularParser#typeLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyTypeLabel(AngularParser.AnyTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierTypeLabel}
	 * labeled alternative in {@link AngularParser#typeLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierTypeLabel(AngularParser.IdentifierTypeLabelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringLiter}
	 * labeled alternative in {@link AngularParser#typeLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiter(AngularParser.StringLiterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Idente}
	 * labeled alternative in {@link AngularParser#typeLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdente(AngularParser.IdenteContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Union}
	 * labeled alternative in {@link AngularParser#unionType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnion(AngularParser.UnionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#typeSingle}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeSingle(AngularParser.TypeSingleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Classbod}
	 * labeled alternative in {@link AngularParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassbod(AngularParser.ClassbodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Classbod2}
	 * labeled alternative in {@link AngularParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassbod2(AngularParser.Classbod2Context ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(AngularParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#iff2}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIff2(AngularParser.Iff2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayLiteralValue}
	 * labeled alternative in {@link AngularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteralValue(AngularParser.ArrayLiteralValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NullLiteralValue}
	 * labeled alternative in {@link AngularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNullLiteralValue(AngularParser.NullLiteralValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Val}
	 * labeled alternative in {@link AngularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVal(AngularParser.ValContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringLiteralValue}
	 * labeled alternative in {@link AngularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiteralValue(AngularParser.StringLiteralValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumericLiteralValue}
	 * labeled alternative in {@link AngularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumericLiteralValue(AngularParser.NumericLiteralValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DetailsArrayValue}
	 * labeled alternative in {@link AngularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDetailsArrayValue(AngularParser.DetailsArrayValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierValue}
	 * labeled alternative in {@link AngularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierValue(AngularParser.IdentifierValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectLiteralValue}
	 * labeled alternative in {@link AngularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteralValue(AngularParser.ObjectLiteralValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Arraylit}
	 * labeled alternative in {@link AngularParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArraylit(AngularParser.ArraylitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Arraylit2}
	 * labeled alternative in {@link AngularParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArraylit2(AngularParser.Arraylit2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Objectlit}
	 * labeled alternative in {@link AngularParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectlit(AngularParser.ObjectlitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code obje4}
	 * labeled alternative in {@link AngularParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObje4(AngularParser.Obje4Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Objectlit2}
	 * labeled alternative in {@link AngularParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectlit2(AngularParser.Objectlit2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Objectlit3}
	 * labeled alternative in {@link AngularParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectlit3(AngularParser.Objectlit3Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Pushru}
	 * labeled alternative in {@link AngularParser#push}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPushru(AngularParser.PushruContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Propertyassi2}
	 * labeled alternative in {@link AngularParser#propertyAssignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyassi2(AngularParser.Propertyassi2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Propertyassi4}
	 * labeled alternative in {@link AngularParser#propertyAssignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyassi4(AngularParser.Propertyassi4Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Propertyassi3}
	 * labeled alternative in {@link AngularParser#propertyAssignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyassi3(AngularParser.Propertyassi3Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Propertyassi}
	 * labeled alternative in {@link AngularParser#propertyAssignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyassi(AngularParser.PropertyassiContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Funs}
	 * labeled alternative in {@link AngularParser#ffun}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuns(AngularParser.FunsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assignstatement4}
	 * labeled alternative in {@link AngularParser#assignmentExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignstatement4(AngularParser.Assignstatement4Context ctx);
	/**
	 * Visit a parse tree produced by the {@code assignstatement7}
	 * labeled alternative in {@link AngularParser#assignmentExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignstatement7(AngularParser.Assignstatement7Context ctx);
	/**
	 * Visit a parse tree produced by the {@code assignStatement}
	 * labeled alternative in {@link AngularParser#assignmentExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignStatement(AngularParser.AssignStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assignStatement2}
	 * labeled alternative in {@link AngularParser#assignmentExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignStatement2(AngularParser.AssignStatement2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code assignStatement3}
	 * labeled alternative in {@link AngularParser#assignmentExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignStatement3(AngularParser.AssignStatement3Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Productobje}
	 * labeled alternative in {@link AngularParser#productObject}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductobje(AngularParser.ProductobjeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Productprop}
	 * labeled alternative in {@link AngularParser#productProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductprop(AngularParser.ProductpropContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Detailsarr}
	 * labeled alternative in {@link AngularParser#detailsArray}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDetailsarr(AngularParser.DetailsarrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringLiteralWithColonsItem}
	 * labeled alternative in {@link AngularParser#detailsItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiteralWithColonsItem(AngularParser.StringLiteralWithColonsItemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringLiteralItem}
	 * labeled alternative in {@link AngularParser#detailsItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiteralItem(AngularParser.StringLiteralItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(AngularParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TypedParameter}
	 * labeled alternative in {@link AngularParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypedParameter(AngularParser.TypedParameterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OptionalTypedParameter}
	 * labeled alternative in {@link AngularParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalTypedParameter(AngularParser.OptionalTypedParameterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parMeth}
	 * labeled alternative in {@link AngularParser#par}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParMeth(AngularParser.ParMethContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Fullthis}
	 * labeled alternative in {@link AngularParser#thisfull}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFullthis(AngularParser.FullthisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Methodbod}
	 * labeled alternative in {@link AngularParser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodbod(AngularParser.MethodbodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code methoddec}
	 * labeled alternative in {@link AngularParser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethoddec(AngularParser.MethoddecContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Methodbod2}
	 * labeled alternative in {@link AngularParser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodbod2(AngularParser.Methodbod2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Methodbod3}
	 * labeled alternative in {@link AngularParser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodbod3(AngularParser.Methodbod3Context ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#iden}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIden(AngularParser.IdenContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LineComment}
	 * labeled alternative in {@link AngularParser#comment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLineComment(AngularParser.LineCommentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BlockCommentStatement}
	 * labeled alternative in {@link AngularParser#comment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockCommentStatement(AngularParser.BlockCommentStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Butt}
	 * labeled alternative in {@link AngularParser#button}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitButt(AngularParser.ButtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewP}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewP(AngularParser.NewPContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HTMLElementWithIds}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHTMLElementWithIds(AngularParser.HTMLElementWithIdsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LI}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLI(AngularParser.LIContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HTMLElementWithClass}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHTMLElementWithClass(AngularParser.HTMLElementWithClassContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HTMLElementComplex}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHTMLElementComplex(AngularParser.HTMLElementComplexContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SelfClosingHTMLElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfClosingHTMLElement(AngularParser.SelfClosingHTMLElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HTMLElementNormal}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHTMLElementNormal(AngularParser.HTMLElementNormalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PElementWrapper}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPElementWrapper(AngularParser.PElementWrapperContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgTemplateWrapper}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgTemplateWrapper(AngularParser.NgTemplateWrapperContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Class2}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClass2(AngularParser.Class2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Ng}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNg(AngularParser.NgContext ctx);
	/**
	 * Visit a parse tree produced by the {@code H2}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH2(AngularParser.H2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code NGfor}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNGfor(AngularParser.NGforContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Img}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImg(AngularParser.ImgContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Img2}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImg2(AngularParser.Img2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code CC}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCC(AngularParser.CCContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewIMG}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewIMG(AngularParser.NewIMGContext ctx);
	/**
	 * Visit a parse tree produced by the {@code INP2}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitINP2(AngularParser.INP2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Textarea}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextarea(AngularParser.TextareaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BUTBUT}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBUTBUT(AngularParser.BUTBUTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdetHtml}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdetHtml(AngularParser.IdetHtmlContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewForEd}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewForEd(AngularParser.NewForEdContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NGTEMpALo}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNGTEMpALo(AngularParser.NGTEMpALoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CloseeT}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCloseeT(AngularParser.CloseeTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HEADD}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHEADD(AngularParser.HEADDContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Pele}
	 * labeled alternative in {@link AngularParser#pElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPele(AngularParser.PeleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgtemplateDir}
	 * labeled alternative in {@link AngularParser#ngTemplateDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgtemplateDir(AngularParser.NgtemplateDirContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HTMLCont}
	 * labeled alternative in {@link AngularParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHTMLCont(AngularParser.HTMLContContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Componentmt}
	 * labeled alternative in {@link AngularParser#componentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentmt(AngularParser.ComponentmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Componentmt2}
	 * labeled alternative in {@link AngularParser#componentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentmt2(AngularParser.Componentmt2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Componentmt3}
	 * labeled alternative in {@link AngularParser#componentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentmt3(AngularParser.Componentmt3Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Componentmt4}
	 * labeled alternative in {@link AngularParser#componentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentmt4(AngularParser.Componentmt4Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Importsmt}
	 * labeled alternative in {@link AngularParser#importsStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportsmt(AngularParser.ImportsmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComponentBodyRu}
	 * labeled alternative in {@link AngularParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentBodyRu(AngularParser.ComponentBodyRuContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComponentBodyRu2}
	 * labeled alternative in {@link AngularParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentBodyRu2(AngularParser.ComponentBodyRu2Context ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#standaloneStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStandaloneStatement(AngularParser.StandaloneStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlAttrString}
	 * labeled alternative in {@link AngularParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlAttrString(AngularParser.HtmlAttrStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlAttrBinding}
	 * labeled alternative in {@link AngularParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlAttrBinding(AngularParser.HtmlAttrBindingContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgIfElsedir}
	 * labeled alternative in {@link AngularParser#angularDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgIfElsedir(AngularParser.NgIfElsedirContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgFordir}
	 * labeled alternative in {@link AngularParser#angularDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgFordir(AngularParser.NgFordirContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AngularDirExpr}
	 * labeled alternative in {@link AngularParser#angularDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAngularDirExpr(AngularParser.AngularDirExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgForTrackBy}
	 * labeled alternative in {@link AngularParser#angularDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgForTrackBy(AngularParser.NgForTrackByContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgIfEl}
	 * labeled alternative in {@link AngularParser#ngIfElseDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgIfEl(AngularParser.NgIfElContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgIfEl2}
	 * labeled alternative in {@link AngularParser#ngIfElseDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgIfEl2(AngularParser.NgIfEl2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Imp}
	 * labeled alternative in {@link AngularParser#ngIfElseDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImp(AngularParser.ImpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgFo}
	 * labeled alternative in {@link AngularParser#ngForDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgFo(AngularParser.NgFoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BindingCurly}
	 * labeled alternative in {@link AngularParser#bindingExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingCurly(AngularParser.BindingCurlyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BindingSquare}
	 * labeled alternative in {@link AngularParser#bindingExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingSquare(AngularParser.BindingSquareContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BindingParen}
	 * labeled alternative in {@link AngularParser#bindingExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingParen(AngularParser.BindingParenContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprIdentifier}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprIdentifier(AngularParser.ExprIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprNumber}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprNumber(AngularParser.ExprNumberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprString}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprString(AngularParser.ExprStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprBoolean}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprBoolean(AngularParser.ExprBooleanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprArray}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprArray(AngularParser.ExprArrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprObject}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprObject(AngularParser.ExprObjectContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprBinding}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprBinding(AngularParser.ExprBindingContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprThis}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprThis(AngularParser.ExprThisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Classstmt}
	 * labeled alternative in {@link AngularParser#classStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassstmt(AngularParser.ClassstmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Classstmt2}
	 * labeled alternative in {@link AngularParser#classStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassstmt2(AngularParser.Classstmt2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassMethod}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassMethod(AngularParser.ClassMethodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassProperty}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassProperty(AngularParser.ClassPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodDef}
	 * labeled alternative in {@link AngularParser#methodDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDef(AngularParser.MethodDefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyWithType}
	 * labeled alternative in {@link AngularParser#propertyDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyWithType(AngularParser.PropertyWithTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyWithOptional}
	 * labeled alternative in {@link AngularParser#propertyDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyWithOptional(AngularParser.PropertyWithOptionalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Selectorstmt}
	 * labeled alternative in {@link AngularParser#selectorStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorstmt(AngularParser.SelectorstmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplateSimple}
	 * labeled alternative in {@link AngularParser#templateStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateSimple(AngularParser.TemplateSimpleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplateWithContent}
	 * labeled alternative in {@link AngularParser#templateStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateWithContent(AngularParser.TemplateWithContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Templatecont}
	 * labeled alternative in {@link AngularParser#templateContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplatecont(AngularParser.TemplatecontContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Stylesstmt}
	 * labeled alternative in {@link AngularParser#stylesStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStylesstmt(AngularParser.StylesstmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgForExpr}
	 * labeled alternative in {@link AngularParser#angularDirectiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgForExpr(AngularParser.NgForExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgIfExpr}
	 * labeled alternative in {@link AngularParser#angularDirectiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgIfExpr(AngularParser.NgIfExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgSwitchExpr}
	 * labeled alternative in {@link AngularParser#angularDirectiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgSwitchExpr(AngularParser.NgSwitchExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgForTrackByDir}
	 * labeled alternative in {@link AngularParser#ngForTrackByDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgForTrackByDir(AngularParser.NgForTrackByDirContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Productsarr}
	 * labeled alternative in {@link AngularParser#productsArray}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductsarr(AngularParser.ProductsarrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Productsarr2}
	 * labeled alternative in {@link AngularParser#productsArray}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductsarr2(AngularParser.Productsarr2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code Productit}
	 * labeled alternative in {@link AngularParser#productItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductit(AngularParser.ProductitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Thisexpr2}
	 * labeled alternative in {@link AngularParser#thisExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisexpr2(AngularParser.Thisexpr2Context ctx);
	/**
	 * Visit a parse tree produced by the {@code newnewnewnew}
	 * labeled alternative in {@link AngularParser#thisExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewnewnewnew(AngularParser.NewnewnewnewContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Thisexpr}
	 * labeled alternative in {@link AngularParser#thisExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisexpr(AngularParser.ThisexprContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#stateDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStateDeclaration(AngularParser.StateDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#stateUpdate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStateUpdate(AngularParser.StateUpdateContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#stateSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStateSelector(AngularParser.StateSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#navigationDirective}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNavigationDirective(AngularParser.NavigationDirectiveContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#navigationCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNavigationCall(AngularParser.NavigationCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#productAddStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductAddStatement(AngularParser.ProductAddStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#productUpdateStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductUpdateStatement(AngularParser.ProductUpdateStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#productDeleteStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProductDeleteStatement(AngularParser.ProductDeleteStatementContext ctx);
}