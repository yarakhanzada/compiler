// Generated from C:/Users/LENOVO/Desktop/compilerrlana/compilerr/compilerr/src/antlr/AngularParser.g4 by ANTLR 4.13.2
package antlr;



import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class AngularParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		NgIfKeyword=1, NgForKeyword=2, NgIfElseKeyword=3, NgTemplate=4, NgForTrackByKeyword=5, 
		Dot=6, This=7, GT=8, NgSub=9, VarModifier=10, StringLiteralWithColons=11, 
		CONST=12, VAR=13, ClassKeyword=14, LetKeyword=15, OfKeyword=16, AngularDirective=17, 
		HTMLTags=18, Open=19, OpenTag=20, Close=21, CloseTag=22, SelfClosingTag=23, 
		Closee=24, OP=25, Q=26, OpenParen=27, CloseParen=28, OpenBrace=29, CloseBrace=30, 
		OpenSquareBracket=31, CloseSquareBracket=32, Export=33, Import=34, Imports=35, 
		From=36, Return=37, Const=38, Function=39, BooleanLiteral=40, NullLiteral=41, 
		PLUS=42, SPREAD=43, AT=44, Selector=45, Template=46, Styles=47, AS=48, 
		Identifier=49, Brackit=50, StringLiteral=51, NumericLiteral=52, Divide=53, 
		Assign=54, Colon=55, SemiColon=56, Comma=57, Hash=58, EXCLAMATION=59, 
		StringType=60, NumberType=61, BooleanType=62, AnyType=63, Pipe=64, Attribute=65, 
		Whitespace=66, Comment=67, BlockComment=68, StateKeyword=69, UpdateKeyword=70, 
		SelectorKeyword=71, RouterLinkKeyword=72, RouterDot=73, Navigate=74, AddProductKeyword=75, 
		UpdateProductKeyword=76, DeleteProductKeyword=77, Identefier=78, P=79, 
		ClodeParen=80, Null=81, AsKeyword=82, CloseParsen=83, TemplateLiteral=84, 
		Standalone=85, BindingExpression=86, NgSwitchKeyword=87;
	public static final int
		RULE_program = 0, RULE_moduleElement = 1, RULE_full = 2, RULE_exportStatement = 3, 
		RULE_importStatement = 4, RULE_importSpecifier = 5, RULE_functionStatement = 6, 
		RULE_variableStatement = 7, RULE_bodyiden = 8, RULE_elseru = 9, RULE_ifstate = 10, 
		RULE_ifbody = 11, RULE_pu = 12, RULE_typeLiteral = 13, RULE_unionType = 14, 
		RULE_typeSingle = 15, RULE_classBody = 16, RULE_variableDeclaration = 17, 
		RULE_iff2 = 18, RULE_value = 19, RULE_arrayLiteral = 20, RULE_objectLiteral = 21, 
		RULE_push = 22, RULE_propertyAssignment = 23, RULE_ffun = 24, RULE_assignmentExpression = 25, 
		RULE_productObject = 26, RULE_productProperty = 27, RULE_detailsArray = 28, 
		RULE_detailsItem = 29, RULE_parameterList = 30, RULE_parameter = 31, RULE_par = 32, 
		RULE_thisfull = 33, RULE_methodBody = 34, RULE_iden = 35, RULE_comment = 36, 
		RULE_button = 37, RULE_htmlElement = 38, RULE_pElement = 39, RULE_ngTemplateDirective = 40, 
		RULE_htmlContent = 41, RULE_componentStatement = 42, RULE_importsStatement = 43, 
		RULE_componentBody = 44, RULE_standaloneStatement = 45, RULE_htmlAttribute = 46, 
		RULE_angularDirective = 47, RULE_ngIfElseDirective = 48, RULE_ngForDirective = 49, 
		RULE_bindingExpression = 50, RULE_expression = 51, RULE_classStatement = 52, 
		RULE_classMember = 53, RULE_methodDefinition = 54, RULE_propertyDefinition = 55, 
		RULE_selectorStatement = 56, RULE_templateStatement = 57, RULE_templateContent = 58, 
		RULE_stylesStatement = 59, RULE_angularDirectiveExpression = 60, RULE_ngForTrackByDirective = 61, 
		RULE_productsArray = 62, RULE_productItem = 63, RULE_thisExpression = 64, 
		RULE_stateDeclaration = 65, RULE_stateUpdate = 66, RULE_stateSelector = 67, 
		RULE_navigationDirective = 68, RULE_navigationCall = 69, RULE_productAddStatement = 70, 
		RULE_productUpdateStatement = 71, RULE_productDeleteStatement = 72;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "moduleElement", "full", "exportStatement", "importStatement", 
			"importSpecifier", "functionStatement", "variableStatement", "bodyiden", 
			"elseru", "ifstate", "ifbody", "pu", "typeLiteral", "unionType", "typeSingle", 
			"classBody", "variableDeclaration", "iff2", "value", "arrayLiteral", 
			"objectLiteral", "push", "propertyAssignment", "ffun", "assignmentExpression", 
			"productObject", "productProperty", "detailsArray", "detailsItem", "parameterList", 
			"parameter", "par", "thisfull", "methodBody", "iden", "comment", "button", 
			"htmlElement", "pElement", "ngTemplateDirective", "htmlContent", "componentStatement", 
			"importsStatement", "componentBody", "standaloneStatement", "htmlAttribute", 
			"angularDirective", "ngIfElseDirective", "ngForDirective", "bindingExpression", 
			"expression", "classStatement", "classMember", "methodDefinition", "propertyDefinition", 
			"selectorStatement", "templateStatement", "templateContent", "stylesStatement", 
			"angularDirectiveExpression", "ngForTrackByDirective", "productsArray", 
			"productItem", "thisExpression", "stateDeclaration", "stateUpdate", "stateSelector", 
			"navigationDirective", "navigationCall", "productAddStatement", "productUpdateStatement", 
			"productDeleteStatement"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, "'*ngFor'", "'*ngIfElse'", "'ng-template'", "'*ngForTrackBy'", 
			"'.'", "'this'", null, "'ngsubmit'", null, null, null, "'var'", "'class'", 
			"'let'", "'of'", null, null, "'<'", null, null, null, null, "'/>'", "'</'", 
			"'?'", "'('", "')'", "'{'", "'}'", "'['", "']'", "'export'", "'import'", 
			"'imports'", "'from'", "'return'", null, "'function'", null, "'null'", 
			"'+'", "'...'", "'@'", "'selector'", "'template'", "'styles'", "'as'", 
			null, "'`'", null, null, "'/'", "'='", "':'", "';'", "','", "'#'", "'!'", 
			"'string'", "'number'", "'boolean'", "'any'", "'|'", null, null, null, 
			null, "'state'", "'update'", "'select'", "'routerLink'", "'router.'", 
			"'navigate'", "'addProduct'", "'updateProduct'", "'deleteProduct'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "NgIfKeyword", "NgForKeyword", "NgIfElseKeyword", "NgTemplate", 
			"NgForTrackByKeyword", "Dot", "This", "GT", "NgSub", "VarModifier", "StringLiteralWithColons", 
			"CONST", "VAR", "ClassKeyword", "LetKeyword", "OfKeyword", "AngularDirective", 
			"HTMLTags", "Open", "OpenTag", "Close", "CloseTag", "SelfClosingTag", 
			"Closee", "OP", "Q", "OpenParen", "CloseParen", "OpenBrace", "CloseBrace", 
			"OpenSquareBracket", "CloseSquareBracket", "Export", "Import", "Imports", 
			"From", "Return", "Const", "Function", "BooleanLiteral", "NullLiteral", 
			"PLUS", "SPREAD", "AT", "Selector", "Template", "Styles", "AS", "Identifier", 
			"Brackit", "StringLiteral", "NumericLiteral", "Divide", "Assign", "Colon", 
			"SemiColon", "Comma", "Hash", "EXCLAMATION", "StringType", "NumberType", 
			"BooleanType", "AnyType", "Pipe", "Attribute", "Whitespace", "Comment", 
			"BlockComment", "StateKeyword", "UpdateKeyword", "SelectorKeyword", "RouterLinkKeyword", 
			"RouterDot", "Navigate", "AddProductKeyword", "UpdateProductKeyword", 
			"DeleteProductKeyword", "Identefier", "P", "ClodeParen", "Null", "AsKeyword", 
			"CloseParsen", "TemplateLiteral", "Standalone", "BindingExpression", 
			"NgSwitchKeyword"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "AngularParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public AngularParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(AngularParser.EOF, 0); }
		public List<ModuleElementContext> moduleElement() {
			return getRuleContexts(ModuleElementContext.class);
		}
		public ModuleElementContext moduleElement(int i) {
			return getRuleContext(ModuleElementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(149);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 252993841598579942L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 1056639L) != 0)) {
				{
				{
				setState(146);
				moduleElement();
				}
				}
				setState(151);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(152);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ModuleElementContext extends ParserRuleContext {
		public ModuleElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moduleElement; }
	 
		public ModuleElementContext() { }
		public void copyFrom(ModuleElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FFContext extends ModuleElementContext {
		public FullContext full() {
			return getRuleContext(FullContext.class,0);
		}
		public FFContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFF(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFF(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFF(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EXPORTSTAMTContext extends ModuleElementContext {
		public ExportStatementContext exportStatement() {
			return getRuleContext(ExportStatementContext.class,0);
		}
		public EXPORTSTAMTContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterEXPORTSTAMT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitEXPORTSTAMT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitEXPORTSTAMT(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class COMPONENTSTAMTContext extends ModuleElementContext {
		public ComponentStatementContext componentStatement() {
			return getRuleContext(ComponentStatementContext.class,0);
		}
		public COMPONENTSTAMTContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCOMPONENTSTAMT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCOMPONENTSTAMT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCOMPONENTSTAMT(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class STATEDECContext extends ModuleElementContext {
		public StateDeclarationContext stateDeclaration() {
			return getRuleContext(StateDeclarationContext.class,0);
		}
		public STATEDECContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSTATEDEC(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSTATEDEC(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSTATEDEC(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PRODUCTADDSTATContext extends ModuleElementContext {
		public ProductAddStatementContext productAddStatement() {
			return getRuleContext(ProductAddStatementContext.class,0);
		}
		public PRODUCTADDSTATContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPRODUCTADDSTAT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPRODUCTADDSTAT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPRODUCTADDSTAT(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HTMLELEMContext extends ModuleElementContext {
		public HtmlElementContext htmlElement() {
			return getRuleContext(HtmlElementContext.class,0);
		}
		public HTMLELEMContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHTMLELEM(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHTMLELEM(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHTMLELEM(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FUNCTIONSTAMTContext extends ModuleElementContext {
		public FunctionStatementContext functionStatement() {
			return getRuleContext(FunctionStatementContext.class,0);
		}
		public FUNCTIONSTAMTContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFUNCTIONSTAMT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFUNCTIONSTAMT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFUNCTIONSTAMT(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CommaContext extends ModuleElementContext {
		public TerminalNode Comma() { return getToken(AngularParser.Comma, 0); }
		public CommaContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComma(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class COMMContext extends ModuleElementContext {
		public CommentContext comment() {
			return getRuleContext(CommentContext.class,0);
		}
		public COMMContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCOMM(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCOMM(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCOMM(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ANGULARDIRECContext extends ModuleElementContext {
		public AngularDirectiveContext angularDirective() {
			return getRuleContext(AngularDirectiveContext.class,0);
		}
		public ANGULARDIRECContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterANGULARDIREC(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitANGULARDIREC(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitANGULARDIREC(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class STATESEContext extends ModuleElementContext {
		public StateSelectorContext stateSelector() {
			return getRuleContext(StateSelectorContext.class,0);
		}
		public STATESEContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSTATESE(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSTATESE(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSTATESE(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NAVIGATIONDIRContext extends ModuleElementContext {
		public NavigationDirectiveContext navigationDirective() {
			return getRuleContext(NavigationDirectiveContext.class,0);
		}
		public NAVIGATIONDIRContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNAVIGATIONDIR(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNAVIGATIONDIR(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNAVIGATIONDIR(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NAVIGATIONCAContext extends ModuleElementContext {
		public NavigationCallContext navigationCall() {
			return getRuleContext(NavigationCallContext.class,0);
		}
		public NAVIGATIONCAContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNAVIGATIONCA(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNAVIGATIONCA(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNAVIGATIONCA(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CLASSSTAMTContext extends ModuleElementContext {
		public ClassStatementContext classStatement() {
			return getRuleContext(ClassStatementContext.class,0);
		}
		public CLASSSTAMTContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCLASSSTAMT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCLASSSTAMT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCLASSSTAMT(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VARIABLESTAMTContext extends ModuleElementContext {
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public VARIABLESTAMTContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVARIABLESTAMT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVARIABLESTAMT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVARIABLESTAMT(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class STATEUpContext extends ModuleElementContext {
		public StateUpdateContext stateUpdate() {
			return getRuleContext(StateUpdateContext.class,0);
		}
		public STATEUpContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSTATEUp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSTATEUp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSTATEUp(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PRODUCTDELEContext extends ModuleElementContext {
		public ProductDeleteStatementContext productDeleteStatement() {
			return getRuleContext(ProductDeleteStatementContext.class,0);
		}
		public PRODUCTDELEContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPRODUCTDELE(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPRODUCTDELE(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPRODUCTDELE(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PRODUCTUPDAContext extends ModuleElementContext {
		public ProductUpdateStatementContext productUpdateStatement() {
			return getRuleContext(ProductUpdateStatementContext.class,0);
		}
		public PRODUCTUPDAContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPRODUCTUPDA(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPRODUCTUPDA(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPRODUCTUPDA(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IMPORTSTAMTContext extends ModuleElementContext {
		public ImportStatementContext importStatement() {
			return getRuleContext(ImportStatementContext.class,0);
		}
		public IMPORTSTAMTContext(ModuleElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIMPORTSTAMT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIMPORTSTAMT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIMPORTSTAMT(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ModuleElementContext moduleElement() throws RecognitionException {
		ModuleElementContext _localctx = new ModuleElementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_moduleElement);
		try {
			setState(173);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				_localctx = new FUNCTIONSTAMTContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(154);
				functionStatement();
				}
				break;
			case 2:
				_localctx = new COMPONENTSTAMTContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(155);
				componentStatement();
				}
				break;
			case 3:
				_localctx = new IMPORTSTAMTContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(156);
				importStatement();
				}
				break;
			case 4:
				_localctx = new FFContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(157);
				full();
				}
				break;
			case 5:
				_localctx = new VARIABLESTAMTContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(158);
				variableStatement();
				}
				break;
			case 6:
				_localctx = new HTMLELEMContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(159);
				htmlElement();
				}
				break;
			case 7:
				_localctx = new CLASSSTAMTContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(160);
				classStatement();
				}
				break;
			case 8:
				_localctx = new ANGULARDIRECContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(161);
				angularDirective();
				}
				break;
			case 9:
				_localctx = new COMMContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(162);
				comment();
				}
				break;
			case 10:
				_localctx = new EXPORTSTAMTContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(163);
				exportStatement();
				}
				break;
			case 11:
				_localctx = new STATEDECContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(164);
				stateDeclaration();
				}
				break;
			case 12:
				_localctx = new STATEUpContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(165);
				stateUpdate();
				}
				break;
			case 13:
				_localctx = new STATESEContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(166);
				stateSelector();
				}
				break;
			case 14:
				_localctx = new NAVIGATIONDIRContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(167);
				navigationDirective();
				}
				break;
			case 15:
				_localctx = new NAVIGATIONCAContext(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(168);
				navigationCall();
				}
				break;
			case 16:
				_localctx = new PRODUCTADDSTATContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(169);
				productAddStatement();
				}
				break;
			case 17:
				_localctx = new PRODUCTUPDAContext(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(170);
				productUpdateStatement();
				}
				break;
			case 18:
				_localctx = new PRODUCTDELEContext(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(171);
				productDeleteStatement();
				}
				break;
			case 19:
				_localctx = new CommaContext(_localctx);
				enterOuterAlt(_localctx, 19);
				{
				setState(172);
				match(Comma);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FullContext extends ParserRuleContext {
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public FullContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_full; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFull(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFull(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFull(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FullContext full() throws RecognitionException {
		FullContext _localctx = new FullContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_full);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(175);
			thisExpression();
			setState(176);
			match(Dot);
			setState(177);
			match(Identifier);
			setState(178);
			match(OpenParen);
			setState(179);
			match(Identifier);
			setState(180);
			match(CloseParen);
			setState(182);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				{
				setState(181);
				methodBody();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExportStatementContext extends ParserRuleContext {
		public TerminalNode Export() { return getToken(AngularParser.Export, 0); }
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public FunctionStatementContext functionStatement() {
			return getRuleContext(FunctionStatementContext.class,0);
		}
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public ComponentStatementContext componentStatement() {
			return getRuleContext(ComponentStatementContext.class,0);
		}
		public ExportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportStatementContext exportStatement() throws RecognitionException {
		ExportStatementContext _localctx = new ExportStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_exportStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(184);
			match(Export);
			setState(189);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				{
				setState(185);
				classBody();
				}
				break;
			case 2:
				{
				setState(186);
				functionStatement();
				}
				break;
			case 3:
				{
				setState(187);
				variableStatement();
				}
				break;
			case 4:
				{
				setState(188);
				componentStatement();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportStatementContext extends ParserRuleContext {
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
	 
		public ImportStatementContext() { }
		public void copyFrom(ImportStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportStmtContext extends ImportStatementContext {
		public TerminalNode Import() { return getToken(AngularParser.Import, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public List<ImportSpecifierContext> importSpecifier() {
			return getRuleContexts(ImportSpecifierContext.class);
		}
		public ImportSpecifierContext importSpecifier(int i) {
			return getRuleContext(ImportSpecifierContext.class,i);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode From() { return getToken(AngularParser.From, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public ImportStmtContext(ImportStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImportStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImportStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImportStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Importstmt2Context extends ImportStatementContext {
		public TerminalNode Imports() { return getToken(AngularParser.Imports, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public List<ImportSpecifierContext> importSpecifier() {
			return getRuleContexts(ImportSpecifierContext.class);
		}
		public ImportSpecifierContext importSpecifier(int i) {
			return getRuleContext(ImportSpecifierContext.class,i);
		}
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public Importstmt2Context(ImportStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImportstmt2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImportstmt2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImportstmt2(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_importStatement);
		int _la;
		try {
			setState(219);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Import:
				_localctx = new ImportStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(191);
				match(Import);
				setState(192);
				match(OpenBrace);
				setState(193);
				importSpecifier();
				setState(198);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(194);
					match(Comma);
					setState(195);
					importSpecifier();
					}
					}
					setState(200);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(201);
				match(CloseBrace);
				setState(202);
				match(From);
				setState(203);
				match(StringLiteral);
				setState(204);
				match(SemiColon);
				}
				break;
			case Imports:
				_localctx = new Importstmt2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(206);
				match(Imports);
				setState(207);
				match(Colon);
				setState(208);
				match(OpenSquareBracket);
				setState(209);
				importSpecifier();
				setState(214);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(210);
					match(Comma);
					setState(211);
					importSpecifier();
					}
					}
					setState(216);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(217);
				match(CloseSquareBracket);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportSpecifierContext extends ParserRuleContext {
		public ImportSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importSpecifier; }
	 
		public ImportSpecifierContext() { }
		public void copyFrom(ImportSpecifierContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportIdentifierContext extends ImportSpecifierContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public ImportIdentifierContext(ImportSpecifierContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImportIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImportIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImportIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportStringContext extends ImportSpecifierContext {
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public ImportStringContext(ImportSpecifierContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImportString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImportString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImportString(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportSpecifierContext importSpecifier() throws RecognitionException {
		ImportSpecifierContext _localctx = new ImportSpecifierContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_importSpecifier);
		try {
			setState(223);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Identifier:
				_localctx = new ImportIdentifierContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(221);
				match(Identifier);
				}
				break;
			case StringLiteral:
				_localctx = new ImportStringContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(222);
				match(StringLiteral);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionStatementContext extends ParserRuleContext {
		public FunctionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionStatement; }
	 
		public FunctionStatementContext() { }
		public void copyFrom(FunctionStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewContext extends FunctionStatementContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode ClodeParen() { return getToken(AngularParser.ClodeParen, 0); }
		public NewContext(FunctionStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNew(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNew(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNew(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Fun2Context extends FunctionStatementContext {
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public Fun2Context(FunctionStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFun2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFun2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFun2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunEContext extends FunctionStatementContext {
		public List<TerminalNode> Identefier() { return getTokens(AngularParser.Identefier); }
		public TerminalNode Identefier(int i) {
			return getToken(AngularParser.Identefier, i);
		}
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public FunEContext(FunctionStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunE(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunE(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunE(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDefContext extends FunctionStatementContext {
		public TerminalNode Function() { return getToken(AngularParser.Function, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public FunctionDefContext(FunctionStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctionDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctionDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctionDef(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Functiondef3Context extends FunctionStatementContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public Functiondef3Context(FunctionStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctiondef3(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctiondef3(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctiondef3(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDef4Context extends FunctionStatementContext {
		public TerminalNode P() { return getToken(AngularParser.P, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public TerminalNode Close() { return getToken(AngularParser.Close, 0); }
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public FunctionDef4Context(FunctionStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctionDef4(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctionDef4(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctionDef4(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionStatementContext functionStatement() throws RecognitionException {
		FunctionStatementContext _localctx = new FunctionStatementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_functionStatement);
		int _la;
		try {
			setState(266);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				_localctx = new FunEContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(225);
				match(Identefier);
				setState(226);
				match(OpenParen);
				setState(227);
				match(Colon);
				setState(228);
				match(Identefier);
				setState(229);
				match(CloseParen);
				setState(230);
				methodBody();
				}
				break;
			case 2:
				_localctx = new Functiondef3Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(231);
				match(Identifier);
				setState(232);
				match(OpenParen);
				setState(233);
				match(CloseParen);
				setState(234);
				match(OpenBrace);
				setState(235);
				methodBody();
				setState(237);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
				case 1:
					{
					setState(236);
					match(CloseBrace);
					}
					break;
				}
				}
				break;
			case 3:
				_localctx = new Fun2Context(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(239);
				methodBody();
				}
				break;
			case 4:
				_localctx = new FunctionDefContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(240);
				match(Function);
				setState(241);
				match(Identifier);
				setState(242);
				match(OpenParen);
				setState(244);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
				case 1:
					{
					setState(243);
					parameterList();
					}
					break;
				}
				setState(246);
				match(CloseParen);
				setState(247);
				methodBody();
				}
				break;
			case 5:
				_localctx = new FunctionDef4Context(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(248);
				match(P);
				setState(249);
				match(OpenParen);
				setState(250);
				match(Identifier);
				setState(251);
				match(Assign);
				setState(252);
				match(Close);
				setState(253);
				assignmentExpression();
				setState(257);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Assign) {
					{
					{
					setState(254);
					match(Assign);
					}
					}
					setState(259);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(260);
				assignmentExpression();
				}
				break;
			case 6:
				_localctx = new NewContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(262);
				match(Identifier);
				setState(263);
				match(OpenParen);
				setState(264);
				match(StringLiteral);
				setState(265);
				match(ClodeParen);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableStatementContext extends ParserRuleContext {
		public VariableStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableStatement; }
	 
		public VariableStatementContext() { }
		public void copyFrom(VariableStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PPContext extends VariableStatementContext {
		public PushContext push() {
			return getRuleContext(PushContext.class,0);
		}
		public PPContext(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPP(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPP(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPP(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Var34Context extends VariableStatementContext {
		public ElseruContext elseru() {
			return getRuleContext(ElseruContext.class,0);
		}
		public Var34Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVar34(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVar34(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVar34(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament9Context extends VariableStatementContext {
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public Variablestatament9Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament9(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament9(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament9(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament8Context extends VariableStatementContext {
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public Variablestatament8Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament8(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament8(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament8(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Likevar7Context extends VariableStatementContext {
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public List<ObjectLiteralContext> objectLiteral() {
			return getRuleContexts(ObjectLiteralContext.class);
		}
		public ObjectLiteralContext objectLiteral(int i) {
			return getRuleContext(ObjectLiteralContext.class,i);
		}
		public BodyidenContext bodyiden() {
			return getRuleContext(BodyidenContext.class,0);
		}
		public Likevar7Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterLikevar7(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitLikevar7(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitLikevar7(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament7Context extends VariableStatementContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public PropertyAssignmentContext propertyAssignment() {
			return getRuleContext(PropertyAssignmentContext.class,0);
		}
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public Variablestatament7Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament7(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament7(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament7(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament2Context extends VariableStatementContext {
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public Variablestatament2Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament1Context extends VariableStatementContext {
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TypeSingleContext typeSingle() {
			return getRuleContext(TypeSingleContext.class,0);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public Variablestatament1Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament1(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament1(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament1(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament27Context extends VariableStatementContext {
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public Variablestatament27Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament27(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament27(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament27(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament29Context extends VariableStatementContext {
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public Variablestatament29Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament29(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament29(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament29(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament6Context extends VariableStatementContext {
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public TerminalNode PLUS() { return getToken(AngularParser.PLUS, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public TerminalNode NumericLiteral() { return getToken(AngularParser.NumericLiteral, 0); }
		public Variablestatament6Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament6(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament6(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament6(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament24Context extends VariableStatementContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public Variablestatament24Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament24(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament24(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament24(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament5Context extends VariableStatementContext {
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public List<TerminalNode> OpenParen() { return getTokens(AngularParser.OpenParen); }
		public TerminalNode OpenParen(int i) {
			return getToken(AngularParser.OpenParen, i);
		}
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public List<TerminalNode> CloseParen() { return getTokens(AngularParser.CloseParen); }
		public TerminalNode CloseParen(int i) {
			return getToken(AngularParser.CloseParen, i);
		}
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public Variablestatament5Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament5(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament5(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament5(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament23Context extends VariableStatementContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public Variablestatament23Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament23(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament23(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament23(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament4Context extends VariableStatementContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TypeSingleContext typeSingle() {
			return getRuleContext(TypeSingleContext.class,0);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public Variablestatament4Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament4(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament4(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament4(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament26Context extends VariableStatementContext {
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public Variablestatament26Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament26(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament26(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament26(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament3Context extends VariableStatementContext {
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TypeSingleContext typeSingle() {
			return getRuleContext(TypeSingleContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public Variablestatament3Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament3(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament3(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament3(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament25Context extends VariableStatementContext {
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public Variablestatament25Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament25(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament25(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament25(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PContext extends VariableStatementContext {
		public PuContext pu() {
			return getRuleContext(PuContext.class,0);
		}
		public PContext(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterP(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitP(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitP(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament20Context extends VariableStatementContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public Variablestatament20Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament20(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament20(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament20(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament22Context extends VariableStatementContext {
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public Variablestatament22Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament22(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament22(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament22(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament21Context extends VariableStatementContext {
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public Variablestatament21Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament21(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament21(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament21(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MergeContext extends VariableStatementContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public MergeContext(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterMerge(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitMerge(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitMerge(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfContext extends VariableStatementContext {
		public IfstateContext ifstate() {
			return getRuleContext(IfstateContext.class,0);
		}
		public IfContext(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIf(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForConstContext extends VariableStatementContext {
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public ForConstContext(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterForConst(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitForConst(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitForConst(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament17Context extends VariableStatementContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Pipe() { return getToken(AngularParser.Pipe, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public Variablestatament17Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament17(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament17(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament17(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament19Context extends VariableStatementContext {
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public Variablestatament19Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament19(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament19(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament19(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament18Context extends VariableStatementContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public Variablestatament18Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament18(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament18(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament18(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament13Context extends VariableStatementContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TypeSingleContext typeSingle() {
			return getRuleContext(TypeSingleContext.class,0);
		}
		public TerminalNode Comma() { return getToken(AngularParser.Comma, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public Variablestatament13Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament13(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament13(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament13(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament12Context extends VariableStatementContext {
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public List<TerminalNode> EXCLAMATION() { return getTokens(AngularParser.EXCLAMATION); }
		public TerminalNode EXCLAMATION(int i) {
			return getToken(AngularParser.EXCLAMATION, i);
		}
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode Return() { return getToken(AngularParser.Return, 0); }
		public Variablestatament12Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament12(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament12(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament12(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Variablestatament14Context extends VariableStatementContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public Variablestatament14Context(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariablestatament14(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariablestatament14(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariablestatament14(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConrContext extends VariableStatementContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public List<TerminalNode> HTMLTags() { return getTokens(AngularParser.HTMLTags); }
		public TerminalNode HTMLTags(int i) {
			return getToken(AngularParser.HTMLTags, i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public List<TerminalNode> SemiColon() { return getTokens(AngularParser.SemiColon); }
		public TerminalNode SemiColon(int i) {
			return getToken(AngularParser.SemiColon, i);
		}
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public TerminalNode EXCLAMATION() { return getToken(AngularParser.EXCLAMATION, 0); }
		public List<ThisExpressionContext> thisExpression() {
			return getRuleContexts(ThisExpressionContext.class);
		}
		public ThisExpressionContext thisExpression(int i) {
			return getRuleContext(ThisExpressionContext.class,i);
		}
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public ConrContext(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterConr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitConr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitConr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableStatementContext variableStatement() throws RecognitionException {
		VariableStatementContext _localctx = new VariableStatementContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_variableStatement);
		int _la;
		try {
			int _alt;
			setState(550);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,49,_ctx) ) {
			case 1:
				_localctx = new Variablestatament1Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(268);
				match(VarModifier);
				setState(269);
				match(Identifier);
				setState(270);
				match(Colon);
				setState(271);
				typeSingle();
				setState(272);
				match(Assign);
				setState(273);
				value(0);
				setState(274);
				match(SemiColon);
				}
				break;
			case 2:
				_localctx = new Var34Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(276);
				elseru();
				}
				break;
			case 3:
				_localctx = new PContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(277);
				pu();
				}
				break;
			case 4:
				_localctx = new PPContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(278);
				push();
				}
				break;
			case 5:
				_localctx = new ForConstContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(279);
				match(VarModifier);
				setState(280);
				match(Identifier);
				setState(281);
				match(Assign);
				setState(282);
				match(OpenBrace);
				setState(283);
				propertyAssignment();
				setState(284);
				match(Comma);
				setState(291);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(285);
						propertyAssignment();
						setState(286);
						assignmentExpression();
						setState(287);
						match(Comma);
						}
						} 
					}
					setState(293);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
				}
				setState(294);
				match(Identifier);
				setState(295);
				match(Colon);
				setState(296);
				match(Identifier);
				setState(297);
				match(Comma);
				setState(298);
				match(CloseBrace);
				setState(299);
				match(SemiColon);
				}
				break;
			case 6:
				_localctx = new Likevar7Context(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(301);
				match(VarModifier);
				setState(302);
				match(Identifier);
				setState(303);
				match(Assign);
				setState(304);
				objectLiteral();
				setState(305);
				bodyiden();
				setState(306);
				objectLiteral();
				}
				break;
			case 7:
				_localctx = new Variablestatament7Context(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(311);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
				case 1:
					{
					setState(308);
					match(Identifier);
					setState(309);
					match(Colon);
					}
					break;
				case 2:
					{
					setState(310);
					propertyAssignment();
					}
					break;
				}
				setState(314);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VarModifier) {
					{
					setState(313);
					match(VarModifier);
					}
				}

				setState(316);
				match(Identifier);
				setState(317);
				match(Assign);
				setState(319);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
				case 1:
					{
					setState(318);
					value(0);
					}
					break;
				}
				setState(322);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
				case 1:
					{
					setState(321);
					thisExpression();
					}
					break;
				}
				setState(325);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
				case 1:
					{
					setState(324);
					match(Dot);
					}
					break;
				}
				setState(328);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
				case 1:
					{
					setState(327);
					match(SemiColon);
					}
					break;
				}
				setState(331);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
				case 1:
					{
					setState(330);
					match(CloseBrace);
					}
					break;
				}
				}
				break;
			case 8:
				_localctx = new Variablestatament17Context(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(335);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
				case 1:
					{
					setState(333);
					match(Identifier);
					setState(334);
					match(Colon);
					}
					break;
				}
				setState(337);
				match(Identifier);
				setState(338);
				match(Pipe);
				setState(344);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7320551102087168L) != 0)) {
					{
					setState(339);
					value(0);
					setState(340);
					match(Assign);
					setState(342);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7320551102087168L) != 0)) {
						{
						setState(341);
						value(0);
						}
					}

					}
				}

				setState(346);
				match(SemiColon);
				}
				break;
			case 9:
				_localctx = new ConrContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(367);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
				case 1:
					{
					setState(348);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==VarModifier) {
						{
						setState(347);
						match(VarModifier);
						}
					}

					setState(350);
					match(Identifier);
					setState(351);
					match(Assign);
					setState(353);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
					case 1:
						{
						setState(352);
						value(0);
						}
						break;
					}
					setState(356);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
					case 1:
						{
						setState(355);
						thisExpression();
						}
						break;
					}
					setState(359);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==Dot) {
						{
						setState(358);
						match(Dot);
						}
					}

					setState(362);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==SemiColon) {
						{
						setState(361);
						match(SemiColon);
						}
					}

					setState(365);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==CloseBrace) {
						{
						setState(364);
						match(CloseBrace);
						}
					}

					}
					break;
				}
				setState(380);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,31,_ctx) ) {
				case 1:
					{
					{
					setState(369);
					thisExpression();
					}
					setState(370);
					match(Assign);
					setState(371);
					match(OpenBrace);
					setState(377);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(372);
							propertyAssignment();
							setState(373);
							match(Comma);
							}
							} 
						}
						setState(379);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
					}
					}
					break;
				}
				setState(382);
				match(Identifier);
				setState(383);
				match(OpenParen);
				setState(384);
				match(HTMLTags);
				setState(385);
				match(Assign);
				setState(386);
				match(GT);
				setState(387);
				match(HTMLTags);
				setState(388);
				match(Dot);
				setState(389);
				match(Identifier);
				setState(391);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EXCLAMATION) {
					{
					setState(390);
					match(EXCLAMATION);
					}
				}

				setState(396);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Assign) {
					{
					{
					setState(393);
					match(Assign);
					}
					}
					setState(398);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(400);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
				case 1:
					{
					setState(399);
					match(Identifier);
					}
					break;
				}
				setState(403);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==This || _la==Identifier) {
					{
					setState(402);
					thisExpression();
					}
				}

				setState(405);
				match(CloseParen);
				setState(406);
				match(SemiColon);
				}
				break;
			case 10:
				_localctx = new Variablestatament2Context(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(407);
				objectLiteral();
				}
				break;
			case 11:
				_localctx = new MergeContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(408);
				match(OpenBrace);
				setState(409);
				match(Identifier);
				setState(410);
				match(Dot);
				setState(412);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VarModifier) {
					{
					setState(411);
					match(VarModifier);
					}
				}

				setState(414);
				match(Identifier);
				setState(415);
				match(Assign);
				setState(417);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
				case 1:
					{
					setState(416);
					value(0);
					}
					break;
				}
				setState(420);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
				case 1:
					{
					setState(419);
					assignmentExpression();
					}
					break;
				}
				setState(423);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Dot) {
					{
					setState(422);
					match(Dot);
					}
				}

				setState(426);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SemiColon) {
					{
					setState(425);
					match(SemiColon);
					}
				}

				setState(429);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==CloseBrace) {
					{
					setState(428);
					match(CloseBrace);
					}
				}

				setState(431);
				match(Identifier);
				}
				break;
			case 12:
				_localctx = new IfContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(432);
				ifstate();
				}
				break;
			case 13:
				_localctx = new Variablestatament3Context(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(433);
				match(VarModifier);
				setState(434);
				match(Identifier);
				setState(435);
				match(Colon);
				setState(436);
				typeSingle();
				setState(437);
				match(SemiColon);
				}
				break;
			case 14:
				_localctx = new Variablestatament4Context(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(439);
				match(Identifier);
				setState(440);
				match(Colon);
				setState(441);
				typeSingle();
				setState(442);
				match(Assign);
				setState(443);
				value(0);
				setState(444);
				match(SemiColon);
				}
				break;
			case 15:
				_localctx = new Variablestatament5Context(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(446);
				match(VarModifier);
				setState(447);
				match(Identifier);
				setState(448);
				match(Assign);
				setState(449);
				thisExpression();
				setState(450);
				match(Dot);
				setState(451);
				match(Identifier);
				setState(452);
				match(OpenParen);
				setState(453);
				match(StringLiteral);
				setState(454);
				match(CloseParen);
				setState(455);
				match(Dot);
				setState(456);
				match(Identifier);
				setState(457);
				match(OpenParen);
				setState(458);
				match(Identifier);
				setState(459);
				match(Assign);
				setState(460);
				match(GT);
				setState(461);
				match(Identifier);
				setState(462);
				match(Dot);
				setState(463);
				match(Identifier);
				setState(464);
				match(OpenParen);
				setState(468);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CloseParen) {
					{
					{
					setState(465);
					match(CloseParen);
					}
					}
					setState(470);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(471);
				match(SemiColon);
				}
				break;
			case 16:
				_localctx = new Variablestatament6Context(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(473);
				match(VarModifier);
				setState(474);
				match(Identifier);
				setState(475);
				match(Assign);
				setState(476);
				thisExpression();
				setState(477);
				match(Dot);
				setState(478);
				match(Identifier);
				setState(479);
				match(Dot);
				setState(480);
				match(Identifier);
				setState(481);
				match(PLUS);
				setState(483);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==NumericLiteral) {
					{
					setState(482);
					match(NumericLiteral);
					}
				}

				setState(485);
				match(SemiColon);
				}
				break;
			case 17:
				_localctx = new Variablestatament8Context(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(487);
				match(VarModifier);
				setState(488);
				match(Identifier);
				setState(489);
				match(SemiColon);
				}
				break;
			case 18:
				_localctx = new Variablestatament9Context(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(490);
				match(VarModifier);
				}
				break;
			case 19:
				_localctx = new Variablestatament12Context(_localctx);
				enterOuterAlt(_localctx, 19);
				{
				setState(492);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(491);
					match(Identifier);
					}
				}

				setState(494);
				match(OpenParen);
				setState(495);
				match(EXCLAMATION);
				setState(496);
				assignmentExpression();
				setState(497);
				match(Dot);
				setState(498);
				match(Identifier);
				setState(499);
				match(EXCLAMATION);
				setState(500);
				assignmentExpression();
				setState(501);
				match(Dot);
				setState(502);
				match(Identifier);
				setState(503);
				match(EXCLAMATION);
				setState(504);
				assignmentExpression();
				setState(505);
				match(CloseParen);
				setState(507);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Return) {
					{
					setState(506);
					match(Return);
					}
				}

				}
				break;
			case 20:
				_localctx = new Variablestatament13Context(_localctx);
				enterOuterAlt(_localctx, 20);
				{
				setState(509);
				match(Identifier);
				setState(510);
				match(Colon);
				setState(511);
				typeSingle();
				setState(512);
				match(Comma);
				setState(513);
				match(CloseBrace);
				setState(514);
				match(SemiColon);
				}
				break;
			case 21:
				_localctx = new Variablestatament14Context(_localctx);
				enterOuterAlt(_localctx, 21);
				{
				setState(516);
				match(Identifier);
				setState(517);
				match(SemiColon);
				}
				break;
			case 22:
				_localctx = new Variablestatament18Context(_localctx);
				enterOuterAlt(_localctx, 22);
				{
				setState(518);
				match(Identifier);
				setState(519);
				match(Colon);
				}
				break;
			case 23:
				_localctx = new Variablestatament19Context(_localctx);
				enterOuterAlt(_localctx, 23);
				{
				setState(520);
				match(Dot);
				}
				break;
			case 24:
				_localctx = new Variablestatament20Context(_localctx);
				enterOuterAlt(_localctx, 24);
				{
				setState(521);
				match(Identifier);
				setState(523);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
				case 1:
					{
					setState(522);
					match(CloseSquareBracket);
					}
					break;
				}
				}
				break;
			case 25:
				_localctx = new Variablestatament21Context(_localctx);
				enterOuterAlt(_localctx, 25);
				{
				setState(525);
				match(CloseBrace);
				}
				break;
			case 26:
				_localctx = new Variablestatament22Context(_localctx);
				enterOuterAlt(_localctx, 26);
				{
				setState(526);
				match(CloseParen);
				}
				break;
			case 27:
				_localctx = new Variablestatament23Context(_localctx);
				enterOuterAlt(_localctx, 27);
				{
				setState(527);
				match(Identifier);
				setState(528);
				match(Dot);
				setState(529);
				match(Identifier);
				setState(530);
				match(Assign);
				setState(531);
				assignmentExpression();
				setState(532);
				match(Dot);
				setState(533);
				match(Identifier);
				setState(534);
				match(SemiColon);
				setState(536);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,47,_ctx) ) {
				case 1:
					{
					setState(535);
					match(CloseBrace);
					}
					break;
				}
				}
				break;
			case 28:
				_localctx = new Variablestatament24Context(_localctx);
				enterOuterAlt(_localctx, 28);
				{
				setState(538);
				match(Identifier);
				setState(539);
				match(Colon);
				setState(540);
				match(Identifier);
				}
				break;
			case 29:
				_localctx = new Variablestatament25Context(_localctx);
				enterOuterAlt(_localctx, 29);
				{
				setState(541);
				assignmentExpression();
				}
				break;
			case 30:
				_localctx = new Variablestatament26Context(_localctx);
				enterOuterAlt(_localctx, 30);
				{
				setState(542);
				assignmentExpression();
				setState(544);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,48,_ctx) ) {
				case 1:
					{
					setState(543);
					match(CloseBrace);
					}
					break;
				}
				}
				break;
			case 31:
				_localctx = new Variablestatament27Context(_localctx);
				enterOuterAlt(_localctx, 31);
				{
				setState(546);
				match(OpenParen);
				setState(547);
				match(StringLiteral);
				setState(548);
				match(CloseParen);
				}
				break;
			case 32:
				_localctx = new Variablestatament29Context(_localctx);
				enterOuterAlt(_localctx, 32);
				{
				setState(549);
				match(SemiColon);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BodyidenContext extends ParserRuleContext {
		public BodyidenContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bodyiden; }
	 
		public BodyidenContext() { }
		public void copyFrom(BodyidenContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BodidenContext extends BodyidenContext {
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public List<ThisExpressionContext> thisExpression() {
			return getRuleContexts(ThisExpressionContext.class);
		}
		public ThisExpressionContext thisExpression(int i) {
			return getRuleContext(ThisExpressionContext.class,i);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public BodidenContext(BodyidenContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBodiden(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBodiden(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBodiden(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BodyidenContext bodyiden() throws RecognitionException {
		BodyidenContext _localctx = new BodyidenContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_bodyiden);
		try {
			_localctx = new BodidenContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(552);
			propertyAssignment();
			setState(553);
			match(Comma);
			setState(554);
			propertyAssignment();
			setState(555);
			thisExpression();
			setState(556);
			match(Comma);
			setState(557);
			propertyAssignment();
			setState(558);
			thisExpression();
			setState(559);
			match(Comma);
			setState(560);
			propertyAssignment();
			setState(561);
			match(Comma);
			setState(562);
			match(CloseBrace);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElseruContext extends ParserRuleContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public ModuleElementContext moduleElement() {
			return getRuleContext(ModuleElementContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<VariableStatementContext> variableStatement() {
			return getRuleContexts(VariableStatementContext.class);
		}
		public VariableStatementContext variableStatement(int i) {
			return getRuleContext(VariableStatementContext.class,i);
		}
		public ElseruContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elseru; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterElseru(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitElseru(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitElseru(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElseruContext elseru() throws RecognitionException {
		ElseruContext _localctx = new ElseruContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_elseru);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(564);
			match(Identifier);
			setState(565);
			match(OpenBrace);
			setState(569);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,50,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(566);
					variableStatement();
					}
					} 
				}
				setState(571);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,50,_ctx);
			}
			setState(572);
			moduleElement();
			setState(576);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,51,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(573);
					variableStatement();
					}
					} 
				}
				setState(578);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,51,_ctx);
			}
			setState(579);
			match(CloseBrace);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfstateContext extends ParserRuleContext {
		public IfstateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifstate; }
	 
		public IfstateContext() { }
		public void copyFrom(IfstateContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConditionContext extends IfstateContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> OpenParen() { return getTokens(AngularParser.OpenParen); }
		public TerminalNode OpenParen(int i) {
			return getToken(AngularParser.OpenParen, i);
		}
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public ConditionContext(IfstateContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCondition(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class If2Context extends IfstateContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public List<VariableStatementContext> variableStatement() {
			return getRuleContexts(VariableStatementContext.class);
		}
		public VariableStatementContext variableStatement(int i) {
			return getRuleContext(VariableStatementContext.class,i);
		}
		public If2Context(IfstateContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIf2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIf2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIf2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfsContext extends IfstateContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public TerminalNode EXCLAMATION() { return getToken(AngularParser.EXCLAMATION, 0); }
		public TerminalNode NullLiteral() { return getToken(AngularParser.NullLiteral, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<VariableStatementContext> variableStatement() {
			return getRuleContexts(VariableStatementContext.class);
		}
		public VariableStatementContext variableStatement(int i) {
			return getRuleContext(VariableStatementContext.class,i);
		}
		public IfsContext(IfstateContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIfs(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIfs(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIfs(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfstateContext ifstate() throws RecognitionException {
		IfstateContext _localctx = new IfstateContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_ifstate);
		int _la;
		try {
			int _alt;
			setState(629);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,58,_ctx) ) {
			case 1:
				_localctx = new If2Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(581);
				match(Identifier);
				setState(582);
				match(OpenParen);
				setState(583);
				match(Identifier);
				setState(584);
				match(CloseParen);
				setState(586);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,52,_ctx) ) {
				case 1:
					{
					setState(585);
					match(OpenBrace);
					}
					break;
				}
				setState(589);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,53,_ctx) ) {
				case 1:
					{
					setState(588);
					methodBody();
					}
					break;
				}
				setState(594);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(591);
						variableStatement();
						}
						} 
					}
					setState(596);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
				}
				setState(597);
				match(CloseBrace);
				}
				break;
			case 2:
				_localctx = new ConditionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(600);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
				case 1:
					{
					setState(598);
					match(Identifier);
					setState(599);
					match(OpenParen);
					}
					break;
				}
				setState(602);
				match(Identifier);
				setState(603);
				match(OpenParen);
				setState(604);
				match(StringLiteral);
				setState(605);
				match(CloseParen);
				setState(606);
				methodBody();
				}
				break;
			case 3:
				_localctx = new IfsContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(607);
				match(Identifier);
				setState(608);
				match(OpenParen);
				setState(609);
				typeLiteral();
				setState(610);
				thisExpression();
				setState(611);
				match(EXCLAMATION);
				setState(615);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Assign) {
					{
					{
					setState(612);
					match(Assign);
					}
					}
					setState(617);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(618);
				match(NullLiteral);
				setState(619);
				match(CloseParen);
				setState(620);
				match(OpenBrace);
				setState(624);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,57,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(621);
						variableStatement();
						}
						} 
					}
					setState(626);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,57,_ctx);
				}
				setState(627);
				match(CloseBrace);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfbodyContext extends ParserRuleContext {
		public IfbodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifbody; }
	 
		public IfbodyContext() { }
		public void copyFrom(IfbodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfedContext extends IfbodyContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public List<TerminalNode> HTMLTags() { return getTokens(AngularParser.HTMLTags); }
		public TerminalNode HTMLTags(int i) {
			return getToken(AngularParser.HTMLTags, i);
		}
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public List<TerminalNode> SemiColon() { return getTokens(AngularParser.SemiColon); }
		public TerminalNode SemiColon(int i) {
			return getToken(AngularParser.SemiColon, i);
		}
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode EXCLAMATION() { return getToken(AngularParser.EXCLAMATION, 0); }
		public IfedContext(IfbodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIfed(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIfed(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIfed(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfbodyContext ifbody() throws RecognitionException {
		IfbodyContext _localctx = new IfbodyContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_ifbody);
		int _la;
		try {
			_localctx = new IfedContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(631);
			match(OpenBrace);
			setState(633);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==VarModifier) {
				{
				setState(632);
				match(VarModifier);
				}
			}

			setState(635);
			match(Identifier);
			setState(636);
			match(Assign);
			setState(638);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,60,_ctx) ) {
			case 1:
				{
				setState(637);
				value(0);
				}
				break;
			}
			setState(641);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,61,_ctx) ) {
			case 1:
				{
				setState(640);
				assignmentExpression();
				}
				break;
			}
			setState(644);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Dot) {
				{
				setState(643);
				match(Dot);
				}
			}

			setState(647);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SemiColon) {
				{
				setState(646);
				match(SemiColon);
				}
			}

			setState(650);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CloseBrace) {
				{
				setState(649);
				match(CloseBrace);
				}
			}

			setState(652);
			match(Identifier);
			setState(653);
			match(OpenParen);
			setState(654);
			match(HTMLTags);
			setState(655);
			match(Assign);
			setState(656);
			match(GT);
			setState(657);
			match(HTMLTags);
			setState(658);
			match(Dot);
			setState(659);
			match(Identifier);
			setState(661);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXCLAMATION) {
				{
				setState(660);
				match(EXCLAMATION);
				}
			}

			setState(666);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Assign) {
				{
				{
				setState(663);
				match(Assign);
				}
				}
				setState(668);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(670);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,67,_ctx) ) {
			case 1:
				{
				setState(669);
				match(Identifier);
				}
				break;
			}
			setState(673);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==This || _la==Identifier) {
				{
				setState(672);
				assignmentExpression();
				}
			}

			setState(675);
			match(CloseParen);
			setState(676);
			match(SemiColon);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PuContext extends ParserRuleContext {
		public PuContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pu; }
	 
		public PuContext() { }
		public void copyFrom(PuContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Iden1Context extends PuContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public IfstateContext ifstate() {
			return getRuleContext(IfstateContext.class,0);
		}
		public Iden1Context(PuContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIden1(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIden1(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIden1(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PuContext pu() throws RecognitionException {
		PuContext _localctx = new PuContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_pu);
		try {
			_localctx = new Iden1Context(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(678);
			match(Identifier);
			setState(679);
			match(OpenParen);
			setState(680);
			match(Identifier);
			setState(681);
			match(CloseParen);
			setState(682);
			ifstate();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeLiteralContext extends ParserRuleContext {
		public TypeLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeLiteral; }
	 
		public TypeLiteralContext() { }
		public void copyFrom(TypeLiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringLiterContext extends TypeLiteralContext {
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public StringLiterContext(TypeLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStringLiter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStringLiter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStringLiter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnionTypeLabelContext extends TypeLiteralContext {
		public UnionTypeContext unionType() {
			return getRuleContext(UnionTypeContext.class,0);
		}
		public UnionTypeLabelContext(TypeLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterUnionTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitUnionTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitUnionTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringTypeLabelContext extends TypeLiteralContext {
		public TerminalNode StringType() { return getToken(AngularParser.StringType, 0); }
		public StringTypeLabelContext(TypeLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStringTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStringTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStringTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumberTypeLabelContext extends TypeLiteralContext {
		public TerminalNode NumberType() { return getToken(AngularParser.NumberType, 0); }
		public NumberTypeLabelContext(TypeLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNumberTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNumberTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNumberTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AnyTypeLabelContext extends TypeLiteralContext {
		public TerminalNode AnyType() { return getToken(AngularParser.AnyType, 0); }
		public AnyTypeLabelContext(TypeLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAnyTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAnyTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAnyTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdenteContext extends TypeLiteralContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public IdenteContext(TypeLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIdente(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIdente(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIdente(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierTypeLabelContext extends TypeLiteralContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public IdentifierTypeLabelContext(TypeLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIdentifierTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIdentifierTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIdentifierTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BooleanTypeLabelContext extends TypeLiteralContext {
		public TerminalNode BooleanType() { return getToken(AngularParser.BooleanType, 0); }
		public BooleanTypeLabelContext(TypeLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBooleanTypeLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBooleanTypeLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBooleanTypeLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeLiteralContext typeLiteral() throws RecognitionException {
		TypeLiteralContext _localctx = new TypeLiteralContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_typeLiteral);
		try {
			int _alt;
			setState(699);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,70,_ctx) ) {
			case 1:
				_localctx = new UnionTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(684);
				unionType();
				}
				break;
			case 2:
				_localctx = new StringTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(685);
				match(StringType);
				}
				break;
			case 3:
				_localctx = new NumberTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(686);
				match(NumberType);
				}
				break;
			case 4:
				_localctx = new BooleanTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(687);
				match(BooleanType);
				}
				break;
			case 5:
				_localctx = new AnyTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(688);
				match(AnyType);
				}
				break;
			case 6:
				_localctx = new IdentifierTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(689);
				match(Identifier);
				}
				break;
			case 7:
				_localctx = new StringLiterContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(693);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(690);
						match(StringLiteral);
						}
						} 
					}
					setState(695);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
				}
				}
				break;
			case 8:
				_localctx = new IdenteContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(696);
				match(Identifier);
				setState(697);
				match(OpenSquareBracket);
				setState(698);
				match(CloseSquareBracket);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnionTypeContext extends ParserRuleContext {
		public UnionTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unionType; }
	 
		public UnionTypeContext() { }
		public void copyFrom(UnionTypeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnionContext extends UnionTypeContext {
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public List<TerminalNode> Pipe() { return getTokens(AngularParser.Pipe); }
		public TerminalNode Pipe(int i) {
			return getToken(AngularParser.Pipe, i);
		}
		public UnionContext(UnionTypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterUnion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitUnion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitUnion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnionTypeContext unionType() throws RecognitionException {
		UnionTypeContext _localctx = new UnionTypeContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_unionType);
		try {
			int _alt;
			_localctx = new UnionContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(701);
			match(StringLiteral);
			setState(704); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(702);
					match(Pipe);
					setState(703);
					match(StringLiteral);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(706); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,71,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeSingleContext extends ParserRuleContext {
		public List<TypeLiteralContext> typeLiteral() {
			return getRuleContexts(TypeLiteralContext.class);
		}
		public TypeLiteralContext typeLiteral(int i) {
			return getRuleContext(TypeLiteralContext.class,i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public List<TerminalNode> Pipe() { return getTokens(AngularParser.Pipe); }
		public TerminalNode Pipe(int i) {
			return getToken(AngularParser.Pipe, i);
		}
		public TypeSingleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeSingle; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTypeSingle(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTypeSingle(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTypeSingle(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeSingleContext typeSingle() throws RecognitionException {
		TypeSingleContext _localctx = new TypeSingleContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_typeSingle);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(710);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,72,_ctx) ) {
			case 1:
				{
				setState(708);
				typeLiteral();
				}
				break;
			case 2:
				{
				setState(709);
				match(StringLiteral);
				}
				break;
			}
			setState(719);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Pipe) {
				{
				{
				setState(712);
				match(Pipe);
				setState(715);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,73,_ctx) ) {
				case 1:
					{
					setState(713);
					typeLiteral();
					}
					break;
				case 2:
					{
					setState(714);
					match(StringLiteral);
					}
					break;
				}
				}
				}
				setState(721);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ParserRuleContext {
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
	 
		public ClassBodyContext() { }
		public void copyFrom(ClassBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Classbod2Context extends ClassBodyContext {
		public List<VariableStatementContext> variableStatement() {
			return getRuleContexts(VariableStatementContext.class);
		}
		public VariableStatementContext variableStatement(int i) {
			return getRuleContext(VariableStatementContext.class,i);
		}
		public Classbod2Context(ClassBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassbod2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassbod2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassbod2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassbodContext extends ClassBodyContext {
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<VariableDeclarationContext> variableDeclaration() {
			return getRuleContexts(VariableDeclarationContext.class);
		}
		public VariableDeclarationContext variableDeclaration(int i) {
			return getRuleContext(VariableDeclarationContext.class,i);
		}
		public List<Iff2Context> iff2() {
			return getRuleContexts(Iff2Context.class);
		}
		public Iff2Context iff2(int i) {
			return getRuleContext(Iff2Context.class,i);
		}
		public List<ArrayLiteralContext> arrayLiteral() {
			return getRuleContexts(ArrayLiteralContext.class);
		}
		public ArrayLiteralContext arrayLiteral(int i) {
			return getRuleContext(ArrayLiteralContext.class,i);
		}
		public List<ObjectLiteralContext> objectLiteral() {
			return getRuleContexts(ObjectLiteralContext.class);
		}
		public ObjectLiteralContext objectLiteral(int i) {
			return getRuleContext(ObjectLiteralContext.class,i);
		}
		public ClassbodContext(ClassBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassbod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassbod(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassbod(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_classBody);
		try {
			int _alt;
			setState(741);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,78,_ctx) ) {
			case 1:
				_localctx = new ClassbodContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(722);
				match(ClassKeyword);
				setState(723);
				match(Identifier);
				setState(724);
				match(OpenBrace);
				setState(731);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,76,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						setState(729);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,75,_ctx) ) {
						case 1:
							{
							setState(725);
							variableDeclaration();
							}
							break;
						case 2:
							{
							setState(726);
							iff2();
							}
							break;
						case 3:
							{
							setState(727);
							arrayLiteral();
							}
							break;
						case 4:
							{
							setState(728);
							objectLiteral();
							}
							break;
						}
						} 
					}
					setState(733);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,76,_ctx);
				}
				setState(734);
				match(CloseBrace);
				}
				break;
			case 2:
				_localctx = new Classbod2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(738);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,77,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(735);
						variableStatement();
						}
						} 
					}
					setState(740);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,77,_ctx);
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public List<TerminalNode> OpenParen() { return getTokens(AngularParser.OpenParen); }
		public TerminalNode OpenParen(int i) {
			return getToken(AngularParser.OpenParen, i);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public List<TerminalNode> CloseParen() { return getTokens(AngularParser.CloseParen); }
		public TerminalNode CloseParen(int i) {
			return getToken(AngularParser.CloseParen, i);
		}
		public List<TerminalNode> Pipe() { return getTokens(AngularParser.Pipe); }
		public TerminalNode Pipe(int i) {
			return getToken(AngularParser.Pipe, i);
		}
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode Null() { return getToken(AngularParser.Null, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_variableDeclaration);
		int _la;
		try {
			setState(793);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Identifier:
				enterOuterAlt(_localctx, 1);
				{
				setState(743);
				match(Identifier);
				setState(782);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case OpenParen:
					{
					setState(744);
					match(OpenParen);
					setState(745);
					parameterList();
					setState(747);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==OpenParen) {
						{
						setState(746);
						match(OpenParen);
						}
					}

					setState(750);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,80,_ctx) ) {
					case 1:
						{
						setState(749);
						match(CloseParen);
						}
						break;
					}
					setState(753);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==CloseParen) {
						{
						setState(752);
						match(CloseParen);
						}
					}

					setState(758);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Pipe) {
						{
						{
						setState(755);
						match(Pipe);
						}
						}
						setState(760);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(761);
					value(0);
					setState(763);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==CloseParen) {
						{
						setState(762);
						match(CloseParen);
						}
					}

					setState(766);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,84,_ctx) ) {
					case 1:
						{
						setState(765);
						assignmentExpression();
						}
						break;
					}
					setState(771);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Pipe) {
						{
						{
						setState(768);
						match(Pipe);
						}
						}
						setState(773);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(774);
					value(0);
					setState(776);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==CloseParen) {
						{
						setState(775);
						match(CloseParen);
						}
					}

					}
					break;
				case Colon:
					{
					setState(778);
					match(Colon);
					setState(779);
					typeLiteral();
					}
					break;
				case Assign:
					{
					setState(780);
					match(Assign);
					setState(781);
					value(0);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case CloseBrace:
				enterOuterAlt(_localctx, 2);
				{
				setState(784);
				match(CloseBrace);
				setState(788);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case Assign:
					{
					setState(785);
					match(Assign);
					setState(786);
					value(0);
					}
					break;
				case Null:
					{
					setState(787);
					match(Null);
					}
					break;
				case OpenBrace:
				case CloseBrace:
				case OpenSquareBracket:
				case Identifier:
				case SemiColon:
					break;
				default:
					break;
				}
				setState(791);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SemiColon) {
					{
					setState(790);
					match(SemiColon);
					}
				}

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Iff2Context extends ParserRuleContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public List<TerminalNode> OpenParen() { return getTokens(AngularParser.OpenParen); }
		public TerminalNode OpenParen(int i) {
			return getToken(AngularParser.OpenParen, i);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public List<TerminalNode> CloseParen() { return getTokens(AngularParser.CloseParen); }
		public TerminalNode CloseParen(int i) {
			return getToken(AngularParser.CloseParen, i);
		}
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public Iff2Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_iff2; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIff2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIff2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIff2(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Iff2Context iff2() throws RecognitionException {
		Iff2Context _localctx = new Iff2Context(_ctx, getState());
		enterRule(_localctx, 36, RULE_iff2);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(795);
			match(Identifier);
			setState(796);
			match(OpenParen);
			setState(797);
			parameterList();
			setState(798);
			match(OpenParen);
			setState(799);
			match(StringLiteral);
			setState(800);
			match(CloseParen);
			setState(801);
			match(CloseParen);
			setState(802);
			match(OpenBrace);
			setState(803);
			assignmentExpression();
			setState(804);
			variableStatement();
			setState(805);
			assignmentExpression();
			setState(806);
			match(CloseBrace);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
	 
		public ValueContext() { }
		public void copyFrom(ValueContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralValueContext extends ValueContext {
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ArrayLiteralValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterArrayLiteralValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitArrayLiteralValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitArrayLiteralValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NullLiteralValueContext extends ValueContext {
		public TerminalNode NullLiteral() { return getToken(AngularParser.NullLiteral, 0); }
		public NullLiteralValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNullLiteralValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNullLiteralValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNullLiteralValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValContext extends ValueContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode AsKeyword() { return getToken(AngularParser.AsKeyword, 0); }
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public ValContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVal(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringLiteralValueContext extends ValueContext {
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public StringLiteralValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStringLiteralValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStringLiteralValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStringLiteralValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumericLiteralValueContext extends ValueContext {
		public TerminalNode NumericLiteral() { return getToken(AngularParser.NumericLiteral, 0); }
		public NumericLiteralValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNumericLiteralValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNumericLiteralValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNumericLiteralValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DetailsArrayValueContext extends ValueContext {
		public DetailsArrayContext detailsArray() {
			return getRuleContext(DetailsArrayContext.class,0);
		}
		public DetailsArrayValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterDetailsArrayValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitDetailsArrayValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitDetailsArrayValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierValueContext extends ValueContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public IdentifierValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIdentifierValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIdentifierValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIdentifierValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralValueContext extends ValueContext {
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public ObjectLiteralValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterObjectLiteralValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitObjectLiteralValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitObjectLiteralValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		return value(0);
	}

	private ValueContext value(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ValueContext _localctx = new ValueContext(_ctx, _parentState);
		ValueContext _prevctx = _localctx;
		int _startState = 38;
		enterRecursionRule(_localctx, 38, RULE_value, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(822);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,93,_ctx) ) {
			case 1:
				{
				_localctx = new StringLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(809);
				match(StringLiteral);
				}
				break;
			case 2:
				{
				_localctx = new NumericLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(810);
				match(NumericLiteral);
				}
				break;
			case 3:
				{
				_localctx = new ArrayLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(811);
				arrayLiteral();
				}
				break;
			case 4:
				{
				_localctx = new ObjectLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(812);
				objectLiteral();
				}
				break;
			case 5:
				{
				_localctx = new DetailsArrayValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(813);
				detailsArray();
				}
				break;
			case 6:
				{
				_localctx = new NullLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(814);
				match(NullLiteral);
				}
				break;
			case 7:
				{
				_localctx = new IdentifierValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(815);
				match(Identifier);
				setState(817);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,91,_ctx) ) {
				case 1:
					{
					setState(816);
					match(Dot);
					}
					break;
				}
				setState(820);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,92,_ctx) ) {
				case 1:
					{
					setState(819);
					match(Identifier);
					}
					break;
				}
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(829);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,94,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ValContext(new ValueContext(_parentctx, _parentState));
					pushNewRecursionContext(_localctx, _startState, RULE_value);
					setState(824);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(825);
					match(AsKeyword);
					setState(826);
					typeLiteral();
					}
					} 
				}
				setState(831);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,94,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralContext extends ParserRuleContext {
		public ArrayLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayLiteral; }
	 
		public ArrayLiteralContext() { }
		public void copyFrom(ArrayLiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArraylitContext extends ArrayLiteralContext {
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public List<ProductItemContext> productItem() {
			return getRuleContexts(ProductItemContext.class);
		}
		public ProductItemContext productItem(int i) {
			return getRuleContext(ProductItemContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public ArraylitContext(ArrayLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterArraylit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitArraylit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitArraylit(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Arraylit2Context extends ArrayLiteralContext {
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public Arraylit2Context(ArrayLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterArraylit2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitArraylit2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitArraylit2(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayLiteralContext arrayLiteral() throws RecognitionException {
		ArrayLiteralContext _localctx = new ArrayLiteralContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_arrayLiteral);
		int _la;
		try {
			setState(856);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,99,_ctx) ) {
			case 1:
				_localctx = new ArraylitContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(832);
				match(OpenSquareBracket);
				setState(841);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,96,_ctx) ) {
				case 1:
					{
					setState(833);
					productItem();
					setState(838);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Comma) {
						{
						{
						setState(834);
						match(Comma);
						setState(835);
						productItem();
						}
						}
						setState(840);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
					break;
				}
				setState(843);
				match(CloseSquareBracket);
				}
				break;
			case 2:
				_localctx = new Arraylit2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(844);
				match(OpenSquareBracket);
				setState(853);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7320551102087168L) != 0)) {
					{
					setState(845);
					value(0);
					setState(850);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Comma) {
						{
						{
						setState(846);
						match(Comma);
						setState(847);
						value(0);
						}
						}
						setState(852);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(855);
				match(CloseSquareBracket);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralContext extends ParserRuleContext {
		public ObjectLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectLiteral; }
	 
		public ObjectLiteralContext() { }
		public void copyFrom(ObjectLiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectlitContext extends ObjectLiteralContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public ObjectlitContext(ObjectLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterObjectlit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitObjectlit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitObjectlit(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Objectlit3Context extends ObjectLiteralContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public Objectlit3Context(ObjectLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterObjectlit3(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitObjectlit3(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitObjectlit3(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Objectlit2Context extends ObjectLiteralContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public TerminalNode AS() { return getToken(AngularParser.AS, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public Objectlit2Context(ObjectLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterObjectlit2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitObjectlit2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitObjectlit2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Obje4Context extends ObjectLiteralContext {
		public PropertyAssignmentContext propertyAssignment() {
			return getRuleContext(PropertyAssignmentContext.class,0);
		}
		public Obje4Context(ObjectLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterObje4(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitObje4(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitObje4(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectLiteralContext objectLiteral() throws RecognitionException {
		ObjectLiteralContext _localctx = new ObjectLiteralContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_objectLiteral);
		int _la;
		try {
			int _alt;
			setState(907);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,109,_ctx) ) {
			case 1:
				_localctx = new ObjectlitContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(858);
				match(OpenBrace);
				setState(861);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,100,_ctx) ) {
				case 1:
					{
					setState(859);
					propertyAssignment();
					}
					break;
				case 2:
					{
					setState(860);
					assignmentExpression();
					}
					break;
				}
				setState(870);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(863);
					match(Comma);
					setState(866);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,101,_ctx) ) {
					case 1:
						{
						setState(864);
						propertyAssignment();
						}
						break;
					case 2:
						{
						setState(865);
						assignmentExpression();
						}
						break;
					}
					}
					}
					setState(872);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(873);
				match(CloseBrace);
				}
				break;
			case 2:
				_localctx = new Obje4Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(875);
				propertyAssignment();
				}
				break;
			case 3:
				_localctx = new Objectlit2Context(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(876);
				match(OpenBrace);
				setState(884);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,104,_ctx) ) {
				case 1:
					{
					setState(877);
					propertyAssignment();
					}
					break;
				case 2:
					{
					setState(881);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,103,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(878);
							assignmentExpression();
							}
							} 
						}
						setState(883);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,103,_ctx);
					}
					}
					break;
				}
				setState(893);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(886);
					match(Comma);
					setState(889);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,105,_ctx) ) {
					case 1:
						{
						setState(887);
						propertyAssignment();
						}
						break;
					case 2:
						{
						setState(888);
						assignmentExpression();
						}
						break;
					}
					}
					}
					setState(895);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(897);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==AS) {
					{
					setState(896);
					match(AS);
					}
				}

				setState(902);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7320551102087168L) != 0)) {
					{
					{
					setState(899);
					value(0);
					}
					}
					setState(904);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(905);
				match(CloseBrace);
				}
				break;
			case 4:
				_localctx = new Objectlit3Context(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(906);
				match(OpenBrace);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PushContext extends ParserRuleContext {
		public PushContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_push; }
	 
		public PushContext() { }
		public void copyFrom(PushContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PushruContext extends PushContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParsen() { return getToken(AngularParser.CloseParsen, 0); }
		public PushruContext(PushContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPushru(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPushru(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPushru(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PushContext push() throws RecognitionException {
		PushContext _localctx = new PushContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_push);
		try {
			_localctx = new PushruContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(909);
			match(Identifier);
			setState(910);
			match(OpenParen);
			setState(911);
			match(Identifier);
			setState(912);
			match(CloseParsen);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyAssignmentContext extends ParserRuleContext {
		public PropertyAssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyAssignment; }
	 
		public PropertyAssignmentContext() { }
		public void copyFrom(PropertyAssignmentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyassiContext extends PropertyAssignmentContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public PropertyAssignmentContext propertyAssignment() {
			return getRuleContext(PropertyAssignmentContext.class,0);
		}
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public PropertyassiContext(PropertyAssignmentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPropertyassi(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPropertyassi(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPropertyassi(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Propertyassi2Context extends PropertyAssignmentContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public Propertyassi2Context(PropertyAssignmentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPropertyassi2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPropertyassi2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPropertyassi2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Propertyassi3Context extends PropertyAssignmentContext {
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode SPREAD() { return getToken(AngularParser.SPREAD, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public Propertyassi3Context(PropertyAssignmentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPropertyassi3(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPropertyassi3(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPropertyassi3(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Propertyassi4Context extends PropertyAssignmentContext {
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public TerminalNode SPREAD() { return getToken(AngularParser.SPREAD, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public Propertyassi4Context(PropertyAssignmentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPropertyassi4(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPropertyassi4(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPropertyassi4(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyAssignmentContext propertyAssignment() throws RecognitionException {
		PropertyAssignmentContext _localctx = new PropertyAssignmentContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_propertyAssignment);
		int _la;
		try {
			setState(942);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,115,_ctx) ) {
			case 1:
				_localctx = new Propertyassi2Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(914);
				match(Identifier);
				setState(915);
				match(Colon);
				setState(916);
				match(Identifier);
				setState(917);
				match(Dot);
				setState(918);
				match(Identifier);
				}
				break;
			case 2:
				_localctx = new Propertyassi4Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(919);
				match(OpenSquareBracket);
				setState(921);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SPREAD) {
					{
					setState(920);
					match(SPREAD);
					}
				}

				setState(923);
				match(Identifier);
				setState(924);
				match(Dot);
				setState(925);
				match(Identifier);
				setState(927);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,111,_ctx) ) {
				case 1:
					{
					setState(926);
					match(CloseSquareBracket);
					}
					break;
				}
				}
				break;
			case 3:
				_localctx = new Propertyassi3Context(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(929);
				match(OpenSquareBracket);
				setState(931);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,112,_ctx) ) {
				case 1:
					{
					setState(930);
					match(SPREAD);
					}
					break;
				}
				setState(934);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,113,_ctx) ) {
				case 1:
					{
					setState(933);
					match(CloseSquareBracket);
					}
					break;
				}
				}
				break;
			case 4:
				_localctx = new PropertyassiContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(936);
				match(Identifier);
				setState(937);
				match(Colon);
				setState(940);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,114,_ctx) ) {
				case 1:
					{
					setState(938);
					propertyAssignment();
					}
					break;
				case 2:
					{
					setState(939);
					value(0);
					}
					break;
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FfunContext extends ParserRuleContext {
		public FfunContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ffun; }
	 
		public FfunContext() { }
		public void copyFrom(FfunContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunsContext extends FfunContext {
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public FunsContext(FfunContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFuns(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFuns(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFuns(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FfunContext ffun() throws RecognitionException {
		FfunContext _localctx = new FfunContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_ffun);
		try {
			_localctx = new FunsContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(944);
			thisExpression();
			}
			setState(945);
			match(OpenParen);
			setState(948);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,116,_ctx) ) {
			case 1:
				{
				setState(946);
				match(StringLiteral);
				}
				break;
			case 2:
				{
				setState(947);
				value(0);
				}
				break;
			}
			setState(950);
			match(CloseParen);
			setState(952);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,117,_ctx) ) {
			case 1:
				{
				setState(951);
				match(SemiColon);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentExpressionContext extends ParserRuleContext {
		public AssignmentExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentExpression; }
	 
		public AssignmentExpressionContext() { }
		public void copyFrom(AssignmentExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignStatement3Context extends AssignmentExpressionContext {
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public AssignStatement3Context(AssignmentExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAssignStatement3(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAssignStatement3(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAssignStatement3(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignStatement2Context extends AssignmentExpressionContext {
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public AssignStatement2Context(AssignmentExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAssignStatement2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAssignStatement2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAssignStatement2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Assignstatement4Context extends AssignmentExpressionContext {
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public Assignstatement4Context(AssignmentExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAssignstatement4(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAssignstatement4(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAssignstatement4(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Assignstatement7Context extends AssignmentExpressionContext {
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public Assignstatement7Context(AssignmentExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAssignstatement7(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAssignstatement7(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAssignstatement7(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignStatementContext extends AssignmentExpressionContext {
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public List<ThisExpressionContext> thisExpression() {
			return getRuleContexts(ThisExpressionContext.class);
		}
		public ThisExpressionContext thisExpression(int i) {
			return getRuleContext(ThisExpressionContext.class,i);
		}
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public List<TerminalNode> SemiColon() { return getTokens(AngularParser.SemiColon); }
		public TerminalNode SemiColon(int i) {
			return getToken(AngularParser.SemiColon, i);
		}
		public FfunContext ffun() {
			return getRuleContext(FfunContext.class,0);
		}
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public AssignStatementContext(AssignmentExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAssignStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAssignStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAssignStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentExpressionContext assignmentExpression() throws RecognitionException {
		AssignmentExpressionContext _localctx = new AssignmentExpressionContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_assignmentExpression);
		try {
			int _alt;
			setState(1005);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,126,_ctx) ) {
			case 1:
				_localctx = new Assignstatement4Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(954);
				thisExpression();
				}
				setState(955);
				match(Assign);
				setState(956);
				match(OpenBrace);
				setState(962);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,118,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(957);
						propertyAssignment();
						setState(958);
						match(Comma);
						}
						} 
					}
					setState(964);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,118,_ctx);
				}
				setState(966);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,119,_ctx) ) {
				case 1:
					{
					setState(965);
					propertyAssignment();
					}
					break;
				}
				}
				break;
			case 2:
				_localctx = new Assignstatement7Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(968);
				thisExpression();
				}
				setState(969);
				match(Assign);
				setState(970);
				match(Identifier);
				setState(971);
				match(Dot);
				setState(972);
				match(Identifier);
				setState(973);
				match(Dot);
				setState(974);
				methodBody();
				}
				break;
			case 3:
				_localctx = new AssignStatementContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				{
				setState(976);
				thisExpression();
				}
				setState(977);
				match(Assign);
				setState(983);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,120,_ctx) ) {
				case 1:
					{
					setState(978);
					thisExpression();
					}
					break;
				case 2:
					{
					setState(979);
					match(Identifier);
					setState(980);
					match(Dot);
					setState(981);
					match(Identifier);
					}
					break;
				case 3:
					{
					setState(982);
					value(0);
					}
					break;
				}
				setState(986);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,121,_ctx) ) {
				case 1:
					{
					setState(985);
					match(SemiColon);
					}
					break;
				}
				setState(989);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,122,_ctx) ) {
				case 1:
					{
					setState(988);
					ffun();
					}
					break;
				}
				setState(992);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,123,_ctx) ) {
				case 1:
					{
					setState(991);
					variableStatement();
					}
					break;
				}
				setState(995);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,124,_ctx) ) {
				case 1:
					{
					setState(994);
					match(SemiColon);
					}
					break;
				}
				}
				break;
			case 4:
				_localctx = new AssignStatement2Context(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				{
				setState(997);
				thisExpression();
				}
				setState(998);
				match(OpenParen);
				setState(999);
				value(0);
				setState(1000);
				match(CloseParen);
				setState(1002);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,125,_ctx) ) {
				case 1:
					{
					setState(1001);
					match(SemiColon);
					}
					break;
				}
				}
				break;
			case 5:
				_localctx = new AssignStatement3Context(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				{
				setState(1004);
				thisExpression();
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProductObjectContext extends ParserRuleContext {
		public ProductObjectContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_productObject; }
	 
		public ProductObjectContext() { }
		public void copyFrom(ProductObjectContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ProductobjeContext extends ProductObjectContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<ProductPropertyContext> productProperty() {
			return getRuleContexts(ProductPropertyContext.class);
		}
		public ProductPropertyContext productProperty(int i) {
			return getRuleContext(ProductPropertyContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public ProductobjeContext(ProductObjectContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProductobje(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProductobje(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProductobje(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProductObjectContext productObject() throws RecognitionException {
		ProductObjectContext _localctx = new ProductObjectContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_productObject);
		int _la;
		try {
			_localctx = new ProductobjeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1007);
			match(OpenBrace);
			setState(1016);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,128,_ctx) ) {
			case 1:
				{
				setState(1008);
				productProperty();
				setState(1013);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1009);
					match(Comma);
					setState(1010);
					productProperty();
					}
					}
					setState(1015);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			}
			setState(1018);
			match(CloseBrace);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProductPropertyContext extends ParserRuleContext {
		public ProductPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_productProperty; }
	 
		public ProductPropertyContext() { }
		public void copyFrom(ProductPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ProductpropContext extends ProductPropertyContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ProductpropContext(ProductPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProductprop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProductprop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProductprop(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProductPropertyContext productProperty() throws RecognitionException {
		ProductPropertyContext _localctx = new ProductPropertyContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_productProperty);
		int _la;
		try {
			_localctx = new ProductpropContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1023);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(1020);
				match(Identifier);
				setState(1021);
				match(Colon);
				setState(1022);
				value(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DetailsArrayContext extends ParserRuleContext {
		public DetailsArrayContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_detailsArray; }
	 
		public DetailsArrayContext() { }
		public void copyFrom(DetailsArrayContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DetailsarrContext extends DetailsArrayContext {
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public DetailsarrContext(DetailsArrayContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterDetailsarr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitDetailsarr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitDetailsarr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DetailsArrayContext detailsArray() throws RecognitionException {
		DetailsArrayContext _localctx = new DetailsArrayContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_detailsArray);
		int _la;
		try {
			_localctx = new DetailsarrContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1025);
			match(OpenSquareBracket);
			setState(1036);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==StringLiteral) {
				{
				setState(1026);
				match(StringLiteral);
				setState(1033);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1027);
					match(Comma);
					setState(1029);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==StringLiteral) {
						{
						setState(1028);
						match(StringLiteral);
						}
					}

					}
					}
					setState(1035);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(1038);
			match(CloseSquareBracket);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DetailsItemContext extends ParserRuleContext {
		public DetailsItemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_detailsItem; }
	 
		public DetailsItemContext() { }
		public void copyFrom(DetailsItemContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringLiteralItemContext extends DetailsItemContext {
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public StringLiteralItemContext(DetailsItemContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStringLiteralItem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStringLiteralItem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStringLiteralItem(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringLiteralWithColonsItemContext extends DetailsItemContext {
		public TerminalNode StringLiteralWithColons() { return getToken(AngularParser.StringLiteralWithColons, 0); }
		public StringLiteralWithColonsItemContext(DetailsItemContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStringLiteralWithColonsItem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStringLiteralWithColonsItem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStringLiteralWithColonsItem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DetailsItemContext detailsItem() throws RecognitionException {
		DetailsItemContext _localctx = new DetailsItemContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_detailsItem);
		try {
			setState(1042);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case StringLiteralWithColons:
				_localctx = new StringLiteralWithColonsItemContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1040);
				match(StringLiteralWithColons);
				}
				break;
			case StringLiteral:
				_localctx = new StringLiteralItemContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1041);
				match(StringLiteral);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListContext extends ParserRuleContext {
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_parameterList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1052);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,135,_ctx) ) {
			case 1:
				{
				setState(1044);
				parameter();
				setState(1049);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1045);
					match(Comma);
					setState(1046);
					parameter();
					}
					}
					setState(1051);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterContext extends ParserRuleContext {
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
	 
		public ParameterContext() { }
		public void copyFrom(ParameterContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TypedParameterContext extends ParameterContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public TypedParameterContext(ParameterContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTypedParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTypedParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTypedParameter(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OptionalTypedParameterContext extends ParameterContext {
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public OptionalTypedParameterContext(ParameterContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterOptionalTypedParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitOptionalTypedParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitOptionalTypedParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_parameter);
		int _la;
		try {
			setState(1067);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,139,_ctx) ) {
			case 1:
				_localctx = new TypedParameterContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1054);
				match(Identifier);
				setState(1055);
				match(Colon);
				setState(1056);
				typeLiteral();
				}
				break;
			case 2:
				_localctx = new OptionalTypedParameterContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1058);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VarModifier) {
					{
					setState(1057);
					match(VarModifier);
					}
				}

				setState(1061);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,137,_ctx) ) {
				case 1:
					{
					setState(1060);
					match(Identifier);
					}
					break;
				}
				setState(1064);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Colon) {
					{
					setState(1063);
					match(Colon);
					}
				}

				setState(1066);
				typeLiteral();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParContext extends ParserRuleContext {
		public ParContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_par; }
	 
		public ParContext() { }
		public void copyFrom(ParContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParMethContext extends ParContext {
		public List<TerminalNode> Identefier() { return getTokens(AngularParser.Identefier); }
		public TerminalNode Identefier(int i) {
			return getToken(AngularParser.Identefier, i);
		}
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public ParMethContext(ParContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterParMeth(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitParMeth(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitParMeth(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParContext par() throws RecognitionException {
		ParContext _localctx = new ParContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_par);
		try {
			_localctx = new ParMethContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1069);
			match(Identefier);
			setState(1070);
			match(Colon);
			setState(1071);
			match(Identefier);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ThisfullContext extends ParserRuleContext {
		public ThisfullContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thisfull; }
	 
		public ThisfullContext() { }
		public void copyFrom(ThisfullContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FullthisContext extends ThisfullContext {
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public FullthisContext(ThisfullContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFullthis(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFullthis(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFullthis(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ThisfullContext thisfull() throws RecognitionException {
		ThisfullContext _localctx = new ThisfullContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_thisfull);
		try {
			_localctx = new FullthisContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1073);
			thisExpression();
			setState(1074);
			match(Assign);
			setState(1075);
			objectLiteral();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodBodyContext extends ParserRuleContext {
		public MethodBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodBody; }
	 
		public MethodBodyContext() { }
		public void copyFrom(MethodBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodbodContext extends MethodBodyContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public List<TerminalNode> CloseBrace() { return getTokens(AngularParser.CloseBrace); }
		public TerminalNode CloseBrace(int i) {
			return getToken(AngularParser.CloseBrace, i);
		}
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> OpenParen() { return getTokens(AngularParser.OpenParen); }
		public TerminalNode OpenParen(int i) {
			return getToken(AngularParser.OpenParen, i);
		}
		public List<TerminalNode> CloseParen() { return getTokens(AngularParser.CloseParen); }
		public TerminalNode CloseParen(int i) {
			return getToken(AngularParser.CloseParen, i);
		}
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public List<IdenContext> iden() {
			return getRuleContexts(IdenContext.class);
		}
		public IdenContext iden(int i) {
			return getRuleContext(IdenContext.class,i);
		}
		public List<ThisfullContext> thisfull() {
			return getRuleContexts(ThisfullContext.class);
		}
		public ThisfullContext thisfull(int i) {
			return getRuleContext(ThisfullContext.class,i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public List<TerminalNode> Pipe() { return getTokens(AngularParser.Pipe); }
		public TerminalNode Pipe(int i) {
			return getToken(AngularParser.Pipe, i);
		}
		public List<ThisExpressionContext> thisExpression() {
			return getRuleContexts(ThisExpressionContext.class);
		}
		public ThisExpressionContext thisExpression(int i) {
			return getRuleContext(ThisExpressionContext.class,i);
		}
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public List<TerminalNode> SemiColon() { return getTokens(AngularParser.SemiColon); }
		public TerminalNode SemiColon(int i) {
			return getToken(AngularParser.SemiColon, i);
		}
		public List<VariableStatementContext> variableStatement() {
			return getRuleContexts(VariableStatementContext.class);
		}
		public VariableStatementContext variableStatement(int i) {
			return getRuleContext(VariableStatementContext.class,i);
		}
		public List<ElseruContext> elseru() {
			return getRuleContexts(ElseruContext.class);
		}
		public ElseruContext elseru(int i) {
			return getRuleContext(ElseruContext.class,i);
		}
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public List<TerminalNode> VarModifier() { return getTokens(AngularParser.VarModifier); }
		public TerminalNode VarModifier(int i) {
			return getToken(AngularParser.VarModifier, i);
		}
		public UnionTypeContext unionType() {
			return getRuleContext(UnionTypeContext.class,0);
		}
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public MethodbodContext(MethodBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterMethodbod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitMethodbod(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitMethodbod(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Methodbod2Context extends MethodBodyContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public Methodbod2Context(MethodBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterMethodbod2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitMethodbod2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitMethodbod2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Methodbod3Context extends MethodBodyContext {
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public List<TerminalNode> EXCLAMATION() { return getTokens(AngularParser.EXCLAMATION); }
		public TerminalNode EXCLAMATION(int i) {
			return getToken(AngularParser.EXCLAMATION, i);
		}
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public TerminalNode Return() { return getToken(AngularParser.Return, 0); }
		public List<VariableStatementContext> variableStatement() {
			return getRuleContexts(VariableStatementContext.class);
		}
		public VariableStatementContext variableStatement(int i) {
			return getRuleContext(VariableStatementContext.class,i);
		}
		public Methodbod3Context(MethodBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterMethodbod3(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitMethodbod3(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitMethodbod3(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethoddecContext extends MethodBodyContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public Iff2Context iff2() {
			return getRuleContext(Iff2Context.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public List<TerminalNode> Pipe() { return getTokens(AngularParser.Pipe); }
		public TerminalNode Pipe(int i) {
			return getToken(AngularParser.Pipe, i);
		}
		public UnionTypeContext unionType() {
			return getRuleContext(UnionTypeContext.class,0);
		}
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public MethoddecContext(MethodBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterMethoddec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitMethoddec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitMethoddec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodBodyContext methodBody() throws RecognitionException {
		MethodBodyContext _localctx = new MethodBodyContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_methodBody);
		int _la;
		try {
			int _alt;
			setState(1230);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,173,_ctx) ) {
			case 1:
				_localctx = new MethodbodContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1099);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(1077);
					match(Identifier);
					setState(1078);
					match(OpenParen);
					setState(1086);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==Identifier) {
						{
						setState(1079);
						match(Identifier);
						setState(1080);
						match(Colon);
						setState(1084);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,140,_ctx) ) {
						case 1:
							{
							setState(1081);
							match(Identifier);
							}
							break;
						case 2:
							{
							setState(1082);
							unionType();
							}
							break;
						case 3:
							{
							setState(1083);
							typeLiteral();
							}
							break;
						}
						}
					}

					setState(1089);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==StringLiteral) {
						{
						setState(1088);
						match(StringLiteral);
						}
					}

					setState(1095);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Pipe) {
						{
						{
						setState(1091);
						match(Pipe);
						setState(1092);
						match(StringLiteral);
						}
						}
						setState(1097);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(1098);
					match(CloseParen);
					}
				}

				setState(1102);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==CloseParen) {
					{
					setState(1101);
					match(CloseParen);
					}
				}

				setState(1104);
				match(OpenBrace);
				setState(1164);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 562952100906112L) != 0)) {
					{
					setState(1162);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,161,_ctx) ) {
					case 1:
						{
						{
						setState(1105);
						thisfull();
						setState(1111);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,146,_ctx) ) {
						case 1:
							{
							setState(1106);
							thisExpression();
							}
							break;
						case 2:
							{
							setState(1107);
							match(Identifier);
							setState(1108);
							match(Dot);
							setState(1109);
							match(Identifier);
							}
							break;
						case 3:
							{
							setState(1110);
							value(0);
							}
							break;
						}
						setState(1114);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,147,_ctx) ) {
						case 1:
							{
							setState(1113);
							match(SemiColon);
							}
							break;
						}
						setState(1126);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,150,_ctx) ) {
						case 1:
							{
							{
							setState(1116);
							thisExpression();
							}
							setState(1117);
							match(OpenParen);
							setState(1120);
							_errHandler.sync(this);
							switch ( getInterpreter().adaptivePredict(_input,148,_ctx) ) {
							case 1:
								{
								setState(1118);
								match(StringLiteral);
								}
								break;
							case 2:
								{
								setState(1119);
								value(0);
								}
								break;
							}
							setState(1122);
							match(CloseParen);
							setState(1124);
							_errHandler.sync(this);
							switch ( getInterpreter().adaptivePredict(_input,149,_ctx) ) {
							case 1:
								{
								setState(1123);
								match(SemiColon);
								}
								break;
							}
							}
							break;
						}
						setState(1129);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,151,_ctx) ) {
						case 1:
							{
							setState(1128);
							variableStatement();
							}
							break;
						}
						setState(1132);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,152,_ctx) ) {
						case 1:
							{
							setState(1131);
							elseru();
							}
							break;
						}
						setState(1135);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==SemiColon) {
							{
							setState(1134);
							match(SemiColon);
							}
						}

						}
						}
						break;
					case 2:
						{
						setState(1137);
						assignmentExpression();
						}
						break;
					case 3:
						{
						{
						setState(1139);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,154,_ctx) ) {
						case 1:
							{
							setState(1138);
							propertyAssignment();
							}
							break;
						}
						setState(1142);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==VarModifier) {
							{
							setState(1141);
							match(VarModifier);
							}
						}

						setState(1144);
						match(Identifier);
						setState(1145);
						match(Assign);
						setState(1147);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,156,_ctx) ) {
						case 1:
							{
							setState(1146);
							value(0);
							}
							break;
						}
						setState(1150);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,157,_ctx) ) {
						case 1:
							{
							setState(1149);
							thisExpression();
							}
							break;
						}
						setState(1153);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==Dot) {
							{
							setState(1152);
							match(Dot);
							}
						}

						setState(1156);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==SemiColon) {
							{
							setState(1155);
							match(SemiColon);
							}
						}

						setState(1159);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,160,_ctx) ) {
						case 1:
							{
							setState(1158);
							match(CloseBrace);
							}
							break;
						}
						}
						}
						break;
					case 4:
						{
						setState(1161);
						iden();
						}
						break;
					}
					}
					setState(1166);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1167);
				match(CloseBrace);
				}
				break;
			case 2:
				_localctx = new MethoddecContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1168);
				match(Identifier);
				setState(1169);
				match(OpenParen);
				setState(1177);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(1170);
					match(Identifier);
					setState(1171);
					match(Colon);
					setState(1175);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,163,_ctx) ) {
					case 1:
						{
						setState(1172);
						match(Identifier);
						}
						break;
					case 2:
						{
						setState(1173);
						unionType();
						}
						break;
					case 3:
						{
						setState(1174);
						typeLiteral();
						}
						break;
					}
					}
				}

				setState(1180);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==StringLiteral) {
					{
					setState(1179);
					match(StringLiteral);
					}
				}

				setState(1186);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Pipe) {
					{
					{
					setState(1182);
					match(Pipe);
					setState(1183);
					match(StringLiteral);
					}
					}
					setState(1188);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1189);
				match(CloseParen);
				setState(1190);
				match(OpenBrace);
				setState(1191);
				iff2();
				setState(1192);
				match(CloseBrace);
				}
				break;
			case 3:
				_localctx = new Methodbod2Context(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1194);
				match(OpenBrace);
				setState(1195);
				assignmentExpression();
				setState(1196);
				match(CloseBrace);
				}
				break;
			case 4:
				_localctx = new Methodbod3Context(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1199);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(1198);
					match(Identifier);
					}
				}

				setState(1201);
				match(OpenParen);
				setState(1202);
				match(EXCLAMATION);
				setState(1203);
				assignmentExpression();
				setState(1206);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Dot) {
					{
					setState(1204);
					match(Dot);
					setState(1205);
					match(Identifier);
					}
				}

				setState(1208);
				match(EXCLAMATION);
				setState(1209);
				assignmentExpression();
				setState(1212);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Dot) {
					{
					setState(1210);
					match(Dot);
					setState(1211);
					match(Identifier);
					}
				}

				setState(1214);
				match(EXCLAMATION);
				setState(1215);
				assignmentExpression();
				setState(1218);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Dot) {
					{
					setState(1216);
					match(Dot);
					setState(1217);
					match(Identifier);
					}
				}

				setState(1220);
				match(CloseParen);
				setState(1228);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Return) {
					{
					setState(1221);
					match(Return);
					setState(1225);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,171,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(1222);
							variableStatement();
							}
							} 
						}
						setState(1227);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,171,_ctx);
					}
					}
				}

				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdenContext extends ParserRuleContext {
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public IdenContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_iden; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIden(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIden(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIden(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdenContext iden() throws RecognitionException {
		IdenContext _localctx = new IdenContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_iden);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1232);
			match(Identifier);
			setState(1233);
			match(Dot);
			setState(1234);
			match(Identifier);
			setState(1235);
			match(Assign);
			setState(1237);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,174,_ctx) ) {
			case 1:
				{
				setState(1236);
				variableStatement();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CommentContext extends ParserRuleContext {
		public CommentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comment; }
	 
		public CommentContext() { }
		public void copyFrom(CommentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BlockCommentStatementContext extends CommentContext {
		public TerminalNode BlockComment() { return getToken(AngularParser.BlockComment, 0); }
		public BlockCommentStatementContext(CommentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBlockCommentStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBlockCommentStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBlockCommentStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LineCommentContext extends CommentContext {
		public TerminalNode Comment() { return getToken(AngularParser.Comment, 0); }
		public LineCommentContext(CommentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterLineComment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitLineComment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitLineComment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommentContext comment() throws RecognitionException {
		CommentContext _localctx = new CommentContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_comment);
		try {
			setState(1241);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Comment:
				_localctx = new LineCommentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1239);
				match(Comment);
				}
				break;
			case BlockComment:
				_localctx = new BlockCommentStatementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1240);
				match(BlockComment);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ButtonContext extends ParserRuleContext {
		public ButtonContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_button; }
	 
		public ButtonContext() { }
		public void copyFrom(ButtonContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ButtContext extends ButtonContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public ButtContext(ButtonContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterButt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitButt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitButt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ButtonContext button() throws RecognitionException {
		ButtonContext _localctx = new ButtonContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_button);
		int _la;
		try {
			_localctx = new ButtContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1243);
			match(OpenTag);
			setState(1244);
			match(OpenParen);
			setState(1245);
			match(Identifier);
			setState(1246);
			match(CloseParen);
			setState(1247);
			match(Assign);
			setState(1248);
			match(StringLiteral);
			setState(1249);
			match(OpenSquareBracket);
			setState(1250);
			match(ClassKeyword);
			setState(1251);
			match(Dot);
			setState(1252);
			match(Identifier);
			setState(1253);
			match(CloseSquareBracket);
			setState(1254);
			match(Assign);
			setState(1255);
			match(StringLiteral);
			setState(1256);
			match(GT);
			setState(1260);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Identifier) {
				{
				{
				setState(1257);
				match(Identifier);
				}
				}
				setState(1262);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1263);
			match(CloseTag);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementContext extends ParserRuleContext {
		public HtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlElement; }
	 
		public HtmlElementContext() { }
		public void copyFrom(HtmlElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewIMGContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public List<TerminalNode> OpenSquareBracket() { return getTokens(AngularParser.OpenSquareBracket); }
		public TerminalNode OpenSquareBracket(int i) {
			return getToken(AngularParser.OpenSquareBracket, i);
		}
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> CloseSquareBracket() { return getTokens(AngularParser.CloseSquareBracket); }
		public TerminalNode CloseSquareBracket(int i) {
			return getToken(AngularParser.CloseSquareBracket, i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode Closee() { return getToken(AngularParser.Closee, 0); }
		public NewIMGContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNewIMG(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNewIMG(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNewIMG(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HTMLElementComplexContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode HTMLTags() { return getToken(AngularParser.HTMLTags, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<HtmlAttributeContext> htmlAttribute() {
			return getRuleContexts(HtmlAttributeContext.class);
		}
		public HtmlAttributeContext htmlAttribute(int i) {
			return getRuleContext(HtmlAttributeContext.class,i);
		}
		public List<AngularDirectiveContext> angularDirective() {
			return getRuleContexts(AngularDirectiveContext.class);
		}
		public AngularDirectiveContext angularDirective(int i) {
			return getRuleContext(AngularDirectiveContext.class,i);
		}
		public List<BindingExpressionContext> bindingExpression() {
			return getRuleContexts(BindingExpressionContext.class);
		}
		public BindingExpressionContext bindingExpression(int i) {
			return getRuleContext(BindingExpressionContext.class,i);
		}
		public HTMLElementComplexContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHTMLElementComplex(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHTMLElementComplex(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHTMLElementComplex(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgTemplateWrapperContext extends HtmlElementContext {
		public NgTemplateDirectiveContext ngTemplateDirective() {
			return getRuleContext(NgTemplateDirectiveContext.class,0);
		}
		public NgTemplateWrapperContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgTemplateWrapper(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgTemplateWrapper(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgTemplateWrapper(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Img2Context extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public List<TerminalNode> OpenSquareBracket() { return getTokens(AngularParser.OpenSquareBracket); }
		public TerminalNode OpenSquareBracket(int i) {
			return getToken(AngularParser.OpenSquareBracket, i);
		}
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> CloseSquareBracket() { return getTokens(AngularParser.CloseSquareBracket); }
		public TerminalNode CloseSquareBracket(int i) {
			return getToken(AngularParser.CloseSquareBracket, i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Closee() { return getToken(AngularParser.Closee, 0); }
		public Img2Context(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImg2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImg2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImg2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TextareaContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode AngularDirective() { return getToken(AngularParser.AngularDirective, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public TextareaContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTextarea(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTextarea(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTextarea(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BUTBUTContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode Q() { return getToken(AngularParser.Q, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<TerminalNode> OpenBrace() { return getTokens(AngularParser.OpenBrace); }
		public TerminalNode OpenBrace(int i) {
			return getToken(AngularParser.OpenBrace, i);
		}
		public List<TerminalNode> CloseBrace() { return getTokens(AngularParser.CloseBrace); }
		public TerminalNode CloseBrace(int i) {
			return getToken(AngularParser.CloseBrace, i);
		}
		public BUTBUTContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBUTBUT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBUTBUT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBUTBUT(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HTMLElementWithClassContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode Close() { return getToken(AngularParser.Close, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public PElementContext pElement() {
			return getRuleContext(PElementContext.class,0);
		}
		public HTMLElementWithClassContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHTMLElementWithClass(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHTMLElementWithClass(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHTMLElementWithClass(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode NgIfKeyword() { return getToken(AngularParser.NgIfKeyword, 0); }
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public NgContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNg(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NGforContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode NgForKeyword() { return getToken(AngularParser.NgForKeyword, 0); }
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public BindingExpressionContext bindingExpression() {
			return getRuleContext(BindingExpressionContext.class,0);
		}
		public List<TerminalNode> GT() { return getTokens(AngularParser.GT); }
		public TerminalNode GT(int i) {
			return getToken(AngularParser.GT, i);
		}
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public NGforContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNGfor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNGfor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNGfor(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NGTEMpALoContext extends HtmlElementContext {
		public TerminalNode Open() { return getToken(AngularParser.Open, 0); }
		public TerminalNode NgTemplate() { return getToken(AngularParser.NgTemplate, 0); }
		public TerminalNode Hash() { return getToken(AngularParser.Hash, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public NGTEMpALoContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNGTEMpALo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNGTEMpALo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNGTEMpALo(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CCContext extends HtmlElementContext {
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public CCContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCC(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCC(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCC(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImgContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public List<TerminalNode> OpenSquareBracket() { return getTokens(AngularParser.OpenSquareBracket); }
		public TerminalNode OpenSquareBracket(int i) {
			return getToken(AngularParser.OpenSquareBracket, i);
		}
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> CloseSquareBracket() { return getTokens(AngularParser.CloseSquareBracket); }
		public TerminalNode CloseSquareBracket(int i) {
			return getToken(AngularParser.CloseSquareBracket, i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode Divide() { return getToken(AngularParser.Divide, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public ImgContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImg(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HTMLElementNormalContext extends HtmlElementContext {
		public ClassStatementContext classStatement() {
			return getRuleContext(ClassStatementContext.class,0);
		}
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<ButtonContext> button() {
			return getRuleContexts(ButtonContext.class);
		}
		public ButtonContext button(int i) {
			return getRuleContext(ButtonContext.class,i);
		}
		public HtmlContentContext htmlContent() {
			return getRuleContext(HtmlContentContext.class,0);
		}
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public HTMLElementNormalContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHTMLElementNormal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHTMLElementNormal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHTMLElementNormal(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class INP2Context extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode AngularDirective() { return getToken(AngularParser.AngularDirective, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public TerminalNode Closee() { return getToken(AngularParser.Closee, 0); }
		public INP2Context(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterINP2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitINP2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitINP2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class H2Context extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public H2Context(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterH2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitH2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitH2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Class2Context extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode Close() { return getToken(AngularParser.Close, 0); }
		public Class2Context(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClass2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClass2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClass2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelfClosingHTMLElementContext extends HtmlElementContext {
		public TerminalNode SelfClosingTag() { return getToken(AngularParser.SelfClosingTag, 0); }
		public SelfClosingHTMLElementContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSelfClosingHTMLElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSelfClosingHTMLElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSelfClosingHTMLElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HTMLElementWithIdsContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode Close() { return getToken(AngularParser.Close, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public HTMLElementWithIdsContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHTMLElementWithIds(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHTMLElementWithIds(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHTMLElementWithIds(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HEADDContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Q() { return getToken(AngularParser.Q, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<TerminalNode> OpenBrace() { return getTokens(AngularParser.OpenBrace); }
		public TerminalNode OpenBrace(int i) {
			return getToken(AngularParser.OpenBrace, i);
		}
		public List<TerminalNode> CloseBrace() { return getTokens(AngularParser.CloseBrace); }
		public TerminalNode CloseBrace(int i) {
			return getToken(AngularParser.CloseBrace, i);
		}
		public HEADDContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHEADD(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHEADD(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHEADD(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewPContext extends HtmlElementContext {
		public ClassStatementContext classStatement() {
			return getRuleContext(ClassStatementContext.class,0);
		}
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public NewPContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNewP(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNewP(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNewP(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PElementWrapperContext extends HtmlElementContext {
		public PElementContext pElement() {
			return getRuleContext(PElementContext.class,0);
		}
		public PElementWrapperContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPElementWrapper(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPElementWrapper(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPElementWrapper(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdetHtmlContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public List<TerminalNode> Assign() { return getTokens(AngularParser.Assign); }
		public TerminalNode Assign(int i) {
			return getToken(AngularParser.Assign, i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode Hash() { return getToken(AngularParser.Hash, 0); }
		public List<TerminalNode> GT() { return getTokens(AngularParser.GT); }
		public TerminalNode GT(int i) {
			return getToken(AngularParser.GT, i);
		}
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public IdetHtmlContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIdetHtml(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIdetHtml(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIdetHtml(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewForEdContext extends HtmlElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public NewForEdContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNewForEd(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNewForEd(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNewForEd(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CloseeTContext extends HtmlElementContext {
		public TerminalNode OP() { return getToken(AngularParser.OP, 0); }
		public TerminalNode NgTemplate() { return getToken(AngularParser.NgTemplate, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public CloseeTContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCloseeT(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCloseeT(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCloseeT(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LIContext extends HtmlElementContext {
		public TerminalNode NgForKeyword() { return getToken(AngularParser.NgForKeyword, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Closee() { return getToken(AngularParser.Closee, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<TerminalNode> OpenBrace() { return getTokens(AngularParser.OpenBrace); }
		public TerminalNode OpenBrace(int i) {
			return getToken(AngularParser.OpenBrace, i);
		}
		public List<TerminalNode> CloseBrace() { return getTokens(AngularParser.CloseBrace); }
		public TerminalNode CloseBrace(int i) {
			return getToken(AngularParser.CloseBrace, i);
		}
		public LIContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterLI(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitLI(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitLI(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlElementContext htmlElement() throws RecognitionException {
		HtmlElementContext _localctx = new HtmlElementContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_htmlElement);
		int _la;
		try {
			int _alt;
			setState(1550);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,198,_ctx) ) {
			case 1:
				_localctx = new NewPContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1265);
				classStatement();
				setState(1266);
				match(Assign);
				setState(1267);
				match(StringLiteral);
				setState(1268);
				match(GT);
				setState(1272);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Identifier) {
					{
					{
					setState(1269);
					match(Identifier);
					}
					}
					setState(1274);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1275);
				match(CloseTag);
				}
				break;
			case 2:
				_localctx = new HTMLElementWithIdsContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1277);
				match(OpenTag);
				setState(1278);
				match(Close);
				setState(1282);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Identifier) {
					{
					{
					setState(1279);
					match(Identifier);
					}
					}
					setState(1284);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1285);
				match(CloseTag);
				}
				break;
			case 3:
				_localctx = new LIContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1286);
				match(NgForKeyword);
				setState(1287);
				match(Assign);
				setState(1288);
				match(StringLiteral);
				setState(1292);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==OpenBrace) {
					{
					{
					setState(1289);
					match(OpenBrace);
					}
					}
					setState(1294);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1295);
				match(Identifier);
				setState(1296);
				match(Closee);
				setState(1300);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CloseBrace) {
					{
					{
					setState(1297);
					match(CloseBrace);
					}
					}
					setState(1302);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1303);
				match(CloseTag);
				}
				break;
			case 4:
				_localctx = new HTMLElementWithClassContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1304);
				match(OpenTag);
				setState(1305);
				match(ClassKeyword);
				setState(1306);
				match(Assign);
				setState(1310);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==StringLiteral) {
					{
					{
					setState(1307);
					match(StringLiteral);
					}
					}
					setState(1312);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1313);
				match(Close);
				setState(1315);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==OpenTag) {
					{
					setState(1314);
					pElement();
					}
				}

				setState(1317);
				match(CloseTag);
				}
				break;
			case 5:
				_localctx = new HTMLElementComplexContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(1318);
				match(OpenTag);
				setState(1319);
				match(HTMLTags);
				setState(1325);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 36591784150695974L) != 0) || _la==Attribute || _la==NgSwitchKeyword) {
					{
					setState(1323);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case Attribute:
						{
						setState(1320);
						htmlAttribute();
						}
						break;
					case NgIfKeyword:
					case NgForKeyword:
					case NgForTrackByKeyword:
					case Imports:
					case Identifier:
					case Colon:
					case NgSwitchKeyword:
						{
						setState(1321);
						angularDirective();
						}
						break;
					case OpenParen:
					case OpenBrace:
					case OpenSquareBracket:
						{
						setState(1322);
						bindingExpression();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					setState(1327);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1328);
				match(CloseTag);
				}
				break;
			case 6:
				_localctx = new SelfClosingHTMLElementContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(1329);
				match(SelfClosingTag);
				}
				break;
			case 7:
				_localctx = new HTMLElementNormalContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(1330);
				classStatement();
				setState(1337);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,186,_ctx) ) {
				case 1:
					{
					setState(1334);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Identifier) {
						{
						{
						setState(1331);
						match(Identifier);
						}
						}
						setState(1336);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
					break;
				}
				setState(1342);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,187,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(1339);
						button();
						}
						} 
					}
					setState(1344);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,187,_ctx);
				}
				setState(1346);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,188,_ctx) ) {
				case 1:
					{
					setState(1345);
					htmlContent();
					}
					break;
				}
				setState(1348);
				match(CloseTag);
				}
				break;
			case 8:
				_localctx = new PElementWrapperContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(1350);
				pElement();
				}
				break;
			case 9:
				_localctx = new NgTemplateWrapperContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(1351);
				ngTemplateDirective();
				}
				break;
			case 10:
				_localctx = new Class2Context(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(1352);
				match(OpenTag);
				setState(1353);
				match(ClassKeyword);
				setState(1354);
				match(Assign);
				setState(1355);
				match(StringLiteral);
				setState(1356);
				match(Close);
				}
				break;
			case 11:
				_localctx = new NgContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(1357);
				match(OpenTag);
				setState(1358);
				match(NgIfKeyword);
				setState(1359);
				match(Assign);
				setState(1360);
				match(StringLiteral);
				setState(1361);
				match(ClassKeyword);
				setState(1362);
				match(Assign);
				setState(1363);
				match(StringLiteral);
				setState(1364);
				match(GT);
				}
				break;
			case 12:
				_localctx = new H2Context(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(1365);
				match(OpenTag);
				setState(1366);
				match(GT);
				setState(1370);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Identifier) {
					{
					{
					setState(1367);
					match(Identifier);
					}
					}
					setState(1372);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1373);
				match(CloseTag);
				}
				break;
			case 13:
				_localctx = new NGforContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(1374);
				match(OpenTag);
				setState(1375);
				match(NgForKeyword);
				setState(1376);
				match(Assign);
				setState(1377);
				match(StringLiteral);
				setState(1379);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==GT) {
					{
					setState(1378);
					match(GT);
					}
				}

				setState(1381);
				bindingExpression();
				setState(1383);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,191,_ctx) ) {
				case 1:
					{
					setState(1382);
					match(CloseTag);
					}
					break;
				}
				setState(1394);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Assign) {
					{
					setState(1385);
					match(Assign);
					setState(1386);
					match(StringLiteral);
					setState(1387);
					match(ClassKeyword);
					setState(1388);
					match(Assign);
					setState(1389);
					match(StringLiteral);
					setState(1390);
					match(Identifier);
					setState(1391);
					match(Assign);
					setState(1392);
					match(StringLiteral);
					setState(1393);
					match(GT);
					}
				}

				}
				break;
			case 14:
				_localctx = new ImgContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(1396);
				match(OpenTag);
				setState(1397);
				match(OpenSquareBracket);
				setState(1398);
				match(Identifier);
				setState(1399);
				match(CloseSquareBracket);
				setState(1400);
				match(Assign);
				setState(1401);
				match(StringLiteral);
				setState(1402);
				match(OpenSquareBracket);
				setState(1403);
				match(Identifier);
				setState(1404);
				match(CloseSquareBracket);
				setState(1405);
				match(Assign);
				setState(1406);
				match(StringLiteral);
				setState(1407);
				match(Divide);
				setState(1408);
				match(GT);
				}
				break;
			case 15:
				_localctx = new Img2Context(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(1409);
				match(OpenTag);
				setState(1410);
				match(OpenSquareBracket);
				setState(1411);
				match(Identifier);
				setState(1412);
				match(CloseSquareBracket);
				setState(1413);
				match(Assign);
				setState(1414);
				match(StringLiteral);
				setState(1415);
				match(OpenSquareBracket);
				setState(1416);
				match(Identifier);
				setState(1417);
				match(CloseSquareBracket);
				setState(1418);
				match(Assign);
				setState(1419);
				match(StringLiteral);
				setState(1420);
				match(ClassKeyword);
				setState(1421);
				match(Assign);
				setState(1422);
				match(StringLiteral);
				setState(1423);
				match(Closee);
				}
				break;
			case 16:
				_localctx = new CCContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(1424);
				match(CloseTag);
				}
				break;
			case 17:
				_localctx = new NewIMGContext(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(1425);
				match(OpenTag);
				setState(1426);
				match(OpenSquareBracket);
				setState(1427);
				match(Identifier);
				setState(1428);
				match(CloseSquareBracket);
				setState(1429);
				match(Assign);
				setState(1430);
				match(StringLiteral);
				setState(1431);
				match(OpenSquareBracket);
				setState(1432);
				match(Identifier);
				setState(1433);
				match(CloseSquareBracket);
				setState(1434);
				match(Assign);
				setState(1435);
				match(StringLiteral);
				setState(1436);
				match(Closee);
				}
				break;
			case 18:
				_localctx = new INP2Context(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(1437);
				match(OpenTag);
				setState(1438);
				match(Identifier);
				setState(1439);
				match(Assign);
				setState(1440);
				match(StringLiteral);
				setState(1441);
				match(Identifier);
				setState(1442);
				match(Assign);
				setState(1443);
				match(StringLiteral);
				setState(1444);
				match(OpenSquareBracket);
				setState(1445);
				match(OpenParen);
				setState(1446);
				match(AngularDirective);
				setState(1447);
				match(CloseParen);
				setState(1448);
				match(CloseSquareBracket);
				setState(1449);
				match(Assign);
				setState(1450);
				match(StringLiteral);
				setState(1451);
				match(Identifier);
				setState(1452);
				match(Assign);
				setState(1453);
				match(StringLiteral);
				setState(1454);
				match(Identifier);
				setState(1455);
				match(Closee);
				}
				break;
			case 19:
				_localctx = new TextareaContext(_localctx);
				enterOuterAlt(_localctx, 19);
				{
				setState(1456);
				match(OpenTag);
				setState(1457);
				match(Identifier);
				setState(1458);
				match(Assign);
				setState(1459);
				match(StringLiteral);
				setState(1460);
				match(OpenSquareBracket);
				setState(1461);
				match(OpenParen);
				setState(1462);
				match(AngularDirective);
				setState(1463);
				match(CloseParen);
				setState(1464);
				match(CloseSquareBracket);
				setState(1465);
				match(Assign);
				setState(1466);
				match(StringLiteral);
				setState(1467);
				match(Identifier);
				setState(1468);
				match(Assign);
				setState(1469);
				match(StringLiteral);
				setState(1470);
				match(Identifier);
				setState(1471);
				match(GT);
				setState(1472);
				match(CloseTag);
				}
				break;
			case 20:
				_localctx = new BUTBUTContext(_localctx);
				enterOuterAlt(_localctx, 20);
				{
				setState(1473);
				match(OpenTag);
				setState(1474);
				match(Identifier);
				setState(1475);
				match(Assign);
				setState(1476);
				match(StringLiteral);
				setState(1477);
				match(GT);
				setState(1481);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==OpenBrace) {
					{
					{
					setState(1478);
					match(OpenBrace);
					}
					}
					setState(1483);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1484);
				match(Identifier);
				setState(1485);
				match(Q);
				setState(1486);
				match(StringLiteral);
				setState(1487);
				match(Colon);
				setState(1488);
				match(StringLiteral);
				setState(1492);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CloseBrace) {
					{
					{
					setState(1489);
					match(CloseBrace);
					}
					}
					setState(1494);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1495);
				match(CloseTag);
				}
				break;
			case 21:
				_localctx = new IdetHtmlContext(_localctx);
				enterOuterAlt(_localctx, 21);
				{
				setState(1496);
				match(OpenTag);
				setState(1497);
				match(OpenParen);
				setState(1498);
				match(Identifier);
				setState(1499);
				match(CloseParen);
				setState(1500);
				match(Assign);
				setState(1501);
				match(StringLiteral);
				{
				setState(1502);
				match(Hash);
				setState(1503);
				match(Identifier);
				setState(1504);
				match(Assign);
				setState(1505);
				match(StringLiteral);
				setState(1506);
				match(GT);
				}
				setState(1511);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==GT) {
					{
					setState(1508);
					match(GT);
					setState(1509);
					match(Identifier);
					setState(1510);
					match(CloseTag);
					}
				}

				}
				break;
			case 22:
				_localctx = new NewForEdContext(_localctx);
				enterOuterAlt(_localctx, 22);
				{
				setState(1513);
				match(OpenTag);
				setState(1514);
				match(OpenParen);
				setState(1515);
				match(Identifier);
				setState(1516);
				match(CloseParen);
				setState(1517);
				match(Assign);
				setState(1518);
				match(StringLiteral);
				setState(1519);
				match(GT);
				setState(1520);
				match(Identifier);
				setState(1521);
				match(CloseTag);
				}
				break;
			case 23:
				_localctx = new NGTEMpALoContext(_localctx);
				enterOuterAlt(_localctx, 23);
				{
				setState(1522);
				match(Open);
				setState(1523);
				match(NgTemplate);
				setState(1524);
				match(Hash);
				setState(1525);
				match(Identifier);
				setState(1526);
				match(GT);
				}
				break;
			case 24:
				_localctx = new CloseeTContext(_localctx);
				enterOuterAlt(_localctx, 24);
				{
				setState(1527);
				match(OP);
				setState(1528);
				match(NgTemplate);
				setState(1529);
				match(GT);
				}
				break;
			case 25:
				_localctx = new HEADDContext(_localctx);
				enterOuterAlt(_localctx, 25);
				{
				setState(1530);
				match(OpenTag);
				setState(1531);
				match(GT);
				setState(1535);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==OpenBrace) {
					{
					{
					setState(1532);
					match(OpenBrace);
					}
					}
					setState(1537);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1538);
				match(Identifier);
				setState(1539);
				match(Q);
				setState(1540);
				match(StringLiteral);
				setState(1541);
				match(Colon);
				setState(1542);
				match(StringLiteral);
				setState(1546);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CloseBrace) {
					{
					{
					setState(1543);
					match(CloseBrace);
					}
					}
					setState(1548);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1549);
				match(CloseTag);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PElementContext extends ParserRuleContext {
		public PElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pElement; }
	 
		public PElementContext() { }
		public void copyFrom(PElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PeleContext extends PElementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode Close() { return getToken(AngularParser.Close, 0); }
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public PeleContext(PElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPele(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPele(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPele(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PElementContext pElement() throws RecognitionException {
		PElementContext _localctx = new PElementContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_pElement);
		int _la;
		try {
			_localctx = new PeleContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1552);
			match(OpenTag);
			setState(1553);
			match(ClassKeyword);
			setState(1554);
			match(Assign);
			setState(1558);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==StringLiteral) {
				{
				{
				setState(1555);
				match(StringLiteral);
				}
				}
				setState(1560);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1561);
			match(Close);
			setState(1563);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(1562);
				match(Identifier);
				}
			}

			setState(1565);
			match(CloseTag);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NgTemplateDirectiveContext extends ParserRuleContext {
		public NgTemplateDirectiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ngTemplateDirective; }
	 
		public NgTemplateDirectiveContext() { }
		public void copyFrom(NgTemplateDirectiveContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgtemplateDirContext extends NgTemplateDirectiveContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode NgTemplate() { return getToken(AngularParser.NgTemplate, 0); }
		public HtmlContentContext htmlContent() {
			return getRuleContext(HtmlContentContext.class,0);
		}
		public TerminalNode CloseTag() { return getToken(AngularParser.CloseTag, 0); }
		public TerminalNode Hash() { return getToken(AngularParser.Hash, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public NgtemplateDirContext(NgTemplateDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgtemplateDir(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgtemplateDir(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgtemplateDir(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NgTemplateDirectiveContext ngTemplateDirective() throws RecognitionException {
		NgTemplateDirectiveContext _localctx = new NgTemplateDirectiveContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_ngTemplateDirective);
		int _la;
		try {
			_localctx = new NgtemplateDirContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1567);
			match(OpenTag);
			setState(1568);
			match(NgTemplate);
			setState(1571);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Hash) {
				{
				setState(1569);
				match(Hash);
				setState(1570);
				match(Identifier);
				}
			}

			setState(1573);
			htmlContent();
			setState(1574);
			match(CloseTag);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContentContext extends ParserRuleContext {
		public HtmlContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlContent; }
	 
		public HtmlContentContext() { }
		public void copyFrom(HtmlContentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HTMLContContext extends HtmlContentContext {
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public List<BindingExpressionContext> bindingExpression() {
			return getRuleContexts(BindingExpressionContext.class);
		}
		public BindingExpressionContext bindingExpression(int i) {
			return getRuleContext(BindingExpressionContext.class,i);
		}
		public List<CommentContext> comment() {
			return getRuleContexts(CommentContext.class);
		}
		public CommentContext comment(int i) {
			return getRuleContext(CommentContext.class,i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public List<TerminalNode> TemplateLiteral() { return getTokens(AngularParser.TemplateLiteral); }
		public TerminalNode TemplateLiteral(int i) {
			return getToken(AngularParser.TemplateLiteral, i);
		}
		public HTMLContContext(HtmlContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHTMLCont(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHTMLCont(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHTMLCont(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlContentContext htmlContent() throws RecognitionException {
		HtmlContentContext _localctx = new HtmlContentContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_htmlContent);
		try {
			int _alt;
			_localctx = new HTMLContContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1581); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					setState(1581);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case NgForKeyword:
					case ClassKeyword:
					case Open:
					case OpenTag:
					case CloseTag:
					case SelfClosingTag:
					case OP:
						{
						setState(1576);
						htmlElement();
						}
						break;
					case OpenParen:
					case OpenBrace:
					case OpenSquareBracket:
						{
						setState(1577);
						bindingExpression();
						}
						break;
					case Comment:
					case BlockComment:
						{
						setState(1578);
						comment();
						}
						break;
					case StringLiteral:
						{
						setState(1579);
						match(StringLiteral);
						}
						break;
					case TemplateLiteral:
						{
						setState(1580);
						match(TemplateLiteral);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(1583); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,203,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentStatementContext extends ParserRuleContext {
		public ComponentStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentStatement; }
	 
		public ComponentStatementContext() { }
		public void copyFrom(ComponentStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComponentmtContext extends ComponentStatementContext {
		public TerminalNode AT() { return getToken(AngularParser.AT, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public ComponentBodyContext componentBody() {
			return getRuleContext(ComponentBodyContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public ComponentmtContext(ComponentStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComponentmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComponentmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponentmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Componentmt3Context extends ComponentStatementContext {
		public TemplateStatementContext templateStatement() {
			return getRuleContext(TemplateStatementContext.class,0);
		}
		public Componentmt3Context(ComponentStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComponentmt3(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComponentmt3(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponentmt3(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Componentmt2Context extends ComponentStatementContext {
		public ImportsStatementContext importsStatement() {
			return getRuleContext(ImportsStatementContext.class,0);
		}
		public Componentmt2Context(ComponentStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComponentmt2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComponentmt2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponentmt2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Componentmt4Context extends ComponentStatementContext {
		public StylesStatementContext stylesStatement() {
			return getRuleContext(StylesStatementContext.class,0);
		}
		public Componentmt4Context(ComponentStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComponentmt4(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComponentmt4(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponentmt4(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentStatementContext componentStatement() throws RecognitionException {
		ComponentStatementContext _localctx = new ComponentStatementContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_componentStatement);
		try {
			setState(1598);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AT:
				_localctx = new ComponentmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1585);
				match(AT);
				setState(1586);
				match(Identifier);
				setState(1593);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,204,_ctx) ) {
				case 1:
					{
					setState(1587);
					match(OpenParen);
					setState(1588);
					match(OpenBrace);
					setState(1589);
					componentBody();
					setState(1590);
					match(CloseBrace);
					setState(1591);
					match(CloseParen);
					}
					break;
				}
				}
				break;
			case Imports:
			case Identifier:
			case Colon:
				_localctx = new Componentmt2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1595);
				importsStatement();
				}
				break;
			case Template:
				_localctx = new Componentmt3Context(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1596);
				templateStatement();
				}
				break;
			case Styles:
				_localctx = new Componentmt4Context(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1597);
				stylesStatement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportsStatementContext extends ParserRuleContext {
		public ImportsStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importsStatement; }
	 
		public ImportsStatementContext() { }
		public void copyFrom(ImportsStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportsmtContext extends ImportsStatementContext {
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public List<ImportSpecifierContext> importSpecifier() {
			return getRuleContexts(ImportSpecifierContext.class);
		}
		public ImportSpecifierContext importSpecifier(int i) {
			return getRuleContext(ImportSpecifierContext.class,i);
		}
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode Imports() { return getToken(AngularParser.Imports, 0); }
		public ImportsmtContext(ImportsStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImportsmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImportsmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImportsmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportsStatementContext importsStatement() throws RecognitionException {
		ImportsStatementContext _localctx = new ImportsStatementContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_importsStatement);
		int _la;
		try {
			int _alt;
			_localctx = new ImportsmtContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1601);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(1600);
				match(Identifier);
				}
			}

			setState(1604);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Imports) {
				{
				setState(1603);
				match(Imports);
				}
			}

			setState(1606);
			match(Colon);
			setState(1607);
			match(OpenSquareBracket);
			setState(1608);
			importSpecifier();
			setState(1613);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,208,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(1609);
					match(Comma);
					setState(1610);
					importSpecifier();
					}
					} 
				}
				setState(1615);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,208,_ctx);
			}
			setState(1617);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Comma) {
				{
				setState(1616);
				match(Comma);
				}
			}

			setState(1619);
			match(CloseSquareBracket);
			setState(1620);
			match(Comma);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentBodyContext extends ParserRuleContext {
		public ComponentBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentBody; }
	 
		public ComponentBodyContext() { }
		public void copyFrom(ComponentBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComponentBodyRuContext extends ComponentBodyContext {
		public TerminalNode EOF() { return getToken(AngularParser.EOF, 0); }
		public List<TemplateStatementContext> templateStatement() {
			return getRuleContexts(TemplateStatementContext.class);
		}
		public TemplateStatementContext templateStatement(int i) {
			return getRuleContext(TemplateStatementContext.class,i);
		}
		public List<StylesStatementContext> stylesStatement() {
			return getRuleContexts(StylesStatementContext.class);
		}
		public StylesStatementContext stylesStatement(int i) {
			return getRuleContext(StylesStatementContext.class,i);
		}
		public List<ImportsStatementContext> importsStatement() {
			return getRuleContexts(ImportsStatementContext.class);
		}
		public ImportsStatementContext importsStatement(int i) {
			return getRuleContext(ImportsStatementContext.class,i);
		}
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public List<AngularDirectiveContext> angularDirective() {
			return getRuleContexts(AngularDirectiveContext.class);
		}
		public AngularDirectiveContext angularDirective(int i) {
			return getRuleContext(AngularDirectiveContext.class,i);
		}
		public ComponentBodyRuContext(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComponentBodyRu(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComponentBodyRu(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponentBodyRu(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComponentBodyRu2Context extends ComponentBodyContext {
		public TerminalNode EOF() { return getToken(AngularParser.EOF, 0); }
		public List<SelectorStatementContext> selectorStatement() {
			return getRuleContexts(SelectorStatementContext.class);
		}
		public SelectorStatementContext selectorStatement(int i) {
			return getRuleContext(SelectorStatementContext.class,i);
		}
		public List<StandaloneStatementContext> standaloneStatement() {
			return getRuleContexts(StandaloneStatementContext.class);
		}
		public StandaloneStatementContext standaloneStatement(int i) {
			return getRuleContext(StandaloneStatementContext.class,i);
		}
		public List<ImportsStatementContext> importsStatement() {
			return getRuleContexts(ImportsStatementContext.class);
		}
		public ImportsStatementContext importsStatement(int i) {
			return getRuleContext(ImportsStatementContext.class,i);
		}
		public List<VariableStatementContext> variableStatement() {
			return getRuleContexts(VariableStatementContext.class);
		}
		public VariableStatementContext variableStatement(int i) {
			return getRuleContext(VariableStatementContext.class,i);
		}
		public List<TemplateStatementContext> templateStatement() {
			return getRuleContexts(TemplateStatementContext.class);
		}
		public TemplateStatementContext templateStatement(int i) {
			return getRuleContext(TemplateStatementContext.class,i);
		}
		public List<StylesStatementContext> stylesStatement() {
			return getRuleContexts(StylesStatementContext.class);
		}
		public StylesStatementContext stylesStatement(int i) {
			return getRuleContext(StylesStatementContext.class,i);
		}
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public List<AngularDirectiveContext> angularDirective() {
			return getRuleContexts(AngularDirectiveContext.class);
		}
		public AngularDirectiveContext angularDirective(int i) {
			return getRuleContext(AngularDirectiveContext.class,i);
		}
		public ComponentBodyRu2Context(ComponentBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComponentBodyRu2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComponentBodyRu2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponentBodyRu2(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentBodyContext componentBody() throws RecognitionException {
		ComponentBodyContext _localctx = new ComponentBodyContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_componentBody);
		int _la;
		try {
			setState(1647);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,214,_ctx) ) {
			case 1:
				_localctx = new ComponentBodyRuContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1629);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 36802887612383270L) != 0) || _la==NgSwitchKeyword) {
					{
					setState(1627);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,210,_ctx) ) {
					case 1:
						{
						setState(1622);
						templateStatement();
						}
						break;
					case 2:
						{
						setState(1623);
						stylesStatement();
						}
						break;
					case 3:
						{
						setState(1624);
						importsStatement();
						}
						break;
					case 4:
						{
						setState(1625);
						htmlElement();
						}
						break;
					case 5:
						{
						setState(1626);
						angularDirective();
						}
						break;
					}
					}
					setState(1631);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1632);
				match(EOF);
				}
				break;
			case 2:
				_localctx = new ComponentBodyRu2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1643);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 108895670183150822L) != 0) || _la==Standalone || _la==NgSwitchKeyword) {
					{
					setState(1641);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,212,_ctx) ) {
					case 1:
						{
						setState(1633);
						selectorStatement();
						}
						break;
					case 2:
						{
						setState(1634);
						standaloneStatement();
						}
						break;
					case 3:
						{
						setState(1635);
						importsStatement();
						}
						break;
					case 4:
						{
						setState(1636);
						variableStatement();
						}
						break;
					case 5:
						{
						setState(1637);
						templateStatement();
						}
						break;
					case 6:
						{
						setState(1638);
						stylesStatement();
						}
						break;
					case 7:
						{
						setState(1639);
						htmlElement();
						}
						break;
					case 8:
						{
						setState(1640);
						angularDirective();
						}
						break;
					}
					}
					setState(1645);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1646);
				match(EOF);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StandaloneStatementContext extends ParserRuleContext {
		public TerminalNode Standalone() { return getToken(AngularParser.Standalone, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode BooleanLiteral() { return getToken(AngularParser.BooleanLiteral, 0); }
		public TerminalNode Comma() { return getToken(AngularParser.Comma, 0); }
		public StandaloneStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_standaloneStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStandaloneStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStandaloneStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStandaloneStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StandaloneStatementContext standaloneStatement() throws RecognitionException {
		StandaloneStatementContext _localctx = new StandaloneStatementContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_standaloneStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1649);
			match(Standalone);
			setState(1650);
			match(Colon);
			setState(1651);
			match(BooleanLiteral);
			setState(1652);
			match(Comma);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlAttributeContext extends ParserRuleContext {
		public HtmlAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlAttribute; }
	 
		public HtmlAttributeContext() { }
		public void copyFrom(HtmlAttributeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlAttrStringContext extends HtmlAttributeContext {
		public TerminalNode Attribute() { return getToken(AngularParser.Attribute, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public HtmlAttrStringContext(HtmlAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtmlAttrString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtmlAttrString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlAttrString(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class HtmlAttrBindingContext extends HtmlAttributeContext {
		public TerminalNode Attribute() { return getToken(AngularParser.Attribute, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode BindingExpression() { return getToken(AngularParser.BindingExpression, 0); }
		public HtmlAttrBindingContext(HtmlAttributeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtmlAttrBinding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtmlAttrBinding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlAttrBinding(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlAttributeContext htmlAttribute() throws RecognitionException {
		HtmlAttributeContext _localctx = new HtmlAttributeContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_htmlAttribute);
		try {
			setState(1660);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,215,_ctx) ) {
			case 1:
				_localctx = new HtmlAttrStringContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1654);
				match(Attribute);
				setState(1655);
				match(Assign);
				setState(1656);
				match(StringLiteral);
				}
				break;
			case 2:
				_localctx = new HtmlAttrBindingContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1657);
				match(Attribute);
				setState(1658);
				match(Assign);
				setState(1659);
				match(BindingExpression);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AngularDirectiveContext extends ParserRuleContext {
		public AngularDirectiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_angularDirective; }
	 
		public AngularDirectiveContext() { }
		public void copyFrom(AngularDirectiveContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgForTrackByContext extends AngularDirectiveContext {
		public NgForTrackByDirectiveContext ngForTrackByDirective() {
			return getRuleContext(NgForTrackByDirectiveContext.class,0);
		}
		public NgForTrackByContext(AngularDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgForTrackBy(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgForTrackBy(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgForTrackBy(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AngularDirExprContext extends AngularDirectiveContext {
		public AngularDirectiveExpressionContext angularDirectiveExpression() {
			return getRuleContext(AngularDirectiveExpressionContext.class,0);
		}
		public AngularDirExprContext(AngularDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAngularDirExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAngularDirExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAngularDirExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgIfElsedirContext extends AngularDirectiveContext {
		public NgIfElseDirectiveContext ngIfElseDirective() {
			return getRuleContext(NgIfElseDirectiveContext.class,0);
		}
		public NgIfElsedirContext(AngularDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgIfElsedir(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgIfElsedir(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgIfElsedir(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgFordirContext extends AngularDirectiveContext {
		public NgForDirectiveContext ngForDirective() {
			return getRuleContext(NgForDirectiveContext.class,0);
		}
		public NgFordirContext(AngularDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgFordir(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgFordir(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgFordir(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AngularDirectiveContext angularDirective() throws RecognitionException {
		AngularDirectiveContext _localctx = new AngularDirectiveContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_angularDirective);
		try {
			setState(1666);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,216,_ctx) ) {
			case 1:
				_localctx = new NgIfElsedirContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1662);
				ngIfElseDirective();
				}
				break;
			case 2:
				_localctx = new NgFordirContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1663);
				ngForDirective();
				}
				break;
			case 3:
				_localctx = new AngularDirExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1664);
				angularDirectiveExpression();
				}
				break;
			case 4:
				_localctx = new NgForTrackByContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1665);
				ngForTrackByDirective();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NgIfElseDirectiveContext extends ParserRuleContext {
		public NgIfElseDirectiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ngIfElseDirective; }
	 
		public NgIfElseDirectiveContext() { }
		public void copyFrom(NgIfElseDirectiveContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgIfElContext extends NgIfElseDirectiveContext {
		public TerminalNode NgIfKeyword() { return getToken(AngularParser.NgIfKeyword, 0); }
		public List<TerminalNode> BindingExpression() { return getTokens(AngularParser.BindingExpression); }
		public TerminalNode BindingExpression(int i) {
			return getToken(AngularParser.BindingExpression, i);
		}
		public TerminalNode NgIfElseKeyword() { return getToken(AngularParser.NgIfElseKeyword, 0); }
		public NgIfElContext(NgIfElseDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgIfEl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgIfEl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgIfEl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgIfEl2Context extends NgIfElseDirectiveContext {
		public TerminalNode NgIfKeyword() { return getToken(AngularParser.NgIfKeyword, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode BooleanLiteral() { return getToken(AngularParser.BooleanLiteral, 0); }
		public TerminalNode Comma() { return getToken(AngularParser.Comma, 0); }
		public NgIfEl2Context(NgIfElseDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgIfEl2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgIfEl2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgIfEl2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImpContext extends NgIfElseDirectiveContext {
		public ImportsStatementContext importsStatement() {
			return getRuleContext(ImportsStatementContext.class,0);
		}
		public ImpContext(NgIfElseDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NgIfElseDirectiveContext ngIfElseDirective() throws RecognitionException {
		NgIfElseDirectiveContext _localctx = new NgIfElseDirectiveContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_ngIfElseDirective);
		int _la;
		try {
			setState(1679);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,218,_ctx) ) {
			case 1:
				_localctx = new NgIfElContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1668);
				match(NgIfKeyword);
				setState(1669);
				match(BindingExpression);
				setState(1672);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==NgIfElseKeyword) {
					{
					setState(1670);
					match(NgIfElseKeyword);
					setState(1671);
					match(BindingExpression);
					}
				}

				}
				break;
			case 2:
				_localctx = new NgIfEl2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1674);
				match(NgIfKeyword);
				setState(1675);
				match(Colon);
				setState(1676);
				match(BooleanLiteral);
				setState(1677);
				match(Comma);
				}
				break;
			case 3:
				_localctx = new ImpContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1678);
				importsStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NgForDirectiveContext extends ParserRuleContext {
		public NgForDirectiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ngForDirective; }
	 
		public NgForDirectiveContext() { }
		public void copyFrom(NgForDirectiveContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgFoContext extends NgForDirectiveContext {
		public TerminalNode NgForKeyword() { return getToken(AngularParser.NgForKeyword, 0); }
		public TerminalNode BindingExpression() { return getToken(AngularParser.BindingExpression, 0); }
		public NgFoContext(NgForDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgFo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgFo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgFo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NgForDirectiveContext ngForDirective() throws RecognitionException {
		NgForDirectiveContext _localctx = new NgForDirectiveContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_ngForDirective);
		try {
			_localctx = new NgFoContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1681);
			match(NgForKeyword);
			setState(1682);
			match(BindingExpression);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingExpressionContext extends ParserRuleContext {
		public BindingExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingExpression; }
	 
		public BindingExpressionContext() { }
		public void copyFrom(BindingExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BindingParenContext extends BindingExpressionContext {
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public BindingParenContext(BindingExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBindingParen(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBindingParen(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBindingParen(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BindingSquareContext extends BindingExpressionContext {
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public BindingSquareContext(BindingExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBindingSquare(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBindingSquare(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBindingSquare(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BindingCurlyContext extends BindingExpressionContext {
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public BindingCurlyContext(BindingExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBindingCurly(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBindingCurly(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBindingCurly(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingExpressionContext bindingExpression() throws RecognitionException {
		BindingExpressionContext _localctx = new BindingExpressionContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_bindingExpression);
		try {
			setState(1696);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OpenBrace:
				_localctx = new BindingCurlyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1684);
				match(OpenBrace);
				setState(1685);
				expression();
				setState(1686);
				match(CloseBrace);
				}
				break;
			case OpenSquareBracket:
				_localctx = new BindingSquareContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1688);
				match(OpenSquareBracket);
				setState(1689);
				expression();
				setState(1690);
				match(CloseSquareBracket);
				}
				break;
			case OpenParen:
				_localctx = new BindingParenContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1692);
				match(OpenParen);
				setState(1693);
				expression();
				setState(1694);
				match(CloseParen);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprIdentifierContext extends ExpressionContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public ExprIdentifierContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExprIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExprIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprStringContext extends ExpressionContext {
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public ExprStringContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExprString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExprString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprString(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprBooleanContext extends ExpressionContext {
		public TerminalNode BooleanLiteral() { return getToken(AngularParser.BooleanLiteral, 0); }
		public ExprBooleanContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExprBoolean(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExprBoolean(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprBoolean(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprNumberContext extends ExpressionContext {
		public TerminalNode NumericLiteral() { return getToken(AngularParser.NumericLiteral, 0); }
		public ExprNumberContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExprNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExprNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprNumber(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprThisContext extends ExpressionContext {
		public ThisExpressionContext thisExpression() {
			return getRuleContext(ThisExpressionContext.class,0);
		}
		public ExprThisContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExprThis(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExprThis(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprThis(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprObjectContext extends ExpressionContext {
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public ExprObjectContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExprObject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExprObject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprObject(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprBindingContext extends ExpressionContext {
		public BindingExpressionContext bindingExpression() {
			return getRuleContext(BindingExpressionContext.class,0);
		}
		public ExprBindingContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExprBinding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExprBinding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprBinding(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprArrayContext extends ExpressionContext {
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ExprArrayContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExprArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExprArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprArray(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_expression);
		try {
			setState(1706);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,220,_ctx) ) {
			case 1:
				_localctx = new ExprIdentifierContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1698);
				match(Identifier);
				}
				break;
			case 2:
				_localctx = new ExprNumberContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1699);
				match(NumericLiteral);
				}
				break;
			case 3:
				_localctx = new ExprStringContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1700);
				match(StringLiteral);
				}
				break;
			case 4:
				_localctx = new ExprBooleanContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1701);
				match(BooleanLiteral);
				}
				break;
			case 5:
				_localctx = new ExprArrayContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(1702);
				arrayLiteral();
				}
				break;
			case 6:
				_localctx = new ExprObjectContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(1703);
				objectLiteral();
				}
				break;
			case 7:
				_localctx = new ExprBindingContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(1704);
				bindingExpression();
				}
				break;
			case 8:
				_localctx = new ExprThisContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(1705);
				thisExpression();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassStatementContext extends ParserRuleContext {
		public ClassStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classStatement; }
	 
		public ClassStatementContext() { }
		public void copyFrom(ClassStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassstmtContext extends ClassStatementContext {
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<ClassMemberContext> classMember() {
			return getRuleContexts(ClassMemberContext.class);
		}
		public ClassMemberContext classMember(int i) {
			return getRuleContext(ClassMemberContext.class,i);
		}
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public ClassstmtContext(ClassStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassstmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassstmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Classstmt2Context extends ClassStatementContext {
		public TerminalNode OpenTag() { return getToken(AngularParser.OpenTag, 0); }
		public TerminalNode ClassKeyword() { return getToken(AngularParser.ClassKeyword, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public Classstmt2Context(ClassStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassstmt2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassstmt2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassstmt2(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassStatementContext classStatement() throws RecognitionException {
		ClassStatementContext _localctx = new ClassStatementContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_classStatement);
		int _la;
		try {
			setState(1724);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ClassKeyword:
				_localctx = new ClassstmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1708);
				match(ClassKeyword);
				setState(1709);
				match(Identifier);
				setState(1710);
				match(OpenBrace);
				setState(1715);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 562952100905984L) != 0)) {
					{
					setState(1713);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,221,_ctx) ) {
					case 1:
						{
						setState(1711);
						classMember();
						}
						break;
					case 2:
						{
						setState(1712);
						propertyAssignment();
						}
						break;
					}
					}
					setState(1717);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1718);
				match(CloseBrace);
				}
				break;
			case OpenTag:
				_localctx = new Classstmt2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1719);
				match(OpenTag);
				setState(1720);
				match(ClassKeyword);
				setState(1721);
				match(Assign);
				setState(1722);
				match(StringLiteral);
				setState(1723);
				match(GT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassMemberContext extends ParserRuleContext {
		public ClassMemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classMember; }
	 
		public ClassMemberContext() { }
		public void copyFrom(ClassMemberContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassPropertyContext extends ClassMemberContext {
		public PropertyDefinitionContext propertyDefinition() {
			return getRuleContext(PropertyDefinitionContext.class,0);
		}
		public ClassPropertyContext(ClassMemberContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassMethodContext extends ClassMemberContext {
		public MethodDefinitionContext methodDefinition() {
			return getRuleContext(MethodDefinitionContext.class,0);
		}
		public ClassMethodContext(ClassMemberContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassMethod(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassMethod(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassMethod(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassMemberContext classMember() throws RecognitionException {
		ClassMemberContext _localctx = new ClassMemberContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_classMember);
		try {
			setState(1728);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,224,_ctx) ) {
			case 1:
				_localctx = new ClassMethodContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1726);
				methodDefinition();
				}
				break;
			case 2:
				_localctx = new ClassPropertyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1727);
				propertyDefinition();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodDefinitionContext extends ParserRuleContext {
		public MethodDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDefinition; }
	 
		public MethodDefinitionContext() { }
		public void copyFrom(MethodDefinitionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodDefContext extends MethodDefinitionContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public MethodDefContext(MethodDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterMethodDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitMethodDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitMethodDef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDefinitionContext methodDefinition() throws RecognitionException {
		MethodDefinitionContext _localctx = new MethodDefinitionContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_methodDefinition);
		try {
			_localctx = new MethodDefContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1730);
			match(Identifier);
			setState(1731);
			match(OpenParen);
			setState(1733);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,225,_ctx) ) {
			case 1:
				{
				setState(1732);
				parameterList();
				}
				break;
			}
			setState(1735);
			match(CloseParen);
			setState(1736);
			methodBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyDefinitionContext extends ParserRuleContext {
		public PropertyDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyDefinition; }
	 
		public PropertyDefinitionContext() { }
		public void copyFrom(PropertyDefinitionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyWithOptionalContext extends PropertyDefinitionContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public TerminalNode VarModifier() { return getToken(AngularParser.VarModifier, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public PropertyWithOptionalContext(PropertyDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPropertyWithOptional(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPropertyWithOptional(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPropertyWithOptional(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyWithTypeContext extends PropertyDefinitionContext {
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public TypeLiteralContext typeLiteral() {
			return getRuleContext(TypeLiteralContext.class,0);
		}
		public PropertyWithTypeContext(PropertyDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterPropertyWithType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitPropertyWithType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitPropertyWithType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyDefinitionContext propertyDefinition() throws RecognitionException {
		PropertyDefinitionContext _localctx = new PropertyDefinitionContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_propertyDefinition);
		int _la;
		try {
			setState(1757);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,231,_ctx) ) {
			case 1:
				_localctx = new PropertyWithTypeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1738);
				match(Identifier);
				setState(1740);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,226,_ctx) ) {
				case 1:
					{
					setState(1739);
					typeLiteral();
					}
					break;
				}
				setState(1742);
				match(SemiColon);
				}
				break;
			case 2:
				_localctx = new PropertyWithOptionalContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1744);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VarModifier) {
					{
					setState(1743);
					match(VarModifier);
					}
				}

				setState(1746);
				match(Identifier);
				setState(1748);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Assign) {
					{
					setState(1747);
					match(Assign);
					}
				}

				setState(1751);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,229,_ctx) ) {
				case 1:
					{
					setState(1750);
					value(0);
					}
					break;
				}
				setState(1754);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,230,_ctx) ) {
				case 1:
					{
					setState(1753);
					typeLiteral();
					}
					break;
				}
				setState(1756);
				match(SemiColon);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorStatementContext extends ParserRuleContext {
		public SelectorStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectorStatement; }
	 
		public SelectorStatementContext() { }
		public void copyFrom(SelectorStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelectorstmtContext extends SelectorStatementContext {
		public TerminalNode Selector() { return getToken(AngularParser.Selector, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TerminalNode Comma() { return getToken(AngularParser.Comma, 0); }
		public SelectorstmtContext(SelectorStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSelectorstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSelectorstmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSelectorstmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorStatementContext selectorStatement() throws RecognitionException {
		SelectorStatementContext _localctx = new SelectorStatementContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_selectorStatement);
		try {
			_localctx = new SelectorstmtContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1759);
			match(Selector);
			setState(1760);
			match(Colon);
			setState(1761);
			match(StringLiteral);
			setState(1762);
			match(Comma);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateStatementContext extends ParserRuleContext {
		public TemplateStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateStatement; }
	 
		public TemplateStatementContext() { }
		public void copyFrom(TemplateStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateSimpleContext extends TemplateStatementContext {
		public TerminalNode Template() { return getToken(AngularParser.Template, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public List<TerminalNode> Brackit() { return getTokens(AngularParser.Brackit); }
		public TerminalNode Brackit(int i) {
			return getToken(AngularParser.Brackit, i);
		}
		public TerminalNode Comma() { return getToken(AngularParser.Comma, 0); }
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public TemplateSimpleContext(TemplateStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTemplateSimple(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTemplateSimple(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTemplateSimple(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateWithContentContext extends TemplateStatementContext {
		public TerminalNode Template() { return getToken(AngularParser.Template, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public TemplateContentContext templateContent() {
			return getRuleContext(TemplateContentContext.class,0);
		}
		public TerminalNode Comma() { return getToken(AngularParser.Comma, 0); }
		public TemplateWithContentContext(TemplateStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTemplateWithContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTemplateWithContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTemplateWithContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateStatementContext templateStatement() throws RecognitionException {
		TemplateStatementContext _localctx = new TemplateStatementContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_templateStatement);
		int _la;
		try {
			setState(1781);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,233,_ctx) ) {
			case 1:
				_localctx = new TemplateSimpleContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1764);
				match(Template);
				setState(1765);
				match(Colon);
				setState(1766);
				match(Brackit);
				setState(1770);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 47726596L) != 0)) {
					{
					{
					setState(1767);
					htmlElement();
					}
					}
					setState(1772);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1773);
				match(Brackit);
				setState(1774);
				match(Comma);
				}
				break;
			case 2:
				_localctx = new TemplateWithContentContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1775);
				match(Template);
				setState(1776);
				match(Colon);
				setState(1777);
				match(StringLiteral);
				setState(1778);
				templateContent();
				setState(1779);
				match(Comma);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContentContext extends ParserRuleContext {
		public TemplateContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateContent; }
	 
		public TemplateContentContext() { }
		public void copyFrom(TemplateContentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplatecontContext extends TemplateContentContext {
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public List<AngularDirectiveContext> angularDirective() {
			return getRuleContexts(AngularDirectiveContext.class);
		}
		public AngularDirectiveContext angularDirective(int i) {
			return getRuleContext(AngularDirectiveContext.class,i);
		}
		public List<BindingExpressionContext> bindingExpression() {
			return getRuleContexts(BindingExpressionContext.class);
		}
		public BindingExpressionContext bindingExpression(int i) {
			return getRuleContext(BindingExpressionContext.class,i);
		}
		public List<CommentContext> comment() {
			return getRuleContexts(CommentContext.class);
		}
		public CommentContext comment(int i) {
			return getRuleContext(CommentContext.class,i);
		}
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public TemplatecontContext(TemplateContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTemplatecont(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTemplatecont(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTemplatecont(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContentContext templateContent() throws RecognitionException {
		TemplateContentContext _localctx = new TemplateContentContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_templateContent);
		int _la;
		try {
			_localctx = new TemplatecontContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1788); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(1788);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,234,_ctx) ) {
				case 1:
					{
					setState(1783);
					htmlElement();
					}
					break;
				case 2:
					{
					setState(1784);
					angularDirective();
					}
					break;
				case 3:
					{
					setState(1785);
					bindingExpression();
					}
					break;
				case 4:
					{
					setState(1786);
					comment();
					}
					break;
				case 5:
					{
					setState(1787);
					match(StringLiteral);
					}
					break;
				}
				}
				setState(1790); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 38843584012107814L) != 0) || ((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 1048579L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StylesStatementContext extends ParserRuleContext {
		public StylesStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stylesStatement; }
	 
		public StylesStatementContext() { }
		public void copyFrom(StylesStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StylesstmtContext extends StylesStatementContext {
		public TerminalNode Styles() { return getToken(AngularParser.Styles, 0); }
		public TerminalNode Colon() { return getToken(AngularParser.Colon, 0); }
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(AngularParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(AngularParser.StringLiteral, i);
		}
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public StylesstmtContext(StylesStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStylesstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStylesstmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStylesstmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StylesStatementContext stylesStatement() throws RecognitionException {
		StylesStatementContext _localctx = new StylesStatementContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_stylesStatement);
		int _la;
		try {
			_localctx = new StylesstmtContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1792);
			match(Styles);
			setState(1793);
			match(Colon);
			setState(1795);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Comma) {
				{
				setState(1794);
				match(Comma);
				}
			}

			setState(1797);
			match(OpenSquareBracket);
			{
			setState(1798);
			match(StringLiteral);
			setState(1803);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(1799);
				match(Comma);
				setState(1800);
				match(StringLiteral);
				}
				}
				setState(1805);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
			setState(1806);
			match(CloseSquareBracket);
			setState(1808);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,238,_ctx) ) {
			case 1:
				{
				setState(1807);
				match(Comma);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AngularDirectiveExpressionContext extends ParserRuleContext {
		public AngularDirectiveExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_angularDirectiveExpression; }
	 
		public AngularDirectiveExpressionContext() { }
		public void copyFrom(AngularDirectiveExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgIfExprContext extends AngularDirectiveExpressionContext {
		public TerminalNode NgIfKeyword() { return getToken(AngularParser.NgIfKeyword, 0); }
		public TerminalNode BindingExpression() { return getToken(AngularParser.BindingExpression, 0); }
		public NgIfExprContext(AngularDirectiveExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgIfExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgIfExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgIfExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgForExprContext extends AngularDirectiveExpressionContext {
		public TerminalNode NgForKeyword() { return getToken(AngularParser.NgForKeyword, 0); }
		public TerminalNode BindingExpression() { return getToken(AngularParser.BindingExpression, 0); }
		public NgForExprContext(AngularDirectiveExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgForExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgForExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgForExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgSwitchExprContext extends AngularDirectiveExpressionContext {
		public TerminalNode NgSwitchKeyword() { return getToken(AngularParser.NgSwitchKeyword, 0); }
		public TerminalNode BindingExpression() { return getToken(AngularParser.BindingExpression, 0); }
		public NgSwitchExprContext(AngularDirectiveExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgSwitchExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgSwitchExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgSwitchExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AngularDirectiveExpressionContext angularDirectiveExpression() throws RecognitionException {
		AngularDirectiveExpressionContext _localctx = new AngularDirectiveExpressionContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_angularDirectiveExpression);
		try {
			setState(1816);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NgForKeyword:
				_localctx = new NgForExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1810);
				match(NgForKeyword);
				setState(1811);
				match(BindingExpression);
				}
				break;
			case NgIfKeyword:
				_localctx = new NgIfExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1812);
				match(NgIfKeyword);
				setState(1813);
				match(BindingExpression);
				}
				break;
			case NgSwitchKeyword:
				_localctx = new NgSwitchExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1814);
				match(NgSwitchKeyword);
				setState(1815);
				match(BindingExpression);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NgForTrackByDirectiveContext extends ParserRuleContext {
		public NgForTrackByDirectiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ngForTrackByDirective; }
	 
		public NgForTrackByDirectiveContext() { }
		public void copyFrom(NgForTrackByDirectiveContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NgForTrackByDirContext extends NgForTrackByDirectiveContext {
		public TerminalNode NgForTrackByKeyword() { return getToken(AngularParser.NgForTrackByKeyword, 0); }
		public TerminalNode BindingExpression() { return getToken(AngularParser.BindingExpression, 0); }
		public NgForTrackByDirContext(NgForTrackByDirectiveContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNgForTrackByDir(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNgForTrackByDir(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgForTrackByDir(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NgForTrackByDirectiveContext ngForTrackByDirective() throws RecognitionException {
		NgForTrackByDirectiveContext _localctx = new NgForTrackByDirectiveContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_ngForTrackByDirective);
		try {
			_localctx = new NgForTrackByDirContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1818);
			match(NgForTrackByKeyword);
			setState(1819);
			match(BindingExpression);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProductsArrayContext extends ParserRuleContext {
		public ProductsArrayContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_productsArray; }
	 
		public ProductsArrayContext() { }
		public void copyFrom(ProductsArrayContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Productsarr2Context extends ProductsArrayContext {
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public List<ProductItemContext> productItem() {
			return getRuleContexts(ProductItemContext.class);
		}
		public ProductItemContext productItem(int i) {
			return getRuleContext(ProductItemContext.class,i);
		}
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public Productsarr2Context(ProductsArrayContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProductsarr2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProductsarr2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProductsarr2(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ProductsarrContext extends ProductsArrayContext {
		public TerminalNode OpenSquareBracket() { return getToken(AngularParser.OpenSquareBracket, 0); }
		public List<ProductItemContext> productItem() {
			return getRuleContexts(ProductItemContext.class);
		}
		public ProductItemContext productItem(int i) {
			return getRuleContext(ProductItemContext.class,i);
		}
		public TerminalNode CloseSquareBracket() { return getToken(AngularParser.CloseSquareBracket, 0); }
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public ProductsarrContext(ProductsArrayContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProductsarr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProductsarr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProductsarr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProductsArrayContext productsArray() throws RecognitionException {
		ProductsArrayContext _localctx = new ProductsArrayContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_productsArray);
		int _la;
		try {
			setState(1843);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,242,_ctx) ) {
			case 1:
				_localctx = new ProductsarrContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1821);
				match(OpenSquareBracket);
				setState(1822);
				productItem();
				setState(1827);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1823);
					match(Comma);
					setState(1824);
					productItem();
					}
					}
					setState(1829);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1830);
				match(CloseSquareBracket);
				}
				break;
			case 2:
				_localctx = new Productsarr2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1832);
				match(OpenSquareBracket);
				setState(1833);
				productItem();
				setState(1838);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1834);
					match(Comma);
					setState(1835);
					productItem();
					}
					}
					setState(1840);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1841);
				match(CloseSquareBracket);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProductItemContext extends ParserRuleContext {
		public ProductItemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_productItem; }
	 
		public ProductItemContext() { }
		public void copyFrom(ProductItemContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ProductitContext extends ProductItemContext {
		public List<ProductPropertyContext> productProperty() {
			return getRuleContexts(ProductPropertyContext.class);
		}
		public ProductPropertyContext productProperty(int i) {
			return getRuleContext(ProductPropertyContext.class,i);
		}
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public ProductitContext(ProductItemContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProductit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProductit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProductit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProductItemContext productItem() throws RecognitionException {
		ProductItemContext _localctx = new ProductItemContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_productItem);
		int _la;
		try {
			int _alt;
			_localctx = new ProductitContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(1846);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OpenBrace) {
				{
				setState(1845);
				match(OpenBrace);
				}
			}

			setState(1848);
			productProperty();
			setState(1853);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,244,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(1849);
					match(Comma);
					setState(1850);
					productProperty();
					}
					} 
				}
				setState(1855);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,244,_ctx);
			}
			setState(1857);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CloseBrace) {
				{
				setState(1856);
				match(CloseBrace);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ThisExpressionContext extends ParserRuleContext {
		public ThisExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thisExpression; }
	 
		public ThisExpressionContext() { }
		public void copyFrom(ThisExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewnewnewnewContext extends ThisExpressionContext {
		public TerminalNode This() { return getToken(AngularParser.This, 0); }
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public FunctionStatementContext functionStatement() {
			return getRuleContext(FunctionStatementContext.class,0);
		}
		public NewnewnewnewContext(ThisExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNewnewnewnew(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNewnewnewnew(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNewnewnewnew(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisexprContext extends ThisExpressionContext {
		public TerminalNode This() { return getToken(AngularParser.This, 0); }
		public TerminalNode Dot() { return getToken(AngularParser.Dot, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public ThisexprContext(ThisExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterThisexpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitThisexpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitThisexpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class Thisexpr2Context extends ThisExpressionContext {
		public TerminalNode This() { return getToken(AngularParser.This, 0); }
		public List<TerminalNode> Dot() { return getTokens(AngularParser.Dot); }
		public TerminalNode Dot(int i) {
			return getToken(AngularParser.Dot, i);
		}
		public List<TerminalNode> Identifier() { return getTokens(AngularParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(AngularParser.Identifier, i);
		}
		public IdenContext iden() {
			return getRuleContext(IdenContext.class,0);
		}
		public Thisexpr2Context(ThisExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterThisexpr2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitThisexpr2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitThisexpr2(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ThisExpressionContext thisExpression() throws RecognitionException {
		ThisExpressionContext _localctx = new ThisExpressionContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_thisExpression);
		int _la;
		try {
			setState(1875);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,247,_ctx) ) {
			case 1:
				_localctx = new Thisexpr2Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1860);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(1859);
					iden();
					}
				}

				setState(1862);
				match(This);
				setState(1863);
				match(Dot);
				setState(1864);
				match(Identifier);
				setState(1865);
				match(Dot);
				setState(1866);
				match(Identifier);
				}
				break;
			case 2:
				_localctx = new NewnewnewnewContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1867);
				match(This);
				setState(1868);
				match(Dot);
				setState(1869);
				match(Identifier);
				setState(1870);
				match(Dot);
				setState(1871);
				functionStatement();
				}
				break;
			case 3:
				_localctx = new ThisexprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1872);
				match(This);
				setState(1873);
				match(Dot);
				setState(1874);
				match(Identifier);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StateDeclarationContext extends ParserRuleContext {
		public TerminalNode StateKeyword() { return getToken(AngularParser.StateKeyword, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenBrace() { return getToken(AngularParser.OpenBrace, 0); }
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public List<ModuleElementContext> moduleElement() {
			return getRuleContexts(ModuleElementContext.class);
		}
		public ModuleElementContext moduleElement(int i) {
			return getRuleContext(ModuleElementContext.class,i);
		}
		public StateDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stateDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStateDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStateDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStateDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StateDeclarationContext stateDeclaration() throws RecognitionException {
		StateDeclarationContext _localctx = new StateDeclarationContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_stateDeclaration);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1877);
			match(StateKeyword);
			setState(1878);
			match(Identifier);
			setState(1879);
			match(OpenBrace);
			setState(1883);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,248,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(1880);
					moduleElement();
					}
					} 
				}
				setState(1885);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,248,_ctx);
			}
			setState(1886);
			match(CloseBrace);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StateUpdateContext extends ParserRuleContext {
		public TerminalNode UpdateKeyword() { return getToken(AngularParser.UpdateKeyword, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public MethodBodyContext methodBody() {
			return getRuleContext(MethodBodyContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public StateUpdateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stateUpdate; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStateUpdate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStateUpdate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStateUpdate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StateUpdateContext stateUpdate() throws RecognitionException {
		StateUpdateContext _localctx = new StateUpdateContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_stateUpdate);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1888);
			match(UpdateKeyword);
			setState(1889);
			match(Identifier);
			setState(1890);
			match(OpenParen);
			setState(1892);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,249,_ctx) ) {
			case 1:
				{
				setState(1891);
				parameterList();
				}
				break;
			}
			setState(1894);
			match(CloseParen);
			setState(1895);
			methodBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StateSelectorContext extends ParserRuleContext {
		public TerminalNode SelectorKeyword() { return getToken(AngularParser.SelectorKeyword, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public StateSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stateSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStateSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStateSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStateSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StateSelectorContext stateSelector() throws RecognitionException {
		StateSelectorContext _localctx = new StateSelectorContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_stateSelector);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1897);
			match(SelectorKeyword);
			setState(1898);
			match(Identifier);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NavigationDirectiveContext extends ParserRuleContext {
		public TerminalNode RouterLinkKeyword() { return getToken(AngularParser.RouterLinkKeyword, 0); }
		public TerminalNode Assign() { return getToken(AngularParser.Assign, 0); }
		public TerminalNode StringLiteral() { return getToken(AngularParser.StringLiteral, 0); }
		public NavigationDirectiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_navigationDirective; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNavigationDirective(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNavigationDirective(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNavigationDirective(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NavigationDirectiveContext navigationDirective() throws RecognitionException {
		NavigationDirectiveContext _localctx = new NavigationDirectiveContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_navigationDirective);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1900);
			match(RouterLinkKeyword);
			setState(1901);
			match(Assign);
			setState(1902);
			match(StringLiteral);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NavigationCallContext extends ParserRuleContext {
		public TerminalNode RouterDot() { return getToken(AngularParser.RouterDot, 0); }
		public TerminalNode Navigate() { return getToken(AngularParser.Navigate, 0); }
		public TerminalNode OpenParen() { return getToken(AngularParser.OpenParen, 0); }
		public TerminalNode CloseParen() { return getToken(AngularParser.CloseParen, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public NavigationCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_navigationCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterNavigationCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitNavigationCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNavigationCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NavigationCallContext navigationCall() throws RecognitionException {
		NavigationCallContext _localctx = new NavigationCallContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_navigationCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1904);
			match(RouterDot);
			setState(1905);
			match(Navigate);
			setState(1906);
			match(OpenParen);
			setState(1908);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,250,_ctx) ) {
			case 1:
				{
				setState(1907);
				parameterList();
				}
				break;
			}
			setState(1910);
			match(CloseParen);
			setState(1911);
			match(SemiColon);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProductAddStatementContext extends ParserRuleContext {
		public TerminalNode AddProductKeyword() { return getToken(AngularParser.AddProductKeyword, 0); }
		public ProductObjectContext productObject() {
			return getRuleContext(ProductObjectContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public ProductAddStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_productAddStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProductAddStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProductAddStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProductAddStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProductAddStatementContext productAddStatement() throws RecognitionException {
		ProductAddStatementContext _localctx = new ProductAddStatementContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_productAddStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1913);
			match(AddProductKeyword);
			setState(1914);
			productObject();
			setState(1915);
			match(SemiColon);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProductUpdateStatementContext extends ParserRuleContext {
		public TerminalNode UpdateProductKeyword() { return getToken(AngularParser.UpdateProductKeyword, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public ProductObjectContext productObject() {
			return getRuleContext(ProductObjectContext.class,0);
		}
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public ProductUpdateStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_productUpdateStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProductUpdateStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProductUpdateStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProductUpdateStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProductUpdateStatementContext productUpdateStatement() throws RecognitionException {
		ProductUpdateStatementContext _localctx = new ProductUpdateStatementContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_productUpdateStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1917);
			match(UpdateProductKeyword);
			setState(1918);
			match(Identifier);
			setState(1919);
			productObject();
			setState(1920);
			match(SemiColon);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProductDeleteStatementContext extends ParserRuleContext {
		public TerminalNode DeleteProductKeyword() { return getToken(AngularParser.DeleteProductKeyword, 0); }
		public TerminalNode Identifier() { return getToken(AngularParser.Identifier, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public ProductDeleteStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_productDeleteStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterProductDeleteStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitProductDeleteStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitProductDeleteStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProductDeleteStatementContext productDeleteStatement() throws RecognitionException {
		ProductDeleteStatementContext _localctx = new ProductDeleteStatementContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_productDeleteStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1922);
			match(DeleteProductKeyword);
			setState(1923);
			match(Identifier);
			setState(1924);
			match(SemiColon);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 19:
			return value_sempred((ValueContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean value_sempred(ValueContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001W\u0787\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007;\u0002"+
		"<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007@\u0002"+
		"A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007E\u0002"+
		"F\u0007F\u0002G\u0007G\u0002H\u0007H\u0001\u0000\u0005\u0000\u0094\b\u0000"+
		"\n\u0000\f\u0000\u0097\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003"+
		"\u0001\u00ae\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0003\u0002\u00b7\b\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003\u00be\b\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004\u00c5"+
		"\b\u0004\n\u0004\f\u0004\u00c8\t\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0005\u0004\u00d5\b\u0004\n\u0004\f\u0004\u00d8"+
		"\t\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00dc\b\u0004\u0001\u0005"+
		"\u0001\u0005\u0003\u0005\u00e0\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u00ee\b\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u00f5\b\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u0100\b\u0006\n\u0006"+
		"\f\u0006\u0103\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0003\u0006\u010b\b\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0005\u0007\u0122\b\u0007\n\u0007\f\u0007\u0125\t\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u0138"+
		"\b\u0007\u0001\u0007\u0003\u0007\u013b\b\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007\u0140\b\u0007\u0001\u0007\u0003\u0007\u0143\b"+
		"\u0007\u0001\u0007\u0003\u0007\u0146\b\u0007\u0001\u0007\u0003\u0007\u0149"+
		"\b\u0007\u0001\u0007\u0003\u0007\u014c\b\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u0150\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007\u0157\b\u0007\u0003\u0007\u0159\b\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007\u015d\b\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0003\u0007\u0162\b\u0007\u0001\u0007\u0003\u0007\u0165\b\u0007"+
		"\u0001\u0007\u0003\u0007\u0168\b\u0007\u0001\u0007\u0003\u0007\u016b\b"+
		"\u0007\u0001\u0007\u0003\u0007\u016e\b\u0007\u0003\u0007\u0170\b\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0005\u0007\u0178\b\u0007\n\u0007\f\u0007\u017b\t\u0007\u0003\u0007\u017d"+
		"\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u0188\b\u0007\u0001"+
		"\u0007\u0005\u0007\u018b\b\u0007\n\u0007\f\u0007\u018e\t\u0007\u0001\u0007"+
		"\u0003\u0007\u0191\b\u0007\u0001\u0007\u0003\u0007\u0194\b\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0003\u0007\u019d\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003"+
		"\u0007\u01a2\b\u0007\u0001\u0007\u0003\u0007\u01a5\b\u0007\u0001\u0007"+
		"\u0003\u0007\u01a8\b\u0007\u0001\u0007\u0003\u0007\u01ab\b\u0007\u0001"+
		"\u0007\u0003\u0007\u01ae\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0005\u0007\u01d3\b\u0007\n\u0007\f\u0007\u01d6\t\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u01e4\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u01ed\b\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u01fc\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u020c\b\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u0219\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007\u0221\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007\u0227\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\t\u0005\t\u0238\b\t\n\t\f\t\u023b\t\t\u0001\t\u0001\t"+
		"\u0005\t\u023f\b\t\n\t\f\t\u0242\t\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0003\n\u024b\b\n\u0001\n\u0003\n\u024e\b\n\u0001\n"+
		"\u0005\n\u0251\b\n\n\n\f\n\u0254\t\n\u0001\n\u0001\n\u0001\n\u0003\n\u0259"+
		"\b\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0005\n\u0266\b\n\n\n\f\n\u0269\t\n\u0001\n\u0001\n"+
		"\u0001\n\u0001\n\u0005\n\u026f\b\n\n\n\f\n\u0272\t\n\u0001\n\u0001\n\u0003"+
		"\n\u0276\b\n\u0001\u000b\u0001\u000b\u0003\u000b\u027a\b\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0003\u000b\u027f\b\u000b\u0001\u000b\u0003\u000b"+
		"\u0282\b\u000b\u0001\u000b\u0003\u000b\u0285\b\u000b\u0001\u000b\u0003"+
		"\u000b\u0288\b\u000b\u0001\u000b\u0003\u000b\u028b\b\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0003\u000b\u0296\b\u000b\u0001\u000b\u0005\u000b"+
		"\u0299\b\u000b\n\u000b\f\u000b\u029c\t\u000b\u0001\u000b\u0003\u000b\u029f"+
		"\b\u000b\u0001\u000b\u0003\u000b\u02a2\b\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0005\r\u02b4\b\r\n\r\f\r\u02b7"+
		"\t\r\u0001\r\u0001\r\u0001\r\u0003\r\u02bc\b\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0004\u000e\u02c1\b\u000e\u000b\u000e\f\u000e\u02c2\u0001"+
		"\u000f\u0001\u000f\u0003\u000f\u02c7\b\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0003\u000f\u02cc\b\u000f\u0005\u000f\u02ce\b\u000f\n\u000f\f\u000f"+
		"\u02d1\t\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0005\u0010\u02da\b\u0010\n\u0010\f\u0010\u02dd"+
		"\t\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u02e1\b\u0010\n\u0010\f\u0010"+
		"\u02e4\t\u0010\u0003\u0010\u02e6\b\u0010\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0003\u0011\u02ec\b\u0011\u0001\u0011\u0003\u0011\u02ef"+
		"\b\u0011\u0001\u0011\u0003\u0011\u02f2\b\u0011\u0001\u0011\u0005\u0011"+
		"\u02f5\b\u0011\n\u0011\f\u0011\u02f8\t\u0011\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u02fc\b\u0011\u0001\u0011\u0003\u0011\u02ff\b\u0011\u0001\u0011"+
		"\u0005\u0011\u0302\b\u0011\n\u0011\f\u0011\u0305\t\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u0309\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u030f\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u0315\b\u0011\u0001\u0011\u0003\u0011\u0318\b\u0011"+
		"\u0003\u0011\u031a\b\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0003\u0013\u0332\b\u0013\u0001\u0013\u0003\u0013\u0335\b\u0013\u0003"+
		"\u0013\u0337\b\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u033c"+
		"\b\u0013\n\u0013\f\u0013\u033f\t\u0013\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0005\u0014\u0345\b\u0014\n\u0014\f\u0014\u0348\t\u0014\u0003"+
		"\u0014\u034a\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0005\u0014\u0351\b\u0014\n\u0014\f\u0014\u0354\t\u0014\u0003\u0014"+
		"\u0356\b\u0014\u0001\u0014\u0003\u0014\u0359\b\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0003\u0015\u035e\b\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0003\u0015\u0363\b\u0015\u0005\u0015\u0365\b\u0015\n\u0015\f\u0015"+
		"\u0368\t\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0005\u0015\u0370\b\u0015\n\u0015\f\u0015\u0373\t\u0015\u0003"+
		"\u0015\u0375\b\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u037a"+
		"\b\u0015\u0005\u0015\u037c\b\u0015\n\u0015\f\u0015\u037f\t\u0015\u0001"+
		"\u0015\u0003\u0015\u0382\b\u0015\u0001\u0015\u0005\u0015\u0385\b\u0015"+
		"\n\u0015\f\u0015\u0388\t\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u038c"+
		"\b\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0003\u0017\u039a\b\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0003\u0017\u03a0\b\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u03a4"+
		"\b\u0017\u0001\u0017\u0003\u0017\u03a7\b\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0003\u0017\u03ad\b\u0017\u0003\u0017\u03af\b"+
		"\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u03b5"+
		"\b\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u03b9\b\u0018\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0005\u0019"+
		"\u03c1\b\u0019\n\u0019\f\u0019\u03c4\t\u0019\u0001\u0019\u0003\u0019\u03c7"+
		"\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u03d8\b\u0019\u0001"+
		"\u0019\u0003\u0019\u03db\b\u0019\u0001\u0019\u0003\u0019\u03de\b\u0019"+
		"\u0001\u0019\u0003\u0019\u03e1\b\u0019\u0001\u0019\u0003\u0019\u03e4\b"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003"+
		"\u0019\u03eb\b\u0019\u0001\u0019\u0003\u0019\u03ee\b\u0019\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0005\u001a\u03f4\b\u001a\n\u001a"+
		"\f\u001a\u03f7\t\u001a\u0003\u001a\u03f9\b\u001a\u0001\u001a\u0001\u001a"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u0400\b\u001b\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u0406\b\u001c\u0005\u001c"+
		"\u0408\b\u001c\n\u001c\f\u001c\u040b\t\u001c\u0003\u001c\u040d\b\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0003\u001d\u0413\b\u001d"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u0418\b\u001e\n\u001e"+
		"\f\u001e\u041b\t\u001e\u0003\u001e\u041d\b\u001e\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0003\u001f\u0423\b\u001f\u0001\u001f\u0003\u001f"+
		"\u0426\b\u001f\u0001\u001f\u0003\u001f\u0429\b\u001f\u0001\u001f\u0003"+
		"\u001f\u042c\b\u001f\u0001 \u0001 \u0001 \u0001 \u0001!\u0001!\u0001!"+
		"\u0001!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003"+
		"\"\u043d\b\"\u0003\"\u043f\b\"\u0001\"\u0003\"\u0442\b\"\u0001\"\u0001"+
		"\"\u0005\"\u0446\b\"\n\"\f\"\u0449\t\"\u0001\"\u0003\"\u044c\b\"\u0001"+
		"\"\u0003\"\u044f\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0003\"\u0458\b\"\u0001\"\u0003\"\u045b\b\"\u0001\"\u0001\"\u0001\""+
		"\u0001\"\u0003\"\u0461\b\"\u0001\"\u0001\"\u0003\"\u0465\b\"\u0003\"\u0467"+
		"\b\"\u0001\"\u0003\"\u046a\b\"\u0001\"\u0003\"\u046d\b\"\u0001\"\u0003"+
		"\"\u0470\b\"\u0001\"\u0001\"\u0003\"\u0474\b\"\u0001\"\u0003\"\u0477\b"+
		"\"\u0001\"\u0001\"\u0001\"\u0003\"\u047c\b\"\u0001\"\u0003\"\u047f\b\""+
		"\u0001\"\u0003\"\u0482\b\"\u0001\"\u0003\"\u0485\b\"\u0001\"\u0003\"\u0488"+
		"\b\"\u0001\"\u0005\"\u048b\b\"\n\"\f\"\u048e\t\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u0498\b\"\u0003\"\u049a"+
		"\b\"\u0001\"\u0003\"\u049d\b\"\u0001\"\u0001\"\u0005\"\u04a1\b\"\n\"\f"+
		"\"\u04a4\t\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0003\"\u04b0\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0003\"\u04b7\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u04bd\b\""+
		"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u04c3\b\"\u0001\"\u0001\"\u0001"+
		"\"\u0005\"\u04c8\b\"\n\"\f\"\u04cb\t\"\u0003\"\u04cd\b\"\u0003\"\u04cf"+
		"\b\"\u0001#\u0001#\u0001#\u0001#\u0001#\u0003#\u04d6\b#\u0001$\u0001$"+
		"\u0003$\u04da\b$\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0005%\u04eb\b%\n%"+
		"\f%\u04ee\t%\u0001%\u0001%\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u04f7"+
		"\b&\n&\f&\u04fa\t&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u0501\b&"+
		"\n&\f&\u0504\t&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u050b\b&\n&"+
		"\f&\u050e\t&\u0001&\u0001&\u0001&\u0005&\u0513\b&\n&\f&\u0516\t&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0005&\u051d\b&\n&\f&\u0520\t&\u0001&\u0001"+
		"&\u0003&\u0524\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u052c"+
		"\b&\n&\f&\u052f\t&\u0001&\u0001&\u0001&\u0001&\u0005&\u0535\b&\n&\f&\u0538"+
		"\t&\u0003&\u053a\b&\u0001&\u0005&\u053d\b&\n&\f&\u0540\t&\u0001&\u0003"+
		"&\u0543\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0005&\u0559\b&\n&\f&\u055c\t&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0003&\u0564\b&\u0001&\u0001&\u0003&\u0568\b&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003&\u0573\b&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0005&\u05c8\b&\n&\f&\u05cb\t&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0005&\u05d3\b&\n&\f&\u05d6\t&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0003&\u05e8\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0005&\u05fe\b&\n&\f&\u0601\t&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0005&\u0609\b&\n&\f&\u060c\t&\u0001&\u0003&\u060f"+
		"\b&\u0001\'\u0001\'\u0001\'\u0001\'\u0005\'\u0615\b\'\n\'\f\'\u0618\t"+
		"\'\u0001\'\u0001\'\u0003\'\u061c\b\'\u0001\'\u0001\'\u0001(\u0001(\u0001"+
		"(\u0001(\u0003(\u0624\b(\u0001(\u0001(\u0001(\u0001)\u0001)\u0001)\u0001"+
		")\u0001)\u0004)\u062e\b)\u000b)\f)\u062f\u0001*\u0001*\u0001*\u0001*\u0001"+
		"*\u0001*\u0001*\u0001*\u0003*\u063a\b*\u0001*\u0001*\u0001*\u0003*\u063f"+
		"\b*\u0001+\u0003+\u0642\b+\u0001+\u0003+\u0645\b+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0005+\u064c\b+\n+\f+\u064f\t+\u0001+\u0003+\u0652\b+"+
		"\u0001+\u0001+\u0001+\u0001,\u0001,\u0001,\u0001,\u0001,\u0005,\u065c"+
		"\b,\n,\f,\u065f\t,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		",\u0001,\u0005,\u066a\b,\n,\f,\u066d\t,\u0001,\u0003,\u0670\b,\u0001-"+
		"\u0001-\u0001-\u0001-\u0001-\u0001.\u0001.\u0001.\u0001.\u0001.\u0001"+
		".\u0003.\u067d\b.\u0001/\u0001/\u0001/\u0001/\u0003/\u0683\b/\u00010\u0001"+
		"0\u00010\u00010\u00030\u0689\b0\u00010\u00010\u00010\u00010\u00010\u0003"+
		"0\u0690\b0\u00011\u00011\u00011\u00012\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00012\u00012\u00012\u00012\u00012\u00032\u06a1\b2\u00013\u0001"+
		"3\u00013\u00013\u00013\u00013\u00013\u00013\u00033\u06ab\b3\u00014\u0001"+
		"4\u00014\u00014\u00014\u00054\u06b2\b4\n4\f4\u06b5\t4\u00014\u00014\u0001"+
		"4\u00014\u00014\u00014\u00034\u06bd\b4\u00015\u00015\u00035\u06c1\b5\u0001"+
		"6\u00016\u00016\u00036\u06c6\b6\u00016\u00016\u00016\u00017\u00017\u0003"+
		"7\u06cd\b7\u00017\u00017\u00037\u06d1\b7\u00017\u00017\u00037\u06d5\b"+
		"7\u00017\u00037\u06d8\b7\u00017\u00037\u06db\b7\u00017\u00037\u06de\b"+
		"7\u00018\u00018\u00018\u00018\u00018\u00019\u00019\u00019\u00019\u0005"+
		"9\u06e9\b9\n9\f9\u06ec\t9\u00019\u00019\u00019\u00019\u00019\u00019\u0001"+
		"9\u00019\u00039\u06f6\b9\u0001:\u0001:\u0001:\u0001:\u0001:\u0004:\u06fd"+
		"\b:\u000b:\f:\u06fe\u0001;\u0001;\u0001;\u0003;\u0704\b;\u0001;\u0001"+
		";\u0001;\u0001;\u0005;\u070a\b;\n;\f;\u070d\t;\u0001;\u0001;\u0003;\u0711"+
		"\b;\u0001<\u0001<\u0001<\u0001<\u0001<\u0001<\u0003<\u0719\b<\u0001=\u0001"+
		"=\u0001=\u0001>\u0001>\u0001>\u0001>\u0005>\u0722\b>\n>\f>\u0725\t>\u0001"+
		">\u0001>\u0001>\u0001>\u0001>\u0001>\u0005>\u072d\b>\n>\f>\u0730\t>\u0001"+
		">\u0001>\u0003>\u0734\b>\u0001?\u0003?\u0737\b?\u0001?\u0001?\u0001?\u0005"+
		"?\u073c\b?\n?\f?\u073f\t?\u0001?\u0003?\u0742\b?\u0001@\u0003@\u0745\b"+
		"@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001"+
		"@\u0001@\u0001@\u0001@\u0003@\u0754\b@\u0001A\u0001A\u0001A\u0001A\u0005"+
		"A\u075a\bA\nA\fA\u075d\tA\u0001A\u0001A\u0001B\u0001B\u0001B\u0001B\u0003"+
		"B\u0765\bB\u0001B\u0001B\u0001B\u0001C\u0001C\u0001C\u0001D\u0001D\u0001"+
		"D\u0001D\u0001E\u0001E\u0001E\u0001E\u0003E\u0775\bE\u0001E\u0001E\u0001"+
		"E\u0001F\u0001F\u0001F\u0001F\u0001G\u0001G\u0001G\u0001G\u0001G\u0001"+
		"H\u0001H\u0001H\u0001H\u0001H\u0000\u0001&I\u0000\u0002\u0004\u0006\b"+
		"\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02"+
		"468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086\u0088"+
		"\u008a\u008c\u008e\u0090\u0000\u0000\u08c7\u0000\u0095\u0001\u0000\u0000"+
		"\u0000\u0002\u00ad\u0001\u0000\u0000\u0000\u0004\u00af\u0001\u0000\u0000"+
		"\u0000\u0006\u00b8\u0001\u0000\u0000\u0000\b\u00db\u0001\u0000\u0000\u0000"+
		"\n\u00df\u0001\u0000\u0000\u0000\f\u010a\u0001\u0000\u0000\u0000\u000e"+
		"\u0226\u0001\u0000\u0000\u0000\u0010\u0228\u0001\u0000\u0000\u0000\u0012"+
		"\u0234\u0001\u0000\u0000\u0000\u0014\u0275\u0001\u0000\u0000\u0000\u0016"+
		"\u0277\u0001\u0000\u0000\u0000\u0018\u02a6\u0001\u0000\u0000\u0000\u001a"+
		"\u02bb\u0001\u0000\u0000\u0000\u001c\u02bd\u0001\u0000\u0000\u0000\u001e"+
		"\u02c6\u0001\u0000\u0000\u0000 \u02e5\u0001\u0000\u0000\u0000\"\u0319"+
		"\u0001\u0000\u0000\u0000$\u031b\u0001\u0000\u0000\u0000&\u0336\u0001\u0000"+
		"\u0000\u0000(\u0358\u0001\u0000\u0000\u0000*\u038b\u0001\u0000\u0000\u0000"+
		",\u038d\u0001\u0000\u0000\u0000.\u03ae\u0001\u0000\u0000\u00000\u03b0"+
		"\u0001\u0000\u0000\u00002\u03ed\u0001\u0000\u0000\u00004\u03ef\u0001\u0000"+
		"\u0000\u00006\u03ff\u0001\u0000\u0000\u00008\u0401\u0001\u0000\u0000\u0000"+
		":\u0412\u0001\u0000\u0000\u0000<\u041c\u0001\u0000\u0000\u0000>\u042b"+
		"\u0001\u0000\u0000\u0000@\u042d\u0001\u0000\u0000\u0000B\u0431\u0001\u0000"+
		"\u0000\u0000D\u04ce\u0001\u0000\u0000\u0000F\u04d0\u0001\u0000\u0000\u0000"+
		"H\u04d9\u0001\u0000\u0000\u0000J\u04db\u0001\u0000\u0000\u0000L\u060e"+
		"\u0001\u0000\u0000\u0000N\u0610\u0001\u0000\u0000\u0000P\u061f\u0001\u0000"+
		"\u0000\u0000R\u062d\u0001\u0000\u0000\u0000T\u063e\u0001\u0000\u0000\u0000"+
		"V\u0641\u0001\u0000\u0000\u0000X\u066f\u0001\u0000\u0000\u0000Z\u0671"+
		"\u0001\u0000\u0000\u0000\\\u067c\u0001\u0000\u0000\u0000^\u0682\u0001"+
		"\u0000\u0000\u0000`\u068f\u0001\u0000\u0000\u0000b\u0691\u0001\u0000\u0000"+
		"\u0000d\u06a0\u0001\u0000\u0000\u0000f\u06aa\u0001\u0000\u0000\u0000h"+
		"\u06bc\u0001\u0000\u0000\u0000j\u06c0\u0001\u0000\u0000\u0000l\u06c2\u0001"+
		"\u0000\u0000\u0000n\u06dd\u0001\u0000\u0000\u0000p\u06df\u0001\u0000\u0000"+
		"\u0000r\u06f5\u0001\u0000\u0000\u0000t\u06fc\u0001\u0000\u0000\u0000v"+
		"\u0700\u0001\u0000\u0000\u0000x\u0718\u0001\u0000\u0000\u0000z\u071a\u0001"+
		"\u0000\u0000\u0000|\u0733\u0001\u0000\u0000\u0000~\u0736\u0001\u0000\u0000"+
		"\u0000\u0080\u0753\u0001\u0000\u0000\u0000\u0082\u0755\u0001\u0000\u0000"+
		"\u0000\u0084\u0760\u0001\u0000\u0000\u0000\u0086\u0769\u0001\u0000\u0000"+
		"\u0000\u0088\u076c\u0001\u0000\u0000\u0000\u008a\u0770\u0001\u0000\u0000"+
		"\u0000\u008c\u0779\u0001\u0000\u0000\u0000\u008e\u077d\u0001\u0000\u0000"+
		"\u0000\u0090\u0782\u0001\u0000\u0000\u0000\u0092\u0094\u0003\u0002\u0001"+
		"\u0000\u0093\u0092\u0001\u0000\u0000\u0000\u0094\u0097\u0001\u0000\u0000"+
		"\u0000\u0095\u0093\u0001\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000"+
		"\u0000\u0096\u0098\u0001\u0000\u0000\u0000\u0097\u0095\u0001\u0000\u0000"+
		"\u0000\u0098\u0099\u0005\u0000\u0000\u0001\u0099\u0001\u0001\u0000\u0000"+
		"\u0000\u009a\u00ae\u0003\f\u0006\u0000\u009b\u00ae\u0003T*\u0000\u009c"+
		"\u00ae\u0003\b\u0004\u0000\u009d\u00ae\u0003\u0004\u0002\u0000\u009e\u00ae"+
		"\u0003\u000e\u0007\u0000\u009f\u00ae\u0003L&\u0000\u00a0\u00ae\u0003h"+
		"4\u0000\u00a1\u00ae\u0003^/\u0000\u00a2\u00ae\u0003H$\u0000\u00a3\u00ae"+
		"\u0003\u0006\u0003\u0000\u00a4\u00ae\u0003\u0082A\u0000\u00a5\u00ae\u0003"+
		"\u0084B\u0000\u00a6\u00ae\u0003\u0086C\u0000\u00a7\u00ae\u0003\u0088D"+
		"\u0000\u00a8\u00ae\u0003\u008aE\u0000\u00a9\u00ae\u0003\u008cF\u0000\u00aa"+
		"\u00ae\u0003\u008eG\u0000\u00ab\u00ae\u0003\u0090H\u0000\u00ac\u00ae\u0005"+
		"9\u0000\u0000\u00ad\u009a\u0001\u0000\u0000\u0000\u00ad\u009b\u0001\u0000"+
		"\u0000\u0000\u00ad\u009c\u0001\u0000\u0000\u0000\u00ad\u009d\u0001\u0000"+
		"\u0000\u0000\u00ad\u009e\u0001\u0000\u0000\u0000\u00ad\u009f\u0001\u0000"+
		"\u0000\u0000\u00ad\u00a0\u0001\u0000\u0000\u0000\u00ad\u00a1\u0001\u0000"+
		"\u0000\u0000\u00ad\u00a2\u0001\u0000\u0000\u0000\u00ad\u00a3\u0001\u0000"+
		"\u0000\u0000\u00ad\u00a4\u0001\u0000\u0000\u0000\u00ad\u00a5\u0001\u0000"+
		"\u0000\u0000\u00ad\u00a6\u0001\u0000\u0000\u0000\u00ad\u00a7\u0001\u0000"+
		"\u0000\u0000\u00ad\u00a8\u0001\u0000\u0000\u0000\u00ad\u00a9\u0001\u0000"+
		"\u0000\u0000\u00ad\u00aa\u0001\u0000\u0000\u0000\u00ad\u00ab\u0001\u0000"+
		"\u0000\u0000\u00ad\u00ac\u0001\u0000\u0000\u0000\u00ae\u0003\u0001\u0000"+
		"\u0000\u0000\u00af\u00b0\u0003\u0080@\u0000\u00b0\u00b1\u0005\u0006\u0000"+
		"\u0000\u00b1\u00b2\u00051\u0000\u0000\u00b2\u00b3\u0005\u001b\u0000\u0000"+
		"\u00b3\u00b4\u00051\u0000\u0000\u00b4\u00b6\u0005\u001c\u0000\u0000\u00b5"+
		"\u00b7\u0003D\"\u0000\u00b6\u00b5\u0001\u0000\u0000\u0000\u00b6\u00b7"+
		"\u0001\u0000\u0000\u0000\u00b7\u0005\u0001\u0000\u0000\u0000\u00b8\u00bd"+
		"\u0005!\u0000\u0000\u00b9\u00be\u0003 \u0010\u0000\u00ba\u00be\u0003\f"+
		"\u0006\u0000\u00bb\u00be\u0003\u000e\u0007\u0000\u00bc\u00be\u0003T*\u0000"+
		"\u00bd\u00b9\u0001\u0000\u0000\u0000\u00bd\u00ba\u0001\u0000\u0000\u0000"+
		"\u00bd\u00bb\u0001\u0000\u0000\u0000\u00bd\u00bc\u0001\u0000\u0000\u0000"+
		"\u00be\u0007\u0001\u0000\u0000\u0000\u00bf\u00c0\u0005\"\u0000\u0000\u00c0"+
		"\u00c1\u0005\u001d\u0000\u0000\u00c1\u00c6\u0003\n\u0005\u0000\u00c2\u00c3"+
		"\u00059\u0000\u0000\u00c3\u00c5\u0003\n\u0005\u0000\u00c4\u00c2\u0001"+
		"\u0000\u0000\u0000\u00c5\u00c8\u0001\u0000\u0000\u0000\u00c6\u00c4\u0001"+
		"\u0000\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00c9\u0001"+
		"\u0000\u0000\u0000\u00c8\u00c6\u0001\u0000\u0000\u0000\u00c9\u00ca\u0005"+
		"\u001e\u0000\u0000\u00ca\u00cb\u0005$\u0000\u0000\u00cb\u00cc\u00053\u0000"+
		"\u0000\u00cc\u00cd\u00058\u0000\u0000\u00cd\u00dc\u0001\u0000\u0000\u0000"+
		"\u00ce\u00cf\u0005#\u0000\u0000\u00cf\u00d0\u00057\u0000\u0000\u00d0\u00d1"+
		"\u0005\u001f\u0000\u0000\u00d1\u00d6\u0003\n\u0005\u0000\u00d2\u00d3\u0005"+
		"9\u0000\u0000\u00d3\u00d5\u0003\n\u0005\u0000\u00d4\u00d2\u0001\u0000"+
		"\u0000\u0000\u00d5\u00d8\u0001\u0000\u0000\u0000\u00d6\u00d4\u0001\u0000"+
		"\u0000\u0000\u00d6\u00d7\u0001\u0000\u0000\u0000\u00d7\u00d9\u0001\u0000"+
		"\u0000\u0000\u00d8\u00d6\u0001\u0000\u0000\u0000\u00d9\u00da\u0005 \u0000"+
		"\u0000\u00da\u00dc\u0001\u0000\u0000\u0000\u00db\u00bf\u0001\u0000\u0000"+
		"\u0000\u00db\u00ce\u0001\u0000\u0000\u0000\u00dc\t\u0001\u0000\u0000\u0000"+
		"\u00dd\u00e0\u00051\u0000\u0000\u00de\u00e0\u00053\u0000\u0000\u00df\u00dd"+
		"\u0001\u0000\u0000\u0000\u00df\u00de\u0001\u0000\u0000\u0000\u00e0\u000b"+
		"\u0001\u0000\u0000\u0000\u00e1\u00e2\u0005N\u0000\u0000\u00e2\u00e3\u0005"+
		"\u001b\u0000\u0000\u00e3\u00e4\u00057\u0000\u0000\u00e4\u00e5\u0005N\u0000"+
		"\u0000\u00e5\u00e6\u0005\u001c\u0000\u0000\u00e6\u010b\u0003D\"\u0000"+
		"\u00e7\u00e8\u00051\u0000\u0000\u00e8\u00e9\u0005\u001b\u0000\u0000\u00e9"+
		"\u00ea\u0005\u001c\u0000\u0000\u00ea\u00eb\u0005\u001d\u0000\u0000\u00eb"+
		"\u00ed\u0003D\"\u0000\u00ec\u00ee\u0005\u001e\u0000\u0000\u00ed\u00ec"+
		"\u0001\u0000\u0000\u0000\u00ed\u00ee\u0001\u0000\u0000\u0000\u00ee\u010b"+
		"\u0001\u0000\u0000\u0000\u00ef\u010b\u0003D\"\u0000\u00f0\u00f1\u0005"+
		"\'\u0000\u0000\u00f1\u00f2\u00051\u0000\u0000\u00f2\u00f4\u0005\u001b"+
		"\u0000\u0000\u00f3\u00f5\u0003<\u001e\u0000\u00f4\u00f3\u0001\u0000\u0000"+
		"\u0000\u00f4\u00f5\u0001\u0000\u0000\u0000\u00f5\u00f6\u0001\u0000\u0000"+
		"\u0000\u00f6\u00f7\u0005\u001c\u0000\u0000\u00f7\u010b\u0003D\"\u0000"+
		"\u00f8\u00f9\u0005O\u0000\u0000\u00f9\u00fa\u0005\u001b\u0000\u0000\u00fa"+
		"\u00fb\u00051\u0000\u0000\u00fb\u00fc\u00056\u0000\u0000\u00fc\u00fd\u0005"+
		"\u0015\u0000\u0000\u00fd\u0101\u00032\u0019\u0000\u00fe\u0100\u00056\u0000"+
		"\u0000\u00ff\u00fe\u0001\u0000\u0000\u0000\u0100\u0103\u0001\u0000\u0000"+
		"\u0000\u0101\u00ff\u0001\u0000\u0000\u0000\u0101\u0102\u0001\u0000\u0000"+
		"\u0000\u0102\u0104\u0001\u0000\u0000\u0000\u0103\u0101\u0001\u0000\u0000"+
		"\u0000\u0104\u0105\u00032\u0019\u0000\u0105\u010b\u0001\u0000\u0000\u0000"+
		"\u0106\u0107\u00051\u0000\u0000\u0107\u0108\u0005\u001b\u0000\u0000\u0108"+
		"\u0109\u00053\u0000\u0000\u0109\u010b\u0005P\u0000\u0000\u010a\u00e1\u0001"+
		"\u0000\u0000\u0000\u010a\u00e7\u0001\u0000\u0000\u0000\u010a\u00ef\u0001"+
		"\u0000\u0000\u0000\u010a\u00f0\u0001\u0000\u0000\u0000\u010a\u00f8\u0001"+
		"\u0000\u0000\u0000\u010a\u0106\u0001\u0000\u0000\u0000\u010b\r\u0001\u0000"+
		"\u0000\u0000\u010c\u010d\u0005\n\u0000\u0000\u010d\u010e\u00051\u0000"+
		"\u0000\u010e\u010f\u00057\u0000\u0000\u010f\u0110\u0003\u001e\u000f\u0000"+
		"\u0110\u0111\u00056\u0000\u0000\u0111\u0112\u0003&\u0013\u0000\u0112\u0113"+
		"\u00058\u0000\u0000\u0113\u0227\u0001\u0000\u0000\u0000\u0114\u0227\u0003"+
		"\u0012\t\u0000\u0115\u0227\u0003\u0018\f\u0000\u0116\u0227\u0003,\u0016"+
		"\u0000\u0117\u0118\u0005\n\u0000\u0000\u0118\u0119\u00051\u0000\u0000"+
		"\u0119\u011a\u00056\u0000\u0000\u011a\u011b\u0005\u001d\u0000\u0000\u011b"+
		"\u011c\u0003.\u0017\u0000\u011c\u0123\u00059\u0000\u0000\u011d\u011e\u0003"+
		".\u0017\u0000\u011e\u011f\u00032\u0019\u0000\u011f\u0120\u00059\u0000"+
		"\u0000\u0120\u0122\u0001\u0000\u0000\u0000\u0121\u011d\u0001\u0000\u0000"+
		"\u0000\u0122\u0125\u0001\u0000\u0000\u0000\u0123\u0121\u0001\u0000\u0000"+
		"\u0000\u0123\u0124\u0001\u0000\u0000\u0000\u0124\u0126\u0001\u0000\u0000"+
		"\u0000\u0125\u0123\u0001\u0000\u0000\u0000\u0126\u0127\u00051\u0000\u0000"+
		"\u0127\u0128\u00057\u0000\u0000\u0128\u0129\u00051\u0000\u0000\u0129\u012a"+
		"\u00059\u0000\u0000\u012a\u012b\u0005\u001e\u0000\u0000\u012b\u012c\u0005"+
		"8\u0000\u0000\u012c\u0227\u0001\u0000\u0000\u0000\u012d\u012e\u0005\n"+
		"\u0000\u0000\u012e\u012f\u00051\u0000\u0000\u012f\u0130\u00056\u0000\u0000"+
		"\u0130\u0131\u0003*\u0015\u0000\u0131\u0132\u0003\u0010\b\u0000\u0132"+
		"\u0133\u0003*\u0015\u0000\u0133\u0227\u0001\u0000\u0000\u0000\u0134\u0135"+
		"\u00051\u0000\u0000\u0135\u0138\u00057\u0000\u0000\u0136\u0138\u0003."+
		"\u0017\u0000\u0137\u0134\u0001\u0000\u0000\u0000\u0137\u0136\u0001\u0000"+
		"\u0000\u0000\u0137\u0138\u0001\u0000\u0000\u0000\u0138\u013a\u0001\u0000"+
		"\u0000\u0000\u0139\u013b\u0005\n\u0000\u0000\u013a\u0139\u0001\u0000\u0000"+
		"\u0000\u013a\u013b\u0001\u0000\u0000\u0000\u013b\u013c\u0001\u0000\u0000"+
		"\u0000\u013c\u013d\u00051\u0000\u0000\u013d\u013f\u00056\u0000\u0000\u013e"+
		"\u0140\u0003&\u0013\u0000\u013f\u013e\u0001\u0000\u0000\u0000\u013f\u0140"+
		"\u0001\u0000\u0000\u0000\u0140\u0142\u0001\u0000\u0000\u0000\u0141\u0143"+
		"\u0003\u0080@\u0000\u0142\u0141\u0001\u0000\u0000\u0000\u0142\u0143\u0001"+
		"\u0000\u0000\u0000\u0143\u0145\u0001\u0000\u0000\u0000\u0144\u0146\u0005"+
		"\u0006\u0000\u0000\u0145\u0144\u0001\u0000\u0000\u0000\u0145\u0146\u0001"+
		"\u0000\u0000\u0000\u0146\u0148\u0001\u0000\u0000\u0000\u0147\u0149\u0005"+
		"8\u0000\u0000\u0148\u0147\u0001\u0000\u0000\u0000\u0148\u0149\u0001\u0000"+
		"\u0000\u0000\u0149\u014b\u0001\u0000\u0000\u0000\u014a\u014c\u0005\u001e"+
		"\u0000\u0000\u014b\u014a\u0001\u0000\u0000\u0000\u014b\u014c\u0001\u0000"+
		"\u0000\u0000\u014c\u0227\u0001\u0000\u0000\u0000\u014d\u014e\u00051\u0000"+
		"\u0000\u014e\u0150\u00057\u0000\u0000\u014f\u014d\u0001\u0000\u0000\u0000"+
		"\u014f\u0150\u0001\u0000\u0000\u0000\u0150\u0151\u0001\u0000\u0000\u0000"+
		"\u0151\u0152\u00051\u0000\u0000\u0152\u0158\u0005@\u0000\u0000\u0153\u0154"+
		"\u0003&\u0013\u0000\u0154\u0156\u00056\u0000\u0000\u0155\u0157\u0003&"+
		"\u0013\u0000\u0156\u0155\u0001\u0000\u0000\u0000\u0156\u0157\u0001\u0000"+
		"\u0000\u0000\u0157\u0159\u0001\u0000\u0000\u0000\u0158\u0153\u0001\u0000"+
		"\u0000\u0000\u0158\u0159\u0001\u0000\u0000\u0000\u0159\u015a\u0001\u0000"+
		"\u0000\u0000\u015a\u0227\u00058\u0000\u0000\u015b\u015d\u0005\n\u0000"+
		"\u0000\u015c\u015b\u0001\u0000\u0000\u0000\u015c\u015d\u0001\u0000\u0000"+
		"\u0000\u015d\u015e\u0001\u0000\u0000\u0000\u015e\u015f\u00051\u0000\u0000"+
		"\u015f\u0161\u00056\u0000\u0000\u0160\u0162\u0003&\u0013\u0000\u0161\u0160"+
		"\u0001\u0000\u0000\u0000\u0161\u0162\u0001\u0000\u0000\u0000\u0162\u0164"+
		"\u0001\u0000\u0000\u0000\u0163\u0165\u0003\u0080@\u0000\u0164\u0163\u0001"+
		"\u0000\u0000\u0000\u0164\u0165\u0001\u0000\u0000\u0000\u0165\u0167\u0001"+
		"\u0000\u0000\u0000\u0166\u0168\u0005\u0006\u0000\u0000\u0167\u0166\u0001"+
		"\u0000\u0000\u0000\u0167\u0168\u0001\u0000\u0000\u0000\u0168\u016a\u0001"+
		"\u0000\u0000\u0000\u0169\u016b\u00058\u0000\u0000\u016a\u0169\u0001\u0000"+
		"\u0000\u0000\u016a\u016b\u0001\u0000\u0000\u0000\u016b\u016d\u0001\u0000"+
		"\u0000\u0000\u016c\u016e\u0005\u001e\u0000\u0000\u016d\u016c\u0001\u0000"+
		"\u0000\u0000\u016d\u016e\u0001\u0000\u0000\u0000\u016e\u0170\u0001\u0000"+
		"\u0000\u0000\u016f\u015c\u0001\u0000\u0000\u0000\u016f\u0170\u0001\u0000"+
		"\u0000\u0000\u0170\u017c\u0001\u0000\u0000\u0000\u0171\u0172\u0003\u0080"+
		"@\u0000\u0172\u0173\u00056\u0000\u0000\u0173\u0179\u0005\u001d\u0000\u0000"+
		"\u0174\u0175\u0003.\u0017\u0000\u0175\u0176\u00059\u0000\u0000\u0176\u0178"+
		"\u0001\u0000\u0000\u0000\u0177\u0174\u0001\u0000\u0000\u0000\u0178\u017b"+
		"\u0001\u0000\u0000\u0000\u0179\u0177\u0001\u0000\u0000\u0000\u0179\u017a"+
		"\u0001\u0000\u0000\u0000\u017a\u017d\u0001\u0000\u0000\u0000\u017b\u0179"+
		"\u0001\u0000\u0000\u0000\u017c\u0171\u0001\u0000\u0000\u0000\u017c\u017d"+
		"\u0001\u0000\u0000\u0000\u017d\u017e\u0001\u0000\u0000\u0000\u017e\u017f"+
		"\u00051\u0000\u0000\u017f\u0180\u0005\u001b\u0000\u0000\u0180\u0181\u0005"+
		"\u0012\u0000\u0000\u0181\u0182\u00056\u0000\u0000\u0182\u0183\u0005\b"+
		"\u0000\u0000\u0183\u0184\u0005\u0012\u0000\u0000\u0184\u0185\u0005\u0006"+
		"\u0000\u0000\u0185\u0187\u00051\u0000\u0000\u0186\u0188\u0005;\u0000\u0000"+
		"\u0187\u0186\u0001\u0000\u0000\u0000\u0187\u0188\u0001\u0000\u0000\u0000"+
		"\u0188\u018c\u0001\u0000\u0000\u0000\u0189\u018b\u00056\u0000\u0000\u018a"+
		"\u0189\u0001\u0000\u0000\u0000\u018b\u018e\u0001\u0000\u0000\u0000\u018c"+
		"\u018a\u0001\u0000\u0000\u0000\u018c\u018d\u0001\u0000\u0000\u0000\u018d"+
		"\u0190\u0001\u0000\u0000\u0000\u018e\u018c\u0001\u0000\u0000\u0000\u018f"+
		"\u0191\u00051\u0000\u0000\u0190\u018f\u0001\u0000\u0000\u0000\u0190\u0191"+
		"\u0001\u0000\u0000\u0000\u0191\u0193\u0001\u0000\u0000\u0000\u0192\u0194"+
		"\u0003\u0080@\u0000\u0193\u0192\u0001\u0000\u0000\u0000\u0193\u0194\u0001"+
		"\u0000\u0000\u0000\u0194\u0195\u0001\u0000\u0000\u0000\u0195\u0196\u0005"+
		"\u001c\u0000\u0000\u0196\u0227\u00058\u0000\u0000\u0197\u0227\u0003*\u0015"+
		"\u0000\u0198\u0199\u0005\u001d\u0000\u0000\u0199\u019a\u00051\u0000\u0000"+
		"\u019a\u019c\u0005\u0006\u0000\u0000\u019b\u019d\u0005\n\u0000\u0000\u019c"+
		"\u019b\u0001\u0000\u0000\u0000\u019c\u019d\u0001\u0000\u0000\u0000\u019d"+
		"\u019e\u0001\u0000\u0000\u0000\u019e\u019f\u00051\u0000\u0000\u019f\u01a1"+
		"\u00056\u0000\u0000\u01a0\u01a2\u0003&\u0013\u0000\u01a1\u01a0\u0001\u0000"+
		"\u0000\u0000\u01a1\u01a2\u0001\u0000\u0000\u0000\u01a2\u01a4\u0001\u0000"+
		"\u0000\u0000\u01a3\u01a5\u00032\u0019\u0000\u01a4\u01a3\u0001\u0000\u0000"+
		"\u0000\u01a4\u01a5\u0001\u0000\u0000\u0000\u01a5\u01a7\u0001\u0000\u0000"+
		"\u0000\u01a6\u01a8\u0005\u0006\u0000\u0000\u01a7\u01a6\u0001\u0000\u0000"+
		"\u0000\u01a7\u01a8\u0001\u0000\u0000\u0000\u01a8\u01aa\u0001\u0000\u0000"+
		"\u0000\u01a9\u01ab\u00058\u0000\u0000\u01aa\u01a9\u0001\u0000\u0000\u0000"+
		"\u01aa\u01ab\u0001\u0000\u0000\u0000\u01ab\u01ad\u0001\u0000\u0000\u0000"+
		"\u01ac\u01ae\u0005\u001e\u0000\u0000\u01ad\u01ac\u0001\u0000\u0000\u0000"+
		"\u01ad\u01ae\u0001\u0000\u0000\u0000\u01ae\u01af\u0001\u0000\u0000\u0000"+
		"\u01af\u0227\u00051\u0000\u0000\u01b0\u0227\u0003\u0014\n\u0000\u01b1"+
		"\u01b2\u0005\n\u0000\u0000\u01b2\u01b3\u00051\u0000\u0000\u01b3\u01b4"+
		"\u00057\u0000\u0000\u01b4\u01b5\u0003\u001e\u000f\u0000\u01b5\u01b6\u0005"+
		"8\u0000\u0000\u01b6\u0227\u0001\u0000\u0000\u0000\u01b7\u01b8\u00051\u0000"+
		"\u0000\u01b8\u01b9\u00057\u0000\u0000\u01b9\u01ba\u0003\u001e\u000f\u0000"+
		"\u01ba\u01bb\u00056\u0000\u0000\u01bb\u01bc\u0003&\u0013\u0000\u01bc\u01bd"+
		"\u00058\u0000\u0000\u01bd\u0227\u0001\u0000\u0000\u0000\u01be\u01bf\u0005"+
		"\n\u0000\u0000\u01bf\u01c0\u00051\u0000\u0000\u01c0\u01c1\u00056\u0000"+
		"\u0000\u01c1\u01c2\u0003\u0080@\u0000\u01c2\u01c3\u0005\u0006\u0000\u0000"+
		"\u01c3\u01c4\u00051\u0000\u0000\u01c4\u01c5\u0005\u001b\u0000\u0000\u01c5"+
		"\u01c6\u00053\u0000\u0000\u01c6\u01c7\u0005\u001c\u0000\u0000\u01c7\u01c8"+
		"\u0005\u0006\u0000\u0000\u01c8\u01c9\u00051\u0000\u0000\u01c9\u01ca\u0005"+
		"\u001b\u0000\u0000\u01ca\u01cb\u00051\u0000\u0000\u01cb\u01cc\u00056\u0000"+
		"\u0000\u01cc\u01cd\u0005\b\u0000\u0000\u01cd\u01ce\u00051\u0000\u0000"+
		"\u01ce\u01cf\u0005\u0006\u0000\u0000\u01cf\u01d0\u00051\u0000\u0000\u01d0"+
		"\u01d4\u0005\u001b\u0000\u0000\u01d1\u01d3\u0005\u001c\u0000\u0000\u01d2"+
		"\u01d1\u0001\u0000\u0000\u0000\u01d3\u01d6\u0001\u0000\u0000\u0000\u01d4"+
		"\u01d2\u0001\u0000\u0000\u0000\u01d4\u01d5\u0001\u0000\u0000\u0000\u01d5"+
		"\u01d7\u0001\u0000\u0000\u0000\u01d6\u01d4\u0001\u0000\u0000\u0000\u01d7"+
		"\u01d8\u00058\u0000\u0000\u01d8\u0227\u0001\u0000\u0000\u0000\u01d9\u01da"+
		"\u0005\n\u0000\u0000\u01da\u01db\u00051\u0000\u0000\u01db\u01dc\u0005"+
		"6\u0000\u0000\u01dc\u01dd\u0003\u0080@\u0000\u01dd\u01de\u0005\u0006\u0000"+
		"\u0000\u01de\u01df\u00051\u0000\u0000\u01df\u01e0\u0005\u0006\u0000\u0000"+
		"\u01e0\u01e1\u00051\u0000\u0000\u01e1\u01e3\u0005*\u0000\u0000\u01e2\u01e4"+
		"\u00054\u0000\u0000\u01e3\u01e2\u0001\u0000\u0000\u0000\u01e3\u01e4\u0001"+
		"\u0000\u0000\u0000\u01e4\u01e5\u0001\u0000\u0000\u0000\u01e5\u01e6\u0005"+
		"8\u0000\u0000\u01e6\u0227\u0001\u0000\u0000\u0000\u01e7\u01e8\u0005\n"+
		"\u0000\u0000\u01e8\u01e9\u00051\u0000\u0000\u01e9\u0227\u00058\u0000\u0000"+
		"\u01ea\u0227\u0005\n\u0000\u0000\u01eb\u01ed\u00051\u0000\u0000\u01ec"+
		"\u01eb\u0001\u0000\u0000\u0000\u01ec\u01ed\u0001\u0000\u0000\u0000\u01ed"+
		"\u01ee\u0001\u0000\u0000\u0000\u01ee\u01ef\u0005\u001b\u0000\u0000\u01ef"+
		"\u01f0\u0005;\u0000\u0000\u01f0\u01f1\u00032\u0019\u0000\u01f1\u01f2\u0005"+
		"\u0006\u0000\u0000\u01f2\u01f3\u00051\u0000\u0000\u01f3\u01f4\u0005;\u0000"+
		"\u0000\u01f4\u01f5\u00032\u0019\u0000\u01f5\u01f6\u0005\u0006\u0000\u0000"+
		"\u01f6\u01f7\u00051\u0000\u0000\u01f7\u01f8\u0005;\u0000\u0000\u01f8\u01f9"+
		"\u00032\u0019\u0000\u01f9\u01fb\u0005\u001c\u0000\u0000\u01fa\u01fc\u0005"+
		"%\u0000\u0000\u01fb\u01fa\u0001\u0000\u0000\u0000\u01fb\u01fc\u0001\u0000"+
		"\u0000\u0000\u01fc\u0227\u0001\u0000\u0000\u0000\u01fd\u01fe\u00051\u0000"+
		"\u0000\u01fe\u01ff\u00057\u0000\u0000\u01ff\u0200\u0003\u001e\u000f\u0000"+
		"\u0200\u0201\u00059\u0000\u0000\u0201\u0202\u0005\u001e\u0000\u0000\u0202"+
		"\u0203\u00058\u0000\u0000\u0203\u0227\u0001\u0000\u0000\u0000\u0204\u0205"+
		"\u00051\u0000\u0000\u0205\u0227\u00058\u0000\u0000\u0206\u0207\u00051"+
		"\u0000\u0000\u0207\u0227\u00057\u0000\u0000\u0208\u0227\u0005\u0006\u0000"+
		"\u0000\u0209\u020b\u00051\u0000\u0000\u020a\u020c\u0005 \u0000\u0000\u020b"+
		"\u020a\u0001\u0000\u0000\u0000\u020b\u020c\u0001\u0000\u0000\u0000\u020c"+
		"\u0227\u0001\u0000\u0000\u0000\u020d\u0227\u0005\u001e\u0000\u0000\u020e"+
		"\u0227\u0005\u001c\u0000\u0000\u020f\u0210\u00051\u0000\u0000\u0210\u0211"+
		"\u0005\u0006\u0000\u0000\u0211\u0212\u00051\u0000\u0000\u0212\u0213\u0005"+
		"6\u0000\u0000\u0213\u0214\u00032\u0019\u0000\u0214\u0215\u0005\u0006\u0000"+
		"\u0000\u0215\u0216\u00051\u0000\u0000\u0216\u0218\u00058\u0000\u0000\u0217"+
		"\u0219\u0005\u001e\u0000\u0000\u0218\u0217\u0001\u0000\u0000\u0000\u0218"+
		"\u0219\u0001\u0000\u0000\u0000\u0219\u0227\u0001\u0000\u0000\u0000\u021a"+
		"\u021b\u00051\u0000\u0000\u021b\u021c\u00057\u0000\u0000\u021c\u0227\u0005"+
		"1\u0000\u0000\u021d\u0227\u00032\u0019\u0000\u021e\u0220\u00032\u0019"+
		"\u0000\u021f\u0221\u0005\u001e\u0000\u0000\u0220\u021f\u0001\u0000\u0000"+
		"\u0000\u0220\u0221\u0001\u0000\u0000\u0000\u0221\u0227\u0001\u0000\u0000"+
		"\u0000\u0222\u0223\u0005\u001b\u0000\u0000\u0223\u0224\u00053\u0000\u0000"+
		"\u0224\u0227\u0005\u001c\u0000\u0000\u0225\u0227\u00058\u0000\u0000\u0226"+
		"\u010c\u0001\u0000\u0000\u0000\u0226\u0114\u0001\u0000\u0000\u0000\u0226"+
		"\u0115\u0001\u0000\u0000\u0000\u0226\u0116\u0001\u0000\u0000\u0000\u0226"+
		"\u0117\u0001\u0000\u0000\u0000\u0226\u012d\u0001\u0000\u0000\u0000\u0226"+
		"\u0137\u0001\u0000\u0000\u0000\u0226\u014f\u0001\u0000\u0000\u0000\u0226"+
		"\u016f\u0001\u0000\u0000\u0000\u0226\u0197\u0001\u0000\u0000\u0000\u0226"+
		"\u0198\u0001\u0000\u0000\u0000\u0226\u01b0\u0001\u0000\u0000\u0000\u0226"+
		"\u01b1\u0001\u0000\u0000\u0000\u0226\u01b7\u0001\u0000\u0000\u0000\u0226"+
		"\u01be\u0001\u0000\u0000\u0000\u0226\u01d9\u0001\u0000\u0000\u0000\u0226"+
		"\u01e7\u0001\u0000\u0000\u0000\u0226\u01ea\u0001\u0000\u0000\u0000\u0226"+
		"\u01ec\u0001\u0000\u0000\u0000\u0226\u01fd\u0001\u0000\u0000\u0000\u0226"+
		"\u0204\u0001\u0000\u0000\u0000\u0226\u0206\u0001\u0000\u0000\u0000\u0226"+
		"\u0208\u0001\u0000\u0000\u0000\u0226\u0209\u0001\u0000\u0000\u0000\u0226"+
		"\u020d\u0001\u0000\u0000\u0000\u0226\u020e\u0001\u0000\u0000\u0000\u0226"+
		"\u020f\u0001\u0000\u0000\u0000\u0226\u021a\u0001\u0000\u0000\u0000\u0226"+
		"\u021d\u0001\u0000\u0000\u0000\u0226\u021e\u0001\u0000\u0000\u0000\u0226"+
		"\u0222\u0001\u0000\u0000\u0000\u0226\u0225\u0001\u0000\u0000\u0000\u0227"+
		"\u000f\u0001\u0000\u0000\u0000\u0228\u0229\u0003.\u0017\u0000\u0229\u022a"+
		"\u00059\u0000\u0000\u022a\u022b\u0003.\u0017\u0000\u022b\u022c\u0003\u0080"+
		"@\u0000\u022c\u022d\u00059\u0000\u0000\u022d\u022e\u0003.\u0017\u0000"+
		"\u022e\u022f\u0003\u0080@\u0000\u022f\u0230\u00059\u0000\u0000\u0230\u0231"+
		"\u0003.\u0017\u0000\u0231\u0232\u00059\u0000\u0000\u0232\u0233\u0005\u001e"+
		"\u0000\u0000\u0233\u0011\u0001\u0000\u0000\u0000\u0234\u0235\u00051\u0000"+
		"\u0000\u0235\u0239\u0005\u001d\u0000\u0000\u0236\u0238\u0003\u000e\u0007"+
		"\u0000\u0237\u0236\u0001\u0000\u0000\u0000\u0238\u023b\u0001\u0000\u0000"+
		"\u0000\u0239\u0237\u0001\u0000\u0000\u0000\u0239\u023a\u0001\u0000\u0000"+
		"\u0000\u023a\u023c\u0001\u0000\u0000\u0000\u023b\u0239\u0001\u0000\u0000"+
		"\u0000\u023c\u0240\u0003\u0002\u0001\u0000\u023d\u023f\u0003\u000e\u0007"+
		"\u0000\u023e\u023d\u0001\u0000\u0000\u0000\u023f\u0242\u0001\u0000\u0000"+
		"\u0000\u0240\u023e\u0001\u0000\u0000\u0000\u0240\u0241\u0001\u0000\u0000"+
		"\u0000\u0241\u0243\u0001\u0000\u0000\u0000\u0242\u0240\u0001\u0000\u0000"+
		"\u0000\u0243\u0244\u0005\u001e\u0000\u0000\u0244\u0013\u0001\u0000\u0000"+
		"\u0000\u0245\u0246\u00051\u0000\u0000\u0246\u0247\u0005\u001b\u0000\u0000"+
		"\u0247\u0248\u00051\u0000\u0000\u0248\u024a\u0005\u001c\u0000\u0000\u0249"+
		"\u024b\u0005\u001d\u0000\u0000\u024a\u0249\u0001\u0000\u0000\u0000\u024a"+
		"\u024b\u0001\u0000\u0000\u0000\u024b\u024d\u0001\u0000\u0000\u0000\u024c"+
		"\u024e\u0003D\"\u0000\u024d\u024c\u0001\u0000\u0000\u0000\u024d\u024e"+
		"\u0001\u0000\u0000\u0000\u024e\u0252\u0001\u0000\u0000\u0000\u024f\u0251"+
		"\u0003\u000e\u0007\u0000\u0250\u024f\u0001\u0000\u0000\u0000\u0251\u0254"+
		"\u0001\u0000\u0000\u0000\u0252\u0250\u0001\u0000\u0000\u0000\u0252\u0253"+
		"\u0001\u0000\u0000\u0000\u0253\u0255\u0001\u0000\u0000\u0000\u0254\u0252"+
		"\u0001\u0000\u0000\u0000\u0255\u0276\u0005\u001e\u0000\u0000\u0256\u0257"+
		"\u00051\u0000\u0000\u0257\u0259\u0005\u001b\u0000\u0000\u0258\u0256\u0001"+
		"\u0000\u0000\u0000\u0258\u0259\u0001\u0000\u0000\u0000\u0259\u025a\u0001"+
		"\u0000\u0000\u0000\u025a\u025b\u00051\u0000\u0000\u025b\u025c\u0005\u001b"+
		"\u0000\u0000\u025c\u025d\u00053\u0000\u0000\u025d\u025e\u0005\u001c\u0000"+
		"\u0000\u025e\u0276\u0003D\"\u0000\u025f\u0260\u00051\u0000\u0000\u0260"+
		"\u0261\u0005\u001b\u0000\u0000\u0261\u0262\u0003\u001a\r\u0000\u0262\u0263"+
		"\u0003\u0080@\u0000\u0263\u0267\u0005;\u0000\u0000\u0264\u0266\u00056"+
		"\u0000\u0000\u0265\u0264\u0001\u0000\u0000\u0000\u0266\u0269\u0001\u0000"+
		"\u0000\u0000\u0267\u0265\u0001\u0000\u0000\u0000\u0267\u0268\u0001\u0000"+
		"\u0000\u0000\u0268\u026a\u0001\u0000\u0000\u0000\u0269\u0267\u0001\u0000"+
		"\u0000\u0000\u026a\u026b\u0005)\u0000\u0000\u026b\u026c\u0005\u001c\u0000"+
		"\u0000\u026c\u0270\u0005\u001d\u0000\u0000\u026d\u026f\u0003\u000e\u0007"+
		"\u0000\u026e\u026d\u0001\u0000\u0000\u0000\u026f\u0272\u0001\u0000\u0000"+
		"\u0000\u0270\u026e\u0001\u0000\u0000\u0000\u0270\u0271\u0001\u0000\u0000"+
		"\u0000\u0271\u0273\u0001\u0000\u0000\u0000\u0272\u0270\u0001\u0000\u0000"+
		"\u0000\u0273\u0274\u0005\u001e\u0000\u0000\u0274\u0276\u0001\u0000\u0000"+
		"\u0000\u0275\u0245\u0001\u0000\u0000\u0000\u0275\u0258\u0001\u0000\u0000"+
		"\u0000\u0275\u025f\u0001\u0000\u0000\u0000\u0276\u0015\u0001\u0000\u0000"+
		"\u0000\u0277\u0279\u0005\u001d\u0000\u0000\u0278\u027a\u0005\n\u0000\u0000"+
		"\u0279\u0278\u0001\u0000\u0000\u0000\u0279\u027a\u0001\u0000\u0000\u0000"+
		"\u027a\u027b\u0001\u0000\u0000\u0000\u027b\u027c\u00051\u0000\u0000\u027c"+
		"\u027e\u00056\u0000\u0000\u027d\u027f\u0003&\u0013\u0000\u027e\u027d\u0001"+
		"\u0000\u0000\u0000\u027e\u027f\u0001\u0000\u0000\u0000\u027f\u0281\u0001"+
		"\u0000\u0000\u0000\u0280\u0282\u00032\u0019\u0000\u0281\u0280\u0001\u0000"+
		"\u0000\u0000\u0281\u0282\u0001\u0000\u0000\u0000\u0282\u0284\u0001\u0000"+
		"\u0000\u0000\u0283\u0285\u0005\u0006\u0000\u0000\u0284\u0283\u0001\u0000"+
		"\u0000\u0000\u0284\u0285\u0001\u0000\u0000\u0000\u0285\u0287\u0001\u0000"+
		"\u0000\u0000\u0286\u0288\u00058\u0000\u0000\u0287\u0286\u0001\u0000\u0000"+
		"\u0000\u0287\u0288\u0001\u0000\u0000\u0000\u0288\u028a\u0001\u0000\u0000"+
		"\u0000\u0289\u028b\u0005\u001e\u0000\u0000\u028a\u0289\u0001\u0000\u0000"+
		"\u0000\u028a\u028b\u0001\u0000\u0000\u0000\u028b\u028c\u0001\u0000\u0000"+
		"\u0000\u028c\u028d\u00051\u0000\u0000\u028d\u028e\u0005\u001b\u0000\u0000"+
		"\u028e\u028f\u0005\u0012\u0000\u0000\u028f\u0290\u00056\u0000\u0000\u0290"+
		"\u0291\u0005\b\u0000\u0000\u0291\u0292\u0005\u0012\u0000\u0000\u0292\u0293"+
		"\u0005\u0006\u0000\u0000\u0293\u0295\u00051\u0000\u0000\u0294\u0296\u0005"+
		";\u0000\u0000\u0295\u0294\u0001\u0000\u0000\u0000\u0295\u0296\u0001\u0000"+
		"\u0000\u0000\u0296\u029a\u0001\u0000\u0000\u0000\u0297\u0299\u00056\u0000"+
		"\u0000\u0298\u0297\u0001\u0000\u0000\u0000\u0299\u029c\u0001\u0000\u0000"+
		"\u0000\u029a\u0298\u0001\u0000\u0000\u0000\u029a\u029b\u0001\u0000\u0000"+
		"\u0000\u029b\u029e\u0001\u0000\u0000\u0000\u029c\u029a\u0001\u0000\u0000"+
		"\u0000\u029d\u029f\u00051\u0000\u0000\u029e\u029d\u0001\u0000\u0000\u0000"+
		"\u029e\u029f\u0001\u0000\u0000\u0000\u029f\u02a1\u0001\u0000\u0000\u0000"+
		"\u02a0\u02a2\u00032\u0019\u0000\u02a1\u02a0\u0001\u0000\u0000\u0000\u02a1"+
		"\u02a2\u0001\u0000\u0000\u0000\u02a2\u02a3\u0001\u0000\u0000\u0000\u02a3"+
		"\u02a4\u0005\u001c\u0000\u0000\u02a4\u02a5\u00058\u0000\u0000\u02a5\u0017"+
		"\u0001\u0000\u0000\u0000\u02a6\u02a7\u00051\u0000\u0000\u02a7\u02a8\u0005"+
		"\u001b\u0000\u0000\u02a8\u02a9\u00051\u0000\u0000\u02a9\u02aa\u0005\u001c"+
		"\u0000\u0000\u02aa\u02ab\u0003\u0014\n\u0000\u02ab\u0019\u0001\u0000\u0000"+
		"\u0000\u02ac\u02bc\u0003\u001c\u000e\u0000\u02ad\u02bc\u0005<\u0000\u0000"+
		"\u02ae\u02bc\u0005=\u0000\u0000\u02af\u02bc\u0005>\u0000\u0000\u02b0\u02bc"+
		"\u0005?\u0000\u0000\u02b1\u02bc\u00051\u0000\u0000\u02b2\u02b4\u00053"+
		"\u0000\u0000\u02b3\u02b2\u0001\u0000\u0000\u0000\u02b4\u02b7\u0001\u0000"+
		"\u0000\u0000\u02b5\u02b3\u0001\u0000\u0000\u0000\u02b5\u02b6\u0001\u0000"+
		"\u0000\u0000\u02b6\u02bc\u0001\u0000\u0000\u0000\u02b7\u02b5\u0001\u0000"+
		"\u0000\u0000\u02b8\u02b9\u00051\u0000\u0000\u02b9\u02ba\u0005\u001f\u0000"+
		"\u0000\u02ba\u02bc\u0005 \u0000\u0000\u02bb\u02ac\u0001\u0000\u0000\u0000"+
		"\u02bb\u02ad\u0001\u0000\u0000\u0000\u02bb\u02ae\u0001\u0000\u0000\u0000"+
		"\u02bb\u02af\u0001\u0000\u0000\u0000\u02bb\u02b0\u0001\u0000\u0000\u0000"+
		"\u02bb\u02b1\u0001\u0000\u0000\u0000\u02bb\u02b5\u0001\u0000\u0000\u0000"+
		"\u02bb\u02b8\u0001\u0000\u0000\u0000\u02bc\u001b\u0001\u0000\u0000\u0000"+
		"\u02bd\u02c0\u00053\u0000\u0000\u02be\u02bf\u0005@\u0000\u0000\u02bf\u02c1"+
		"\u00053\u0000\u0000\u02c0\u02be\u0001\u0000\u0000\u0000\u02c1\u02c2\u0001"+
		"\u0000\u0000\u0000\u02c2\u02c0\u0001\u0000\u0000\u0000\u02c2\u02c3\u0001"+
		"\u0000\u0000\u0000\u02c3\u001d\u0001\u0000\u0000\u0000\u02c4\u02c7\u0003"+
		"\u001a\r\u0000\u02c5\u02c7\u00053\u0000\u0000\u02c6\u02c4\u0001\u0000"+
		"\u0000\u0000\u02c6\u02c5\u0001\u0000\u0000\u0000\u02c7\u02cf\u0001\u0000"+
		"\u0000\u0000\u02c8\u02cb\u0005@\u0000\u0000\u02c9\u02cc\u0003\u001a\r"+
		"\u0000\u02ca\u02cc\u00053\u0000\u0000\u02cb\u02c9\u0001\u0000\u0000\u0000"+
		"\u02cb\u02ca\u0001\u0000\u0000\u0000\u02cc\u02ce\u0001\u0000\u0000\u0000"+
		"\u02cd\u02c8\u0001\u0000\u0000\u0000\u02ce\u02d1\u0001\u0000\u0000\u0000"+
		"\u02cf\u02cd\u0001\u0000\u0000\u0000\u02cf\u02d0\u0001\u0000\u0000\u0000"+
		"\u02d0\u001f\u0001\u0000\u0000\u0000\u02d1\u02cf\u0001\u0000\u0000\u0000"+
		"\u02d2\u02d3\u0005\u000e\u0000\u0000\u02d3\u02d4\u00051\u0000\u0000\u02d4"+
		"\u02db\u0005\u001d\u0000\u0000\u02d5\u02da\u0003\"\u0011\u0000\u02d6\u02da"+
		"\u0003$\u0012\u0000\u02d7\u02da\u0003(\u0014\u0000\u02d8\u02da\u0003*"+
		"\u0015\u0000\u02d9\u02d5\u0001\u0000\u0000\u0000\u02d9\u02d6\u0001\u0000"+
		"\u0000\u0000\u02d9\u02d7\u0001\u0000\u0000\u0000\u02d9\u02d8\u0001\u0000"+
		"\u0000\u0000\u02da\u02dd\u0001\u0000\u0000\u0000\u02db\u02d9\u0001\u0000"+
		"\u0000\u0000\u02db\u02dc\u0001\u0000\u0000\u0000\u02dc\u02de\u0001\u0000"+
		"\u0000\u0000\u02dd\u02db\u0001\u0000\u0000\u0000\u02de\u02e6\u0005\u001e"+
		"\u0000\u0000\u02df\u02e1\u0003\u000e\u0007\u0000\u02e0\u02df\u0001\u0000"+
		"\u0000\u0000\u02e1\u02e4\u0001\u0000\u0000\u0000\u02e2\u02e0\u0001\u0000"+
		"\u0000\u0000\u02e2\u02e3\u0001\u0000\u0000\u0000\u02e3\u02e6\u0001\u0000"+
		"\u0000\u0000\u02e4\u02e2\u0001\u0000\u0000\u0000\u02e5\u02d2\u0001\u0000"+
		"\u0000\u0000\u02e5\u02e2\u0001\u0000\u0000\u0000\u02e6!\u0001\u0000\u0000"+
		"\u0000\u02e7\u030e\u00051\u0000\u0000\u02e8\u02e9\u0005\u001b\u0000\u0000"+
		"\u02e9\u02eb\u0003<\u001e\u0000\u02ea\u02ec\u0005\u001b\u0000\u0000\u02eb"+
		"\u02ea\u0001\u0000\u0000\u0000\u02eb\u02ec\u0001\u0000\u0000\u0000\u02ec"+
		"\u02ee\u0001\u0000\u0000\u0000\u02ed\u02ef\u0005\u001c\u0000\u0000\u02ee"+
		"\u02ed\u0001\u0000\u0000\u0000\u02ee\u02ef\u0001\u0000\u0000\u0000\u02ef"+
		"\u02f1\u0001\u0000\u0000\u0000\u02f0\u02f2\u0005\u001c\u0000\u0000\u02f1"+
		"\u02f0\u0001\u0000\u0000\u0000\u02f1\u02f2\u0001\u0000\u0000\u0000\u02f2"+
		"\u02f6\u0001\u0000\u0000\u0000\u02f3\u02f5\u0005@\u0000\u0000\u02f4\u02f3"+
		"\u0001\u0000\u0000\u0000\u02f5\u02f8\u0001\u0000\u0000\u0000\u02f6\u02f4"+
		"\u0001\u0000\u0000\u0000\u02f6\u02f7\u0001\u0000\u0000\u0000\u02f7\u02f9"+
		"\u0001\u0000\u0000\u0000\u02f8\u02f6\u0001\u0000\u0000\u0000\u02f9\u02fb"+
		"\u0003&\u0013\u0000\u02fa\u02fc\u0005\u001c\u0000\u0000\u02fb\u02fa\u0001"+
		"\u0000\u0000\u0000\u02fb\u02fc\u0001\u0000\u0000\u0000\u02fc\u02fe\u0001"+
		"\u0000\u0000\u0000\u02fd\u02ff\u00032\u0019\u0000\u02fe\u02fd\u0001\u0000"+
		"\u0000\u0000\u02fe\u02ff\u0001\u0000\u0000\u0000\u02ff\u0303\u0001\u0000"+
		"\u0000\u0000\u0300\u0302\u0005@\u0000\u0000\u0301\u0300\u0001\u0000\u0000"+
		"\u0000\u0302\u0305\u0001\u0000\u0000\u0000\u0303\u0301\u0001\u0000\u0000"+
		"\u0000\u0303\u0304\u0001\u0000\u0000\u0000\u0304\u0306\u0001\u0000\u0000"+
		"\u0000\u0305\u0303\u0001\u0000\u0000\u0000\u0306\u0308\u0003&\u0013\u0000"+
		"\u0307\u0309\u0005\u001c\u0000\u0000\u0308\u0307\u0001\u0000\u0000\u0000"+
		"\u0308\u0309\u0001\u0000\u0000\u0000\u0309\u030f\u0001\u0000\u0000\u0000"+
		"\u030a\u030b\u00057\u0000\u0000\u030b\u030f\u0003\u001a\r\u0000\u030c"+
		"\u030d\u00056\u0000\u0000\u030d\u030f\u0003&\u0013\u0000\u030e\u02e8\u0001"+
		"\u0000\u0000\u0000\u030e\u030a\u0001\u0000\u0000\u0000\u030e\u030c\u0001"+
		"\u0000\u0000\u0000\u030f\u031a\u0001\u0000\u0000\u0000\u0310\u0314\u0005"+
		"\u001e\u0000\u0000\u0311\u0312\u00056\u0000\u0000\u0312\u0315\u0003&\u0013"+
		"\u0000\u0313\u0315\u0005Q\u0000\u0000\u0314\u0311\u0001\u0000\u0000\u0000"+
		"\u0314\u0313\u0001\u0000\u0000\u0000\u0314\u0315\u0001\u0000\u0000\u0000"+
		"\u0315\u0317\u0001\u0000\u0000\u0000\u0316\u0318\u00058\u0000\u0000\u0317"+
		"\u0316\u0001\u0000\u0000\u0000\u0317\u0318\u0001\u0000\u0000\u0000\u0318"+
		"\u031a\u0001\u0000\u0000\u0000\u0319\u02e7\u0001\u0000\u0000\u0000\u0319"+
		"\u0310\u0001\u0000\u0000\u0000\u031a#\u0001\u0000\u0000\u0000\u031b\u031c"+
		"\u00051\u0000\u0000\u031c\u031d\u0005\u001b\u0000\u0000\u031d\u031e\u0003"+
		"<\u001e\u0000\u031e\u031f\u0005\u001b\u0000\u0000\u031f\u0320\u00053\u0000"+
		"\u0000\u0320\u0321\u0005\u001c\u0000\u0000\u0321\u0322\u0005\u001c\u0000"+
		"\u0000\u0322\u0323\u0005\u001d\u0000\u0000\u0323\u0324\u00032\u0019\u0000"+
		"\u0324\u0325\u0003\u000e\u0007\u0000\u0325\u0326\u00032\u0019\u0000\u0326"+
		"\u0327\u0005\u001e\u0000\u0000\u0327%\u0001\u0000\u0000\u0000\u0328\u0329"+
		"\u0006\u0013\uffff\uffff\u0000\u0329\u0337\u00053\u0000\u0000\u032a\u0337"+
		"\u00054\u0000\u0000\u032b\u0337\u0003(\u0014\u0000\u032c\u0337\u0003*"+
		"\u0015\u0000\u032d\u0337\u00038\u001c\u0000\u032e\u0337\u0005)\u0000\u0000"+
		"\u032f\u0331\u00051\u0000\u0000\u0330\u0332\u0005\u0006\u0000\u0000\u0331"+
		"\u0330\u0001\u0000\u0000\u0000\u0331\u0332\u0001\u0000\u0000\u0000\u0332"+
		"\u0334\u0001\u0000\u0000\u0000\u0333\u0335\u00051\u0000\u0000\u0334\u0333"+
		"\u0001\u0000\u0000\u0000\u0334\u0335\u0001\u0000\u0000\u0000\u0335\u0337"+
		"\u0001\u0000\u0000\u0000\u0336\u0328\u0001\u0000\u0000\u0000\u0336\u032a"+
		"\u0001\u0000\u0000\u0000\u0336\u032b\u0001\u0000\u0000\u0000\u0336\u032c"+
		"\u0001\u0000\u0000\u0000\u0336\u032d\u0001\u0000\u0000\u0000\u0336\u032e"+
		"\u0001\u0000\u0000\u0000\u0336\u032f\u0001\u0000\u0000\u0000\u0337\u033d"+
		"\u0001\u0000\u0000\u0000\u0338\u0339\n\u0001\u0000\u0000\u0339\u033a\u0005"+
		"R\u0000\u0000\u033a\u033c\u0003\u001a\r\u0000\u033b\u0338\u0001\u0000"+
		"\u0000\u0000\u033c\u033f\u0001\u0000\u0000\u0000\u033d\u033b\u0001\u0000"+
		"\u0000\u0000\u033d\u033e\u0001\u0000\u0000\u0000\u033e\'\u0001\u0000\u0000"+
		"\u0000\u033f\u033d\u0001\u0000\u0000\u0000\u0340\u0349\u0005\u001f\u0000"+
		"\u0000\u0341\u0346\u0003~?\u0000\u0342\u0343\u00059\u0000\u0000\u0343"+
		"\u0345\u0003~?\u0000\u0344\u0342\u0001\u0000\u0000\u0000\u0345\u0348\u0001"+
		"\u0000\u0000\u0000\u0346\u0344\u0001\u0000\u0000\u0000\u0346\u0347\u0001"+
		"\u0000\u0000\u0000\u0347\u034a\u0001\u0000\u0000\u0000\u0348\u0346\u0001"+
		"\u0000\u0000\u0000\u0349\u0341\u0001\u0000\u0000\u0000\u0349\u034a\u0001"+
		"\u0000\u0000\u0000\u034a\u034b\u0001\u0000\u0000\u0000\u034b\u0359\u0005"+
		" \u0000\u0000\u034c\u0355\u0005\u001f\u0000\u0000\u034d\u0352\u0003&\u0013"+
		"\u0000\u034e\u034f\u00059\u0000\u0000\u034f\u0351\u0003&\u0013\u0000\u0350"+
		"\u034e\u0001\u0000\u0000\u0000\u0351\u0354\u0001\u0000\u0000\u0000\u0352"+
		"\u0350\u0001\u0000\u0000\u0000\u0352\u0353\u0001\u0000\u0000\u0000\u0353"+
		"\u0356\u0001\u0000\u0000\u0000\u0354\u0352\u0001\u0000\u0000\u0000\u0355"+
		"\u034d\u0001\u0000\u0000\u0000\u0355\u0356\u0001\u0000\u0000\u0000\u0356"+
		"\u0357\u0001\u0000\u0000\u0000\u0357\u0359\u0005 \u0000\u0000\u0358\u0340"+
		"\u0001\u0000\u0000\u0000\u0358\u034c\u0001\u0000\u0000\u0000\u0359)\u0001"+
		"\u0000\u0000\u0000\u035a\u035d\u0005\u001d\u0000\u0000\u035b\u035e\u0003"+
		".\u0017\u0000\u035c\u035e\u00032\u0019\u0000\u035d\u035b\u0001\u0000\u0000"+
		"\u0000\u035d\u035c\u0001\u0000\u0000\u0000\u035e\u0366\u0001\u0000\u0000"+
		"\u0000\u035f\u0362\u00059\u0000\u0000\u0360\u0363\u0003.\u0017\u0000\u0361"+
		"\u0363\u00032\u0019\u0000\u0362\u0360\u0001\u0000\u0000\u0000\u0362\u0361"+
		"\u0001\u0000\u0000\u0000\u0363\u0365\u0001\u0000\u0000\u0000\u0364\u035f"+
		"\u0001\u0000\u0000\u0000\u0365\u0368\u0001\u0000\u0000\u0000\u0366\u0364"+
		"\u0001\u0000\u0000\u0000\u0366\u0367\u0001\u0000\u0000\u0000\u0367\u0369"+
		"\u0001\u0000\u0000\u0000\u0368\u0366\u0001\u0000\u0000\u0000\u0369\u036a"+
		"\u0005\u001e\u0000\u0000\u036a\u038c\u0001\u0000\u0000\u0000\u036b\u038c"+
		"\u0003.\u0017\u0000\u036c\u0374\u0005\u001d\u0000\u0000\u036d\u0375\u0003"+
		".\u0017\u0000\u036e\u0370\u00032\u0019\u0000\u036f\u036e\u0001\u0000\u0000"+
		"\u0000\u0370\u0373\u0001\u0000\u0000\u0000\u0371\u036f\u0001\u0000\u0000"+
		"\u0000\u0371\u0372\u0001\u0000\u0000\u0000\u0372\u0375\u0001\u0000\u0000"+
		"\u0000\u0373\u0371\u0001\u0000\u0000\u0000\u0374\u036d\u0001\u0000\u0000"+
		"\u0000\u0374\u0371\u0001\u0000\u0000\u0000\u0375\u037d\u0001\u0000\u0000"+
		"\u0000\u0376\u0379\u00059\u0000\u0000\u0377\u037a\u0003.\u0017\u0000\u0378"+
		"\u037a\u00032\u0019\u0000\u0379\u0377\u0001\u0000\u0000\u0000\u0379\u0378"+
		"\u0001\u0000\u0000\u0000\u037a\u037c\u0001\u0000\u0000\u0000\u037b\u0376"+
		"\u0001\u0000\u0000\u0000\u037c\u037f\u0001\u0000\u0000\u0000\u037d\u037b"+
		"\u0001\u0000\u0000\u0000\u037d\u037e\u0001\u0000\u0000\u0000\u037e\u0381"+
		"\u0001\u0000\u0000\u0000\u037f\u037d\u0001\u0000\u0000\u0000\u0380\u0382"+
		"\u00050\u0000\u0000\u0381\u0380\u0001\u0000\u0000\u0000\u0381\u0382\u0001"+
		"\u0000\u0000\u0000\u0382\u0386\u0001\u0000\u0000\u0000\u0383\u0385\u0003"+
		"&\u0013\u0000\u0384\u0383\u0001\u0000\u0000\u0000\u0385\u0388\u0001\u0000"+
		"\u0000\u0000\u0386\u0384\u0001\u0000\u0000\u0000\u0386\u0387\u0001\u0000"+
		"\u0000\u0000\u0387\u0389\u0001\u0000\u0000\u0000\u0388\u0386\u0001\u0000"+
		"\u0000\u0000\u0389\u038c\u0005\u001e\u0000\u0000\u038a\u038c\u0005\u001d"+
		"\u0000\u0000\u038b\u035a\u0001\u0000\u0000\u0000\u038b\u036b\u0001\u0000"+
		"\u0000\u0000\u038b\u036c\u0001\u0000\u0000\u0000\u038b\u038a\u0001\u0000"+
		"\u0000\u0000\u038c+\u0001\u0000\u0000\u0000\u038d\u038e\u00051\u0000\u0000"+
		"\u038e\u038f\u0005\u001b\u0000\u0000\u038f\u0390\u00051\u0000\u0000\u0390"+
		"\u0391\u0005S\u0000\u0000\u0391-\u0001\u0000\u0000\u0000\u0392\u0393\u0005"+
		"1\u0000\u0000\u0393\u0394\u00057\u0000\u0000\u0394\u0395\u00051\u0000"+
		"\u0000\u0395\u0396\u0005\u0006\u0000\u0000\u0396\u03af\u00051\u0000\u0000"+
		"\u0397\u0399\u0005\u001f\u0000\u0000\u0398\u039a\u0005+\u0000\u0000\u0399"+
		"\u0398\u0001\u0000\u0000\u0000\u0399\u039a\u0001\u0000\u0000\u0000\u039a"+
		"\u039b\u0001\u0000\u0000\u0000\u039b\u039c\u00051\u0000\u0000\u039c\u039d"+
		"\u0005\u0006\u0000\u0000\u039d\u039f\u00051\u0000\u0000\u039e\u03a0\u0005"+
		" \u0000\u0000\u039f\u039e\u0001\u0000\u0000\u0000\u039f\u03a0\u0001\u0000"+
		"\u0000\u0000\u03a0\u03af\u0001\u0000\u0000\u0000\u03a1\u03a3\u0005\u001f"+
		"\u0000\u0000\u03a2\u03a4\u0005+\u0000\u0000\u03a3\u03a2\u0001\u0000\u0000"+
		"\u0000\u03a3\u03a4\u0001\u0000\u0000\u0000\u03a4\u03a6\u0001\u0000\u0000"+
		"\u0000\u03a5\u03a7\u0005 \u0000\u0000\u03a6\u03a5\u0001\u0000\u0000\u0000"+
		"\u03a6\u03a7\u0001\u0000\u0000\u0000\u03a7\u03af\u0001\u0000\u0000\u0000"+
		"\u03a8\u03a9\u00051\u0000\u0000\u03a9\u03ac\u00057\u0000\u0000\u03aa\u03ad"+
		"\u0003.\u0017\u0000\u03ab\u03ad\u0003&\u0013\u0000\u03ac\u03aa\u0001\u0000"+
		"\u0000\u0000\u03ac\u03ab\u0001\u0000\u0000\u0000\u03ac\u03ad\u0001\u0000"+
		"\u0000\u0000\u03ad\u03af\u0001\u0000\u0000\u0000\u03ae\u0392\u0001\u0000"+
		"\u0000\u0000\u03ae\u0397\u0001\u0000\u0000\u0000\u03ae\u03a1\u0001\u0000"+
		"\u0000\u0000\u03ae\u03a8\u0001\u0000\u0000\u0000\u03af/\u0001\u0000\u0000"+
		"\u0000\u03b0\u03b1\u0003\u0080@\u0000\u03b1\u03b4\u0005\u001b\u0000\u0000"+
		"\u03b2\u03b5\u00053\u0000\u0000\u03b3\u03b5\u0003&\u0013\u0000\u03b4\u03b2"+
		"\u0001\u0000\u0000\u0000\u03b4\u03b3\u0001\u0000\u0000\u0000\u03b5\u03b6"+
		"\u0001\u0000\u0000\u0000\u03b6\u03b8\u0005\u001c\u0000\u0000\u03b7\u03b9"+
		"\u00058\u0000\u0000\u03b8\u03b7\u0001\u0000\u0000\u0000\u03b8\u03b9\u0001"+
		"\u0000\u0000\u0000\u03b91\u0001\u0000\u0000\u0000\u03ba\u03bb\u0003\u0080"+
		"@\u0000\u03bb\u03bc\u00056\u0000\u0000\u03bc\u03c2\u0005\u001d\u0000\u0000"+
		"\u03bd\u03be\u0003.\u0017\u0000\u03be\u03bf\u00059\u0000\u0000\u03bf\u03c1"+
		"\u0001\u0000\u0000\u0000\u03c0\u03bd\u0001\u0000\u0000\u0000\u03c1\u03c4"+
		"\u0001\u0000\u0000\u0000\u03c2\u03c0\u0001\u0000\u0000\u0000\u03c2\u03c3"+
		"\u0001\u0000\u0000\u0000\u03c3\u03c6\u0001\u0000\u0000\u0000\u03c4\u03c2"+
		"\u0001\u0000\u0000\u0000\u03c5\u03c7\u0003.\u0017\u0000\u03c6\u03c5\u0001"+
		"\u0000\u0000\u0000\u03c6\u03c7\u0001\u0000\u0000\u0000\u03c7\u03ee\u0001"+
		"\u0000\u0000\u0000\u03c8\u03c9\u0003\u0080@\u0000\u03c9\u03ca\u00056\u0000"+
		"\u0000\u03ca\u03cb\u00051\u0000\u0000\u03cb\u03cc\u0005\u0006\u0000\u0000"+
		"\u03cc\u03cd\u00051\u0000\u0000\u03cd\u03ce\u0005\u0006\u0000\u0000\u03ce"+
		"\u03cf\u0003D\"\u0000\u03cf\u03ee\u0001\u0000\u0000\u0000\u03d0\u03d1"+
		"\u0003\u0080@\u0000\u03d1\u03d7\u00056\u0000\u0000\u03d2\u03d8\u0003\u0080"+
		"@\u0000\u03d3\u03d4\u00051\u0000\u0000\u03d4\u03d5\u0005\u0006\u0000\u0000"+
		"\u03d5\u03d8\u00051\u0000\u0000\u03d6\u03d8\u0003&\u0013\u0000\u03d7\u03d2"+
		"\u0001\u0000\u0000\u0000\u03d7\u03d3\u0001\u0000\u0000\u0000\u03d7\u03d6"+
		"\u0001\u0000\u0000\u0000\u03d7\u03d8\u0001\u0000\u0000\u0000\u03d8\u03da"+
		"\u0001\u0000\u0000\u0000\u03d9\u03db\u00058\u0000\u0000\u03da\u03d9\u0001"+
		"\u0000\u0000\u0000\u03da\u03db\u0001\u0000\u0000\u0000\u03db\u03dd\u0001"+
		"\u0000\u0000\u0000\u03dc\u03de\u00030\u0018\u0000\u03dd\u03dc\u0001\u0000"+
		"\u0000\u0000\u03dd\u03de\u0001\u0000\u0000\u0000\u03de\u03e0\u0001\u0000"+
		"\u0000\u0000\u03df\u03e1\u0003\u000e\u0007\u0000\u03e0\u03df\u0001\u0000"+
		"\u0000\u0000\u03e0\u03e1\u0001\u0000\u0000\u0000\u03e1\u03e3\u0001\u0000"+
		"\u0000\u0000\u03e2\u03e4\u00058\u0000\u0000\u03e3\u03e2\u0001\u0000\u0000"+
		"\u0000\u03e3\u03e4\u0001\u0000\u0000\u0000\u03e4\u03ee\u0001\u0000\u0000"+
		"\u0000\u03e5\u03e6\u0003\u0080@\u0000\u03e6\u03e7\u0005\u001b\u0000\u0000"+
		"\u03e7\u03e8\u0003&\u0013\u0000\u03e8\u03ea\u0005\u001c\u0000\u0000\u03e9"+
		"\u03eb\u00058\u0000\u0000\u03ea\u03e9\u0001\u0000\u0000\u0000\u03ea\u03eb"+
		"\u0001\u0000\u0000\u0000\u03eb\u03ee\u0001\u0000\u0000\u0000\u03ec\u03ee"+
		"\u0003\u0080@\u0000\u03ed\u03ba\u0001\u0000\u0000\u0000\u03ed\u03c8\u0001"+
		"\u0000\u0000\u0000\u03ed\u03d0\u0001\u0000\u0000\u0000\u03ed\u03e5\u0001"+
		"\u0000\u0000\u0000\u03ed\u03ec\u0001\u0000\u0000\u0000\u03ee3\u0001\u0000"+
		"\u0000\u0000\u03ef\u03f8\u0005\u001d\u0000\u0000\u03f0\u03f5\u00036\u001b"+
		"\u0000\u03f1\u03f2\u00059\u0000\u0000\u03f2\u03f4\u00036\u001b\u0000\u03f3"+
		"\u03f1\u0001\u0000\u0000\u0000\u03f4\u03f7\u0001\u0000\u0000\u0000\u03f5"+
		"\u03f3\u0001\u0000\u0000\u0000\u03f5\u03f6\u0001\u0000\u0000\u0000\u03f6"+
		"\u03f9\u0001\u0000\u0000\u0000\u03f7\u03f5\u0001\u0000\u0000\u0000\u03f8"+
		"\u03f0\u0001\u0000\u0000\u0000\u03f8\u03f9\u0001\u0000\u0000\u0000\u03f9"+
		"\u03fa\u0001\u0000\u0000\u0000\u03fa\u03fb\u0005\u001e\u0000\u0000\u03fb"+
		"5\u0001\u0000\u0000\u0000\u03fc\u03fd\u00051\u0000\u0000\u03fd\u03fe\u0005"+
		"7\u0000\u0000\u03fe\u0400\u0003&\u0013\u0000\u03ff\u03fc\u0001\u0000\u0000"+
		"\u0000\u03ff\u0400\u0001\u0000\u0000\u0000\u04007\u0001\u0000\u0000\u0000"+
		"\u0401\u040c\u0005\u001f\u0000\u0000\u0402\u0409\u00053\u0000\u0000\u0403"+
		"\u0405\u00059\u0000\u0000\u0404\u0406\u00053\u0000\u0000\u0405\u0404\u0001"+
		"\u0000\u0000\u0000\u0405\u0406\u0001\u0000\u0000\u0000\u0406\u0408\u0001"+
		"\u0000\u0000\u0000\u0407\u0403\u0001\u0000\u0000\u0000\u0408\u040b\u0001"+
		"\u0000\u0000\u0000\u0409\u0407\u0001\u0000\u0000\u0000\u0409\u040a\u0001"+
		"\u0000\u0000\u0000\u040a\u040d\u0001\u0000\u0000\u0000\u040b\u0409\u0001"+
		"\u0000\u0000\u0000\u040c\u0402\u0001\u0000\u0000\u0000\u040c\u040d\u0001"+
		"\u0000\u0000\u0000\u040d\u040e\u0001\u0000\u0000\u0000\u040e\u040f\u0005"+
		" \u0000\u0000\u040f9\u0001\u0000\u0000\u0000\u0410\u0413\u0005\u000b\u0000"+
		"\u0000\u0411\u0413\u00053\u0000\u0000\u0412\u0410\u0001\u0000\u0000\u0000"+
		"\u0412\u0411\u0001\u0000\u0000\u0000\u0413;\u0001\u0000\u0000\u0000\u0414"+
		"\u0419\u0003>\u001f\u0000\u0415\u0416\u00059\u0000\u0000\u0416\u0418\u0003"+
		">\u001f\u0000\u0417\u0415\u0001\u0000\u0000\u0000\u0418\u041b\u0001\u0000"+
		"\u0000\u0000\u0419\u0417\u0001\u0000\u0000\u0000\u0419\u041a\u0001\u0000"+
		"\u0000\u0000\u041a\u041d\u0001\u0000\u0000\u0000\u041b\u0419\u0001\u0000"+
		"\u0000\u0000\u041c\u0414\u0001\u0000\u0000\u0000\u041c\u041d\u0001\u0000"+
		"\u0000\u0000\u041d=\u0001\u0000\u0000\u0000\u041e\u041f\u00051\u0000\u0000"+
		"\u041f\u0420\u00057\u0000\u0000\u0420\u042c\u0003\u001a\r\u0000\u0421"+
		"\u0423\u0005\n\u0000\u0000\u0422\u0421\u0001\u0000\u0000\u0000\u0422\u0423"+
		"\u0001\u0000\u0000\u0000\u0423\u0425\u0001\u0000\u0000\u0000\u0424\u0426"+
		"\u00051\u0000\u0000\u0425\u0424\u0001\u0000\u0000\u0000\u0425\u0426\u0001"+
		"\u0000\u0000\u0000\u0426\u0428\u0001\u0000\u0000\u0000\u0427\u0429\u0005"+
		"7\u0000\u0000\u0428\u0427\u0001\u0000\u0000\u0000\u0428\u0429\u0001\u0000"+
		"\u0000\u0000\u0429\u042a\u0001\u0000\u0000\u0000\u042a\u042c\u0003\u001a"+
		"\r\u0000\u042b\u041e\u0001\u0000\u0000\u0000\u042b\u0422\u0001\u0000\u0000"+
		"\u0000\u042c?\u0001\u0000\u0000\u0000\u042d\u042e\u0005N\u0000\u0000\u042e"+
		"\u042f\u00057\u0000\u0000\u042f\u0430\u0005N\u0000\u0000\u0430A\u0001"+
		"\u0000\u0000\u0000\u0431\u0432\u0003\u0080@\u0000\u0432\u0433\u00056\u0000"+
		"\u0000\u0433\u0434\u0003*\u0015\u0000\u0434C\u0001\u0000\u0000\u0000\u0435"+
		"\u0436\u00051\u0000\u0000\u0436\u043e\u0005\u001b\u0000\u0000\u0437\u0438"+
		"\u00051\u0000\u0000\u0438\u043c\u00057\u0000\u0000\u0439\u043d\u00051"+
		"\u0000\u0000\u043a\u043d\u0003\u001c\u000e\u0000\u043b\u043d\u0003\u001a"+
		"\r\u0000\u043c\u0439\u0001\u0000\u0000\u0000\u043c\u043a\u0001\u0000\u0000"+
		"\u0000\u043c\u043b\u0001\u0000\u0000\u0000\u043c\u043d\u0001\u0000\u0000"+
		"\u0000\u043d\u043f\u0001\u0000\u0000\u0000\u043e\u0437\u0001\u0000\u0000"+
		"\u0000\u043e\u043f\u0001\u0000\u0000\u0000\u043f\u0441\u0001\u0000\u0000"+
		"\u0000\u0440\u0442\u00053\u0000\u0000\u0441\u0440\u0001\u0000\u0000\u0000"+
		"\u0441\u0442\u0001\u0000\u0000\u0000\u0442\u0447\u0001\u0000\u0000\u0000"+
		"\u0443\u0444\u0005@\u0000\u0000\u0444\u0446\u00053\u0000\u0000\u0445\u0443"+
		"\u0001\u0000\u0000\u0000\u0446\u0449\u0001\u0000\u0000\u0000\u0447\u0445"+
		"\u0001\u0000\u0000\u0000\u0447\u0448\u0001\u0000\u0000\u0000\u0448\u044a"+
		"\u0001\u0000\u0000\u0000\u0449\u0447\u0001\u0000\u0000\u0000\u044a\u044c"+
		"\u0005\u001c\u0000\u0000\u044b\u0435\u0001\u0000\u0000\u0000\u044b\u044c"+
		"\u0001\u0000\u0000\u0000\u044c\u044e\u0001\u0000\u0000\u0000\u044d\u044f"+
		"\u0005\u001c\u0000\u0000\u044e\u044d\u0001\u0000\u0000\u0000\u044e\u044f"+
		"\u0001\u0000\u0000\u0000\u044f\u0450\u0001\u0000\u0000\u0000\u0450\u048c"+
		"\u0005\u001d\u0000\u0000\u0451\u0457\u0003B!\u0000\u0452\u0458\u0003\u0080"+
		"@\u0000\u0453\u0454\u00051\u0000\u0000\u0454\u0455\u0005\u0006\u0000\u0000"+
		"\u0455\u0458\u00051\u0000\u0000\u0456\u0458\u0003&\u0013\u0000\u0457\u0452"+
		"\u0001\u0000\u0000\u0000\u0457\u0453\u0001\u0000\u0000\u0000\u0457\u0456"+
		"\u0001\u0000\u0000\u0000\u0457\u0458\u0001\u0000\u0000\u0000\u0458\u045a"+
		"\u0001\u0000\u0000\u0000\u0459\u045b\u00058\u0000\u0000\u045a\u0459\u0001"+
		"\u0000\u0000\u0000\u045a\u045b\u0001\u0000\u0000\u0000\u045b\u0466\u0001"+
		"\u0000\u0000\u0000\u045c\u045d\u0003\u0080@\u0000\u045d\u0460\u0005\u001b"+
		"\u0000\u0000\u045e\u0461\u00053\u0000\u0000\u045f\u0461\u0003&\u0013\u0000"+
		"\u0460\u045e\u0001\u0000\u0000\u0000\u0460\u045f\u0001\u0000\u0000\u0000"+
		"\u0461\u0462\u0001\u0000\u0000\u0000\u0462\u0464\u0005\u001c\u0000\u0000"+
		"\u0463\u0465\u00058\u0000\u0000\u0464\u0463\u0001\u0000\u0000\u0000\u0464"+
		"\u0465\u0001\u0000\u0000\u0000\u0465\u0467\u0001\u0000\u0000\u0000\u0466"+
		"\u045c\u0001\u0000\u0000\u0000\u0466\u0467\u0001\u0000\u0000\u0000\u0467"+
		"\u0469\u0001\u0000\u0000\u0000\u0468\u046a\u0003\u000e\u0007\u0000\u0469"+
		"\u0468\u0001\u0000\u0000\u0000\u0469\u046a\u0001\u0000\u0000\u0000\u046a"+
		"\u046c\u0001\u0000\u0000\u0000\u046b\u046d\u0003\u0012\t\u0000\u046c\u046b"+
		"\u0001\u0000\u0000\u0000\u046c\u046d\u0001\u0000\u0000\u0000\u046d\u046f"+
		"\u0001\u0000\u0000\u0000\u046e\u0470\u00058\u0000\u0000\u046f\u046e\u0001"+
		"\u0000\u0000\u0000\u046f\u0470\u0001\u0000\u0000\u0000\u0470\u048b\u0001"+
		"\u0000\u0000\u0000\u0471\u048b\u00032\u0019\u0000\u0472\u0474\u0003.\u0017"+
		"\u0000\u0473\u0472\u0001\u0000\u0000\u0000\u0473\u0474\u0001\u0000\u0000"+
		"\u0000\u0474\u0476\u0001\u0000\u0000\u0000\u0475\u0477\u0005\n\u0000\u0000"+
		"\u0476\u0475\u0001\u0000\u0000\u0000\u0476\u0477\u0001\u0000\u0000\u0000"+
		"\u0477\u0478\u0001\u0000\u0000\u0000\u0478\u0479\u00051\u0000\u0000\u0479"+
		"\u047b\u00056\u0000\u0000\u047a\u047c\u0003&\u0013\u0000\u047b\u047a\u0001"+
		"\u0000\u0000\u0000\u047b\u047c\u0001\u0000\u0000\u0000\u047c\u047e\u0001"+
		"\u0000\u0000\u0000\u047d\u047f\u0003\u0080@\u0000\u047e\u047d\u0001\u0000"+
		"\u0000\u0000\u047e\u047f\u0001\u0000\u0000\u0000\u047f\u0481\u0001\u0000"+
		"\u0000\u0000\u0480\u0482\u0005\u0006\u0000\u0000\u0481\u0480\u0001\u0000"+
		"\u0000\u0000\u0481\u0482\u0001\u0000\u0000\u0000\u0482\u0484\u0001\u0000"+
		"\u0000\u0000\u0483\u0485\u00058\u0000\u0000\u0484\u0483\u0001\u0000\u0000"+
		"\u0000\u0484\u0485\u0001\u0000\u0000\u0000\u0485\u0487\u0001\u0000\u0000"+
		"\u0000\u0486\u0488\u0005\u001e\u0000\u0000\u0487\u0486\u0001\u0000\u0000"+
		"\u0000\u0487\u0488\u0001\u0000\u0000\u0000\u0488\u048b\u0001\u0000\u0000"+
		"\u0000\u0489\u048b\u0003F#\u0000\u048a\u0451\u0001\u0000\u0000\u0000\u048a"+
		"\u0471\u0001\u0000\u0000\u0000\u048a\u0473\u0001\u0000\u0000\u0000\u048a"+
		"\u0489\u0001\u0000\u0000\u0000\u048b\u048e\u0001\u0000\u0000\u0000\u048c"+
		"\u048a\u0001\u0000\u0000\u0000\u048c\u048d\u0001\u0000\u0000\u0000\u048d"+
		"\u048f\u0001\u0000\u0000\u0000\u048e\u048c\u0001\u0000\u0000\u0000\u048f"+
		"\u04cf\u0005\u001e\u0000\u0000\u0490\u0491\u00051\u0000\u0000\u0491\u0499"+
		"\u0005\u001b\u0000\u0000\u0492\u0493\u00051\u0000\u0000\u0493\u0497\u0005"+
		"7\u0000\u0000\u0494\u0498\u00051\u0000\u0000\u0495\u0498\u0003\u001c\u000e"+
		"\u0000\u0496\u0498\u0003\u001a\r\u0000\u0497\u0494\u0001\u0000\u0000\u0000"+
		"\u0497\u0495\u0001\u0000\u0000\u0000\u0497\u0496\u0001\u0000\u0000\u0000"+
		"\u0497\u0498\u0001\u0000\u0000\u0000\u0498\u049a\u0001\u0000\u0000\u0000"+
		"\u0499\u0492\u0001\u0000\u0000\u0000\u0499\u049a\u0001\u0000\u0000\u0000"+
		"\u049a\u049c\u0001\u0000\u0000\u0000\u049b\u049d\u00053\u0000\u0000\u049c"+
		"\u049b\u0001\u0000\u0000\u0000\u049c\u049d\u0001\u0000\u0000\u0000\u049d"+
		"\u04a2\u0001\u0000\u0000\u0000\u049e\u049f\u0005@\u0000\u0000\u049f\u04a1"+
		"\u00053\u0000\u0000\u04a0\u049e\u0001\u0000\u0000\u0000\u04a1\u04a4\u0001"+
		"\u0000\u0000\u0000\u04a2\u04a0\u0001\u0000\u0000\u0000\u04a2\u04a3\u0001"+
		"\u0000\u0000\u0000\u04a3\u04a5\u0001\u0000\u0000\u0000\u04a4\u04a2\u0001"+
		"\u0000\u0000\u0000\u04a5\u04a6\u0005\u001c\u0000\u0000\u04a6\u04a7\u0005"+
		"\u001d\u0000\u0000\u04a7\u04a8\u0003$\u0012\u0000\u04a8\u04a9\u0005\u001e"+
		"\u0000\u0000\u04a9\u04cf\u0001\u0000\u0000\u0000\u04aa\u04ab\u0005\u001d"+
		"\u0000\u0000\u04ab\u04ac\u00032\u0019\u0000\u04ac\u04ad\u0005\u001e\u0000"+
		"\u0000\u04ad\u04cf\u0001\u0000\u0000\u0000\u04ae\u04b0\u00051\u0000\u0000"+
		"\u04af\u04ae\u0001\u0000\u0000\u0000\u04af\u04b0\u0001\u0000\u0000\u0000"+
		"\u04b0\u04b1\u0001\u0000\u0000\u0000\u04b1\u04b2\u0005\u001b\u0000\u0000"+
		"\u04b2\u04b3\u0005;\u0000\u0000\u04b3\u04b6\u00032\u0019\u0000\u04b4\u04b5"+
		"\u0005\u0006\u0000\u0000\u04b5\u04b7\u00051\u0000\u0000\u04b6\u04b4\u0001"+
		"\u0000\u0000\u0000\u04b6\u04b7\u0001\u0000\u0000\u0000\u04b7\u04b8\u0001"+
		"\u0000\u0000\u0000\u04b8\u04b9\u0005;\u0000\u0000\u04b9\u04bc\u00032\u0019"+
		"\u0000\u04ba\u04bb\u0005\u0006\u0000\u0000\u04bb\u04bd\u00051\u0000\u0000"+
		"\u04bc\u04ba\u0001\u0000\u0000\u0000\u04bc\u04bd\u0001\u0000\u0000\u0000"+
		"\u04bd\u04be\u0001\u0000\u0000\u0000\u04be\u04bf\u0005;\u0000\u0000\u04bf"+
		"\u04c2\u00032\u0019\u0000\u04c0\u04c1\u0005\u0006\u0000\u0000\u04c1\u04c3"+
		"\u00051\u0000\u0000\u04c2\u04c0\u0001\u0000\u0000\u0000\u04c2\u04c3\u0001"+
		"\u0000\u0000\u0000\u04c3\u04c4\u0001\u0000\u0000\u0000\u04c4\u04cc\u0005"+
		"\u001c\u0000\u0000\u04c5\u04c9\u0005%\u0000\u0000\u04c6\u04c8\u0003\u000e"+
		"\u0007\u0000\u04c7\u04c6\u0001\u0000\u0000\u0000\u04c8\u04cb\u0001\u0000"+
		"\u0000\u0000\u04c9\u04c7\u0001\u0000\u0000\u0000\u04c9\u04ca\u0001\u0000"+
		"\u0000\u0000\u04ca\u04cd\u0001\u0000\u0000\u0000\u04cb\u04c9\u0001\u0000"+
		"\u0000\u0000\u04cc\u04c5\u0001\u0000\u0000\u0000\u04cc\u04cd\u0001\u0000"+
		"\u0000\u0000\u04cd\u04cf\u0001\u0000\u0000\u0000\u04ce\u044b\u0001\u0000"+
		"\u0000\u0000\u04ce\u0490\u0001\u0000\u0000\u0000\u04ce\u04aa\u0001\u0000"+
		"\u0000\u0000\u04ce\u04af\u0001\u0000\u0000\u0000\u04cfE\u0001\u0000\u0000"+
		"\u0000\u04d0\u04d1\u00051\u0000\u0000\u04d1\u04d2\u0005\u0006\u0000\u0000"+
		"\u04d2\u04d3\u00051\u0000\u0000\u04d3\u04d5\u00056\u0000\u0000\u04d4\u04d6"+
		"\u0003\u000e\u0007\u0000\u04d5\u04d4\u0001\u0000\u0000\u0000\u04d5\u04d6"+
		"\u0001\u0000\u0000\u0000\u04d6G\u0001\u0000\u0000\u0000\u04d7\u04da\u0005"+
		"C\u0000\u0000\u04d8\u04da\u0005D\u0000\u0000\u04d9\u04d7\u0001\u0000\u0000"+
		"\u0000\u04d9\u04d8\u0001\u0000\u0000\u0000\u04daI\u0001\u0000\u0000\u0000"+
		"\u04db\u04dc\u0005\u0014\u0000\u0000\u04dc\u04dd\u0005\u001b\u0000\u0000"+
		"\u04dd\u04de\u00051\u0000\u0000\u04de\u04df\u0005\u001c\u0000\u0000\u04df"+
		"\u04e0\u00056\u0000\u0000\u04e0\u04e1\u00053\u0000\u0000\u04e1\u04e2\u0005"+
		"\u001f\u0000\u0000\u04e2\u04e3\u0005\u000e\u0000\u0000\u04e3\u04e4\u0005"+
		"\u0006\u0000\u0000\u04e4\u04e5\u00051\u0000\u0000\u04e5\u04e6\u0005 \u0000"+
		"\u0000\u04e6\u04e7\u00056\u0000\u0000\u04e7\u04e8\u00053\u0000\u0000\u04e8"+
		"\u04ec\u0005\b\u0000\u0000\u04e9\u04eb\u00051\u0000\u0000\u04ea\u04e9"+
		"\u0001\u0000\u0000\u0000\u04eb\u04ee\u0001\u0000\u0000\u0000\u04ec\u04ea"+
		"\u0001\u0000\u0000\u0000\u04ec\u04ed\u0001\u0000\u0000\u0000\u04ed\u04ef"+
		"\u0001\u0000\u0000\u0000\u04ee\u04ec\u0001\u0000\u0000\u0000\u04ef\u04f0"+
		"\u0005\u0016\u0000\u0000\u04f0K\u0001\u0000\u0000\u0000\u04f1\u04f2\u0003"+
		"h4\u0000\u04f2\u04f3\u00056\u0000\u0000\u04f3\u04f4\u00053\u0000\u0000"+
		"\u04f4\u04f8\u0005\b\u0000\u0000\u04f5\u04f7\u00051\u0000\u0000\u04f6"+
		"\u04f5\u0001\u0000\u0000\u0000\u04f7\u04fa\u0001\u0000\u0000\u0000\u04f8"+
		"\u04f6\u0001\u0000\u0000\u0000\u04f8\u04f9\u0001\u0000\u0000\u0000\u04f9"+
		"\u04fb\u0001\u0000\u0000\u0000\u04fa\u04f8\u0001\u0000\u0000\u0000\u04fb"+
		"\u04fc\u0005\u0016\u0000\u0000\u04fc\u060f\u0001\u0000\u0000\u0000\u04fd"+
		"\u04fe\u0005\u0014\u0000\u0000\u04fe\u0502\u0005\u0015\u0000\u0000\u04ff"+
		"\u0501\u00051\u0000\u0000\u0500\u04ff\u0001\u0000\u0000\u0000\u0501\u0504"+
		"\u0001\u0000\u0000\u0000\u0502\u0500\u0001\u0000\u0000\u0000\u0502\u0503"+
		"\u0001\u0000\u0000\u0000\u0503\u0505\u0001\u0000\u0000\u0000\u0504\u0502"+
		"\u0001\u0000\u0000\u0000\u0505\u060f\u0005\u0016\u0000\u0000\u0506\u0507"+
		"\u0005\u0002\u0000\u0000\u0507\u0508\u00056\u0000\u0000\u0508\u050c\u0005"+
		"3\u0000\u0000\u0509\u050b\u0005\u001d\u0000\u0000\u050a\u0509\u0001\u0000"+
		"\u0000\u0000\u050b\u050e\u0001\u0000\u0000\u0000\u050c\u050a\u0001\u0000"+
		"\u0000\u0000\u050c\u050d\u0001\u0000\u0000\u0000\u050d\u050f\u0001\u0000"+
		"\u0000\u0000\u050e\u050c\u0001\u0000\u0000\u0000\u050f\u0510\u00051\u0000"+
		"\u0000\u0510\u0514\u0005\u0018\u0000\u0000\u0511\u0513\u0005\u001e\u0000"+
		"\u0000\u0512\u0511\u0001\u0000\u0000\u0000\u0513\u0516\u0001\u0000\u0000"+
		"\u0000\u0514\u0512\u0001\u0000\u0000\u0000\u0514\u0515\u0001\u0000\u0000"+
		"\u0000\u0515\u0517\u0001\u0000\u0000\u0000\u0516\u0514\u0001\u0000\u0000"+
		"\u0000\u0517\u060f\u0005\u0016\u0000\u0000\u0518\u0519\u0005\u0014\u0000"+
		"\u0000\u0519\u051a\u0005\u000e\u0000\u0000\u051a\u051e\u00056\u0000\u0000"+
		"\u051b\u051d\u00053\u0000\u0000\u051c\u051b\u0001\u0000\u0000\u0000\u051d"+
		"\u0520\u0001\u0000\u0000\u0000\u051e\u051c\u0001\u0000\u0000\u0000\u051e"+
		"\u051f\u0001\u0000\u0000\u0000\u051f\u0521\u0001\u0000\u0000\u0000\u0520"+
		"\u051e\u0001\u0000\u0000\u0000\u0521\u0523\u0005\u0015\u0000\u0000\u0522"+
		"\u0524\u0003N\'\u0000\u0523\u0522\u0001\u0000\u0000\u0000\u0523\u0524"+
		"\u0001\u0000\u0000\u0000\u0524\u0525\u0001\u0000\u0000\u0000\u0525\u060f"+
		"\u0005\u0016\u0000\u0000\u0526\u0527\u0005\u0014\u0000\u0000\u0527\u052d"+
		"\u0005\u0012\u0000\u0000\u0528\u052c\u0003\\.\u0000\u0529\u052c\u0003"+
		"^/\u0000\u052a\u052c\u0003d2\u0000\u052b\u0528\u0001\u0000\u0000\u0000"+
		"\u052b\u0529\u0001\u0000\u0000\u0000\u052b\u052a\u0001\u0000\u0000\u0000"+
		"\u052c\u052f\u0001\u0000\u0000\u0000\u052d\u052b\u0001\u0000\u0000\u0000"+
		"\u052d\u052e\u0001\u0000\u0000\u0000\u052e\u0530\u0001\u0000\u0000\u0000"+
		"\u052f\u052d\u0001\u0000\u0000\u0000\u0530\u060f\u0005\u0016\u0000\u0000"+
		"\u0531\u060f\u0005\u0017\u0000\u0000\u0532\u0539\u0003h4\u0000\u0533\u0535"+
		"\u00051\u0000\u0000\u0534\u0533\u0001\u0000\u0000\u0000\u0535\u0538\u0001"+
		"\u0000\u0000\u0000\u0536\u0534\u0001\u0000\u0000\u0000\u0536\u0537\u0001"+
		"\u0000\u0000\u0000\u0537\u053a\u0001\u0000\u0000\u0000\u0538\u0536\u0001"+
		"\u0000\u0000\u0000\u0539\u0536\u0001\u0000\u0000\u0000\u0539\u053a\u0001"+
		"\u0000\u0000\u0000\u053a\u053e\u0001\u0000\u0000\u0000\u053b\u053d\u0003"+
		"J%\u0000\u053c\u053b\u0001\u0000\u0000\u0000\u053d\u0540\u0001\u0000\u0000"+
		"\u0000\u053e\u053c\u0001\u0000\u0000\u0000\u053e\u053f\u0001\u0000\u0000"+
		"\u0000\u053f\u0542\u0001\u0000\u0000\u0000\u0540\u053e\u0001\u0000\u0000"+
		"\u0000\u0541\u0543\u0003R)\u0000\u0542\u0541\u0001\u0000\u0000\u0000\u0542"+
		"\u0543\u0001\u0000\u0000\u0000\u0543\u0544\u0001\u0000\u0000\u0000\u0544"+
		"\u0545\u0005\u0016\u0000\u0000\u0545\u060f\u0001\u0000\u0000\u0000\u0546"+
		"\u060f\u0003N\'\u0000\u0547\u060f\u0003P(\u0000\u0548\u0549\u0005\u0014"+
		"\u0000\u0000\u0549\u054a\u0005\u000e\u0000\u0000\u054a\u054b\u00056\u0000"+
		"\u0000\u054b\u054c\u00053\u0000\u0000\u054c\u060f\u0005\u0015\u0000\u0000"+
		"\u054d\u054e\u0005\u0014\u0000\u0000\u054e\u054f\u0005\u0001\u0000\u0000"+
		"\u054f\u0550\u00056\u0000\u0000\u0550\u0551\u00053\u0000\u0000\u0551\u0552"+
		"\u0005\u000e\u0000\u0000\u0552\u0553\u00056\u0000\u0000\u0553\u0554\u0005"+
		"3\u0000\u0000\u0554\u060f\u0005\b\u0000\u0000\u0555\u0556\u0005\u0014"+
		"\u0000\u0000\u0556\u055a\u0005\b\u0000\u0000\u0557\u0559\u00051\u0000"+
		"\u0000\u0558\u0557\u0001\u0000\u0000\u0000\u0559\u055c\u0001\u0000\u0000"+
		"\u0000\u055a\u0558\u0001\u0000\u0000\u0000\u055a\u055b\u0001\u0000\u0000"+
		"\u0000\u055b\u055d\u0001\u0000\u0000\u0000\u055c\u055a\u0001\u0000\u0000"+
		"\u0000\u055d\u060f\u0005\u0016\u0000\u0000\u055e\u055f\u0005\u0014\u0000"+
		"\u0000\u055f\u0560\u0005\u0002\u0000\u0000\u0560\u0561\u00056\u0000\u0000"+
		"\u0561\u0563\u00053\u0000\u0000\u0562\u0564\u0005\b\u0000\u0000\u0563"+
		"\u0562\u0001\u0000\u0000\u0000\u0563\u0564\u0001\u0000\u0000\u0000\u0564"+
		"\u0565\u0001\u0000\u0000\u0000\u0565\u0567\u0003d2\u0000\u0566\u0568\u0005"+
		"\u0016\u0000\u0000\u0567\u0566\u0001\u0000\u0000\u0000\u0567\u0568\u0001"+
		"\u0000\u0000\u0000\u0568\u0572\u0001\u0000\u0000\u0000\u0569\u056a\u0005"+
		"6\u0000\u0000\u056a\u056b\u00053\u0000\u0000\u056b\u056c\u0005\u000e\u0000"+
		"\u0000\u056c\u056d\u00056\u0000\u0000\u056d\u056e\u00053\u0000\u0000\u056e"+
		"\u056f\u00051\u0000\u0000\u056f\u0570\u00056\u0000\u0000\u0570\u0571\u0005"+
		"3\u0000\u0000\u0571\u0573\u0005\b\u0000\u0000\u0572\u0569\u0001\u0000"+
		"\u0000\u0000\u0572\u0573\u0001\u0000\u0000\u0000\u0573\u060f\u0001\u0000"+
		"\u0000\u0000\u0574\u0575\u0005\u0014\u0000\u0000\u0575\u0576\u0005\u001f"+
		"\u0000\u0000\u0576\u0577\u00051\u0000\u0000\u0577\u0578\u0005 \u0000\u0000"+
		"\u0578\u0579\u00056\u0000\u0000\u0579\u057a\u00053\u0000\u0000\u057a\u057b"+
		"\u0005\u001f\u0000\u0000\u057b\u057c\u00051\u0000\u0000\u057c\u057d\u0005"+
		" \u0000\u0000\u057d\u057e\u00056\u0000\u0000\u057e\u057f\u00053\u0000"+
		"\u0000\u057f\u0580\u00055\u0000\u0000\u0580\u060f\u0005\b\u0000\u0000"+
		"\u0581\u0582\u0005\u0014\u0000\u0000\u0582\u0583\u0005\u001f\u0000\u0000"+
		"\u0583\u0584\u00051\u0000\u0000\u0584\u0585\u0005 \u0000\u0000\u0585\u0586"+
		"\u00056\u0000\u0000\u0586\u0587\u00053\u0000\u0000\u0587\u0588\u0005\u001f"+
		"\u0000\u0000\u0588\u0589\u00051\u0000\u0000\u0589\u058a\u0005 \u0000\u0000"+
		"\u058a\u058b\u00056\u0000\u0000\u058b\u058c\u00053\u0000\u0000\u058c\u058d"+
		"\u0005\u000e\u0000\u0000\u058d\u058e\u00056\u0000\u0000\u058e\u058f\u0005"+
		"3\u0000\u0000\u058f\u060f\u0005\u0018\u0000\u0000\u0590\u060f\u0005\u0016"+
		"\u0000\u0000\u0591\u0592\u0005\u0014\u0000\u0000\u0592\u0593\u0005\u001f"+
		"\u0000\u0000\u0593\u0594\u00051\u0000\u0000\u0594\u0595\u0005 \u0000\u0000"+
		"\u0595\u0596\u00056\u0000\u0000\u0596\u0597\u00053\u0000\u0000\u0597\u0598"+
		"\u0005\u001f\u0000\u0000\u0598\u0599\u00051\u0000\u0000\u0599\u059a\u0005"+
		" \u0000\u0000\u059a\u059b\u00056\u0000\u0000\u059b\u059c\u00053\u0000"+
		"\u0000\u059c\u060f\u0005\u0018\u0000\u0000\u059d\u059e\u0005\u0014\u0000"+
		"\u0000\u059e\u059f\u00051\u0000\u0000\u059f\u05a0\u00056\u0000\u0000\u05a0"+
		"\u05a1\u00053\u0000\u0000\u05a1\u05a2\u00051\u0000\u0000\u05a2\u05a3\u0005"+
		"6\u0000\u0000\u05a3\u05a4\u00053\u0000\u0000\u05a4\u05a5\u0005\u001f\u0000"+
		"\u0000\u05a5\u05a6\u0005\u001b\u0000\u0000\u05a6\u05a7\u0005\u0011\u0000"+
		"\u0000\u05a7\u05a8\u0005\u001c\u0000\u0000\u05a8\u05a9\u0005 \u0000\u0000"+
		"\u05a9\u05aa\u00056\u0000\u0000\u05aa\u05ab\u00053\u0000\u0000\u05ab\u05ac"+
		"\u00051\u0000\u0000\u05ac\u05ad\u00056\u0000\u0000\u05ad\u05ae\u00053"+
		"\u0000\u0000\u05ae\u05af\u00051\u0000\u0000\u05af\u060f\u0005\u0018\u0000"+
		"\u0000\u05b0\u05b1\u0005\u0014\u0000\u0000\u05b1\u05b2\u00051\u0000\u0000"+
		"\u05b2\u05b3\u00056\u0000\u0000\u05b3\u05b4\u00053\u0000\u0000\u05b4\u05b5"+
		"\u0005\u001f\u0000\u0000\u05b5\u05b6\u0005\u001b\u0000\u0000\u05b6\u05b7"+
		"\u0005\u0011\u0000\u0000\u05b7\u05b8\u0005\u001c\u0000\u0000\u05b8\u05b9"+
		"\u0005 \u0000\u0000\u05b9\u05ba\u00056\u0000\u0000\u05ba\u05bb\u00053"+
		"\u0000\u0000\u05bb\u05bc\u00051\u0000\u0000\u05bc\u05bd\u00056\u0000\u0000"+
		"\u05bd\u05be\u00053\u0000\u0000\u05be\u05bf\u00051\u0000\u0000\u05bf\u05c0"+
		"\u0005\b\u0000\u0000\u05c0\u060f\u0005\u0016\u0000\u0000\u05c1\u05c2\u0005"+
		"\u0014\u0000\u0000\u05c2\u05c3\u00051\u0000\u0000\u05c3\u05c4\u00056\u0000"+
		"\u0000\u05c4\u05c5\u00053\u0000\u0000\u05c5\u05c9\u0005\b\u0000\u0000"+
		"\u05c6\u05c8\u0005\u001d\u0000\u0000\u05c7\u05c6\u0001\u0000\u0000\u0000"+
		"\u05c8\u05cb\u0001\u0000\u0000\u0000\u05c9\u05c7\u0001\u0000\u0000\u0000"+
		"\u05c9\u05ca\u0001\u0000\u0000\u0000\u05ca\u05cc\u0001\u0000\u0000\u0000"+
		"\u05cb\u05c9\u0001\u0000\u0000\u0000\u05cc\u05cd\u00051\u0000\u0000\u05cd"+
		"\u05ce\u0005\u001a\u0000\u0000\u05ce\u05cf\u00053\u0000\u0000\u05cf\u05d0"+
		"\u00057\u0000\u0000\u05d0\u05d4\u00053\u0000\u0000\u05d1\u05d3\u0005\u001e"+
		"\u0000\u0000\u05d2\u05d1\u0001\u0000\u0000\u0000\u05d3\u05d6\u0001\u0000"+
		"\u0000\u0000\u05d4\u05d2\u0001\u0000\u0000\u0000\u05d4\u05d5\u0001\u0000"+
		"\u0000\u0000\u05d5\u05d7\u0001\u0000\u0000\u0000\u05d6\u05d4\u0001\u0000"+
		"\u0000\u0000\u05d7\u060f\u0005\u0016\u0000\u0000\u05d8\u05d9\u0005\u0014"+
		"\u0000\u0000\u05d9\u05da\u0005\u001b\u0000\u0000\u05da\u05db\u00051\u0000"+
		"\u0000\u05db\u05dc\u0005\u001c\u0000\u0000\u05dc\u05dd\u00056\u0000\u0000"+
		"\u05dd\u05de\u00053\u0000\u0000\u05de\u05df\u0005:\u0000\u0000\u05df\u05e0"+
		"\u00051\u0000\u0000\u05e0\u05e1\u00056\u0000\u0000\u05e1\u05e2\u00053"+
		"\u0000\u0000\u05e2\u05e3\u0005\b\u0000\u0000\u05e3\u05e7\u0001\u0000\u0000"+
		"\u0000\u05e4\u05e5\u0005\b\u0000\u0000\u05e5\u05e6\u00051\u0000\u0000"+
		"\u05e6\u05e8\u0005\u0016\u0000\u0000\u05e7\u05e4\u0001\u0000\u0000\u0000"+
		"\u05e7\u05e8\u0001\u0000\u0000\u0000\u05e8\u060f\u0001\u0000\u0000\u0000"+
		"\u05e9\u05ea\u0005\u0014\u0000\u0000\u05ea\u05eb\u0005\u001b\u0000\u0000"+
		"\u05eb\u05ec\u00051\u0000\u0000\u05ec\u05ed\u0005\u001c\u0000\u0000\u05ed"+
		"\u05ee\u00056\u0000\u0000\u05ee\u05ef\u00053\u0000\u0000\u05ef\u05f0\u0005"+
		"\b\u0000\u0000\u05f0\u05f1\u00051\u0000\u0000\u05f1\u060f\u0005\u0016"+
		"\u0000\u0000\u05f2\u05f3\u0005\u0013\u0000\u0000\u05f3\u05f4\u0005\u0004"+
		"\u0000\u0000\u05f4\u05f5\u0005:\u0000\u0000\u05f5\u05f6\u00051\u0000\u0000"+
		"\u05f6\u060f\u0005\b\u0000\u0000\u05f7\u05f8\u0005\u0019\u0000\u0000\u05f8"+
		"\u05f9\u0005\u0004\u0000\u0000\u05f9\u060f\u0005\b\u0000\u0000\u05fa\u05fb"+
		"\u0005\u0014\u0000\u0000\u05fb\u05ff\u0005\b\u0000\u0000\u05fc\u05fe\u0005"+
		"\u001d\u0000\u0000\u05fd\u05fc\u0001\u0000\u0000\u0000\u05fe\u0601\u0001"+
		"\u0000\u0000\u0000\u05ff\u05fd\u0001\u0000\u0000\u0000\u05ff\u0600\u0001"+
		"\u0000\u0000\u0000\u0600\u0602\u0001\u0000\u0000\u0000\u0601\u05ff\u0001"+
		"\u0000\u0000\u0000\u0602\u0603\u00051\u0000\u0000\u0603\u0604\u0005\u001a"+
		"\u0000\u0000\u0604\u0605\u00053\u0000\u0000\u0605\u0606\u00057\u0000\u0000"+
		"\u0606\u060a\u00053\u0000\u0000\u0607\u0609\u0005\u001e\u0000\u0000\u0608"+
		"\u0607\u0001\u0000\u0000\u0000\u0609\u060c\u0001\u0000\u0000\u0000\u060a"+
		"\u0608\u0001\u0000\u0000\u0000\u060a\u060b\u0001\u0000\u0000\u0000\u060b"+
		"\u060d\u0001\u0000\u0000\u0000\u060c\u060a\u0001\u0000\u0000\u0000\u060d"+
		"\u060f\u0005\u0016\u0000\u0000\u060e\u04f1\u0001\u0000\u0000\u0000\u060e"+
		"\u04fd\u0001\u0000\u0000\u0000\u060e\u0506\u0001\u0000\u0000\u0000\u060e"+
		"\u0518\u0001\u0000\u0000\u0000\u060e\u0526\u0001\u0000\u0000\u0000\u060e"+
		"\u0531\u0001\u0000\u0000\u0000\u060e\u0532\u0001\u0000\u0000\u0000\u060e"+
		"\u0546\u0001\u0000\u0000\u0000\u060e\u0547\u0001\u0000\u0000\u0000\u060e"+
		"\u0548\u0001\u0000\u0000\u0000\u060e\u054d\u0001\u0000\u0000\u0000\u060e"+
		"\u0555\u0001\u0000\u0000\u0000\u060e\u055e\u0001\u0000\u0000\u0000\u060e"+
		"\u0574\u0001\u0000\u0000\u0000\u060e\u0581\u0001\u0000\u0000\u0000\u060e"+
		"\u0590\u0001\u0000\u0000\u0000\u060e\u0591\u0001\u0000\u0000\u0000\u060e"+
		"\u059d\u0001\u0000\u0000\u0000\u060e\u05b0\u0001\u0000\u0000\u0000\u060e"+
		"\u05c1\u0001\u0000\u0000\u0000\u060e\u05d8\u0001\u0000\u0000\u0000\u060e"+
		"\u05e9\u0001\u0000\u0000\u0000\u060e\u05f2\u0001\u0000\u0000\u0000\u060e"+
		"\u05f7\u0001\u0000\u0000\u0000\u060e\u05fa\u0001\u0000\u0000\u0000\u060f"+
		"M\u0001\u0000\u0000\u0000\u0610\u0611\u0005\u0014\u0000\u0000\u0611\u0612"+
		"\u0005\u000e\u0000\u0000\u0612\u0616\u00056\u0000\u0000\u0613\u0615\u0005"+
		"3\u0000\u0000\u0614\u0613\u0001\u0000\u0000\u0000\u0615\u0618\u0001\u0000"+
		"\u0000\u0000\u0616\u0614\u0001\u0000\u0000\u0000\u0616\u0617\u0001\u0000"+
		"\u0000\u0000\u0617\u0619\u0001\u0000\u0000\u0000\u0618\u0616\u0001\u0000"+
		"\u0000\u0000\u0619\u061b\u0005\u0015\u0000\u0000\u061a\u061c\u00051\u0000"+
		"\u0000\u061b\u061a\u0001\u0000\u0000\u0000\u061b\u061c\u0001\u0000\u0000"+
		"\u0000\u061c\u061d\u0001\u0000\u0000\u0000\u061d\u061e\u0005\u0016\u0000"+
		"\u0000\u061eO\u0001\u0000\u0000\u0000\u061f\u0620\u0005\u0014\u0000\u0000"+
		"\u0620\u0623\u0005\u0004\u0000\u0000\u0621\u0622\u0005:\u0000\u0000\u0622"+
		"\u0624\u00051\u0000\u0000\u0623\u0621\u0001\u0000\u0000\u0000\u0623\u0624"+
		"\u0001\u0000\u0000\u0000\u0624\u0625\u0001\u0000\u0000\u0000\u0625\u0626"+
		"\u0003R)\u0000\u0626\u0627\u0005\u0016\u0000\u0000\u0627Q\u0001\u0000"+
		"\u0000\u0000\u0628\u062e\u0003L&\u0000\u0629\u062e\u0003d2\u0000\u062a"+
		"\u062e\u0003H$\u0000\u062b\u062e\u00053\u0000\u0000\u062c\u062e\u0005"+
		"T\u0000\u0000\u062d\u0628\u0001\u0000\u0000\u0000\u062d\u0629\u0001\u0000"+
		"\u0000\u0000\u062d\u062a\u0001\u0000\u0000\u0000\u062d\u062b\u0001\u0000"+
		"\u0000\u0000\u062d\u062c\u0001\u0000\u0000\u0000\u062e\u062f\u0001\u0000"+
		"\u0000\u0000\u062f\u062d\u0001\u0000\u0000\u0000\u062f\u0630\u0001\u0000"+
		"\u0000\u0000\u0630S\u0001\u0000\u0000\u0000\u0631\u0632\u0005,\u0000\u0000"+
		"\u0632\u0639\u00051\u0000\u0000\u0633\u0634\u0005\u001b\u0000\u0000\u0634"+
		"\u0635\u0005\u001d\u0000\u0000\u0635\u0636\u0003X,\u0000\u0636\u0637\u0005"+
		"\u001e\u0000\u0000\u0637\u0638\u0005\u001c\u0000\u0000\u0638\u063a\u0001"+
		"\u0000\u0000\u0000\u0639\u0633\u0001\u0000\u0000\u0000\u0639\u063a\u0001"+
		"\u0000\u0000\u0000\u063a\u063f\u0001\u0000\u0000\u0000\u063b\u063f\u0003"+
		"V+\u0000\u063c\u063f\u0003r9\u0000\u063d\u063f\u0003v;\u0000\u063e\u0631"+
		"\u0001\u0000\u0000\u0000\u063e\u063b\u0001\u0000\u0000\u0000\u063e\u063c"+
		"\u0001\u0000\u0000\u0000\u063e\u063d\u0001\u0000\u0000\u0000\u063fU\u0001"+
		"\u0000\u0000\u0000\u0640\u0642\u00051\u0000\u0000\u0641\u0640\u0001\u0000"+
		"\u0000\u0000\u0641\u0642\u0001\u0000\u0000\u0000\u0642\u0644\u0001\u0000"+
		"\u0000\u0000\u0643\u0645\u0005#\u0000\u0000\u0644\u0643\u0001\u0000\u0000"+
		"\u0000\u0644\u0645\u0001\u0000\u0000\u0000\u0645\u0646\u0001\u0000\u0000"+
		"\u0000\u0646\u0647\u00057\u0000\u0000\u0647\u0648\u0005\u001f\u0000\u0000"+
		"\u0648\u064d\u0003\n\u0005\u0000\u0649\u064a\u00059\u0000\u0000\u064a"+
		"\u064c\u0003\n\u0005\u0000\u064b\u0649\u0001\u0000\u0000\u0000\u064c\u064f"+
		"\u0001\u0000\u0000\u0000\u064d\u064b\u0001\u0000\u0000\u0000\u064d\u064e"+
		"\u0001\u0000\u0000\u0000\u064e\u0651\u0001\u0000\u0000\u0000\u064f\u064d"+
		"\u0001\u0000\u0000\u0000\u0650\u0652\u00059\u0000\u0000\u0651\u0650\u0001"+
		"\u0000\u0000\u0000\u0651\u0652\u0001\u0000\u0000\u0000\u0652\u0653\u0001"+
		"\u0000\u0000\u0000\u0653\u0654\u0005 \u0000\u0000\u0654\u0655\u00059\u0000"+
		"\u0000\u0655W\u0001\u0000\u0000\u0000\u0656\u065c\u0003r9\u0000\u0657"+
		"\u065c\u0003v;\u0000\u0658\u065c\u0003V+\u0000\u0659\u065c\u0003L&\u0000"+
		"\u065a\u065c\u0003^/\u0000\u065b\u0656\u0001\u0000\u0000\u0000\u065b\u0657"+
		"\u0001\u0000\u0000\u0000\u065b\u0658\u0001\u0000\u0000\u0000\u065b\u0659"+
		"\u0001\u0000\u0000\u0000\u065b\u065a\u0001\u0000\u0000\u0000\u065c\u065f"+
		"\u0001\u0000\u0000\u0000\u065d\u065b\u0001\u0000\u0000\u0000\u065d\u065e"+
		"\u0001\u0000\u0000\u0000\u065e\u0660\u0001\u0000\u0000\u0000\u065f\u065d"+
		"\u0001\u0000\u0000\u0000\u0660\u0670\u0005\u0000\u0000\u0001\u0661\u066a"+
		"\u0003p8\u0000\u0662\u066a\u0003Z-\u0000\u0663\u066a\u0003V+\u0000\u0664"+
		"\u066a\u0003\u000e\u0007\u0000\u0665\u066a\u0003r9\u0000\u0666\u066a\u0003"+
		"v;\u0000\u0667\u066a\u0003L&\u0000\u0668\u066a\u0003^/\u0000\u0669\u0661"+
		"\u0001\u0000\u0000\u0000\u0669\u0662\u0001\u0000\u0000\u0000\u0669\u0663"+
		"\u0001\u0000\u0000\u0000\u0669\u0664\u0001\u0000\u0000\u0000\u0669\u0665"+
		"\u0001\u0000\u0000\u0000\u0669\u0666\u0001\u0000\u0000\u0000\u0669\u0667"+
		"\u0001\u0000\u0000\u0000\u0669\u0668\u0001\u0000\u0000\u0000\u066a\u066d"+
		"\u0001\u0000\u0000\u0000\u066b\u0669\u0001\u0000\u0000\u0000\u066b\u066c"+
		"\u0001\u0000\u0000\u0000\u066c\u066e\u0001\u0000\u0000\u0000\u066d\u066b"+
		"\u0001\u0000\u0000\u0000\u066e\u0670\u0005\u0000\u0000\u0001\u066f\u065d"+
		"\u0001\u0000\u0000\u0000\u066f\u066b\u0001\u0000\u0000\u0000\u0670Y\u0001"+
		"\u0000\u0000\u0000\u0671\u0672\u0005U\u0000\u0000\u0672\u0673\u00057\u0000"+
		"\u0000\u0673\u0674\u0005(\u0000\u0000\u0674\u0675\u00059\u0000\u0000\u0675"+
		"[\u0001\u0000\u0000\u0000\u0676\u0677\u0005A\u0000\u0000\u0677\u0678\u0005"+
		"6\u0000\u0000\u0678\u067d\u00053\u0000\u0000\u0679\u067a\u0005A\u0000"+
		"\u0000\u067a\u067b\u00056\u0000\u0000\u067b\u067d\u0005V\u0000\u0000\u067c"+
		"\u0676\u0001\u0000\u0000\u0000\u067c\u0679\u0001\u0000\u0000\u0000\u067d"+
		"]\u0001\u0000\u0000\u0000\u067e\u0683\u0003`0\u0000\u067f\u0683\u0003"+
		"b1\u0000\u0680\u0683\u0003x<\u0000\u0681\u0683\u0003z=\u0000\u0682\u067e"+
		"\u0001\u0000\u0000\u0000\u0682\u067f\u0001\u0000\u0000\u0000\u0682\u0680"+
		"\u0001\u0000\u0000\u0000\u0682\u0681\u0001\u0000\u0000\u0000\u0683_\u0001"+
		"\u0000\u0000\u0000\u0684\u0685\u0005\u0001\u0000\u0000\u0685\u0688\u0005"+
		"V\u0000\u0000\u0686\u0687\u0005\u0003\u0000\u0000\u0687\u0689\u0005V\u0000"+
		"\u0000\u0688\u0686\u0001\u0000\u0000\u0000\u0688\u0689\u0001\u0000\u0000"+
		"\u0000\u0689\u0690\u0001\u0000\u0000\u0000\u068a\u068b\u0005\u0001\u0000"+
		"\u0000\u068b\u068c\u00057\u0000\u0000\u068c\u068d\u0005(\u0000\u0000\u068d"+
		"\u0690\u00059\u0000\u0000\u068e\u0690\u0003V+\u0000\u068f\u0684\u0001"+
		"\u0000\u0000\u0000\u068f\u068a\u0001\u0000\u0000\u0000\u068f\u068e\u0001"+
		"\u0000\u0000\u0000\u0690a\u0001\u0000\u0000\u0000\u0691\u0692\u0005\u0002"+
		"\u0000\u0000\u0692\u0693\u0005V\u0000\u0000\u0693c\u0001\u0000\u0000\u0000"+
		"\u0694\u0695\u0005\u001d\u0000\u0000\u0695\u0696\u0003f3\u0000\u0696\u0697"+
		"\u0005\u001e\u0000\u0000\u0697\u06a1\u0001\u0000\u0000\u0000\u0698\u0699"+
		"\u0005\u001f\u0000\u0000\u0699\u069a\u0003f3\u0000\u069a\u069b\u0005 "+
		"\u0000\u0000\u069b\u06a1\u0001\u0000\u0000\u0000\u069c\u069d\u0005\u001b"+
		"\u0000\u0000\u069d\u069e\u0003f3\u0000\u069e\u069f\u0005\u001c\u0000\u0000"+
		"\u069f\u06a1\u0001\u0000\u0000\u0000\u06a0\u0694\u0001\u0000\u0000\u0000"+
		"\u06a0\u0698\u0001\u0000\u0000\u0000\u06a0\u069c\u0001\u0000\u0000\u0000"+
		"\u06a1e\u0001\u0000\u0000\u0000\u06a2\u06ab\u00051\u0000\u0000\u06a3\u06ab"+
		"\u00054\u0000\u0000\u06a4\u06ab\u00053\u0000\u0000\u06a5\u06ab\u0005("+
		"\u0000\u0000\u06a6\u06ab\u0003(\u0014\u0000\u06a7\u06ab\u0003*\u0015\u0000"+
		"\u06a8\u06ab\u0003d2\u0000\u06a9\u06ab\u0003\u0080@\u0000\u06aa\u06a2"+
		"\u0001\u0000\u0000\u0000\u06aa\u06a3\u0001\u0000\u0000\u0000\u06aa\u06a4"+
		"\u0001\u0000\u0000\u0000\u06aa\u06a5\u0001\u0000\u0000\u0000\u06aa\u06a6"+
		"\u0001\u0000\u0000\u0000\u06aa\u06a7\u0001\u0000\u0000\u0000\u06aa\u06a8"+
		"\u0001\u0000\u0000\u0000\u06aa\u06a9\u0001\u0000\u0000\u0000\u06abg\u0001"+
		"\u0000\u0000\u0000\u06ac\u06ad\u0005\u000e\u0000\u0000\u06ad\u06ae\u0005"+
		"1\u0000\u0000\u06ae\u06b3\u0005\u001d\u0000\u0000\u06af\u06b2\u0003j5"+
		"\u0000\u06b0\u06b2\u0003.\u0017\u0000\u06b1\u06af\u0001\u0000\u0000\u0000"+
		"\u06b1\u06b0\u0001\u0000\u0000\u0000\u06b2\u06b5\u0001\u0000\u0000\u0000"+
		"\u06b3\u06b1\u0001\u0000\u0000\u0000\u06b3\u06b4\u0001\u0000\u0000\u0000"+
		"\u06b4\u06b6\u0001\u0000\u0000\u0000\u06b5\u06b3\u0001\u0000\u0000\u0000"+
		"\u06b6\u06bd\u0005\u001e\u0000\u0000\u06b7\u06b8\u0005\u0014\u0000\u0000"+
		"\u06b8\u06b9\u0005\u000e\u0000\u0000\u06b9\u06ba\u00056\u0000\u0000\u06ba"+
		"\u06bb\u00053\u0000\u0000\u06bb\u06bd\u0005\b\u0000\u0000\u06bc\u06ac"+
		"\u0001\u0000\u0000\u0000\u06bc\u06b7\u0001\u0000\u0000\u0000\u06bdi\u0001"+
		"\u0000\u0000\u0000\u06be\u06c1\u0003l6\u0000\u06bf\u06c1\u0003n7\u0000"+
		"\u06c0\u06be\u0001\u0000\u0000\u0000\u06c0\u06bf\u0001\u0000\u0000\u0000"+
		"\u06c1k\u0001\u0000\u0000\u0000\u06c2\u06c3\u00051\u0000\u0000\u06c3\u06c5"+
		"\u0005\u001b\u0000\u0000\u06c4\u06c6\u0003<\u001e\u0000\u06c5\u06c4\u0001"+
		"\u0000\u0000\u0000\u06c5\u06c6\u0001\u0000\u0000\u0000\u06c6\u06c7\u0001"+
		"\u0000\u0000\u0000\u06c7\u06c8\u0005\u001c\u0000\u0000\u06c8\u06c9\u0003"+
		"D\"\u0000\u06c9m\u0001\u0000\u0000\u0000\u06ca\u06cc\u00051\u0000\u0000"+
		"\u06cb\u06cd\u0003\u001a\r\u0000\u06cc\u06cb\u0001\u0000\u0000\u0000\u06cc"+
		"\u06cd\u0001\u0000\u0000\u0000\u06cd\u06ce\u0001\u0000\u0000\u0000\u06ce"+
		"\u06de\u00058\u0000\u0000\u06cf\u06d1\u0005\n\u0000\u0000\u06d0\u06cf"+
		"\u0001\u0000\u0000\u0000\u06d0\u06d1\u0001\u0000\u0000\u0000\u06d1\u06d2"+
		"\u0001\u0000\u0000\u0000\u06d2\u06d4\u00051\u0000\u0000\u06d3\u06d5\u0005"+
		"6\u0000\u0000\u06d4\u06d3\u0001\u0000\u0000\u0000\u06d4\u06d5\u0001\u0000"+
		"\u0000\u0000\u06d5\u06d7\u0001\u0000\u0000\u0000\u06d6\u06d8\u0003&\u0013"+
		"\u0000\u06d7\u06d6\u0001\u0000\u0000\u0000\u06d7\u06d8\u0001\u0000\u0000"+
		"\u0000\u06d8\u06da\u0001\u0000\u0000\u0000\u06d9\u06db\u0003\u001a\r\u0000"+
		"\u06da\u06d9\u0001\u0000\u0000\u0000\u06da\u06db\u0001\u0000\u0000\u0000"+
		"\u06db\u06dc\u0001\u0000\u0000\u0000\u06dc\u06de\u00058\u0000\u0000\u06dd"+
		"\u06ca\u0001\u0000\u0000\u0000\u06dd\u06d0\u0001\u0000\u0000\u0000\u06de"+
		"o\u0001\u0000\u0000\u0000\u06df\u06e0\u0005-\u0000\u0000\u06e0\u06e1\u0005"+
		"7\u0000\u0000\u06e1\u06e2\u00053\u0000\u0000\u06e2\u06e3\u00059\u0000"+
		"\u0000\u06e3q\u0001\u0000\u0000\u0000\u06e4\u06e5\u0005.\u0000\u0000\u06e5"+
		"\u06e6\u00057\u0000\u0000\u06e6\u06ea\u00052\u0000\u0000\u06e7\u06e9\u0003"+
		"L&\u0000\u06e8\u06e7\u0001\u0000\u0000\u0000\u06e9\u06ec\u0001\u0000\u0000"+
		"\u0000\u06ea\u06e8\u0001\u0000\u0000\u0000\u06ea\u06eb\u0001\u0000\u0000"+
		"\u0000\u06eb\u06ed\u0001\u0000\u0000\u0000\u06ec\u06ea\u0001\u0000\u0000"+
		"\u0000\u06ed\u06ee\u00052\u0000\u0000\u06ee\u06f6\u00059\u0000\u0000\u06ef"+
		"\u06f0\u0005.\u0000\u0000\u06f0\u06f1\u00057\u0000\u0000\u06f1\u06f2\u0005"+
		"3\u0000\u0000\u06f2\u06f3\u0003t:\u0000\u06f3\u06f4\u00059\u0000\u0000"+
		"\u06f4\u06f6\u0001\u0000\u0000\u0000\u06f5\u06e4\u0001\u0000\u0000\u0000"+
		"\u06f5\u06ef\u0001\u0000\u0000\u0000\u06f6s\u0001\u0000\u0000\u0000\u06f7"+
		"\u06fd\u0003L&\u0000\u06f8\u06fd\u0003^/\u0000\u06f9\u06fd\u0003d2\u0000"+
		"\u06fa\u06fd\u0003H$\u0000\u06fb\u06fd\u00053\u0000\u0000\u06fc\u06f7"+
		"\u0001\u0000\u0000\u0000\u06fc\u06f8\u0001\u0000\u0000\u0000\u06fc\u06f9"+
		"\u0001\u0000\u0000\u0000\u06fc\u06fa\u0001\u0000\u0000\u0000\u06fc\u06fb"+
		"\u0001\u0000\u0000\u0000\u06fd\u06fe\u0001\u0000\u0000\u0000\u06fe\u06fc"+
		"\u0001\u0000\u0000\u0000\u06fe\u06ff\u0001\u0000\u0000\u0000\u06ffu\u0001"+
		"\u0000\u0000\u0000\u0700\u0701\u0005/\u0000\u0000\u0701\u0703\u00057\u0000"+
		"\u0000\u0702\u0704\u00059\u0000\u0000\u0703\u0702\u0001\u0000\u0000\u0000"+
		"\u0703\u0704\u0001\u0000\u0000\u0000\u0704\u0705\u0001\u0000\u0000\u0000"+
		"\u0705\u0706\u0005\u001f\u0000\u0000\u0706\u070b\u00053\u0000\u0000\u0707"+
		"\u0708\u00059\u0000\u0000\u0708\u070a\u00053\u0000\u0000\u0709\u0707\u0001"+
		"\u0000\u0000\u0000\u070a\u070d\u0001\u0000\u0000\u0000\u070b\u0709\u0001"+
		"\u0000\u0000\u0000\u070b\u070c\u0001\u0000\u0000\u0000\u070c\u070e\u0001"+
		"\u0000\u0000\u0000\u070d\u070b\u0001\u0000\u0000\u0000\u070e\u0710\u0005"+
		" \u0000\u0000\u070f\u0711\u00059\u0000\u0000\u0710\u070f\u0001\u0000\u0000"+
		"\u0000\u0710\u0711\u0001\u0000\u0000\u0000\u0711w\u0001\u0000\u0000\u0000"+
		"\u0712\u0713\u0005\u0002\u0000\u0000\u0713\u0719\u0005V\u0000\u0000\u0714"+
		"\u0715\u0005\u0001\u0000\u0000\u0715\u0719\u0005V\u0000\u0000\u0716\u0717"+
		"\u0005W\u0000\u0000\u0717\u0719\u0005V\u0000\u0000\u0718\u0712\u0001\u0000"+
		"\u0000\u0000\u0718\u0714\u0001\u0000\u0000\u0000\u0718\u0716\u0001\u0000"+
		"\u0000\u0000\u0719y\u0001\u0000\u0000\u0000\u071a\u071b\u0005\u0005\u0000"+
		"\u0000\u071b\u071c\u0005V\u0000\u0000\u071c{\u0001\u0000\u0000\u0000\u071d"+
		"\u071e\u0005\u001f\u0000\u0000\u071e\u0723\u0003~?\u0000\u071f\u0720\u0005"+
		"9\u0000\u0000\u0720\u0722\u0003~?\u0000\u0721\u071f\u0001\u0000\u0000"+
		"\u0000\u0722\u0725\u0001\u0000\u0000\u0000\u0723\u0721\u0001\u0000\u0000"+
		"\u0000\u0723\u0724\u0001\u0000\u0000\u0000\u0724\u0726\u0001\u0000\u0000"+
		"\u0000\u0725\u0723\u0001\u0000\u0000\u0000\u0726\u0727\u0005 \u0000\u0000"+
		"\u0727\u0734\u0001\u0000\u0000\u0000\u0728\u0729\u0005\u001f\u0000\u0000"+
		"\u0729\u072e\u0003~?\u0000\u072a\u072b\u00059\u0000\u0000\u072b\u072d"+
		"\u0003~?\u0000\u072c\u072a\u0001\u0000\u0000\u0000\u072d\u0730\u0001\u0000"+
		"\u0000\u0000\u072e\u072c\u0001\u0000\u0000\u0000\u072e\u072f\u0001\u0000"+
		"\u0000\u0000\u072f\u0731\u0001\u0000\u0000\u0000\u0730\u072e\u0001\u0000"+
		"\u0000\u0000\u0731\u0732\u0005 \u0000\u0000\u0732\u0734\u0001\u0000\u0000"+
		"\u0000\u0733\u071d\u0001\u0000\u0000\u0000\u0733\u0728\u0001\u0000\u0000"+
		"\u0000\u0734}\u0001\u0000\u0000\u0000\u0735\u0737\u0005\u001d\u0000\u0000"+
		"\u0736\u0735\u0001\u0000\u0000\u0000\u0736\u0737\u0001\u0000\u0000\u0000"+
		"\u0737\u0738\u0001\u0000\u0000\u0000\u0738\u073d\u00036\u001b\u0000\u0739"+
		"\u073a\u00059\u0000\u0000\u073a\u073c\u00036\u001b\u0000\u073b\u0739\u0001"+
		"\u0000\u0000\u0000\u073c\u073f\u0001\u0000\u0000\u0000\u073d\u073b\u0001"+
		"\u0000\u0000\u0000\u073d\u073e\u0001\u0000\u0000\u0000\u073e\u0741\u0001"+
		"\u0000\u0000\u0000\u073f\u073d\u0001\u0000\u0000\u0000\u0740\u0742\u0005"+
		"\u001e\u0000\u0000\u0741\u0740\u0001\u0000\u0000\u0000\u0741\u0742\u0001"+
		"\u0000\u0000\u0000\u0742\u007f\u0001\u0000\u0000\u0000\u0743\u0745\u0003"+
		"F#\u0000\u0744\u0743\u0001\u0000\u0000\u0000\u0744\u0745\u0001\u0000\u0000"+
		"\u0000\u0745\u0746\u0001\u0000\u0000\u0000\u0746\u0747\u0005\u0007\u0000"+
		"\u0000\u0747\u0748\u0005\u0006\u0000\u0000\u0748\u0749\u00051\u0000\u0000"+
		"\u0749\u074a\u0005\u0006\u0000\u0000\u074a\u0754\u00051\u0000\u0000\u074b"+
		"\u074c\u0005\u0007\u0000\u0000\u074c\u074d\u0005\u0006\u0000\u0000\u074d"+
		"\u074e\u00051\u0000\u0000\u074e\u074f\u0005\u0006\u0000\u0000\u074f\u0754"+
		"\u0003\f\u0006\u0000\u0750\u0751\u0005\u0007\u0000\u0000\u0751\u0752\u0005"+
		"\u0006\u0000\u0000\u0752\u0754\u00051\u0000\u0000\u0753\u0744\u0001\u0000"+
		"\u0000\u0000\u0753\u074b\u0001\u0000\u0000\u0000\u0753\u0750\u0001\u0000"+
		"\u0000\u0000\u0754\u0081\u0001\u0000\u0000\u0000\u0755\u0756\u0005E\u0000"+
		"\u0000\u0756\u0757\u00051\u0000\u0000\u0757\u075b\u0005\u001d\u0000\u0000"+
		"\u0758\u075a\u0003\u0002\u0001\u0000\u0759\u0758\u0001\u0000\u0000\u0000"+
		"\u075a\u075d\u0001\u0000\u0000\u0000\u075b\u0759\u0001\u0000\u0000\u0000"+
		"\u075b\u075c\u0001\u0000\u0000\u0000\u075c\u075e\u0001\u0000\u0000\u0000"+
		"\u075d\u075b\u0001\u0000\u0000\u0000\u075e\u075f\u0005\u001e\u0000\u0000"+
		"\u075f\u0083\u0001\u0000\u0000\u0000\u0760\u0761\u0005F\u0000\u0000\u0761"+
		"\u0762\u00051\u0000\u0000\u0762\u0764\u0005\u001b\u0000\u0000\u0763\u0765"+
		"\u0003<\u001e\u0000\u0764\u0763\u0001\u0000\u0000\u0000\u0764\u0765\u0001"+
		"\u0000\u0000\u0000\u0765\u0766\u0001\u0000\u0000\u0000\u0766\u0767\u0005"+
		"\u001c\u0000\u0000\u0767\u0768\u0003D\"\u0000\u0768\u0085\u0001\u0000"+
		"\u0000\u0000\u0769\u076a\u0005G\u0000\u0000\u076a\u076b\u00051\u0000\u0000"+
		"\u076b\u0087\u0001\u0000\u0000\u0000\u076c\u076d\u0005H\u0000\u0000\u076d"+
		"\u076e\u00056\u0000\u0000\u076e\u076f\u00053\u0000\u0000\u076f\u0089\u0001"+
		"\u0000\u0000\u0000\u0770\u0771\u0005I\u0000\u0000\u0771\u0772\u0005J\u0000"+
		"\u0000\u0772\u0774\u0005\u001b\u0000\u0000\u0773\u0775\u0003<\u001e\u0000"+
		"\u0774\u0773\u0001\u0000\u0000\u0000\u0774\u0775\u0001\u0000\u0000\u0000"+
		"\u0775\u0776\u0001\u0000\u0000\u0000\u0776\u0777\u0005\u001c\u0000\u0000"+
		"\u0777\u0778\u00058\u0000\u0000\u0778\u008b\u0001\u0000\u0000\u0000\u0779"+
		"\u077a\u0005K\u0000\u0000\u077a\u077b\u00034\u001a\u0000\u077b\u077c\u0005"+
		"8\u0000\u0000\u077c\u008d\u0001\u0000\u0000\u0000\u077d\u077e\u0005L\u0000"+
		"\u0000\u077e\u077f\u00051\u0000\u0000\u077f\u0780\u00034\u001a\u0000\u0780"+
		"\u0781\u00058\u0000\u0000\u0781\u008f\u0001\u0000\u0000\u0000\u0782\u0783"+
		"\u0005M\u0000\u0000\u0783\u0784\u00051\u0000\u0000\u0784\u0785\u00058"+
		"\u0000\u0000\u0785\u0091\u0001\u0000\u0000\u0000\u00fb\u0095\u00ad\u00b6"+
		"\u00bd\u00c6\u00d6\u00db\u00df\u00ed\u00f4\u0101\u010a\u0123\u0137\u013a"+
		"\u013f\u0142\u0145\u0148\u014b\u014f\u0156\u0158\u015c\u0161\u0164\u0167"+
		"\u016a\u016d\u016f\u0179\u017c\u0187\u018c\u0190\u0193\u019c\u01a1\u01a4"+
		"\u01a7\u01aa\u01ad\u01d4\u01e3\u01ec\u01fb\u020b\u0218\u0220\u0226\u0239"+
		"\u0240\u024a\u024d\u0252\u0258\u0267\u0270\u0275\u0279\u027e\u0281\u0284"+
		"\u0287\u028a\u0295\u029a\u029e\u02a1\u02b5\u02bb\u02c2\u02c6\u02cb\u02cf"+
		"\u02d9\u02db\u02e2\u02e5\u02eb\u02ee\u02f1\u02f6\u02fb\u02fe\u0303\u0308"+
		"\u030e\u0314\u0317\u0319\u0331\u0334\u0336\u033d\u0346\u0349\u0352\u0355"+
		"\u0358\u035d\u0362\u0366\u0371\u0374\u0379\u037d\u0381\u0386\u038b\u0399"+
		"\u039f\u03a3\u03a6\u03ac\u03ae\u03b4\u03b8\u03c2\u03c6\u03d7\u03da\u03dd"+
		"\u03e0\u03e3\u03ea\u03ed\u03f5\u03f8\u03ff\u0405\u0409\u040c\u0412\u0419"+
		"\u041c\u0422\u0425\u0428\u042b\u043c\u043e\u0441\u0447\u044b\u044e\u0457"+
		"\u045a\u0460\u0464\u0466\u0469\u046c\u046f\u0473\u0476\u047b\u047e\u0481"+
		"\u0484\u0487\u048a\u048c\u0497\u0499\u049c\u04a2\u04af\u04b6\u04bc\u04c2"+
		"\u04c9\u04cc\u04ce\u04d5\u04d9\u04ec\u04f8\u0502\u050c\u0514\u051e\u0523"+
		"\u052b\u052d\u0536\u0539\u053e\u0542\u055a\u0563\u0567\u0572\u05c9\u05d4"+
		"\u05e7\u05ff\u060a\u060e\u0616\u061b\u0623\u062d\u062f\u0639\u063e\u0641"+
		"\u0644\u064d\u0651\u065b\u065d\u0669\u066b\u066f\u067c\u0682\u0688\u068f"+
		"\u06a0\u06aa\u06b1\u06b3\u06bc\u06c0\u06c5\u06cc\u06d0\u06d4\u06d7\u06da"+
		"\u06dd\u06ea\u06f5\u06fc\u06fe\u0703\u070b\u0710\u0718\u0723\u072e\u0733"+
		"\u0736\u073d\u0741\u0744\u0753\u075b\u0764\u0774";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}