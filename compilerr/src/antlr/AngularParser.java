// Generated from AngularParser.g4 by ANTLR 4.13.2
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
		public List<TerminalNode> Comma() { return getTokens(AngularParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(AngularParser.Comma, i);
		}
		public TerminalNode CloseBrace() { return getToken(AngularParser.CloseBrace, 0); }
		public TerminalNode SemiColon() { return getToken(AngularParser.SemiColon, 0); }
		public List<PropertyAssignmentContext> propertyAssignment() {
			return getRuleContexts(PropertyAssignmentContext.class);
		}
		public PropertyAssignmentContext propertyAssignment(int i) {
			return getRuleContext(PropertyAssignmentContext.class,i);
		}
		public List<TerminalNode> Colon() { return getTokens(AngularParser.Colon); }
		public TerminalNode Colon(int i) {
			return getToken(AngularParser.Colon, i);
		}
		public List<ThisExpressionContext> thisExpression() {
			return getRuleContexts(ThisExpressionContext.class);
		}
		public ThisExpressionContext thisExpression(int i) {
			return getRuleContext(ThisExpressionContext.class,i);
		}
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public ForConstContext(VariableStatementContext ctx) { copyFrom(ctx); }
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
			setState(560);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,52,_ctx) ) {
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
				{
				setState(283);
				propertyAssignment();
				}
				setState(284);
				match(Comma);
				setState(298);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(288);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
						case 1:
							{
							setState(285);
							match(Identifier);
							setState(286);
							match(Colon);
							}
							break;
						case 2:
							{
							setState(287);
							propertyAssignment();
							}
							break;
						}
						setState(292);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
						case 1:
							{
							setState(290);
							thisExpression();
							}
							break;
						case 2:
							{
							setState(291);
							assignmentExpression();
							}
							break;
						}
						setState(294);
						match(Comma);
						}
						} 
					}
					setState(300);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
				}
				setState(305);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
				case 1:
					{
					setState(301);
					propertyAssignment();
					}
					break;
				case 2:
					{
					setState(302);
					match(Identifier);
					setState(303);
					match(Colon);
					setState(304);
					match(Identifier);
					}
					break;
				}
				setState(307);
				match(Comma);
				setState(308);
				match(CloseBrace);
				setState(309);
				match(SemiColon);
				}
				break;
			case 6:
				_localctx = new Likevar7Context(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(311);
				match(VarModifier);
				setState(312);
				match(Identifier);
				setState(313);
				match(Assign);
				setState(314);
				objectLiteral();
				setState(315);
				bodyiden();
				setState(316);
				objectLiteral();
				}
				break;
			case 7:
				_localctx = new Variablestatament7Context(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(321);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
				case 1:
					{
					setState(318);
					match(Identifier);
					setState(319);
					match(Colon);
					}
					break;
				case 2:
					{
					setState(320);
					propertyAssignment();
					}
					break;
				}
				setState(324);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VarModifier) {
					{
					setState(323);
					match(VarModifier);
					}
				}

				setState(326);
				match(Identifier);
				setState(327);
				match(Assign);
				setState(329);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
				case 1:
					{
					setState(328);
					value(0);
					}
					break;
				}
				setState(332);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
				case 1:
					{
					setState(331);
					thisExpression();
					}
					break;
				}
				setState(335);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
				case 1:
					{
					setState(334);
					match(Dot);
					}
					break;
				}
				setState(338);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
				case 1:
					{
					setState(337);
					match(SemiColon);
					}
					break;
				}
				setState(341);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
				case 1:
					{
					setState(340);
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
				setState(345);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
				case 1:
					{
					setState(343);
					match(Identifier);
					setState(344);
					match(Colon);
					}
					break;
				}
				setState(347);
				match(Identifier);
				setState(348);
				match(Pipe);
				setState(354);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7320551102087168L) != 0)) {
					{
					setState(349);
					value(0);
					setState(350);
					match(Assign);
					setState(352);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7320551102087168L) != 0)) {
						{
						setState(351);
						value(0);
						}
					}

					}
				}

				setState(356);
				match(SemiColon);
				}
				break;
			case 9:
				_localctx = new ConrContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(377);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,32,_ctx) ) {
				case 1:
					{
					setState(358);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==VarModifier) {
						{
						setState(357);
						match(VarModifier);
						}
					}

					setState(360);
					match(Identifier);
					setState(361);
					match(Assign);
					setState(363);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,27,_ctx) ) {
					case 1:
						{
						setState(362);
						value(0);
						}
						break;
					}
					setState(366);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
					case 1:
						{
						setState(365);
						thisExpression();
						}
						break;
					}
					setState(369);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==Dot) {
						{
						setState(368);
						match(Dot);
						}
					}

					setState(372);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==SemiColon) {
						{
						setState(371);
						match(SemiColon);
						}
					}

					setState(375);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==CloseBrace) {
						{
						setState(374);
						match(CloseBrace);
						}
					}

					}
					break;
				}
				setState(390);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
				case 1:
					{
					{
					setState(379);
					thisExpression();
					}
					setState(380);
					match(Assign);
					setState(381);
					match(OpenBrace);
					setState(387);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(382);
							propertyAssignment();
							setState(383);
							match(Comma);
							}
							} 
						}
						setState(389);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
					}
					}
					break;
				}
				setState(392);
				match(Identifier);
				setState(393);
				match(OpenParen);
				setState(394);
				match(HTMLTags);
				setState(395);
				match(Assign);
				setState(396);
				match(GT);
				setState(397);
				match(HTMLTags);
				setState(398);
				match(Dot);
				setState(399);
				match(Identifier);
				setState(401);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EXCLAMATION) {
					{
					setState(400);
					match(EXCLAMATION);
					}
				}

				setState(406);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Assign) {
					{
					{
					setState(403);
					match(Assign);
					}
					}
					setState(408);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(410);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
				case 1:
					{
					setState(409);
					match(Identifier);
					}
					break;
				}
				setState(413);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==This || _la==Identifier) {
					{
					setState(412);
					thisExpression();
					}
				}

				setState(415);
				match(CloseParen);
				setState(416);
				match(SemiColon);
				}
				break;
			case 10:
				_localctx = new Variablestatament2Context(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(417);
				objectLiteral();
				}
				break;
			case 11:
				_localctx = new MergeContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(418);
				match(OpenBrace);
				setState(419);
				match(Identifier);
				setState(420);
				match(Dot);
				setState(422);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VarModifier) {
					{
					setState(421);
					match(VarModifier);
					}
				}

				setState(424);
				match(Identifier);
				setState(425);
				match(Assign);
				setState(427);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,40,_ctx) ) {
				case 1:
					{
					setState(426);
					value(0);
					}
					break;
				}
				setState(430);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,41,_ctx) ) {
				case 1:
					{
					setState(429);
					assignmentExpression();
					}
					break;
				}
				setState(433);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Dot) {
					{
					setState(432);
					match(Dot);
					}
				}

				setState(436);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SemiColon) {
					{
					setState(435);
					match(SemiColon);
					}
				}

				setState(439);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==CloseBrace) {
					{
					setState(438);
					match(CloseBrace);
					}
				}

				setState(441);
				match(Identifier);
				}
				break;
			case 12:
				_localctx = new IfContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(442);
				ifstate();
				}
				break;
			case 13:
				_localctx = new Variablestatament3Context(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(443);
				match(VarModifier);
				setState(444);
				match(Identifier);
				setState(445);
				match(Colon);
				setState(446);
				typeSingle();
				setState(447);
				match(SemiColon);
				}
				break;
			case 14:
				_localctx = new Variablestatament4Context(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(449);
				match(Identifier);
				setState(450);
				match(Colon);
				setState(451);
				typeSingle();
				setState(452);
				match(Assign);
				setState(453);
				value(0);
				setState(454);
				match(SemiColon);
				}
				break;
			case 15:
				_localctx = new Variablestatament5Context(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(456);
				match(VarModifier);
				setState(457);
				match(Identifier);
				setState(458);
				match(Assign);
				setState(459);
				thisExpression();
				setState(460);
				match(Dot);
				setState(461);
				match(Identifier);
				setState(462);
				match(OpenParen);
				setState(463);
				match(StringLiteral);
				setState(464);
				match(CloseParen);
				setState(465);
				match(Dot);
				setState(466);
				match(Identifier);
				setState(467);
				match(OpenParen);
				setState(468);
				match(Identifier);
				setState(469);
				match(Assign);
				setState(470);
				match(GT);
				setState(471);
				match(Identifier);
				setState(472);
				match(Dot);
				setState(473);
				match(Identifier);
				setState(474);
				match(OpenParen);
				setState(478);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CloseParen) {
					{
					{
					setState(475);
					match(CloseParen);
					}
					}
					setState(480);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(481);
				match(SemiColon);
				}
				break;
			case 16:
				_localctx = new Variablestatament6Context(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(483);
				match(VarModifier);
				setState(484);
				match(Identifier);
				setState(485);
				match(Assign);
				setState(486);
				thisExpression();
				setState(487);
				match(Dot);
				setState(488);
				match(Identifier);
				setState(489);
				match(Dot);
				setState(490);
				match(Identifier);
				setState(491);
				match(PLUS);
				setState(493);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==NumericLiteral) {
					{
					setState(492);
					match(NumericLiteral);
					}
				}

				setState(495);
				match(SemiColon);
				}
				break;
			case 17:
				_localctx = new Variablestatament8Context(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(497);
				match(VarModifier);
				setState(498);
				match(Identifier);
				setState(499);
				match(SemiColon);
				}
				break;
			case 18:
				_localctx = new Variablestatament9Context(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(500);
				match(VarModifier);
				}
				break;
			case 19:
				_localctx = new Variablestatament12Context(_localctx);
				enterOuterAlt(_localctx, 19);
				{
				setState(502);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(501);
					match(Identifier);
					}
				}

				setState(504);
				match(OpenParen);
				setState(505);
				match(EXCLAMATION);
				setState(506);
				assignmentExpression();
				setState(507);
				match(Dot);
				setState(508);
				match(Identifier);
				setState(509);
				match(EXCLAMATION);
				setState(510);
				assignmentExpression();
				setState(511);
				match(Dot);
				setState(512);
				match(Identifier);
				setState(513);
				match(EXCLAMATION);
				setState(514);
				assignmentExpression();
				setState(515);
				match(CloseParen);
				setState(517);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Return) {
					{
					setState(516);
					match(Return);
					}
				}

				}
				break;
			case 20:
				_localctx = new Variablestatament13Context(_localctx);
				enterOuterAlt(_localctx, 20);
				{
				setState(519);
				match(Identifier);
				setState(520);
				match(Colon);
				setState(521);
				typeSingle();
				setState(522);
				match(Comma);
				setState(523);
				match(CloseBrace);
				setState(524);
				match(SemiColon);
				}
				break;
			case 21:
				_localctx = new Variablestatament14Context(_localctx);
				enterOuterAlt(_localctx, 21);
				{
				setState(526);
				match(Identifier);
				setState(527);
				match(SemiColon);
				}
				break;
			case 22:
				_localctx = new Variablestatament18Context(_localctx);
				enterOuterAlt(_localctx, 22);
				{
				setState(528);
				match(Identifier);
				setState(529);
				match(Colon);
				}
				break;
			case 23:
				_localctx = new Variablestatament19Context(_localctx);
				enterOuterAlt(_localctx, 23);
				{
				setState(530);
				match(Dot);
				}
				break;
			case 24:
				_localctx = new Variablestatament20Context(_localctx);
				enterOuterAlt(_localctx, 24);
				{
				setState(531);
				match(Identifier);
				setState(533);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,49,_ctx) ) {
				case 1:
					{
					setState(532);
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
				setState(535);
				match(CloseBrace);
				}
				break;
			case 26:
				_localctx = new Variablestatament22Context(_localctx);
				enterOuterAlt(_localctx, 26);
				{
				setState(536);
				match(CloseParen);
				}
				break;
			case 27:
				_localctx = new Variablestatament23Context(_localctx);
				enterOuterAlt(_localctx, 27);
				{
				setState(537);
				match(Identifier);
				setState(538);
				match(Dot);
				setState(539);
				match(Identifier);
				setState(540);
				match(Assign);
				setState(541);
				assignmentExpression();
				setState(542);
				match(Dot);
				setState(543);
				match(Identifier);
				setState(544);
				match(SemiColon);
				setState(546);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,50,_ctx) ) {
				case 1:
					{
					setState(545);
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
				setState(548);
				match(Identifier);
				setState(549);
				match(Colon);
				setState(550);
				match(Identifier);
				}
				break;
			case 29:
				_localctx = new Variablestatament25Context(_localctx);
				enterOuterAlt(_localctx, 29);
				{
				setState(551);
				assignmentExpression();
				}
				break;
			case 30:
				_localctx = new Variablestatament26Context(_localctx);
				enterOuterAlt(_localctx, 30);
				{
				setState(552);
				assignmentExpression();
				setState(554);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,51,_ctx) ) {
				case 1:
					{
					setState(553);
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
				setState(556);
				match(OpenParen);
				setState(557);
				match(StringLiteral);
				setState(558);
				match(CloseParen);
				}
				break;
			case 32:
				_localctx = new Variablestatament29Context(_localctx);
				enterOuterAlt(_localctx, 32);
				{
				setState(559);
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
			setState(562);
			propertyAssignment();
			setState(563);
			match(Comma);
			setState(564);
			propertyAssignment();
			setState(565);
			thisExpression();
			setState(566);
			match(Comma);
			setState(567);
			propertyAssignment();
			setState(568);
			thisExpression();
			setState(569);
			match(Comma);
			setState(570);
			propertyAssignment();
			setState(571);
			match(Comma);
			setState(572);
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
			setState(574);
			match(Identifier);
			setState(575);
			match(OpenBrace);
			setState(579);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,53,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(576);
					variableStatement();
					}
					} 
				}
				setState(581);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,53,_ctx);
			}
			setState(582);
			moduleElement();
			setState(586);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(583);
					variableStatement();
					}
					} 
				}
				setState(588);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
			}
			setState(589);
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
			setState(639);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,61,_ctx) ) {
			case 1:
				_localctx = new If2Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(591);
				match(Identifier);
				setState(592);
				match(OpenParen);
				setState(593);
				match(Identifier);
				setState(594);
				match(CloseParen);
				setState(596);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
				case 1:
					{
					setState(595);
					match(OpenBrace);
					}
					break;
				}
				setState(599);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,56,_ctx) ) {
				case 1:
					{
					setState(598);
					methodBody();
					}
					break;
				}
				setState(604);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,57,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(601);
						variableStatement();
						}
						} 
					}
					setState(606);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,57,_ctx);
				}
				setState(607);
				match(CloseBrace);
				}
				break;
			case 2:
				_localctx = new ConditionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(610);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,58,_ctx) ) {
				case 1:
					{
					setState(608);
					match(Identifier);
					setState(609);
					match(OpenParen);
					}
					break;
				}
				setState(612);
				match(Identifier);
				setState(613);
				match(OpenParen);
				setState(614);
				match(StringLiteral);
				setState(615);
				match(CloseParen);
				setState(616);
				methodBody();
				}
				break;
			case 3:
				_localctx = new IfsContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(617);
				match(Identifier);
				setState(618);
				match(OpenParen);
				setState(619);
				typeLiteral();
				setState(620);
				thisExpression();
				setState(621);
				match(EXCLAMATION);
				setState(625);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Assign) {
					{
					{
					setState(622);
					match(Assign);
					}
					}
					setState(627);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(628);
				match(NullLiteral);
				setState(629);
				match(CloseParen);
				setState(630);
				match(OpenBrace);
				setState(634);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,60,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(631);
						variableStatement();
						}
						} 
					}
					setState(636);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,60,_ctx);
				}
				setState(637);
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
			setState(641);
			match(OpenBrace);
			setState(643);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==VarModifier) {
				{
				setState(642);
				match(VarModifier);
				}
			}

			setState(645);
			match(Identifier);
			setState(646);
			match(Assign);
			setState(648);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,63,_ctx) ) {
			case 1:
				{
				setState(647);
				value(0);
				}
				break;
			}
			setState(651);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,64,_ctx) ) {
			case 1:
				{
				setState(650);
				assignmentExpression();
				}
				break;
			}
			setState(654);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Dot) {
				{
				setState(653);
				match(Dot);
				}
			}

			setState(657);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SemiColon) {
				{
				setState(656);
				match(SemiColon);
				}
			}

			setState(660);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CloseBrace) {
				{
				setState(659);
				match(CloseBrace);
				}
			}

			setState(662);
			match(Identifier);
			setState(663);
			match(OpenParen);
			setState(664);
			match(HTMLTags);
			setState(665);
			match(Assign);
			setState(666);
			match(GT);
			setState(667);
			match(HTMLTags);
			setState(668);
			match(Dot);
			setState(669);
			match(Identifier);
			setState(671);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXCLAMATION) {
				{
				setState(670);
				match(EXCLAMATION);
				}
			}

			setState(676);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Assign) {
				{
				{
				setState(673);
				match(Assign);
				}
				}
				setState(678);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(680);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,70,_ctx) ) {
			case 1:
				{
				setState(679);
				match(Identifier);
				}
				break;
			}
			setState(683);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==This || _la==Identifier) {
				{
				setState(682);
				assignmentExpression();
				}
			}

			setState(685);
			match(CloseParen);
			setState(686);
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
			setState(688);
			match(Identifier);
			setState(689);
			match(OpenParen);
			setState(690);
			match(Identifier);
			setState(691);
			match(CloseParen);
			setState(692);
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
			setState(709);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,73,_ctx) ) {
			case 1:
				_localctx = new UnionTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(694);
				unionType();
				}
				break;
			case 2:
				_localctx = new StringTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(695);
				match(StringType);
				}
				break;
			case 3:
				_localctx = new NumberTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(696);
				match(NumberType);
				}
				break;
			case 4:
				_localctx = new BooleanTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(697);
				match(BooleanType);
				}
				break;
			case 5:
				_localctx = new AnyTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(698);
				match(AnyType);
				}
				break;
			case 6:
				_localctx = new IdentifierTypeLabelContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(699);
				match(Identifier);
				}
				break;
			case 7:
				_localctx = new StringLiterContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(703);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,72,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(700);
						match(StringLiteral);
						}
						} 
					}
					setState(705);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,72,_ctx);
				}
				}
				break;
			case 8:
				_localctx = new IdenteContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(706);
				match(Identifier);
				setState(707);
				match(OpenSquareBracket);
				setState(708);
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
			setState(711);
			match(StringLiteral);
			setState(714); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(712);
					match(Pipe);
					setState(713);
					match(StringLiteral);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(716); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,74,_ctx);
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
			setState(720);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,75,_ctx) ) {
			case 1:
				{
				setState(718);
				typeLiteral();
				}
				break;
			case 2:
				{
				setState(719);
				match(StringLiteral);
				}
				break;
			}
			setState(729);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Pipe) {
				{
				{
				setState(722);
				match(Pipe);
				setState(725);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,76,_ctx) ) {
				case 1:
					{
					setState(723);
					typeLiteral();
					}
					break;
				case 2:
					{
					setState(724);
					match(StringLiteral);
					}
					break;
				}
				}
				}
				setState(731);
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
			setState(751);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,81,_ctx) ) {
			case 1:
				_localctx = new ClassbodContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(732);
				match(ClassKeyword);
				setState(733);
				match(Identifier);
				setState(734);
				match(OpenBrace);
				setState(741);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,79,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						setState(739);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,78,_ctx) ) {
						case 1:
							{
							setState(735);
							variableDeclaration();
							}
							break;
						case 2:
							{
							setState(736);
							iff2();
							}
							break;
						case 3:
							{
							setState(737);
							arrayLiteral();
							}
							break;
						case 4:
							{
							setState(738);
							objectLiteral();
							}
							break;
						}
						} 
					}
					setState(743);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,79,_ctx);
				}
				setState(744);
				match(CloseBrace);
				}
				break;
			case 2:
				_localctx = new Classbod2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(748);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,80,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(745);
						variableStatement();
						}
						} 
					}
					setState(750);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,80,_ctx);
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
			setState(803);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Identifier:
				enterOuterAlt(_localctx, 1);
				{
				setState(753);
				match(Identifier);
				setState(792);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case OpenParen:
					{
					setState(754);
					match(OpenParen);
					setState(755);
					parameterList();
					setState(757);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==OpenParen) {
						{
						setState(756);
						match(OpenParen);
						}
					}

					setState(760);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,83,_ctx) ) {
					case 1:
						{
						setState(759);
						match(CloseParen);
						}
						break;
					}
					setState(763);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==CloseParen) {
						{
						setState(762);
						match(CloseParen);
						}
					}

					setState(768);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Pipe) {
						{
						{
						setState(765);
						match(Pipe);
						}
						}
						setState(770);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(771);
					value(0);
					setState(773);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==CloseParen) {
						{
						setState(772);
						match(CloseParen);
						}
					}

					setState(776);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,87,_ctx) ) {
					case 1:
						{
						setState(775);
						assignmentExpression();
						}
						break;
					}
					setState(781);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Pipe) {
						{
						{
						setState(778);
						match(Pipe);
						}
						}
						setState(783);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(784);
					value(0);
					setState(786);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==CloseParen) {
						{
						setState(785);
						match(CloseParen);
						}
					}

					}
					break;
				case Colon:
					{
					setState(788);
					match(Colon);
					setState(789);
					typeLiteral();
					}
					break;
				case Assign:
					{
					setState(790);
					match(Assign);
					setState(791);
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
				setState(794);
				match(CloseBrace);
				setState(798);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case Assign:
					{
					setState(795);
					match(Assign);
					setState(796);
					value(0);
					}
					break;
				case Null:
					{
					setState(797);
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
				setState(801);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SemiColon) {
					{
					setState(800);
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
			setState(805);
			match(Identifier);
			setState(806);
			match(OpenParen);
			setState(807);
			parameterList();
			setState(808);
			match(OpenParen);
			setState(809);
			match(StringLiteral);
			setState(810);
			match(CloseParen);
			setState(811);
			match(CloseParen);
			setState(812);
			match(OpenBrace);
			setState(813);
			assignmentExpression();
			setState(814);
			variableStatement();
			setState(815);
			assignmentExpression();
			setState(816);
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
			setState(832);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,96,_ctx) ) {
			case 1:
				{
				_localctx = new StringLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(819);
				match(StringLiteral);
				}
				break;
			case 2:
				{
				_localctx = new NumericLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(820);
				match(NumericLiteral);
				}
				break;
			case 3:
				{
				_localctx = new ArrayLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(821);
				arrayLiteral();
				}
				break;
			case 4:
				{
				_localctx = new ObjectLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(822);
				objectLiteral();
				}
				break;
			case 5:
				{
				_localctx = new DetailsArrayValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(823);
				detailsArray();
				}
				break;
			case 6:
				{
				_localctx = new NullLiteralValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(824);
				match(NullLiteral);
				}
				break;
			case 7:
				{
				_localctx = new IdentifierValueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(825);
				match(Identifier);
				setState(827);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,94,_ctx) ) {
				case 1:
					{
					setState(826);
					match(Dot);
					}
					break;
				}
				setState(830);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,95,_ctx) ) {
				case 1:
					{
					setState(829);
					match(Identifier);
					}
					break;
				}
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(839);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,97,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ValContext(new ValueContext(_parentctx, _parentState));
					pushNewRecursionContext(_localctx, _startState, RULE_value);
					setState(834);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(835);
					match(AsKeyword);
					setState(836);
					typeLiteral();
					}
					} 
				}
				setState(841);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,97,_ctx);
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
			setState(866);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,102,_ctx) ) {
			case 1:
				_localctx = new ArraylitContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(842);
				match(OpenSquareBracket);
				setState(851);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,99,_ctx) ) {
				case 1:
					{
					setState(843);
					productItem();
					setState(848);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Comma) {
						{
						{
						setState(844);
						match(Comma);
						setState(845);
						productItem();
						}
						}
						setState(850);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
					break;
				}
				setState(853);
				match(CloseSquareBracket);
				}
				break;
			case 2:
				_localctx = new Arraylit2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(854);
				match(OpenSquareBracket);
				setState(863);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7320551102087168L) != 0)) {
					{
					setState(855);
					value(0);
					setState(860);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Comma) {
						{
						{
						setState(856);
						match(Comma);
						setState(857);
						value(0);
						}
						}
						setState(862);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(865);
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
			setState(917);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,112,_ctx) ) {
			case 1:
				_localctx = new ObjectlitContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(868);
				match(OpenBrace);
				setState(871);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,103,_ctx) ) {
				case 1:
					{
					setState(869);
					propertyAssignment();
					}
					break;
				case 2:
					{
					setState(870);
					assignmentExpression();
					}
					break;
				}
				setState(880);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(873);
					match(Comma);
					setState(876);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,104,_ctx) ) {
					case 1:
						{
						setState(874);
						propertyAssignment();
						}
						break;
					case 2:
						{
						setState(875);
						assignmentExpression();
						}
						break;
					}
					}
					}
					setState(882);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(883);
				match(CloseBrace);
				}
				break;
			case 2:
				_localctx = new Obje4Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(885);
				propertyAssignment();
				}
				break;
			case 3:
				_localctx = new Objectlit2Context(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(886);
				match(OpenBrace);
				setState(894);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,107,_ctx) ) {
				case 1:
					{
					setState(887);
					propertyAssignment();
					}
					break;
				case 2:
					{
					setState(891);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,106,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(888);
							assignmentExpression();
							}
							} 
						}
						setState(893);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,106,_ctx);
					}
					}
					break;
				}
				setState(903);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(896);
					match(Comma);
					setState(899);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,108,_ctx) ) {
					case 1:
						{
						setState(897);
						propertyAssignment();
						}
						break;
					case 2:
						{
						setState(898);
						assignmentExpression();
						}
						break;
					}
					}
					}
					setState(905);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(907);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==AS) {
					{
					setState(906);
					match(AS);
					}
				}

				setState(912);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 7320551102087168L) != 0)) {
					{
					{
					setState(909);
					value(0);
					}
					}
					setState(914);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(915);
				match(CloseBrace);
				}
				break;
			case 4:
				_localctx = new Objectlit3Context(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(916);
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
			setState(919);
			match(Identifier);
			setState(920);
			match(OpenParen);
			setState(921);
			match(Identifier);
			setState(922);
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
			setState(952);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,118,_ctx) ) {
			case 1:
				_localctx = new Propertyassi2Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(924);
				match(Identifier);
				setState(925);
				match(Colon);
				setState(926);
				match(Identifier);
				setState(927);
				match(Dot);
				setState(928);
				match(Identifier);
				}
				break;
			case 2:
				_localctx = new Propertyassi4Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(929);
				match(OpenSquareBracket);
				setState(931);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==SPREAD) {
					{
					setState(930);
					match(SPREAD);
					}
				}

				setState(933);
				match(Identifier);
				setState(934);
				match(Dot);
				setState(935);
				match(Identifier);
				setState(937);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,114,_ctx) ) {
				case 1:
					{
					setState(936);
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
				setState(939);
				match(OpenSquareBracket);
				setState(941);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,115,_ctx) ) {
				case 1:
					{
					setState(940);
					match(SPREAD);
					}
					break;
				}
				setState(944);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,116,_ctx) ) {
				case 1:
					{
					setState(943);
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
				setState(946);
				match(Identifier);
				setState(947);
				match(Colon);
				setState(950);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,117,_ctx) ) {
				case 1:
					{
					setState(948);
					propertyAssignment();
					}
					break;
				case 2:
					{
					setState(949);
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
			setState(954);
			thisExpression();
			}
			setState(955);
			match(OpenParen);
			setState(958);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,119,_ctx) ) {
			case 1:
				{
				setState(956);
				match(StringLiteral);
				}
				break;
			case 2:
				{
				setState(957);
				value(0);
				}
				break;
			}
			setState(960);
			match(CloseParen);
			setState(962);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,120,_ctx) ) {
			case 1:
				{
				setState(961);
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
		public List<VariableStatementContext> variableStatement() {
			return getRuleContexts(VariableStatementContext.class);
		}
		public VariableStatementContext variableStatement(int i) {
			return getRuleContext(VariableStatementContext.class,i);
		}
		public Assignstatement4Context(AssignmentExpressionContext ctx) { copyFrom(ctx); }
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
			setState(1023);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,131,_ctx) ) {
			case 1:
				_localctx = new Assignstatement4Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(964);
				thisExpression();
				}
				setState(965);
				match(Assign);
				setState(966);
				match(OpenBrace);
				setState(972);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,121,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(967);
						propertyAssignment();
						setState(968);
						match(Comma);
						}
						} 
					}
					setState(974);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,121,_ctx);
				}
				setState(976);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,122,_ctx) ) {
				case 1:
					{
					setState(975);
					propertyAssignment();
					}
					break;
				}
				setState(984);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,124,_ctx) ) {
				case 1:
					{
					setState(981);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,123,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(978);
							variableStatement();
							}
							} 
						}
						setState(983);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,123,_ctx);
					}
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
				setState(986);
				thisExpression();
				}
				setState(987);
				match(Assign);
				setState(988);
				match(Identifier);
				setState(989);
				match(Dot);
				setState(990);
				match(Identifier);
				setState(991);
				match(Dot);
				setState(992);
				methodBody();
				}
				break;
			case 3:
				_localctx = new AssignStatementContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				{
				setState(994);
				thisExpression();
				}
				setState(995);
				match(Assign);
				setState(1001);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,125,_ctx) ) {
				case 1:
					{
					setState(996);
					thisExpression();
					}
					break;
				case 2:
					{
					setState(997);
					match(Identifier);
					setState(998);
					match(Dot);
					setState(999);
					match(Identifier);
					}
					break;
				case 3:
					{
					setState(1000);
					value(0);
					}
					break;
				}
				setState(1004);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,126,_ctx) ) {
				case 1:
					{
					setState(1003);
					match(SemiColon);
					}
					break;
				}
				setState(1007);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,127,_ctx) ) {
				case 1:
					{
					setState(1006);
					ffun();
					}
					break;
				}
				setState(1010);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,128,_ctx) ) {
				case 1:
					{
					setState(1009);
					variableStatement();
					}
					break;
				}
				setState(1013);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,129,_ctx) ) {
				case 1:
					{
					setState(1012);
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
				setState(1015);
				thisExpression();
				}
				setState(1016);
				match(OpenParen);
				setState(1017);
				value(0);
				setState(1018);
				match(CloseParen);
				setState(1020);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,130,_ctx) ) {
				case 1:
					{
					setState(1019);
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
				setState(1022);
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
			setState(1025);
			match(OpenBrace);
			setState(1034);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,133,_ctx) ) {
			case 1:
				{
				setState(1026);
				productProperty();
				setState(1031);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1027);
					match(Comma);
					setState(1028);
					productProperty();
					}
					}
					setState(1033);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			}
			setState(1036);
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
			setState(1041);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(1038);
				match(Identifier);
				setState(1039);
				match(Colon);
				setState(1040);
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
			setState(1043);
			match(OpenSquareBracket);
			setState(1054);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==StringLiteral) {
				{
				setState(1044);
				match(StringLiteral);
				setState(1051);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1045);
					match(Comma);
					setState(1047);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==StringLiteral) {
						{
						setState(1046);
						match(StringLiteral);
						}
					}

					}
					}
					setState(1053);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(1056);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStringLiteralWithColonsItem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DetailsItemContext detailsItem() throws RecognitionException {
		DetailsItemContext _localctx = new DetailsItemContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_detailsItem);
		try {
			setState(1060);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case StringLiteralWithColons:
				_localctx = new StringLiteralWithColonsItemContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1058);
				match(StringLiteralWithColons);
				}
				break;
			case StringLiteral:
				_localctx = new StringLiteralItemContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1059);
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
			setState(1070);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,140,_ctx) ) {
			case 1:
				{
				setState(1062);
				parameter();
				setState(1067);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1063);
					match(Comma);
					setState(1064);
					parameter();
					}
					}
					setState(1069);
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
			setState(1085);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,144,_ctx) ) {
			case 1:
				_localctx = new TypedParameterContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1072);
				match(Identifier);
				setState(1073);
				match(Colon);
				setState(1074);
				typeLiteral();
				}
				break;
			case 2:
				_localctx = new OptionalTypedParameterContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1076);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VarModifier) {
					{
					setState(1075);
					match(VarModifier);
					}
				}

				setState(1079);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,142,_ctx) ) {
				case 1:
					{
					setState(1078);
					match(Identifier);
					}
					break;
				}
				setState(1082);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Colon) {
					{
					setState(1081);
					match(Colon);
					}
				}

				setState(1084);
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
			setState(1087);
			match(Identefier);
			setState(1088);
			match(Colon);
			setState(1089);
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
			setState(1091);
			thisExpression();
			setState(1092);
			match(Assign);
			setState(1093);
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
			setState(1248);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,178,_ctx) ) {
			case 1:
				_localctx = new MethodbodContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1117);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(1095);
					match(Identifier);
					setState(1096);
					match(OpenParen);
					setState(1104);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==Identifier) {
						{
						setState(1097);
						match(Identifier);
						setState(1098);
						match(Colon);
						setState(1102);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,145,_ctx) ) {
						case 1:
							{
							setState(1099);
							match(Identifier);
							}
							break;
						case 2:
							{
							setState(1100);
							unionType();
							}
							break;
						case 3:
							{
							setState(1101);
							typeLiteral();
							}
							break;
						}
						}
					}

					setState(1107);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==StringLiteral) {
						{
						setState(1106);
						match(StringLiteral);
						}
					}

					setState(1113);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Pipe) {
						{
						{
						setState(1109);
						match(Pipe);
						setState(1110);
						match(StringLiteral);
						}
						}
						setState(1115);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(1116);
					match(CloseParen);
					}
				}

				setState(1120);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==CloseParen) {
					{
					setState(1119);
					match(CloseParen);
					}
				}

				setState(1122);
				match(OpenBrace);
				setState(1182);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 562952100906112L) != 0)) {
					{
					setState(1180);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,166,_ctx) ) {
					case 1:
						{
						{
						setState(1123);
						thisfull();
						setState(1129);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,151,_ctx) ) {
						case 1:
							{
							setState(1124);
							thisExpression();
							}
							break;
						case 2:
							{
							setState(1125);
							match(Identifier);
							setState(1126);
							match(Dot);
							setState(1127);
							match(Identifier);
							}
							break;
						case 3:
							{
							setState(1128);
							value(0);
							}
							break;
						}
						setState(1132);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,152,_ctx) ) {
						case 1:
							{
							setState(1131);
							match(SemiColon);
							}
							break;
						}
						setState(1144);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,155,_ctx) ) {
						case 1:
							{
							{
							setState(1134);
							thisExpression();
							}
							setState(1135);
							match(OpenParen);
							setState(1138);
							_errHandler.sync(this);
							switch ( getInterpreter().adaptivePredict(_input,153,_ctx) ) {
							case 1:
								{
								setState(1136);
								match(StringLiteral);
								}
								break;
							case 2:
								{
								setState(1137);
								value(0);
								}
								break;
							}
							setState(1140);
							match(CloseParen);
							setState(1142);
							_errHandler.sync(this);
							switch ( getInterpreter().adaptivePredict(_input,154,_ctx) ) {
							case 1:
								{
								setState(1141);
								match(SemiColon);
								}
								break;
							}
							}
							break;
						}
						setState(1147);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,156,_ctx) ) {
						case 1:
							{
							setState(1146);
							variableStatement();
							}
							break;
						}
						setState(1150);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,157,_ctx) ) {
						case 1:
							{
							setState(1149);
							elseru();
							}
							break;
						}
						setState(1153);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==SemiColon) {
							{
							setState(1152);
							match(SemiColon);
							}
						}

						}
						}
						break;
					case 2:
						{
						setState(1155);
						assignmentExpression();
						}
						break;
					case 3:
						{
						{
						setState(1157);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,159,_ctx) ) {
						case 1:
							{
							setState(1156);
							propertyAssignment();
							}
							break;
						}
						setState(1160);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==VarModifier) {
							{
							setState(1159);
							match(VarModifier);
							}
						}

						setState(1162);
						match(Identifier);
						setState(1163);
						match(Assign);
						setState(1165);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,161,_ctx) ) {
						case 1:
							{
							setState(1164);
							value(0);
							}
							break;
						}
						setState(1168);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,162,_ctx) ) {
						case 1:
							{
							setState(1167);
							thisExpression();
							}
							break;
						}
						setState(1171);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==Dot) {
							{
							setState(1170);
							match(Dot);
							}
						}

						setState(1174);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==SemiColon) {
							{
							setState(1173);
							match(SemiColon);
							}
						}

						setState(1177);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,165,_ctx) ) {
						case 1:
							{
							setState(1176);
							match(CloseBrace);
							}
							break;
						}
						}
						}
						break;
					case 4:
						{
						setState(1179);
						iden();
						}
						break;
					}
					}
					setState(1184);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1185);
				match(CloseBrace);
				}
				break;
			case 2:
				_localctx = new MethoddecContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1186);
				match(Identifier);
				setState(1187);
				match(OpenParen);
				setState(1195);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(1188);
					match(Identifier);
					setState(1189);
					match(Colon);
					setState(1193);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,168,_ctx) ) {
					case 1:
						{
						setState(1190);
						match(Identifier);
						}
						break;
					case 2:
						{
						setState(1191);
						unionType();
						}
						break;
					case 3:
						{
						setState(1192);
						typeLiteral();
						}
						break;
					}
					}
				}

				setState(1198);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==StringLiteral) {
					{
					setState(1197);
					match(StringLiteral);
					}
				}

				setState(1204);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Pipe) {
					{
					{
					setState(1200);
					match(Pipe);
					setState(1201);
					match(StringLiteral);
					}
					}
					setState(1206);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1207);
				match(CloseParen);
				setState(1208);
				match(OpenBrace);
				setState(1209);
				iff2();
				setState(1210);
				match(CloseBrace);
				}
				break;
			case 3:
				_localctx = new Methodbod2Context(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1212);
				match(OpenBrace);
				setState(1213);
				assignmentExpression();
				setState(1214);
				match(CloseBrace);
				}
				break;
			case 4:
				_localctx = new Methodbod3Context(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1217);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(1216);
					match(Identifier);
					}
				}

				setState(1219);
				match(OpenParen);
				setState(1220);
				match(EXCLAMATION);
				setState(1221);
				assignmentExpression();
				setState(1224);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Dot) {
					{
					setState(1222);
					match(Dot);
					setState(1223);
					match(Identifier);
					}
				}

				setState(1226);
				match(EXCLAMATION);
				setState(1227);
				assignmentExpression();
				setState(1230);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Dot) {
					{
					setState(1228);
					match(Dot);
					setState(1229);
					match(Identifier);
					}
				}

				setState(1232);
				match(EXCLAMATION);
				setState(1233);
				assignmentExpression();
				setState(1236);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Dot) {
					{
					setState(1234);
					match(Dot);
					setState(1235);
					match(Identifier);
					}
				}

				setState(1238);
				match(CloseParen);
				setState(1246);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Return) {
					{
					setState(1239);
					match(Return);
					setState(1243);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,176,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(1240);
							variableStatement();
							}
							} 
						}
						setState(1245);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,176,_ctx);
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
			setState(1250);
			match(Identifier);
			setState(1251);
			match(Dot);
			setState(1252);
			match(Identifier);
			setState(1253);
			match(Assign);
			setState(1255);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,179,_ctx) ) {
			case 1:
				{
				setState(1254);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitLineComment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommentContext comment() throws RecognitionException {
		CommentContext _localctx = new CommentContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_comment);
		try {
			setState(1259);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Comment:
				_localctx = new LineCommentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1257);
				match(Comment);
				}
				break;
			case BlockComment:
				_localctx = new BlockCommentStatementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1258);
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
			setState(1261);
			match(OpenTag);
			setState(1262);
			match(OpenParen);
			setState(1263);
			match(Identifier);
			setState(1264);
			match(CloseParen);
			setState(1265);
			match(Assign);
			setState(1266);
			match(StringLiteral);
			setState(1267);
			match(OpenSquareBracket);
			setState(1268);
			match(ClassKeyword);
			setState(1269);
			match(Dot);
			setState(1270);
			match(Identifier);
			setState(1271);
			match(CloseSquareBracket);
			setState(1272);
			match(Assign);
			setState(1273);
			match(StringLiteral);
			setState(1274);
			match(GT);
			setState(1278);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Identifier) {
				{
				{
				setState(1275);
				match(Identifier);
				}
				}
				setState(1280);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1281);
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
			setState(1568);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,203,_ctx) ) {
			case 1:
				_localctx = new NewPContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1283);
				classStatement();
				setState(1284);
				match(Assign);
				setState(1285);
				match(StringLiteral);
				setState(1286);
				match(GT);
				setState(1290);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Identifier) {
					{
					{
					setState(1287);
					match(Identifier);
					}
					}
					setState(1292);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1293);
				match(CloseTag);
				}
				break;
			case 2:
				_localctx = new HTMLElementWithIdsContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1295);
				match(OpenTag);
				setState(1296);
				match(Close);
				setState(1300);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Identifier) {
					{
					{
					setState(1297);
					match(Identifier);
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
			case 3:
				_localctx = new LIContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1304);
				match(NgForKeyword);
				setState(1305);
				match(Assign);
				setState(1306);
				match(StringLiteral);
				setState(1310);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==OpenBrace) {
					{
					{
					setState(1307);
					match(OpenBrace);
					}
					}
					setState(1312);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1313);
				match(Identifier);
				setState(1314);
				match(Closee);
				setState(1318);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CloseBrace) {
					{
					{
					setState(1315);
					match(CloseBrace);
					}
					}
					setState(1320);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1321);
				match(CloseTag);
				}
				break;
			case 4:
				_localctx = new HTMLElementWithClassContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1322);
				match(OpenTag);
				setState(1323);
				match(ClassKeyword);
				setState(1324);
				match(Assign);
				setState(1328);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==StringLiteral) {
					{
					{
					setState(1325);
					match(StringLiteral);
					}
					}
					setState(1330);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1331);
				match(Close);
				setState(1333);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==OpenTag) {
					{
					setState(1332);
					pElement();
					}
				}

				setState(1335);
				match(CloseTag);
				}
				break;
			case 5:
				_localctx = new HTMLElementComplexContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(1336);
				match(OpenTag);
				setState(1337);
				match(HTMLTags);
				setState(1343);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 36591784150695974L) != 0) || _la==Attribute || _la==NgSwitchKeyword) {
					{
					setState(1341);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case Attribute:
						{
						setState(1338);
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
						setState(1339);
						angularDirective();
						}
						break;
					case OpenParen:
					case OpenBrace:
					case OpenSquareBracket:
						{
						setState(1340);
						bindingExpression();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					setState(1345);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1346);
				match(CloseTag);
				}
				break;
			case 6:
				_localctx = new SelfClosingHTMLElementContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(1347);
				match(SelfClosingTag);
				}
				break;
			case 7:
				_localctx = new HTMLElementNormalContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(1348);
				classStatement();
				setState(1355);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,191,_ctx) ) {
				case 1:
					{
					setState(1352);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==Identifier) {
						{
						{
						setState(1349);
						match(Identifier);
						}
						}
						setState(1354);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
					break;
				}
				setState(1360);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,192,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(1357);
						button();
						}
						} 
					}
					setState(1362);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,192,_ctx);
				}
				setState(1364);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,193,_ctx) ) {
				case 1:
					{
					setState(1363);
					htmlContent();
					}
					break;
				}
				setState(1366);
				match(CloseTag);
				}
				break;
			case 8:
				_localctx = new PElementWrapperContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(1368);
				pElement();
				}
				break;
			case 9:
				_localctx = new NgTemplateWrapperContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(1369);
				ngTemplateDirective();
				}
				break;
			case 10:
				_localctx = new Class2Context(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(1370);
				match(OpenTag);
				setState(1371);
				match(ClassKeyword);
				setState(1372);
				match(Assign);
				setState(1373);
				match(StringLiteral);
				setState(1374);
				match(Close);
				}
				break;
			case 11:
				_localctx = new NgContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(1375);
				match(OpenTag);
				setState(1376);
				match(NgIfKeyword);
				setState(1377);
				match(Assign);
				setState(1378);
				match(StringLiteral);
				setState(1379);
				match(ClassKeyword);
				setState(1380);
				match(Assign);
				setState(1381);
				match(StringLiteral);
				setState(1382);
				match(GT);
				}
				break;
			case 12:
				_localctx = new H2Context(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(1383);
				match(OpenTag);
				setState(1384);
				match(GT);
				setState(1388);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Identifier) {
					{
					{
					setState(1385);
					match(Identifier);
					}
					}
					setState(1390);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1391);
				match(CloseTag);
				}
				break;
			case 13:
				_localctx = new NGforContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(1392);
				match(OpenTag);
				setState(1393);
				match(NgForKeyword);
				setState(1394);
				match(Assign);
				setState(1395);
				match(StringLiteral);
				setState(1397);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==GT) {
					{
					setState(1396);
					match(GT);
					}
				}

				setState(1399);
				bindingExpression();
				setState(1401);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,196,_ctx) ) {
				case 1:
					{
					setState(1400);
					match(CloseTag);
					}
					break;
				}
				setState(1412);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Assign) {
					{
					setState(1403);
					match(Assign);
					setState(1404);
					match(StringLiteral);
					setState(1405);
					match(ClassKeyword);
					setState(1406);
					match(Assign);
					setState(1407);
					match(StringLiteral);
					setState(1408);
					match(Identifier);
					setState(1409);
					match(Assign);
					setState(1410);
					match(StringLiteral);
					setState(1411);
					match(GT);
					}
				}

				}
				break;
			case 14:
				_localctx = new ImgContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(1414);
				match(OpenTag);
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
				match(OpenSquareBracket);
				setState(1421);
				match(Identifier);
				setState(1422);
				match(CloseSquareBracket);
				setState(1423);
				match(Assign);
				setState(1424);
				match(StringLiteral);
				setState(1425);
				match(Divide);
				setState(1426);
				match(GT);
				}
				break;
			case 15:
				_localctx = new Img2Context(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(1427);
				match(OpenTag);
				setState(1428);
				match(OpenSquareBracket);
				setState(1429);
				match(Identifier);
				setState(1430);
				match(CloseSquareBracket);
				setState(1431);
				match(Assign);
				setState(1432);
				match(StringLiteral);
				setState(1433);
				match(OpenSquareBracket);
				setState(1434);
				match(Identifier);
				setState(1435);
				match(CloseSquareBracket);
				setState(1436);
				match(Assign);
				setState(1437);
				match(StringLiteral);
				setState(1438);
				match(ClassKeyword);
				setState(1439);
				match(Assign);
				setState(1440);
				match(StringLiteral);
				setState(1441);
				match(Closee);
				}
				break;
			case 16:
				_localctx = new CCContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(1442);
				match(CloseTag);
				}
				break;
			case 17:
				_localctx = new NewIMGContext(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(1443);
				match(OpenTag);
				setState(1444);
				match(OpenSquareBracket);
				setState(1445);
				match(Identifier);
				setState(1446);
				match(CloseSquareBracket);
				setState(1447);
				match(Assign);
				setState(1448);
				match(StringLiteral);
				setState(1449);
				match(OpenSquareBracket);
				setState(1450);
				match(Identifier);
				setState(1451);
				match(CloseSquareBracket);
				setState(1452);
				match(Assign);
				setState(1453);
				match(StringLiteral);
				setState(1454);
				match(Closee);
				}
				break;
			case 18:
				_localctx = new INP2Context(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(1455);
				match(OpenTag);
				setState(1456);
				match(Identifier);
				setState(1457);
				match(Assign);
				setState(1458);
				match(StringLiteral);
				setState(1459);
				match(Identifier);
				setState(1460);
				match(Assign);
				setState(1461);
				match(StringLiteral);
				setState(1462);
				match(OpenSquareBracket);
				setState(1463);
				match(OpenParen);
				setState(1464);
				match(AngularDirective);
				setState(1465);
				match(CloseParen);
				setState(1466);
				match(CloseSquareBracket);
				setState(1467);
				match(Assign);
				setState(1468);
				match(StringLiteral);
				setState(1469);
				match(Identifier);
				setState(1470);
				match(Assign);
				setState(1471);
				match(StringLiteral);
				setState(1472);
				match(Identifier);
				setState(1473);
				match(Closee);
				}
				break;
			case 19:
				_localctx = new TextareaContext(_localctx);
				enterOuterAlt(_localctx, 19);
				{
				setState(1474);
				match(OpenTag);
				setState(1475);
				match(Identifier);
				setState(1476);
				match(Assign);
				setState(1477);
				match(StringLiteral);
				setState(1478);
				match(OpenSquareBracket);
				setState(1479);
				match(OpenParen);
				setState(1480);
				match(AngularDirective);
				setState(1481);
				match(CloseParen);
				setState(1482);
				match(CloseSquareBracket);
				setState(1483);
				match(Assign);
				setState(1484);
				match(StringLiteral);
				setState(1485);
				match(Identifier);
				setState(1486);
				match(Assign);
				setState(1487);
				match(StringLiteral);
				setState(1488);
				match(Identifier);
				setState(1489);
				match(GT);
				setState(1490);
				match(CloseTag);
				}
				break;
			case 20:
				_localctx = new BUTBUTContext(_localctx);
				enterOuterAlt(_localctx, 20);
				{
				setState(1491);
				match(OpenTag);
				setState(1492);
				match(Identifier);
				setState(1493);
				match(Assign);
				setState(1494);
				match(StringLiteral);
				setState(1495);
				match(GT);
				setState(1499);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==OpenBrace) {
					{
					{
					setState(1496);
					match(OpenBrace);
					}
					}
					setState(1501);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1502);
				match(Identifier);
				setState(1503);
				match(Q);
				setState(1504);
				match(StringLiteral);
				setState(1505);
				match(Colon);
				setState(1506);
				match(StringLiteral);
				setState(1510);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CloseBrace) {
					{
					{
					setState(1507);
					match(CloseBrace);
					}
					}
					setState(1512);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1513);
				match(CloseTag);
				}
				break;
			case 21:
				_localctx = new IdetHtmlContext(_localctx);
				enterOuterAlt(_localctx, 21);
				{
				setState(1514);
				match(OpenTag);
				setState(1515);
				match(OpenParen);
				setState(1516);
				match(Identifier);
				setState(1517);
				match(CloseParen);
				setState(1518);
				match(Assign);
				setState(1519);
				match(StringLiteral);
				{
				setState(1520);
				match(Hash);
				setState(1521);
				match(Identifier);
				setState(1522);
				match(Assign);
				setState(1523);
				match(StringLiteral);
				setState(1524);
				match(GT);
				}
				setState(1529);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==GT) {
					{
					setState(1526);
					match(GT);
					setState(1527);
					match(Identifier);
					setState(1528);
					match(CloseTag);
					}
				}

				}
				break;
			case 22:
				_localctx = new NewForEdContext(_localctx);
				enterOuterAlt(_localctx, 22);
				{
				setState(1531);
				match(OpenTag);
				setState(1532);
				match(OpenParen);
				setState(1533);
				match(Identifier);
				setState(1534);
				match(CloseParen);
				setState(1535);
				match(Assign);
				setState(1536);
				match(StringLiteral);
				setState(1537);
				match(GT);
				setState(1538);
				match(Identifier);
				setState(1539);
				match(CloseTag);
				}
				break;
			case 23:
				_localctx = new NGTEMpALoContext(_localctx);
				enterOuterAlt(_localctx, 23);
				{
				setState(1540);
				match(Open);
				setState(1541);
				match(NgTemplate);
				setState(1542);
				match(Hash);
				setState(1543);
				match(Identifier);
				setState(1544);
				match(GT);
				}
				break;
			case 24:
				_localctx = new CloseeTContext(_localctx);
				enterOuterAlt(_localctx, 24);
				{
				setState(1545);
				match(OP);
				setState(1546);
				match(NgTemplate);
				setState(1547);
				match(GT);
				}
				break;
			case 25:
				_localctx = new HEADDContext(_localctx);
				enterOuterAlt(_localctx, 25);
				{
				setState(1548);
				match(OpenTag);
				setState(1549);
				match(GT);
				setState(1553);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==OpenBrace) {
					{
					{
					setState(1550);
					match(OpenBrace);
					}
					}
					setState(1555);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1556);
				match(Identifier);
				setState(1557);
				match(Q);
				setState(1558);
				match(StringLiteral);
				setState(1559);
				match(Colon);
				setState(1560);
				match(StringLiteral);
				setState(1564);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CloseBrace) {
					{
					{
					setState(1561);
					match(CloseBrace);
					}
					}
					setState(1566);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1567);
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
			setState(1570);
			match(OpenTag);
			setState(1571);
			match(ClassKeyword);
			setState(1572);
			match(Assign);
			setState(1576);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==StringLiteral) {
				{
				{
				setState(1573);
				match(StringLiteral);
				}
				}
				setState(1578);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1579);
			match(Close);
			setState(1581);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(1580);
				match(Identifier);
				}
			}

			setState(1583);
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
			setState(1585);
			match(OpenTag);
			setState(1586);
			match(NgTemplate);
			setState(1589);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Hash) {
				{
				setState(1587);
				match(Hash);
				setState(1588);
				match(Identifier);
				}
			}

			setState(1591);
			htmlContent();
			setState(1592);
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
			setState(1599); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					setState(1599);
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
						setState(1594);
						htmlElement();
						}
						break;
					case OpenParen:
					case OpenBrace:
					case OpenSquareBracket:
						{
						setState(1595);
						bindingExpression();
						}
						break;
					case Comment:
					case BlockComment:
						{
						setState(1596);
						comment();
						}
						break;
					case StringLiteral:
						{
						setState(1597);
						match(StringLiteral);
						}
						break;
					case TemplateLiteral:
						{
						setState(1598);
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
				setState(1601); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,208,_ctx);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponentmt4(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentStatementContext componentStatement() throws RecognitionException {
		ComponentStatementContext _localctx = new ComponentStatementContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_componentStatement);
		try {
			setState(1616);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AT:
				_localctx = new ComponentmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1603);
				match(AT);
				setState(1604);
				match(Identifier);
				setState(1611);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,209,_ctx) ) {
				case 1:
					{
					setState(1605);
					match(OpenParen);
					setState(1606);
					match(OpenBrace);
					setState(1607);
					componentBody();
					setState(1608);
					match(CloseBrace);
					setState(1609);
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
				setState(1613);
				importsStatement();
				}
				break;
			case Template:
				_localctx = new Componentmt3Context(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1614);
				templateStatement();
				}
				break;
			case Styles:
				_localctx = new Componentmt4Context(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1615);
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
			setState(1619);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Identifier) {
				{
				setState(1618);
				match(Identifier);
				}
			}

			setState(1622);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Imports) {
				{
				setState(1621);
				match(Imports);
				}
			}

			setState(1624);
			match(Colon);
			setState(1625);
			match(OpenSquareBracket);
			setState(1626);
			importSpecifier();
			setState(1631);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,213,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(1627);
					match(Comma);
					setState(1628);
					importSpecifier();
					}
					} 
				}
				setState(1633);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,213,_ctx);
			}
			setState(1635);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Comma) {
				{
				setState(1634);
				match(Comma);
				}
			}

			setState(1637);
			match(CloseSquareBracket);
			setState(1638);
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
			setState(1665);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,219,_ctx) ) {
			case 1:
				_localctx = new ComponentBodyRuContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1647);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 36802887612383270L) != 0) || _la==NgSwitchKeyword) {
					{
					setState(1645);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,215,_ctx) ) {
					case 1:
						{
						setState(1640);
						templateStatement();
						}
						break;
					case 2:
						{
						setState(1641);
						stylesStatement();
						}
						break;
					case 3:
						{
						setState(1642);
						importsStatement();
						}
						break;
					case 4:
						{
						setState(1643);
						htmlElement();
						}
						break;
					case 5:
						{
						setState(1644);
						angularDirective();
						}
						break;
					}
					}
					setState(1649);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1650);
				match(EOF);
				}
				break;
			case 2:
				_localctx = new ComponentBodyRu2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1661);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 108895670183150822L) != 0) || _la==Standalone || _la==NgSwitchKeyword) {
					{
					setState(1659);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,217,_ctx) ) {
					case 1:
						{
						setState(1651);
						selectorStatement();
						}
						break;
					case 2:
						{
						setState(1652);
						standaloneStatement();
						}
						break;
					case 3:
						{
						setState(1653);
						importsStatement();
						}
						break;
					case 4:
						{
						setState(1654);
						variableStatement();
						}
						break;
					case 5:
						{
						setState(1655);
						templateStatement();
						}
						break;
					case 6:
						{
						setState(1656);
						stylesStatement();
						}
						break;
					case 7:
						{
						setState(1657);
						htmlElement();
						}
						break;
					case 8:
						{
						setState(1658);
						angularDirective();
						}
						break;
					}
					}
					setState(1663);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1664);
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
			setState(1667);
			match(Standalone);
			setState(1668);
			match(Colon);
			setState(1669);
			match(BooleanLiteral);
			setState(1670);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlAttrBinding(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlAttributeContext htmlAttribute() throws RecognitionException {
		HtmlAttributeContext _localctx = new HtmlAttributeContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_htmlAttribute);
		try {
			setState(1678);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,220,_ctx) ) {
			case 1:
				_localctx = new HtmlAttrStringContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1672);
				match(Attribute);
				setState(1673);
				match(Assign);
				setState(1674);
				match(StringLiteral);
				}
				break;
			case 2:
				_localctx = new HtmlAttrBindingContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1675);
				match(Attribute);
				setState(1676);
				match(Assign);
				setState(1677);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgFordir(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AngularDirectiveContext angularDirective() throws RecognitionException {
		AngularDirectiveContext _localctx = new AngularDirectiveContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_angularDirective);
		try {
			setState(1684);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,221,_ctx) ) {
			case 1:
				_localctx = new NgIfElsedirContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1680);
				ngIfElseDirective();
				}
				break;
			case 2:
				_localctx = new NgFordirContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1681);
				ngForDirective();
				}
				break;
			case 3:
				_localctx = new AngularDirExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1682);
				angularDirectiveExpression();
				}
				break;
			case 4:
				_localctx = new NgForTrackByContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1683);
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
			setState(1697);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,223,_ctx) ) {
			case 1:
				_localctx = new NgIfElContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1686);
				match(NgIfKeyword);
				setState(1687);
				match(BindingExpression);
				setState(1690);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==NgIfElseKeyword) {
					{
					setState(1688);
					match(NgIfElseKeyword);
					setState(1689);
					match(BindingExpression);
					}
				}

				}
				break;
			case 2:
				_localctx = new NgIfEl2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1692);
				match(NgIfKeyword);
				setState(1693);
				match(Colon);
				setState(1694);
				match(BooleanLiteral);
				setState(1695);
				match(Comma);
				}
				break;
			case 3:
				_localctx = new ImpContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1696);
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
			setState(1699);
			match(NgForKeyword);
			setState(1700);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBindingCurly(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingExpressionContext bindingExpression() throws RecognitionException {
		BindingExpressionContext _localctx = new BindingExpressionContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_bindingExpression);
		try {
			setState(1714);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OpenBrace:
				_localctx = new BindingCurlyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1702);
				match(OpenBrace);
				setState(1703);
				expression();
				setState(1704);
				match(CloseBrace);
				}
				break;
			case OpenSquareBracket:
				_localctx = new BindingSquareContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1706);
				match(OpenSquareBracket);
				setState(1707);
				expression();
				setState(1708);
				match(CloseSquareBracket);
				}
				break;
			case OpenParen:
				_localctx = new BindingParenContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1710);
				match(OpenParen);
				setState(1711);
				expression();
				setState(1712);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExprArray(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_expression);
		try {
			setState(1724);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,225,_ctx) ) {
			case 1:
				_localctx = new ExprIdentifierContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1716);
				match(Identifier);
				}
				break;
			case 2:
				_localctx = new ExprNumberContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1717);
				match(NumericLiteral);
				}
				break;
			case 3:
				_localctx = new ExprStringContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1718);
				match(StringLiteral);
				}
				break;
			case 4:
				_localctx = new ExprBooleanContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(1719);
				match(BooleanLiteral);
				}
				break;
			case 5:
				_localctx = new ExprArrayContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(1720);
				arrayLiteral();
				}
				break;
			case 6:
				_localctx = new ExprObjectContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(1721);
				objectLiteral();
				}
				break;
			case 7:
				_localctx = new ExprBindingContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(1722);
				bindingExpression();
				}
				break;
			case 8:
				_localctx = new ExprThisContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(1723);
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
			setState(1742);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ClassKeyword:
				_localctx = new ClassstmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1726);
				match(ClassKeyword);
				setState(1727);
				match(Identifier);
				setState(1728);
				match(OpenBrace);
				setState(1733);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 562952100905984L) != 0)) {
					{
					setState(1731);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,226,_ctx) ) {
					case 1:
						{
						setState(1729);
						classMember();
						}
						break;
					case 2:
						{
						setState(1730);
						propertyAssignment();
						}
						break;
					}
					}
					setState(1735);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1736);
				match(CloseBrace);
				}
				break;
			case OpenTag:
				_localctx = new Classstmt2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1737);
				match(OpenTag);
				setState(1738);
				match(ClassKeyword);
				setState(1739);
				match(Assign);
				setState(1740);
				match(StringLiteral);
				setState(1741);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassMethod(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassMemberContext classMember() throws RecognitionException {
		ClassMemberContext _localctx = new ClassMemberContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_classMember);
		try {
			setState(1746);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,229,_ctx) ) {
			case 1:
				_localctx = new ClassMethodContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1744);
				methodDefinition();
				}
				break;
			case 2:
				_localctx = new ClassPropertyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1745);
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
			setState(1748);
			match(Identifier);
			setState(1749);
			match(OpenParen);
			setState(1751);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,230,_ctx) ) {
			case 1:
				{
				setState(1750);
				parameterList();
				}
				break;
			}
			setState(1753);
			match(CloseParen);
			setState(1754);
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
			setState(1775);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,236,_ctx) ) {
			case 1:
				_localctx = new PropertyWithTypeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1756);
				match(Identifier);
				setState(1758);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,231,_ctx) ) {
				case 1:
					{
					setState(1757);
					typeLiteral();
					}
					break;
				}
				setState(1760);
				match(SemiColon);
				}
				break;
			case 2:
				_localctx = new PropertyWithOptionalContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1762);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VarModifier) {
					{
					setState(1761);
					match(VarModifier);
					}
				}

				setState(1764);
				match(Identifier);
				setState(1766);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Assign) {
					{
					setState(1765);
					match(Assign);
					}
				}

				setState(1769);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,234,_ctx) ) {
				case 1:
					{
					setState(1768);
					value(0);
					}
					break;
				}
				setState(1772);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,235,_ctx) ) {
				case 1:
					{
					setState(1771);
					typeLiteral();
					}
					break;
				}
				setState(1774);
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
			setState(1777);
			match(Selector);
			setState(1778);
			match(Colon);
			setState(1779);
			match(StringLiteral);
			setState(1780);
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
			setState(1799);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,238,_ctx) ) {
			case 1:
				_localctx = new TemplateSimpleContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1782);
				match(Template);
				setState(1783);
				match(Colon);
				setState(1784);
				match(Brackit);
				setState(1788);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 47726596L) != 0)) {
					{
					{
					setState(1785);
					htmlElement();
					}
					}
					setState(1790);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1791);
				match(Brackit);
				setState(1792);
				match(Comma);
				}
				break;
			case 2:
				_localctx = new TemplateWithContentContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1793);
				match(Template);
				setState(1794);
				match(Colon);
				setState(1795);
				match(StringLiteral);
				setState(1796);
				templateContent();
				setState(1797);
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
			setState(1806); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(1806);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,239,_ctx) ) {
				case 1:
					{
					setState(1801);
					htmlElement();
					}
					break;
				case 2:
					{
					setState(1802);
					angularDirective();
					}
					break;
				case 3:
					{
					setState(1803);
					bindingExpression();
					}
					break;
				case 4:
					{
					setState(1804);
					comment();
					}
					break;
				case 5:
					{
					setState(1805);
					match(StringLiteral);
					}
					break;
				}
				}
				setState(1808); 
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
			setState(1810);
			match(Styles);
			setState(1811);
			match(Colon);
			setState(1813);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Comma) {
				{
				setState(1812);
				match(Comma);
				}
			}

			setState(1815);
			match(OpenSquareBracket);
			{
			setState(1816);
			match(StringLiteral);
			setState(1821);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(1817);
				match(Comma);
				setState(1818);
				match(StringLiteral);
				}
				}
				setState(1823);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
			setState(1824);
			match(CloseSquareBracket);
			setState(1826);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,243,_ctx) ) {
			case 1:
				{
				setState(1825);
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitNgSwitchExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AngularDirectiveExpressionContext angularDirectiveExpression() throws RecognitionException {
		AngularDirectiveExpressionContext _localctx = new AngularDirectiveExpressionContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_angularDirectiveExpression);
		try {
			setState(1834);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NgForKeyword:
				_localctx = new NgForExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1828);
				match(NgForKeyword);
				setState(1829);
				match(BindingExpression);
				}
				break;
			case NgIfKeyword:
				_localctx = new NgIfExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1830);
				match(NgIfKeyword);
				setState(1831);
				match(BindingExpression);
				}
				break;
			case NgSwitchKeyword:
				_localctx = new NgSwitchExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1832);
				match(NgSwitchKeyword);
				setState(1833);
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
			setState(1836);
			match(NgForTrackByKeyword);
			setState(1837);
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
			setState(1861);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,247,_ctx) ) {
			case 1:
				_localctx = new ProductsarrContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1839);
				match(OpenSquareBracket);
				setState(1840);
				productItem();
				setState(1845);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1841);
					match(Comma);
					setState(1842);
					productItem();
					}
					}
					setState(1847);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1848);
				match(CloseSquareBracket);
				}
				break;
			case 2:
				_localctx = new Productsarr2Context(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1850);
				match(OpenSquareBracket);
				setState(1851);
				productItem();
				setState(1856);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(1852);
					match(Comma);
					setState(1853);
					productItem();
					}
					}
					setState(1858);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(1859);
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
			setState(1864);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OpenBrace) {
				{
				setState(1863);
				match(OpenBrace);
				}
			}

			setState(1866);
			productProperty();
			setState(1871);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,249,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(1867);
					match(Comma);
					setState(1868);
					productProperty();
					}
					} 
				}
				setState(1873);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,249,_ctx);
			}
			setState(1875);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CloseBrace) {
				{
				setState(1874);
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
			setState(1893);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,252,_ctx) ) {
			case 1:
				_localctx = new Thisexpr2Context(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(1878);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Identifier) {
					{
					setState(1877);
					iden();
					}
				}

				setState(1880);
				match(This);
				setState(1881);
				match(Dot);
				setState(1882);
				match(Identifier);
				setState(1883);
				match(Dot);
				setState(1884);
				match(Identifier);
				}
				break;
			case 2:
				_localctx = new NewnewnewnewContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(1885);
				match(This);
				setState(1886);
				match(Dot);
				setState(1887);
				match(Identifier);
				setState(1888);
				match(Dot);
				setState(1889);
				functionStatement();
				}
				break;
			case 3:
				_localctx = new ThisexprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(1890);
				match(This);
				setState(1891);
				match(Dot);
				setState(1892);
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
			setState(1895);
			match(StateKeyword);
			setState(1896);
			match(Identifier);
			setState(1897);
			match(OpenBrace);
			setState(1901);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,253,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(1898);
					moduleElement();
					}
					} 
				}
				setState(1903);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,253,_ctx);
			}
			setState(1904);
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
			setState(1906);
			match(UpdateKeyword);
			setState(1907);
			match(Identifier);
			setState(1908);
			match(OpenParen);
			setState(1910);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,254,_ctx) ) {
			case 1:
				{
				setState(1909);
				parameterList();
				}
				break;
			}
			setState(1912);
			match(CloseParen);
			setState(1913);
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
			setState(1915);
			match(SelectorKeyword);
			setState(1916);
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
			setState(1918);
			match(RouterLinkKeyword);
			setState(1919);
			match(Assign);
			setState(1920);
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
			setState(1922);
			match(RouterDot);
			setState(1923);
			match(Navigate);
			setState(1924);
			match(OpenParen);
			setState(1926);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,255,_ctx) ) {
			case 1:
				{
				setState(1925);
				parameterList();
				}
				break;
			}
			setState(1928);
			match(CloseParen);
			setState(1929);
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
			setState(1931);
			match(AddProductKeyword);
			setState(1932);
			productObject();
			setState(1933);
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
			setState(1935);
			match(UpdateProductKeyword);
			setState(1936);
			match(Identifier);
			setState(1937);
			productObject();
			setState(1938);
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
			setState(1940);
			match(DeleteProductKeyword);
			setState(1941);
			match(Identifier);
			setState(1942);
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
		"\u0004\u0001W\u0799\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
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
		"\u0003\u0007\u0121\b\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u0125\b"+
		"\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u0129\b\u0007\n\u0007\f\u0007"+
		"\u012c\t\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u0132\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u0142\b\u0007\u0001\u0007"+
		"\u0003\u0007\u0145\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u014a\b\u0007\u0001\u0007\u0003\u0007\u014d\b\u0007\u0001\u0007\u0003"+
		"\u0007\u0150\b\u0007\u0001\u0007\u0003\u0007\u0153\b\u0007\u0001\u0007"+
		"\u0003\u0007\u0156\b\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u015a\b"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003"+
		"\u0007\u0161\b\u0007\u0003\u0007\u0163\b\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u0167\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u016c\b\u0007\u0001\u0007\u0003\u0007\u016f\b\u0007\u0001\u0007\u0003"+
		"\u0007\u0172\b\u0007\u0001\u0007\u0003\u0007\u0175\b\u0007\u0001\u0007"+
		"\u0003\u0007\u0178\b\u0007\u0003\u0007\u017a\b\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u0182"+
		"\b\u0007\n\u0007\f\u0007\u0185\t\u0007\u0003\u0007\u0187\b\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u0192\b\u0007\u0001\u0007\u0005"+
		"\u0007\u0195\b\u0007\n\u0007\f\u0007\u0198\t\u0007\u0001\u0007\u0003\u0007"+
		"\u019b\b\u0007\u0001\u0007\u0003\u0007\u019e\b\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003"+
		"\u0007\u01a7\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u01ac"+
		"\b\u0007\u0001\u0007\u0003\u0007\u01af\b\u0007\u0001\u0007\u0003\u0007"+
		"\u01b2\b\u0007\u0001\u0007\u0003\u0007\u01b5\b\u0007\u0001\u0007\u0003"+
		"\u0007\u01b8\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0005\u0007\u01dd\b\u0007\n\u0007\f\u0007\u01e0\t\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u01ee\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0003\u0007\u01f7\b\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u0206\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u0216\b\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u0223\b\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u022b\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u0231\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\t\u0005\t\u0242\b\t\n\t\f\t\u0245\t\t\u0001\t\u0001\t\u0005\t\u0249\b"+
		"\t\n\t\f\t\u024c\t\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0003\n\u0255\b\n\u0001\n\u0003\n\u0258\b\n\u0001\n\u0005\n\u025b\b"+
		"\n\n\n\f\n\u025e\t\n\u0001\n\u0001\n\u0001\n\u0003\n\u0263\b\n\u0001\n"+
		"\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0005\n\u0270\b\n\n\n\f\n\u0273\t\n\u0001\n\u0001\n\u0001\n"+
		"\u0001\n\u0005\n\u0279\b\n\n\n\f\n\u027c\t\n\u0001\n\u0001\n\u0003\n\u0280"+
		"\b\n\u0001\u000b\u0001\u000b\u0003\u000b\u0284\b\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0003\u000b\u0289\b\u000b\u0001\u000b\u0003\u000b\u028c"+
		"\b\u000b\u0001\u000b\u0003\u000b\u028f\b\u000b\u0001\u000b\u0003\u000b"+
		"\u0292\b\u000b\u0001\u000b\u0003\u000b\u0295\b\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0003\u000b\u02a0\b\u000b\u0001\u000b\u0005\u000b\u02a3"+
		"\b\u000b\n\u000b\f\u000b\u02a6\t\u000b\u0001\u000b\u0003\u000b\u02a9\b"+
		"\u000b\u0001\u000b\u0003\u000b\u02ac\b\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r"+
		"\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0005\r\u02be\b\r\n\r\f\r\u02c1"+
		"\t\r\u0001\r\u0001\r\u0001\r\u0003\r\u02c6\b\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0004\u000e\u02cb\b\u000e\u000b\u000e\f\u000e\u02cc\u0001"+
		"\u000f\u0001\u000f\u0003\u000f\u02d1\b\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0003\u000f\u02d6\b\u000f\u0005\u000f\u02d8\b\u000f\n\u000f\f\u000f"+
		"\u02db\t\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0005\u0010\u02e4\b\u0010\n\u0010\f\u0010\u02e7"+
		"\t\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u02eb\b\u0010\n\u0010\f\u0010"+
		"\u02ee\t\u0010\u0003\u0010\u02f0\b\u0010\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0003\u0011\u02f6\b\u0011\u0001\u0011\u0003\u0011\u02f9"+
		"\b\u0011\u0001\u0011\u0003\u0011\u02fc\b\u0011\u0001\u0011\u0005\u0011"+
		"\u02ff\b\u0011\n\u0011\f\u0011\u0302\t\u0011\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u0306\b\u0011\u0001\u0011\u0003\u0011\u0309\b\u0011\u0001\u0011"+
		"\u0005\u0011\u030c\b\u0011\n\u0011\f\u0011\u030f\t\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u0313\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u0319\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u031f\b\u0011\u0001\u0011\u0003\u0011\u0322\b\u0011"+
		"\u0003\u0011\u0324\b\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0003\u0013\u033c\b\u0013\u0001\u0013\u0003\u0013\u033f\b\u0013\u0003"+
		"\u0013\u0341\b\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u0346"+
		"\b\u0013\n\u0013\f\u0013\u0349\t\u0013\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0005\u0014\u034f\b\u0014\n\u0014\f\u0014\u0352\t\u0014\u0003"+
		"\u0014\u0354\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0005\u0014\u035b\b\u0014\n\u0014\f\u0014\u035e\t\u0014\u0003\u0014"+
		"\u0360\b\u0014\u0001\u0014\u0003\u0014\u0363\b\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0003\u0015\u0368\b\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0003\u0015\u036d\b\u0015\u0005\u0015\u036f\b\u0015\n\u0015\f\u0015"+
		"\u0372\t\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0005\u0015\u037a\b\u0015\n\u0015\f\u0015\u037d\t\u0015\u0003"+
		"\u0015\u037f\b\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0384"+
		"\b\u0015\u0005\u0015\u0386\b\u0015\n\u0015\f\u0015\u0389\t\u0015\u0001"+
		"\u0015\u0003\u0015\u038c\b\u0015\u0001\u0015\u0005\u0015\u038f\b\u0015"+
		"\n\u0015\f\u0015\u0392\t\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0396"+
		"\b\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0003\u0017\u03a4\b\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0003\u0017\u03aa\b\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u03ae"+
		"\b\u0017\u0001\u0017\u0003\u0017\u03b1\b\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0003\u0017\u03b7\b\u0017\u0003\u0017\u03b9\b"+
		"\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u03bf"+
		"\b\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u03c3\b\u0018\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0005\u0019"+
		"\u03cb\b\u0019\n\u0019\f\u0019\u03ce\t\u0019\u0001\u0019\u0003\u0019\u03d1"+
		"\b\u0019\u0001\u0019\u0005\u0019\u03d4\b\u0019\n\u0019\f\u0019\u03d7\t"+
		"\u0019\u0003\u0019\u03d9\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003"+
		"\u0019\u03ea\b\u0019\u0001\u0019\u0003\u0019\u03ed\b\u0019\u0001\u0019"+
		"\u0003\u0019\u03f0\b\u0019\u0001\u0019\u0003\u0019\u03f3\b\u0019\u0001"+
		"\u0019\u0003\u0019\u03f6\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0003\u0019\u03fd\b\u0019\u0001\u0019\u0003\u0019\u0400"+
		"\b\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0005\u001a\u0406"+
		"\b\u001a\n\u001a\f\u001a\u0409\t\u001a\u0003\u001a\u040b\b\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u0412"+
		"\b\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u0418"+
		"\b\u001c\u0005\u001c\u041a\b\u001c\n\u001c\f\u001c\u041d\t\u001c\u0003"+
		"\u001c\u041f\b\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0003"+
		"\u001d\u0425\b\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u042a"+
		"\b\u001e\n\u001e\f\u001e\u042d\t\u001e\u0003\u001e\u042f\b\u001e\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0003\u001f\u0435\b\u001f\u0001"+
		"\u001f\u0003\u001f\u0438\b\u001f\u0001\u001f\u0003\u001f\u043b\b\u001f"+
		"\u0001\u001f\u0003\u001f\u043e\b\u001f\u0001 \u0001 \u0001 \u0001 \u0001"+
		"!\u0001!\u0001!\u0001!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\""+
		"\u0001\"\u0003\"\u044f\b\"\u0003\"\u0451\b\"\u0001\"\u0003\"\u0454\b\""+
		"\u0001\"\u0001\"\u0005\"\u0458\b\"\n\"\f\"\u045b\t\"\u0001\"\u0003\"\u045e"+
		"\b\"\u0001\"\u0003\"\u0461\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\""+
		"\u0001\"\u0001\"\u0003\"\u046a\b\"\u0001\"\u0003\"\u046d\b\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0003\"\u0473\b\"\u0001\"\u0001\"\u0003\"\u0477\b\""+
		"\u0003\"\u0479\b\"\u0001\"\u0003\"\u047c\b\"\u0001\"\u0003\"\u047f\b\""+
		"\u0001\"\u0003\"\u0482\b\"\u0001\"\u0001\"\u0003\"\u0486\b\"\u0001\"\u0003"+
		"\"\u0489\b\"\u0001\"\u0001\"\u0001\"\u0003\"\u048e\b\"\u0001\"\u0003\""+
		"\u0491\b\"\u0001\"\u0003\"\u0494\b\"\u0001\"\u0003\"\u0497\b\"\u0001\""+
		"\u0003\"\u049a\b\"\u0001\"\u0005\"\u049d\b\"\n\"\f\"\u04a0\t\"\u0001\""+
		"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u04aa"+
		"\b\"\u0003\"\u04ac\b\"\u0001\"\u0003\"\u04af\b\"\u0001\"\u0001\"\u0005"+
		"\"\u04b3\b\"\n\"\f\"\u04b6\t\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\""+
		"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u04c2\b\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0003\"\u04c9\b\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0003\"\u04cf\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u04d5\b\""+
		"\u0001\"\u0001\"\u0001\"\u0005\"\u04da\b\"\n\"\f\"\u04dd\t\"\u0003\"\u04df"+
		"\b\"\u0003\"\u04e1\b\"\u0001#\u0001#\u0001#\u0001#\u0001#\u0003#\u04e8"+
		"\b#\u0001$\u0001$\u0003$\u04ec\b$\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0005"+
		"%\u04fd\b%\n%\f%\u0500\t%\u0001%\u0001%\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0005&\u0509\b&\n&\f&\u050c\t&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005"+
		"&\u0513\b&\n&\f&\u0516\t&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u051d"+
		"\b&\n&\f&\u0520\t&\u0001&\u0001&\u0001&\u0005&\u0525\b&\n&\f&\u0528\t"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u052f\b&\n&\f&\u0532\t&\u0001"+
		"&\u0001&\u0003&\u0536\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005"+
		"&\u053e\b&\n&\f&\u0541\t&\u0001&\u0001&\u0001&\u0001&\u0005&\u0547\b&"+
		"\n&\f&\u054a\t&\u0003&\u054c\b&\u0001&\u0005&\u054f\b&\n&\f&\u0552\t&"+
		"\u0001&\u0003&\u0555\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0005&\u056b\b&\n&\f&\u056e\t&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0003&\u0576\b&\u0001&\u0001&\u0003&\u057a\b&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003&\u0585"+
		"\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0005&\u05da\b&\n&\f&\u05dd\t&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0005&\u05e5\b&\n&\f&\u05e8\t&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0003&\u05fa\b&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u0610\b&\n&\f&\u0613\t&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u061b\b&\n&\f&\u061e\t&\u0001"+
		"&\u0003&\u0621\b&\u0001\'\u0001\'\u0001\'\u0001\'\u0005\'\u0627\b\'\n"+
		"\'\f\'\u062a\t\'\u0001\'\u0001\'\u0003\'\u062e\b\'\u0001\'\u0001\'\u0001"+
		"(\u0001(\u0001(\u0001(\u0003(\u0636\b(\u0001(\u0001(\u0001(\u0001)\u0001"+
		")\u0001)\u0001)\u0001)\u0004)\u0640\b)\u000b)\f)\u0641\u0001*\u0001*\u0001"+
		"*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u064c\b*\u0001*\u0001*\u0001"+
		"*\u0003*\u0651\b*\u0001+\u0003+\u0654\b+\u0001+\u0003+\u0657\b+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0005+\u065e\b+\n+\f+\u0661\t+\u0001+\u0003"+
		"+\u0664\b+\u0001+\u0001+\u0001+\u0001,\u0001,\u0001,\u0001,\u0001,\u0005"+
		",\u066e\b,\n,\f,\u0671\t,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0005,\u067c\b,\n,\f,\u067f\t,\u0001,\u0003,\u0682\b,"+
		"\u0001-\u0001-\u0001-\u0001-\u0001-\u0001.\u0001.\u0001.\u0001.\u0001"+
		".\u0001.\u0003.\u068f\b.\u0001/\u0001/\u0001/\u0001/\u0003/\u0695\b/\u0001"+
		"0\u00010\u00010\u00010\u00030\u069b\b0\u00010\u00010\u00010\u00010\u0001"+
		"0\u00030\u06a2\b0\u00011\u00011\u00011\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00012\u00012\u00012\u00012\u00012\u00012\u00032\u06b3\b2\u0001"+
		"3\u00013\u00013\u00013\u00013\u00013\u00013\u00013\u00033\u06bd\b3\u0001"+
		"4\u00014\u00014\u00014\u00014\u00054\u06c4\b4\n4\f4\u06c7\t4\u00014\u0001"+
		"4\u00014\u00014\u00014\u00014\u00034\u06cf\b4\u00015\u00015\u00035\u06d3"+
		"\b5\u00016\u00016\u00016\u00036\u06d8\b6\u00016\u00016\u00016\u00017\u0001"+
		"7\u00037\u06df\b7\u00017\u00017\u00037\u06e3\b7\u00017\u00017\u00037\u06e7"+
		"\b7\u00017\u00037\u06ea\b7\u00017\u00037\u06ed\b7\u00017\u00037\u06f0"+
		"\b7\u00018\u00018\u00018\u00018\u00018\u00019\u00019\u00019\u00019\u0005"+
		"9\u06fb\b9\n9\f9\u06fe\t9\u00019\u00019\u00019\u00019\u00019\u00019\u0001"+
		"9\u00019\u00039\u0708\b9\u0001:\u0001:\u0001:\u0001:\u0001:\u0004:\u070f"+
		"\b:\u000b:\f:\u0710\u0001;\u0001;\u0001;\u0003;\u0716\b;\u0001;\u0001"+
		";\u0001;\u0001;\u0005;\u071c\b;\n;\f;\u071f\t;\u0001;\u0001;\u0003;\u0723"+
		"\b;\u0001<\u0001<\u0001<\u0001<\u0001<\u0001<\u0003<\u072b\b<\u0001=\u0001"+
		"=\u0001=\u0001>\u0001>\u0001>\u0001>\u0005>\u0734\b>\n>\f>\u0737\t>\u0001"+
		">\u0001>\u0001>\u0001>\u0001>\u0001>\u0005>\u073f\b>\n>\f>\u0742\t>\u0001"+
		">\u0001>\u0003>\u0746\b>\u0001?\u0003?\u0749\b?\u0001?\u0001?\u0001?\u0005"+
		"?\u074e\b?\n?\f?\u0751\t?\u0001?\u0003?\u0754\b?\u0001@\u0003@\u0757\b"+
		"@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001"+
		"@\u0001@\u0001@\u0001@\u0003@\u0766\b@\u0001A\u0001A\u0001A\u0001A\u0005"+
		"A\u076c\bA\nA\fA\u076f\tA\u0001A\u0001A\u0001B\u0001B\u0001B\u0001B\u0003"+
		"B\u0777\bB\u0001B\u0001B\u0001B\u0001C\u0001C\u0001C\u0001D\u0001D\u0001"+
		"D\u0001D\u0001E\u0001E\u0001E\u0001E\u0003E\u0787\bE\u0001E\u0001E\u0001"+
		"E\u0001F\u0001F\u0001F\u0001F\u0001G\u0001G\u0001G\u0001G\u0001G\u0001"+
		"H\u0001H\u0001H\u0001H\u0001H\u0000\u0001&I\u0000\u0002\u0004\u0006\b"+
		"\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02"+
		"468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086\u0088"+
		"\u008a\u008c\u008e\u0090\u0000\u0000\u08df\u0000\u0095\u0001\u0000\u0000"+
		"\u0000\u0002\u00ad\u0001\u0000\u0000\u0000\u0004\u00af\u0001\u0000\u0000"+
		"\u0000\u0006\u00b8\u0001\u0000\u0000\u0000\b\u00db\u0001\u0000\u0000\u0000"+
		"\n\u00df\u0001\u0000\u0000\u0000\f\u010a\u0001\u0000\u0000\u0000\u000e"+
		"\u0230\u0001\u0000\u0000\u0000\u0010\u0232\u0001\u0000\u0000\u0000\u0012"+
		"\u023e\u0001\u0000\u0000\u0000\u0014\u027f\u0001\u0000\u0000\u0000\u0016"+
		"\u0281\u0001\u0000\u0000\u0000\u0018\u02b0\u0001\u0000\u0000\u0000\u001a"+
		"\u02c5\u0001\u0000\u0000\u0000\u001c\u02c7\u0001\u0000\u0000\u0000\u001e"+
		"\u02d0\u0001\u0000\u0000\u0000 \u02ef\u0001\u0000\u0000\u0000\"\u0323"+
		"\u0001\u0000\u0000\u0000$\u0325\u0001\u0000\u0000\u0000&\u0340\u0001\u0000"+
		"\u0000\u0000(\u0362\u0001\u0000\u0000\u0000*\u0395\u0001\u0000\u0000\u0000"+
		",\u0397\u0001\u0000\u0000\u0000.\u03b8\u0001\u0000\u0000\u00000\u03ba"+
		"\u0001\u0000\u0000\u00002\u03ff\u0001\u0000\u0000\u00004\u0401\u0001\u0000"+
		"\u0000\u00006\u0411\u0001\u0000\u0000\u00008\u0413\u0001\u0000\u0000\u0000"+
		":\u0424\u0001\u0000\u0000\u0000<\u042e\u0001\u0000\u0000\u0000>\u043d"+
		"\u0001\u0000\u0000\u0000@\u043f\u0001\u0000\u0000\u0000B\u0443\u0001\u0000"+
		"\u0000\u0000D\u04e0\u0001\u0000\u0000\u0000F\u04e2\u0001\u0000\u0000\u0000"+
		"H\u04eb\u0001\u0000\u0000\u0000J\u04ed\u0001\u0000\u0000\u0000L\u0620"+
		"\u0001\u0000\u0000\u0000N\u0622\u0001\u0000\u0000\u0000P\u0631\u0001\u0000"+
		"\u0000\u0000R\u063f\u0001\u0000\u0000\u0000T\u0650\u0001\u0000\u0000\u0000"+
		"V\u0653\u0001\u0000\u0000\u0000X\u0681\u0001\u0000\u0000\u0000Z\u0683"+
		"\u0001\u0000\u0000\u0000\\\u068e\u0001\u0000\u0000\u0000^\u0694\u0001"+
		"\u0000\u0000\u0000`\u06a1\u0001\u0000\u0000\u0000b\u06a3\u0001\u0000\u0000"+
		"\u0000d\u06b2\u0001\u0000\u0000\u0000f\u06bc\u0001\u0000\u0000\u0000h"+
		"\u06ce\u0001\u0000\u0000\u0000j\u06d2\u0001\u0000\u0000\u0000l\u06d4\u0001"+
		"\u0000\u0000\u0000n\u06ef\u0001\u0000\u0000\u0000p\u06f1\u0001\u0000\u0000"+
		"\u0000r\u0707\u0001\u0000\u0000\u0000t\u070e\u0001\u0000\u0000\u0000v"+
		"\u0712\u0001\u0000\u0000\u0000x\u072a\u0001\u0000\u0000\u0000z\u072c\u0001"+
		"\u0000\u0000\u0000|\u0745\u0001\u0000\u0000\u0000~\u0748\u0001\u0000\u0000"+
		"\u0000\u0080\u0765\u0001\u0000\u0000\u0000\u0082\u0767\u0001\u0000\u0000"+
		"\u0000\u0084\u0772\u0001\u0000\u0000\u0000\u0086\u077b\u0001\u0000\u0000"+
		"\u0000\u0088\u077e\u0001\u0000\u0000\u0000\u008a\u0782\u0001\u0000\u0000"+
		"\u0000\u008c\u078b\u0001\u0000\u0000\u0000\u008e\u078f\u0001\u0000\u0000"+
		"\u0000\u0090\u0794\u0001\u0000\u0000\u0000\u0092\u0094\u0003\u0002\u0001"+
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
		"\u00058\u0000\u0000\u0113\u0231\u0001\u0000\u0000\u0000\u0114\u0231\u0003"+
		"\u0012\t\u0000\u0115\u0231\u0003\u0018\f\u0000\u0116\u0231\u0003,\u0016"+
		"\u0000\u0117\u0118\u0005\n\u0000\u0000\u0118\u0119\u00051\u0000\u0000"+
		"\u0119\u011a\u00056\u0000\u0000\u011a\u011b\u0005\u001d\u0000\u0000\u011b"+
		"\u011c\u0003.\u0017\u0000\u011c\u012a\u00059\u0000\u0000\u011d\u011e\u0005"+
		"1\u0000\u0000\u011e\u0121\u00057\u0000\u0000\u011f\u0121\u0003.\u0017"+
		"\u0000\u0120\u011d\u0001\u0000\u0000\u0000\u0120\u011f\u0001\u0000\u0000"+
		"\u0000\u0121\u0124\u0001\u0000\u0000\u0000\u0122\u0125\u0003\u0080@\u0000"+
		"\u0123\u0125\u00032\u0019\u0000\u0124\u0122\u0001\u0000\u0000\u0000\u0124"+
		"\u0123\u0001\u0000\u0000\u0000\u0125\u0126\u0001\u0000\u0000\u0000\u0126"+
		"\u0127\u00059\u0000\u0000\u0127\u0129\u0001\u0000\u0000\u0000\u0128\u0120"+
		"\u0001\u0000\u0000\u0000\u0129\u012c\u0001\u0000\u0000\u0000\u012a\u0128"+
		"\u0001\u0000\u0000\u0000\u012a\u012b\u0001\u0000\u0000\u0000\u012b\u0131"+
		"\u0001\u0000\u0000\u0000\u012c\u012a\u0001\u0000\u0000\u0000\u012d\u0132"+
		"\u0003.\u0017\u0000\u012e\u012f\u00051\u0000\u0000\u012f\u0130\u00057"+
		"\u0000\u0000\u0130\u0132\u00051\u0000\u0000\u0131\u012d\u0001\u0000\u0000"+
		"\u0000\u0131\u012e\u0001\u0000\u0000\u0000\u0131\u0132\u0001\u0000\u0000"+
		"\u0000\u0132\u0133\u0001\u0000\u0000\u0000\u0133\u0134\u00059\u0000\u0000"+
		"\u0134\u0135\u0005\u001e\u0000\u0000\u0135\u0136\u00058\u0000\u0000\u0136"+
		"\u0231\u0001\u0000\u0000\u0000\u0137\u0138\u0005\n\u0000\u0000\u0138\u0139"+
		"\u00051\u0000\u0000\u0139\u013a\u00056\u0000\u0000\u013a\u013b\u0003*"+
		"\u0015\u0000\u013b\u013c\u0003\u0010\b\u0000\u013c\u013d\u0003*\u0015"+
		"\u0000\u013d\u0231\u0001\u0000\u0000\u0000\u013e\u013f\u00051\u0000\u0000"+
		"\u013f\u0142\u00057\u0000\u0000\u0140\u0142\u0003.\u0017\u0000\u0141\u013e"+
		"\u0001\u0000\u0000\u0000\u0141\u0140\u0001\u0000\u0000\u0000\u0141\u0142"+
		"\u0001\u0000\u0000\u0000\u0142\u0144\u0001\u0000\u0000\u0000\u0143\u0145"+
		"\u0005\n\u0000\u0000\u0144\u0143\u0001\u0000\u0000\u0000\u0144\u0145\u0001"+
		"\u0000\u0000\u0000\u0145\u0146\u0001\u0000\u0000\u0000\u0146\u0147\u0005"+
		"1\u0000\u0000\u0147\u0149\u00056\u0000\u0000\u0148\u014a\u0003&\u0013"+
		"\u0000\u0149\u0148\u0001\u0000\u0000\u0000\u0149\u014a\u0001\u0000\u0000"+
		"\u0000\u014a\u014c\u0001\u0000\u0000\u0000\u014b\u014d\u0003\u0080@\u0000"+
		"\u014c\u014b\u0001\u0000\u0000\u0000\u014c\u014d\u0001\u0000\u0000\u0000"+
		"\u014d\u014f\u0001\u0000\u0000\u0000\u014e\u0150\u0005\u0006\u0000\u0000"+
		"\u014f\u014e\u0001\u0000\u0000\u0000\u014f\u0150\u0001\u0000\u0000\u0000"+
		"\u0150\u0152\u0001\u0000\u0000\u0000\u0151\u0153\u00058\u0000\u0000\u0152"+
		"\u0151\u0001\u0000\u0000\u0000\u0152\u0153\u0001\u0000\u0000\u0000\u0153"+
		"\u0155\u0001\u0000\u0000\u0000\u0154\u0156\u0005\u001e\u0000\u0000\u0155"+
		"\u0154\u0001\u0000\u0000\u0000\u0155\u0156\u0001\u0000\u0000\u0000\u0156"+
		"\u0231\u0001\u0000\u0000\u0000\u0157\u0158\u00051\u0000\u0000\u0158\u015a"+
		"\u00057\u0000\u0000\u0159\u0157\u0001\u0000\u0000\u0000\u0159\u015a\u0001"+
		"\u0000\u0000\u0000\u015a\u015b\u0001\u0000\u0000\u0000\u015b\u015c\u0005"+
		"1\u0000\u0000\u015c\u0162\u0005@\u0000\u0000\u015d\u015e\u0003&\u0013"+
		"\u0000\u015e\u0160\u00056\u0000\u0000\u015f\u0161\u0003&\u0013\u0000\u0160"+
		"\u015f\u0001\u0000\u0000\u0000\u0160\u0161\u0001\u0000\u0000\u0000\u0161"+
		"\u0163\u0001\u0000\u0000\u0000\u0162\u015d\u0001\u0000\u0000\u0000\u0162"+
		"\u0163\u0001\u0000\u0000\u0000\u0163\u0164\u0001\u0000\u0000\u0000\u0164"+
		"\u0231\u00058\u0000\u0000\u0165\u0167\u0005\n\u0000\u0000\u0166\u0165"+
		"\u0001\u0000\u0000\u0000\u0166\u0167\u0001\u0000\u0000\u0000\u0167\u0168"+
		"\u0001\u0000\u0000\u0000\u0168\u0169\u00051\u0000\u0000\u0169\u016b\u0005"+
		"6\u0000\u0000\u016a\u016c\u0003&\u0013\u0000\u016b\u016a\u0001\u0000\u0000"+
		"\u0000\u016b\u016c\u0001\u0000\u0000\u0000\u016c\u016e\u0001\u0000\u0000"+
		"\u0000\u016d\u016f\u0003\u0080@\u0000\u016e\u016d\u0001\u0000\u0000\u0000"+
		"\u016e\u016f\u0001\u0000\u0000\u0000\u016f\u0171\u0001\u0000\u0000\u0000"+
		"\u0170\u0172\u0005\u0006\u0000\u0000\u0171\u0170\u0001\u0000\u0000\u0000"+
		"\u0171\u0172\u0001\u0000\u0000\u0000\u0172\u0174\u0001\u0000\u0000\u0000"+
		"\u0173\u0175\u00058\u0000\u0000\u0174\u0173\u0001\u0000\u0000\u0000\u0174"+
		"\u0175\u0001\u0000\u0000\u0000\u0175\u0177\u0001\u0000\u0000\u0000\u0176"+
		"\u0178\u0005\u001e\u0000\u0000\u0177\u0176\u0001\u0000\u0000\u0000\u0177"+
		"\u0178\u0001\u0000\u0000\u0000\u0178\u017a\u0001\u0000\u0000\u0000\u0179"+
		"\u0166\u0001\u0000\u0000\u0000\u0179\u017a\u0001\u0000\u0000\u0000\u017a"+
		"\u0186\u0001\u0000\u0000\u0000\u017b\u017c\u0003\u0080@\u0000\u017c\u017d"+
		"\u00056\u0000\u0000\u017d\u0183\u0005\u001d\u0000\u0000\u017e\u017f\u0003"+
		".\u0017\u0000\u017f\u0180\u00059\u0000\u0000\u0180\u0182\u0001\u0000\u0000"+
		"\u0000\u0181\u017e\u0001\u0000\u0000\u0000\u0182\u0185\u0001\u0000\u0000"+
		"\u0000\u0183\u0181\u0001\u0000\u0000\u0000\u0183\u0184\u0001\u0000\u0000"+
		"\u0000\u0184\u0187\u0001\u0000\u0000\u0000\u0185\u0183\u0001\u0000\u0000"+
		"\u0000\u0186\u017b\u0001\u0000\u0000\u0000\u0186\u0187\u0001\u0000\u0000"+
		"\u0000\u0187\u0188\u0001\u0000\u0000\u0000\u0188\u0189\u00051\u0000\u0000"+
		"\u0189\u018a\u0005\u001b\u0000\u0000\u018a\u018b\u0005\u0012\u0000\u0000"+
		"\u018b\u018c\u00056\u0000\u0000\u018c\u018d\u0005\b\u0000\u0000\u018d"+
		"\u018e\u0005\u0012\u0000\u0000\u018e\u018f\u0005\u0006\u0000\u0000\u018f"+
		"\u0191\u00051\u0000\u0000\u0190\u0192\u0005;\u0000\u0000\u0191\u0190\u0001"+
		"\u0000\u0000\u0000\u0191\u0192\u0001\u0000\u0000\u0000\u0192\u0196\u0001"+
		"\u0000\u0000\u0000\u0193\u0195\u00056\u0000\u0000\u0194\u0193\u0001\u0000"+
		"\u0000\u0000\u0195\u0198\u0001\u0000\u0000\u0000\u0196\u0194\u0001\u0000"+
		"\u0000\u0000\u0196\u0197\u0001\u0000\u0000\u0000\u0197\u019a\u0001\u0000"+
		"\u0000\u0000\u0198\u0196\u0001\u0000\u0000\u0000\u0199\u019b\u00051\u0000"+
		"\u0000\u019a\u0199\u0001\u0000\u0000\u0000\u019a\u019b\u0001\u0000\u0000"+
		"\u0000\u019b\u019d\u0001\u0000\u0000\u0000\u019c\u019e\u0003\u0080@\u0000"+
		"\u019d\u019c\u0001\u0000\u0000\u0000\u019d\u019e\u0001\u0000\u0000\u0000"+
		"\u019e\u019f\u0001\u0000\u0000\u0000\u019f\u01a0\u0005\u001c\u0000\u0000"+
		"\u01a0\u0231\u00058\u0000\u0000\u01a1\u0231\u0003*\u0015\u0000\u01a2\u01a3"+
		"\u0005\u001d\u0000\u0000\u01a3\u01a4\u00051\u0000\u0000\u01a4\u01a6\u0005"+
		"\u0006\u0000\u0000\u01a5\u01a7\u0005\n\u0000\u0000\u01a6\u01a5\u0001\u0000"+
		"\u0000\u0000\u01a6\u01a7\u0001\u0000\u0000\u0000\u01a7\u01a8\u0001\u0000"+
		"\u0000\u0000\u01a8\u01a9\u00051\u0000\u0000\u01a9\u01ab\u00056\u0000\u0000"+
		"\u01aa\u01ac\u0003&\u0013\u0000\u01ab\u01aa\u0001\u0000\u0000\u0000\u01ab"+
		"\u01ac\u0001\u0000\u0000\u0000\u01ac\u01ae\u0001\u0000\u0000\u0000\u01ad"+
		"\u01af\u00032\u0019\u0000\u01ae\u01ad\u0001\u0000\u0000\u0000\u01ae\u01af"+
		"\u0001\u0000\u0000\u0000\u01af\u01b1\u0001\u0000\u0000\u0000\u01b0\u01b2"+
		"\u0005\u0006\u0000\u0000\u01b1\u01b0\u0001\u0000\u0000\u0000\u01b1\u01b2"+
		"\u0001\u0000\u0000\u0000\u01b2\u01b4\u0001\u0000\u0000\u0000\u01b3\u01b5"+
		"\u00058\u0000\u0000\u01b4\u01b3\u0001\u0000\u0000\u0000\u01b4\u01b5\u0001"+
		"\u0000\u0000\u0000\u01b5\u01b7\u0001\u0000\u0000\u0000\u01b6\u01b8\u0005"+
		"\u001e\u0000\u0000\u01b7\u01b6\u0001\u0000\u0000\u0000\u01b7\u01b8\u0001"+
		"\u0000\u0000\u0000\u01b8\u01b9\u0001\u0000\u0000\u0000\u01b9\u0231\u0005"+
		"1\u0000\u0000\u01ba\u0231\u0003\u0014\n\u0000\u01bb\u01bc\u0005\n\u0000"+
		"\u0000\u01bc\u01bd\u00051\u0000\u0000\u01bd\u01be\u00057\u0000\u0000\u01be"+
		"\u01bf\u0003\u001e\u000f\u0000\u01bf\u01c0\u00058\u0000\u0000\u01c0\u0231"+
		"\u0001\u0000\u0000\u0000\u01c1\u01c2\u00051\u0000\u0000\u01c2\u01c3\u0005"+
		"7\u0000\u0000\u01c3\u01c4\u0003\u001e\u000f\u0000\u01c4\u01c5\u00056\u0000"+
		"\u0000\u01c5\u01c6\u0003&\u0013\u0000\u01c6\u01c7\u00058\u0000\u0000\u01c7"+
		"\u0231\u0001\u0000\u0000\u0000\u01c8\u01c9\u0005\n\u0000\u0000\u01c9\u01ca"+
		"\u00051\u0000\u0000\u01ca\u01cb\u00056\u0000\u0000\u01cb\u01cc\u0003\u0080"+
		"@\u0000\u01cc\u01cd\u0005\u0006\u0000\u0000\u01cd\u01ce\u00051\u0000\u0000"+
		"\u01ce\u01cf\u0005\u001b\u0000\u0000\u01cf\u01d0\u00053\u0000\u0000\u01d0"+
		"\u01d1\u0005\u001c\u0000\u0000\u01d1\u01d2\u0005\u0006\u0000\u0000\u01d2"+
		"\u01d3\u00051\u0000\u0000\u01d3\u01d4\u0005\u001b\u0000\u0000\u01d4\u01d5"+
		"\u00051\u0000\u0000\u01d5\u01d6\u00056\u0000\u0000\u01d6\u01d7\u0005\b"+
		"\u0000\u0000\u01d7\u01d8\u00051\u0000\u0000\u01d8\u01d9\u0005\u0006\u0000"+
		"\u0000\u01d9\u01da\u00051\u0000\u0000\u01da\u01de\u0005\u001b\u0000\u0000"+
		"\u01db\u01dd\u0005\u001c\u0000\u0000\u01dc\u01db\u0001\u0000\u0000\u0000"+
		"\u01dd\u01e0\u0001\u0000\u0000\u0000\u01de\u01dc\u0001\u0000\u0000\u0000"+
		"\u01de\u01df\u0001\u0000\u0000\u0000\u01df\u01e1\u0001\u0000\u0000\u0000"+
		"\u01e0\u01de\u0001\u0000\u0000\u0000\u01e1\u01e2\u00058\u0000\u0000\u01e2"+
		"\u0231\u0001\u0000\u0000\u0000\u01e3\u01e4\u0005\n\u0000\u0000\u01e4\u01e5"+
		"\u00051\u0000\u0000\u01e5\u01e6\u00056\u0000\u0000\u01e6\u01e7\u0003\u0080"+
		"@\u0000\u01e7\u01e8\u0005\u0006\u0000\u0000\u01e8\u01e9\u00051\u0000\u0000"+
		"\u01e9\u01ea\u0005\u0006\u0000\u0000\u01ea\u01eb\u00051\u0000\u0000\u01eb"+
		"\u01ed\u0005*\u0000\u0000\u01ec\u01ee\u00054\u0000\u0000\u01ed\u01ec\u0001"+
		"\u0000\u0000\u0000\u01ed\u01ee\u0001\u0000\u0000\u0000\u01ee\u01ef\u0001"+
		"\u0000\u0000\u0000\u01ef\u01f0\u00058\u0000\u0000\u01f0\u0231\u0001\u0000"+
		"\u0000\u0000\u01f1\u01f2\u0005\n\u0000\u0000\u01f2\u01f3\u00051\u0000"+
		"\u0000\u01f3\u0231\u00058\u0000\u0000\u01f4\u0231\u0005\n\u0000\u0000"+
		"\u01f5\u01f7\u00051\u0000\u0000\u01f6\u01f5\u0001\u0000\u0000\u0000\u01f6"+
		"\u01f7\u0001\u0000\u0000\u0000\u01f7\u01f8\u0001\u0000\u0000\u0000\u01f8"+
		"\u01f9\u0005\u001b\u0000\u0000\u01f9\u01fa\u0005;\u0000\u0000\u01fa\u01fb"+
		"\u00032\u0019\u0000\u01fb\u01fc\u0005\u0006\u0000\u0000\u01fc\u01fd\u0005"+
		"1\u0000\u0000\u01fd\u01fe\u0005;\u0000\u0000\u01fe\u01ff\u00032\u0019"+
		"\u0000\u01ff\u0200\u0005\u0006\u0000\u0000\u0200\u0201\u00051\u0000\u0000"+
		"\u0201\u0202\u0005;\u0000\u0000\u0202\u0203\u00032\u0019\u0000\u0203\u0205"+
		"\u0005\u001c\u0000\u0000\u0204\u0206\u0005%\u0000\u0000\u0205\u0204\u0001"+
		"\u0000\u0000\u0000\u0205\u0206\u0001\u0000\u0000\u0000\u0206\u0231\u0001"+
		"\u0000\u0000\u0000\u0207\u0208\u00051\u0000\u0000\u0208\u0209\u00057\u0000"+
		"\u0000\u0209\u020a\u0003\u001e\u000f\u0000\u020a\u020b\u00059\u0000\u0000"+
		"\u020b\u020c\u0005\u001e\u0000\u0000\u020c\u020d\u00058\u0000\u0000\u020d"+
		"\u0231\u0001\u0000\u0000\u0000\u020e\u020f\u00051\u0000\u0000\u020f\u0231"+
		"\u00058\u0000\u0000\u0210\u0211\u00051\u0000\u0000\u0211\u0231\u00057"+
		"\u0000\u0000\u0212\u0231\u0005\u0006\u0000\u0000\u0213\u0215\u00051\u0000"+
		"\u0000\u0214\u0216\u0005 \u0000\u0000\u0215\u0214\u0001\u0000\u0000\u0000"+
		"\u0215\u0216\u0001\u0000\u0000\u0000\u0216\u0231\u0001\u0000\u0000\u0000"+
		"\u0217\u0231\u0005\u001e\u0000\u0000\u0218\u0231\u0005\u001c\u0000\u0000"+
		"\u0219\u021a\u00051\u0000\u0000\u021a\u021b\u0005\u0006\u0000\u0000\u021b"+
		"\u021c\u00051\u0000\u0000\u021c\u021d\u00056\u0000\u0000\u021d\u021e\u0003"+
		"2\u0019\u0000\u021e\u021f\u0005\u0006\u0000\u0000\u021f\u0220\u00051\u0000"+
		"\u0000\u0220\u0222\u00058\u0000\u0000\u0221\u0223\u0005\u001e\u0000\u0000"+
		"\u0222\u0221\u0001\u0000\u0000\u0000\u0222\u0223\u0001\u0000\u0000\u0000"+
		"\u0223\u0231\u0001\u0000\u0000\u0000\u0224\u0225\u00051\u0000\u0000\u0225"+
		"\u0226\u00057\u0000\u0000\u0226\u0231\u00051\u0000\u0000\u0227\u0231\u0003"+
		"2\u0019\u0000\u0228\u022a\u00032\u0019\u0000\u0229\u022b\u0005\u001e\u0000"+
		"\u0000\u022a\u0229\u0001\u0000\u0000\u0000\u022a\u022b\u0001\u0000\u0000"+
		"\u0000\u022b\u0231\u0001\u0000\u0000\u0000\u022c\u022d\u0005\u001b\u0000"+
		"\u0000\u022d\u022e\u00053\u0000\u0000\u022e\u0231\u0005\u001c\u0000\u0000"+
		"\u022f\u0231\u00058\u0000\u0000\u0230\u010c\u0001\u0000\u0000\u0000\u0230"+
		"\u0114\u0001\u0000\u0000\u0000\u0230\u0115\u0001\u0000\u0000\u0000\u0230"+
		"\u0116\u0001\u0000\u0000\u0000\u0230\u0117\u0001\u0000\u0000\u0000\u0230"+
		"\u0137\u0001\u0000\u0000\u0000\u0230\u0141\u0001\u0000\u0000\u0000\u0230"+
		"\u0159\u0001\u0000\u0000\u0000\u0230\u0179\u0001\u0000\u0000\u0000\u0230"+
		"\u01a1\u0001\u0000\u0000\u0000\u0230\u01a2\u0001\u0000\u0000\u0000\u0230"+
		"\u01ba\u0001\u0000\u0000\u0000\u0230\u01bb\u0001\u0000\u0000\u0000\u0230"+
		"\u01c1\u0001\u0000\u0000\u0000\u0230\u01c8\u0001\u0000\u0000\u0000\u0230"+
		"\u01e3\u0001\u0000\u0000\u0000\u0230\u01f1\u0001\u0000\u0000\u0000\u0230"+
		"\u01f4\u0001\u0000\u0000\u0000\u0230\u01f6\u0001\u0000\u0000\u0000\u0230"+
		"\u0207\u0001\u0000\u0000\u0000\u0230\u020e\u0001\u0000\u0000\u0000\u0230"+
		"\u0210\u0001\u0000\u0000\u0000\u0230\u0212\u0001\u0000\u0000\u0000\u0230"+
		"\u0213\u0001\u0000\u0000\u0000\u0230\u0217\u0001\u0000\u0000\u0000\u0230"+
		"\u0218\u0001\u0000\u0000\u0000\u0230\u0219\u0001\u0000\u0000\u0000\u0230"+
		"\u0224\u0001\u0000\u0000\u0000\u0230\u0227\u0001\u0000\u0000\u0000\u0230"+
		"\u0228\u0001\u0000\u0000\u0000\u0230\u022c\u0001\u0000\u0000\u0000\u0230"+
		"\u022f\u0001\u0000\u0000\u0000\u0231\u000f\u0001\u0000\u0000\u0000\u0232"+
		"\u0233\u0003.\u0017\u0000\u0233\u0234\u00059\u0000\u0000\u0234\u0235\u0003"+
		".\u0017\u0000\u0235\u0236\u0003\u0080@\u0000\u0236\u0237\u00059\u0000"+
		"\u0000\u0237\u0238\u0003.\u0017\u0000\u0238\u0239\u0003\u0080@\u0000\u0239"+
		"\u023a\u00059\u0000\u0000\u023a\u023b\u0003.\u0017\u0000\u023b\u023c\u0005"+
		"9\u0000\u0000\u023c\u023d\u0005\u001e\u0000\u0000\u023d\u0011\u0001\u0000"+
		"\u0000\u0000\u023e\u023f\u00051\u0000\u0000\u023f\u0243\u0005\u001d\u0000"+
		"\u0000\u0240\u0242\u0003\u000e\u0007\u0000\u0241\u0240\u0001\u0000\u0000"+
		"\u0000\u0242\u0245\u0001\u0000\u0000\u0000\u0243\u0241\u0001\u0000\u0000"+
		"\u0000\u0243\u0244\u0001\u0000\u0000\u0000\u0244\u0246\u0001\u0000\u0000"+
		"\u0000\u0245\u0243\u0001\u0000\u0000\u0000\u0246\u024a\u0003\u0002\u0001"+
		"\u0000\u0247\u0249\u0003\u000e\u0007\u0000\u0248\u0247\u0001\u0000\u0000"+
		"\u0000\u0249\u024c\u0001\u0000\u0000\u0000\u024a\u0248\u0001\u0000\u0000"+
		"\u0000\u024a\u024b\u0001\u0000\u0000\u0000\u024b\u024d\u0001\u0000\u0000"+
		"\u0000\u024c\u024a\u0001\u0000\u0000\u0000\u024d\u024e\u0005\u001e\u0000"+
		"\u0000\u024e\u0013\u0001\u0000\u0000\u0000\u024f\u0250\u00051\u0000\u0000"+
		"\u0250\u0251\u0005\u001b\u0000\u0000\u0251\u0252\u00051\u0000\u0000\u0252"+
		"\u0254\u0005\u001c\u0000\u0000\u0253\u0255\u0005\u001d\u0000\u0000\u0254"+
		"\u0253\u0001\u0000\u0000\u0000\u0254\u0255\u0001\u0000\u0000\u0000\u0255"+
		"\u0257\u0001\u0000\u0000\u0000\u0256\u0258\u0003D\"\u0000\u0257\u0256"+
		"\u0001\u0000\u0000\u0000\u0257\u0258\u0001\u0000\u0000\u0000\u0258\u025c"+
		"\u0001\u0000\u0000\u0000\u0259\u025b\u0003\u000e\u0007\u0000\u025a\u0259"+
		"\u0001\u0000\u0000\u0000\u025b\u025e\u0001\u0000\u0000\u0000\u025c\u025a"+
		"\u0001\u0000\u0000\u0000\u025c\u025d\u0001\u0000\u0000\u0000\u025d\u025f"+
		"\u0001\u0000\u0000\u0000\u025e\u025c\u0001\u0000\u0000\u0000\u025f\u0280"+
		"\u0005\u001e\u0000\u0000\u0260\u0261\u00051\u0000\u0000\u0261\u0263\u0005"+
		"\u001b\u0000\u0000\u0262\u0260\u0001\u0000\u0000\u0000\u0262\u0263\u0001"+
		"\u0000\u0000\u0000\u0263\u0264\u0001\u0000\u0000\u0000\u0264\u0265\u0005"+
		"1\u0000\u0000\u0265\u0266\u0005\u001b\u0000\u0000\u0266\u0267\u00053\u0000"+
		"\u0000\u0267\u0268\u0005\u001c\u0000\u0000\u0268\u0280\u0003D\"\u0000"+
		"\u0269\u026a\u00051\u0000\u0000\u026a\u026b\u0005\u001b\u0000\u0000\u026b"+
		"\u026c\u0003\u001a\r\u0000\u026c\u026d\u0003\u0080@\u0000\u026d\u0271"+
		"\u0005;\u0000\u0000\u026e\u0270\u00056\u0000\u0000\u026f\u026e\u0001\u0000"+
		"\u0000\u0000\u0270\u0273\u0001\u0000\u0000\u0000\u0271\u026f\u0001\u0000"+
		"\u0000\u0000\u0271\u0272\u0001\u0000\u0000\u0000\u0272\u0274\u0001\u0000"+
		"\u0000\u0000\u0273\u0271\u0001\u0000\u0000\u0000\u0274\u0275\u0005)\u0000"+
		"\u0000\u0275\u0276\u0005\u001c\u0000\u0000\u0276\u027a\u0005\u001d\u0000"+
		"\u0000\u0277\u0279\u0003\u000e\u0007\u0000\u0278\u0277\u0001\u0000\u0000"+
		"\u0000\u0279\u027c\u0001\u0000\u0000\u0000\u027a\u0278\u0001\u0000\u0000"+
		"\u0000\u027a\u027b\u0001\u0000\u0000\u0000\u027b\u027d\u0001\u0000\u0000"+
		"\u0000\u027c\u027a\u0001\u0000\u0000\u0000\u027d\u027e\u0005\u001e\u0000"+
		"\u0000\u027e\u0280\u0001\u0000\u0000\u0000\u027f\u024f\u0001\u0000\u0000"+
		"\u0000\u027f\u0262\u0001\u0000\u0000\u0000\u027f\u0269\u0001\u0000\u0000"+
		"\u0000\u0280\u0015\u0001\u0000\u0000\u0000\u0281\u0283\u0005\u001d\u0000"+
		"\u0000\u0282\u0284\u0005\n\u0000\u0000\u0283\u0282\u0001\u0000\u0000\u0000"+
		"\u0283\u0284\u0001\u0000\u0000\u0000\u0284\u0285\u0001\u0000\u0000\u0000"+
		"\u0285\u0286\u00051\u0000\u0000\u0286\u0288\u00056\u0000\u0000\u0287\u0289"+
		"\u0003&\u0013\u0000\u0288\u0287\u0001\u0000\u0000\u0000\u0288\u0289\u0001"+
		"\u0000\u0000\u0000\u0289\u028b\u0001\u0000\u0000\u0000\u028a\u028c\u0003"+
		"2\u0019\u0000\u028b\u028a\u0001\u0000\u0000\u0000\u028b\u028c\u0001\u0000"+
		"\u0000\u0000\u028c\u028e\u0001\u0000\u0000\u0000\u028d\u028f\u0005\u0006"+
		"\u0000\u0000\u028e\u028d\u0001\u0000\u0000\u0000\u028e\u028f\u0001\u0000"+
		"\u0000\u0000\u028f\u0291\u0001\u0000\u0000\u0000\u0290\u0292\u00058\u0000"+
		"\u0000\u0291\u0290\u0001\u0000\u0000\u0000\u0291\u0292\u0001\u0000\u0000"+
		"\u0000\u0292\u0294\u0001\u0000\u0000\u0000\u0293\u0295\u0005\u001e\u0000"+
		"\u0000\u0294\u0293\u0001\u0000\u0000\u0000\u0294\u0295\u0001\u0000\u0000"+
		"\u0000\u0295\u0296\u0001\u0000\u0000\u0000\u0296\u0297\u00051\u0000\u0000"+
		"\u0297\u0298\u0005\u001b\u0000\u0000\u0298\u0299\u0005\u0012\u0000\u0000"+
		"\u0299\u029a\u00056\u0000\u0000\u029a\u029b\u0005\b\u0000\u0000\u029b"+
		"\u029c\u0005\u0012\u0000\u0000\u029c\u029d\u0005\u0006\u0000\u0000\u029d"+
		"\u029f\u00051\u0000\u0000\u029e\u02a0\u0005;\u0000\u0000\u029f\u029e\u0001"+
		"\u0000\u0000\u0000\u029f\u02a0\u0001\u0000\u0000\u0000\u02a0\u02a4\u0001"+
		"\u0000\u0000\u0000\u02a1\u02a3\u00056\u0000\u0000\u02a2\u02a1\u0001\u0000"+
		"\u0000\u0000\u02a3\u02a6\u0001\u0000\u0000\u0000\u02a4\u02a2\u0001\u0000"+
		"\u0000\u0000\u02a4\u02a5\u0001\u0000\u0000\u0000\u02a5\u02a8\u0001\u0000"+
		"\u0000\u0000\u02a6\u02a4\u0001\u0000\u0000\u0000\u02a7\u02a9\u00051\u0000"+
		"\u0000\u02a8\u02a7\u0001\u0000\u0000\u0000\u02a8\u02a9\u0001\u0000\u0000"+
		"\u0000\u02a9\u02ab\u0001\u0000\u0000\u0000\u02aa\u02ac\u00032\u0019\u0000"+
		"\u02ab\u02aa\u0001\u0000\u0000\u0000\u02ab\u02ac\u0001\u0000\u0000\u0000"+
		"\u02ac\u02ad\u0001\u0000\u0000\u0000\u02ad\u02ae\u0005\u001c\u0000\u0000"+
		"\u02ae\u02af\u00058\u0000\u0000\u02af\u0017\u0001\u0000\u0000\u0000\u02b0"+
		"\u02b1\u00051\u0000\u0000\u02b1\u02b2\u0005\u001b\u0000\u0000\u02b2\u02b3"+
		"\u00051\u0000\u0000\u02b3\u02b4\u0005\u001c\u0000\u0000\u02b4\u02b5\u0003"+
		"\u0014\n\u0000\u02b5\u0019\u0001\u0000\u0000\u0000\u02b6\u02c6\u0003\u001c"+
		"\u000e\u0000\u02b7\u02c6\u0005<\u0000\u0000\u02b8\u02c6\u0005=\u0000\u0000"+
		"\u02b9\u02c6\u0005>\u0000\u0000\u02ba\u02c6\u0005?\u0000\u0000\u02bb\u02c6"+
		"\u00051\u0000\u0000\u02bc\u02be\u00053\u0000\u0000\u02bd\u02bc\u0001\u0000"+
		"\u0000\u0000\u02be\u02c1\u0001\u0000\u0000\u0000\u02bf\u02bd\u0001\u0000"+
		"\u0000\u0000\u02bf\u02c0\u0001\u0000\u0000\u0000\u02c0\u02c6\u0001\u0000"+
		"\u0000\u0000\u02c1\u02bf\u0001\u0000\u0000\u0000\u02c2\u02c3\u00051\u0000"+
		"\u0000\u02c3\u02c4\u0005\u001f\u0000\u0000\u02c4\u02c6\u0005 \u0000\u0000"+
		"\u02c5\u02b6\u0001\u0000\u0000\u0000\u02c5\u02b7\u0001\u0000\u0000\u0000"+
		"\u02c5\u02b8\u0001\u0000\u0000\u0000\u02c5\u02b9\u0001\u0000\u0000\u0000"+
		"\u02c5\u02ba\u0001\u0000\u0000\u0000\u02c5\u02bb\u0001\u0000\u0000\u0000"+
		"\u02c5\u02bf\u0001\u0000\u0000\u0000\u02c5\u02c2\u0001\u0000\u0000\u0000"+
		"\u02c6\u001b\u0001\u0000\u0000\u0000\u02c7\u02ca\u00053\u0000\u0000\u02c8"+
		"\u02c9\u0005@\u0000\u0000\u02c9\u02cb\u00053\u0000\u0000\u02ca\u02c8\u0001"+
		"\u0000\u0000\u0000\u02cb\u02cc\u0001\u0000\u0000\u0000\u02cc\u02ca\u0001"+
		"\u0000\u0000\u0000\u02cc\u02cd\u0001\u0000\u0000\u0000\u02cd\u001d\u0001"+
		"\u0000\u0000\u0000\u02ce\u02d1\u0003\u001a\r\u0000\u02cf\u02d1\u00053"+
		"\u0000\u0000\u02d0\u02ce\u0001\u0000\u0000\u0000\u02d0\u02cf\u0001\u0000"+
		"\u0000\u0000\u02d1\u02d9\u0001\u0000\u0000\u0000\u02d2\u02d5\u0005@\u0000"+
		"\u0000\u02d3\u02d6\u0003\u001a\r\u0000\u02d4\u02d6\u00053\u0000\u0000"+
		"\u02d5\u02d3\u0001\u0000\u0000\u0000\u02d5\u02d4\u0001\u0000\u0000\u0000"+
		"\u02d6\u02d8\u0001\u0000\u0000\u0000\u02d7\u02d2\u0001\u0000\u0000\u0000"+
		"\u02d8\u02db\u0001\u0000\u0000\u0000\u02d9\u02d7\u0001\u0000\u0000\u0000"+
		"\u02d9\u02da\u0001\u0000\u0000\u0000\u02da\u001f\u0001\u0000\u0000\u0000"+
		"\u02db\u02d9\u0001\u0000\u0000\u0000\u02dc\u02dd\u0005\u000e\u0000\u0000"+
		"\u02dd\u02de\u00051\u0000\u0000\u02de\u02e5\u0005\u001d\u0000\u0000\u02df"+
		"\u02e4\u0003\"\u0011\u0000\u02e0\u02e4\u0003$\u0012\u0000\u02e1\u02e4"+
		"\u0003(\u0014\u0000\u02e2\u02e4\u0003*\u0015\u0000\u02e3\u02df\u0001\u0000"+
		"\u0000\u0000\u02e3\u02e0\u0001\u0000\u0000\u0000\u02e3\u02e1\u0001\u0000"+
		"\u0000\u0000\u02e3\u02e2\u0001\u0000\u0000\u0000\u02e4\u02e7\u0001\u0000"+
		"\u0000\u0000\u02e5\u02e3\u0001\u0000\u0000\u0000\u02e5\u02e6\u0001\u0000"+
		"\u0000\u0000\u02e6\u02e8\u0001\u0000\u0000\u0000\u02e7\u02e5\u0001\u0000"+
		"\u0000\u0000\u02e8\u02f0\u0005\u001e\u0000\u0000\u02e9\u02eb\u0003\u000e"+
		"\u0007\u0000\u02ea\u02e9\u0001\u0000\u0000\u0000\u02eb\u02ee\u0001\u0000"+
		"\u0000\u0000\u02ec\u02ea\u0001\u0000\u0000\u0000\u02ec\u02ed\u0001\u0000"+
		"\u0000\u0000\u02ed\u02f0\u0001\u0000\u0000\u0000\u02ee\u02ec\u0001\u0000"+
		"\u0000\u0000\u02ef\u02dc\u0001\u0000\u0000\u0000\u02ef\u02ec\u0001\u0000"+
		"\u0000\u0000\u02f0!\u0001\u0000\u0000\u0000\u02f1\u0318\u00051\u0000\u0000"+
		"\u02f2\u02f3\u0005\u001b\u0000\u0000\u02f3\u02f5\u0003<\u001e\u0000\u02f4"+
		"\u02f6\u0005\u001b\u0000\u0000\u02f5\u02f4\u0001\u0000\u0000\u0000\u02f5"+
		"\u02f6\u0001\u0000\u0000\u0000\u02f6\u02f8\u0001\u0000\u0000\u0000\u02f7"+
		"\u02f9\u0005\u001c\u0000\u0000\u02f8\u02f7\u0001\u0000\u0000\u0000\u02f8"+
		"\u02f9\u0001\u0000\u0000\u0000\u02f9\u02fb\u0001\u0000\u0000\u0000\u02fa"+
		"\u02fc\u0005\u001c\u0000\u0000\u02fb\u02fa\u0001\u0000\u0000\u0000\u02fb"+
		"\u02fc\u0001\u0000\u0000\u0000\u02fc\u0300\u0001\u0000\u0000\u0000\u02fd"+
		"\u02ff\u0005@\u0000\u0000\u02fe\u02fd\u0001\u0000\u0000\u0000\u02ff\u0302"+
		"\u0001\u0000\u0000\u0000\u0300\u02fe\u0001\u0000\u0000\u0000\u0300\u0301"+
		"\u0001\u0000\u0000\u0000\u0301\u0303\u0001\u0000\u0000\u0000\u0302\u0300"+
		"\u0001\u0000\u0000\u0000\u0303\u0305\u0003&\u0013\u0000\u0304\u0306\u0005"+
		"\u001c\u0000\u0000\u0305\u0304\u0001\u0000\u0000\u0000\u0305\u0306\u0001"+
		"\u0000\u0000\u0000\u0306\u0308\u0001\u0000\u0000\u0000\u0307\u0309\u0003"+
		"2\u0019\u0000\u0308\u0307\u0001\u0000\u0000\u0000\u0308\u0309\u0001\u0000"+
		"\u0000\u0000\u0309\u030d\u0001\u0000\u0000\u0000\u030a\u030c\u0005@\u0000"+
		"\u0000\u030b\u030a\u0001\u0000\u0000\u0000\u030c\u030f\u0001\u0000\u0000"+
		"\u0000\u030d\u030b\u0001\u0000\u0000\u0000\u030d\u030e\u0001\u0000\u0000"+
		"\u0000\u030e\u0310\u0001\u0000\u0000\u0000\u030f\u030d\u0001\u0000\u0000"+
		"\u0000\u0310\u0312\u0003&\u0013\u0000\u0311\u0313\u0005\u001c\u0000\u0000"+
		"\u0312\u0311\u0001\u0000\u0000\u0000\u0312\u0313\u0001\u0000\u0000\u0000"+
		"\u0313\u0319\u0001\u0000\u0000\u0000\u0314\u0315\u00057\u0000\u0000\u0315"+
		"\u0319\u0003\u001a\r\u0000\u0316\u0317\u00056\u0000\u0000\u0317\u0319"+
		"\u0003&\u0013\u0000\u0318\u02f2\u0001\u0000\u0000\u0000\u0318\u0314\u0001"+
		"\u0000\u0000\u0000\u0318\u0316\u0001\u0000\u0000\u0000\u0319\u0324\u0001"+
		"\u0000\u0000\u0000\u031a\u031e\u0005\u001e\u0000\u0000\u031b\u031c\u0005"+
		"6\u0000\u0000\u031c\u031f\u0003&\u0013\u0000\u031d\u031f\u0005Q\u0000"+
		"\u0000\u031e\u031b\u0001\u0000\u0000\u0000\u031e\u031d\u0001\u0000\u0000"+
		"\u0000\u031e\u031f\u0001\u0000\u0000\u0000\u031f\u0321\u0001\u0000\u0000"+
		"\u0000\u0320\u0322\u00058\u0000\u0000\u0321\u0320\u0001\u0000\u0000\u0000"+
		"\u0321\u0322\u0001\u0000\u0000\u0000\u0322\u0324\u0001\u0000\u0000\u0000"+
		"\u0323\u02f1\u0001\u0000\u0000\u0000\u0323\u031a\u0001\u0000\u0000\u0000"+
		"\u0324#\u0001\u0000\u0000\u0000\u0325\u0326\u00051\u0000\u0000\u0326\u0327"+
		"\u0005\u001b\u0000\u0000\u0327\u0328\u0003<\u001e\u0000\u0328\u0329\u0005"+
		"\u001b\u0000\u0000\u0329\u032a\u00053\u0000\u0000\u032a\u032b\u0005\u001c"+
		"\u0000\u0000\u032b\u032c\u0005\u001c\u0000\u0000\u032c\u032d\u0005\u001d"+
		"\u0000\u0000\u032d\u032e\u00032\u0019\u0000\u032e\u032f\u0003\u000e\u0007"+
		"\u0000\u032f\u0330\u00032\u0019\u0000\u0330\u0331\u0005\u001e\u0000\u0000"+
		"\u0331%\u0001\u0000\u0000\u0000\u0332\u0333\u0006\u0013\uffff\uffff\u0000"+
		"\u0333\u0341\u00053\u0000\u0000\u0334\u0341\u00054\u0000\u0000\u0335\u0341"+
		"\u0003(\u0014\u0000\u0336\u0341\u0003*\u0015\u0000\u0337\u0341\u00038"+
		"\u001c\u0000\u0338\u0341\u0005)\u0000\u0000\u0339\u033b\u00051\u0000\u0000"+
		"\u033a\u033c\u0005\u0006\u0000\u0000\u033b\u033a\u0001\u0000\u0000\u0000"+
		"\u033b\u033c\u0001\u0000\u0000\u0000\u033c\u033e\u0001\u0000\u0000\u0000"+
		"\u033d\u033f\u00051\u0000\u0000\u033e\u033d\u0001\u0000\u0000\u0000\u033e"+
		"\u033f\u0001\u0000\u0000\u0000\u033f\u0341\u0001\u0000\u0000\u0000\u0340"+
		"\u0332\u0001\u0000\u0000\u0000\u0340\u0334\u0001\u0000\u0000\u0000\u0340"+
		"\u0335\u0001\u0000\u0000\u0000\u0340\u0336\u0001\u0000\u0000\u0000\u0340"+
		"\u0337\u0001\u0000\u0000\u0000\u0340\u0338\u0001\u0000\u0000\u0000\u0340"+
		"\u0339\u0001\u0000\u0000\u0000\u0341\u0347\u0001\u0000\u0000\u0000\u0342"+
		"\u0343\n\u0001\u0000\u0000\u0343\u0344\u0005R\u0000\u0000\u0344\u0346"+
		"\u0003\u001a\r\u0000\u0345\u0342\u0001\u0000\u0000\u0000\u0346\u0349\u0001"+
		"\u0000\u0000\u0000\u0347\u0345\u0001\u0000\u0000\u0000\u0347\u0348\u0001"+
		"\u0000\u0000\u0000\u0348\'\u0001\u0000\u0000\u0000\u0349\u0347\u0001\u0000"+
		"\u0000\u0000\u034a\u0353\u0005\u001f\u0000\u0000\u034b\u0350\u0003~?\u0000"+
		"\u034c\u034d\u00059\u0000\u0000\u034d\u034f\u0003~?\u0000\u034e\u034c"+
		"\u0001\u0000\u0000\u0000\u034f\u0352\u0001\u0000\u0000\u0000\u0350\u034e"+
		"\u0001\u0000\u0000\u0000\u0350\u0351\u0001\u0000\u0000\u0000\u0351\u0354"+
		"\u0001\u0000\u0000\u0000\u0352\u0350\u0001\u0000\u0000\u0000\u0353\u034b"+
		"\u0001\u0000\u0000\u0000\u0353\u0354\u0001\u0000\u0000\u0000\u0354\u0355"+
		"\u0001\u0000\u0000\u0000\u0355\u0363\u0005 \u0000\u0000\u0356\u035f\u0005"+
		"\u001f\u0000\u0000\u0357\u035c\u0003&\u0013\u0000\u0358\u0359\u00059\u0000"+
		"\u0000\u0359\u035b\u0003&\u0013\u0000\u035a\u0358\u0001\u0000\u0000\u0000"+
		"\u035b\u035e\u0001\u0000\u0000\u0000\u035c\u035a\u0001\u0000\u0000\u0000"+
		"\u035c\u035d\u0001\u0000\u0000\u0000\u035d\u0360\u0001\u0000\u0000\u0000"+
		"\u035e\u035c\u0001\u0000\u0000\u0000\u035f\u0357\u0001\u0000\u0000\u0000"+
		"\u035f\u0360\u0001\u0000\u0000\u0000\u0360\u0361\u0001\u0000\u0000\u0000"+
		"\u0361\u0363\u0005 \u0000\u0000\u0362\u034a\u0001\u0000\u0000\u0000\u0362"+
		"\u0356\u0001\u0000\u0000\u0000\u0363)\u0001\u0000\u0000\u0000\u0364\u0367"+
		"\u0005\u001d\u0000\u0000\u0365\u0368\u0003.\u0017\u0000\u0366\u0368\u0003"+
		"2\u0019\u0000\u0367\u0365\u0001\u0000\u0000\u0000\u0367\u0366\u0001\u0000"+
		"\u0000\u0000\u0368\u0370\u0001\u0000\u0000\u0000\u0369\u036c\u00059\u0000"+
		"\u0000\u036a\u036d\u0003.\u0017\u0000\u036b\u036d\u00032\u0019\u0000\u036c"+
		"\u036a\u0001\u0000\u0000\u0000\u036c\u036b\u0001\u0000\u0000\u0000\u036d"+
		"\u036f\u0001\u0000\u0000\u0000\u036e\u0369\u0001\u0000\u0000\u0000\u036f"+
		"\u0372\u0001\u0000\u0000\u0000\u0370\u036e\u0001\u0000\u0000\u0000\u0370"+
		"\u0371\u0001\u0000\u0000\u0000\u0371\u0373\u0001\u0000\u0000\u0000\u0372"+
		"\u0370\u0001\u0000\u0000\u0000\u0373\u0374\u0005\u001e\u0000\u0000\u0374"+
		"\u0396\u0001\u0000\u0000\u0000\u0375\u0396\u0003.\u0017\u0000\u0376\u037e"+
		"\u0005\u001d\u0000\u0000\u0377\u037f\u0003.\u0017\u0000\u0378\u037a\u0003"+
		"2\u0019\u0000\u0379\u0378\u0001\u0000\u0000\u0000\u037a\u037d\u0001\u0000"+
		"\u0000\u0000\u037b\u0379\u0001\u0000\u0000\u0000\u037b\u037c\u0001\u0000"+
		"\u0000\u0000\u037c\u037f\u0001\u0000\u0000\u0000\u037d\u037b\u0001\u0000"+
		"\u0000\u0000\u037e\u0377\u0001\u0000\u0000\u0000\u037e\u037b\u0001\u0000"+
		"\u0000\u0000\u037f\u0387\u0001\u0000\u0000\u0000\u0380\u0383\u00059\u0000"+
		"\u0000\u0381\u0384\u0003.\u0017\u0000\u0382\u0384\u00032\u0019\u0000\u0383"+
		"\u0381\u0001\u0000\u0000\u0000\u0383\u0382\u0001\u0000\u0000\u0000\u0384"+
		"\u0386\u0001\u0000\u0000\u0000\u0385\u0380\u0001\u0000\u0000\u0000\u0386"+
		"\u0389\u0001\u0000\u0000\u0000\u0387\u0385\u0001\u0000\u0000\u0000\u0387"+
		"\u0388\u0001\u0000\u0000\u0000\u0388\u038b\u0001\u0000\u0000\u0000\u0389"+
		"\u0387\u0001\u0000\u0000\u0000\u038a\u038c\u00050\u0000\u0000\u038b\u038a"+
		"\u0001\u0000\u0000\u0000\u038b\u038c\u0001\u0000\u0000\u0000\u038c\u0390"+
		"\u0001\u0000\u0000\u0000\u038d\u038f\u0003&\u0013\u0000\u038e\u038d\u0001"+
		"\u0000\u0000\u0000\u038f\u0392\u0001\u0000\u0000\u0000\u0390\u038e\u0001"+
		"\u0000\u0000\u0000\u0390\u0391\u0001\u0000\u0000\u0000\u0391\u0393\u0001"+
		"\u0000\u0000\u0000\u0392\u0390\u0001\u0000\u0000\u0000\u0393\u0396\u0005"+
		"\u001e\u0000\u0000\u0394\u0396\u0005\u001d\u0000\u0000\u0395\u0364\u0001"+
		"\u0000\u0000\u0000\u0395\u0375\u0001\u0000\u0000\u0000\u0395\u0376\u0001"+
		"\u0000\u0000\u0000\u0395\u0394\u0001\u0000\u0000\u0000\u0396+\u0001\u0000"+
		"\u0000\u0000\u0397\u0398\u00051\u0000\u0000\u0398\u0399\u0005\u001b\u0000"+
		"\u0000\u0399\u039a\u00051\u0000\u0000\u039a\u039b\u0005S\u0000\u0000\u039b"+
		"-\u0001\u0000\u0000\u0000\u039c\u039d\u00051\u0000\u0000\u039d\u039e\u0005"+
		"7\u0000\u0000\u039e\u039f\u00051\u0000\u0000\u039f\u03a0\u0005\u0006\u0000"+
		"\u0000\u03a0\u03b9\u00051\u0000\u0000\u03a1\u03a3\u0005\u001f\u0000\u0000"+
		"\u03a2\u03a4\u0005+\u0000\u0000\u03a3\u03a2\u0001\u0000\u0000\u0000\u03a3"+
		"\u03a4\u0001\u0000\u0000\u0000\u03a4\u03a5\u0001\u0000\u0000\u0000\u03a5"+
		"\u03a6\u00051\u0000\u0000\u03a6\u03a7\u0005\u0006\u0000\u0000\u03a7\u03a9"+
		"\u00051\u0000\u0000\u03a8\u03aa\u0005 \u0000\u0000\u03a9\u03a8\u0001\u0000"+
		"\u0000\u0000\u03a9\u03aa\u0001\u0000\u0000\u0000\u03aa\u03b9\u0001\u0000"+
		"\u0000\u0000\u03ab\u03ad\u0005\u001f\u0000\u0000\u03ac\u03ae\u0005+\u0000"+
		"\u0000\u03ad\u03ac\u0001\u0000\u0000\u0000\u03ad\u03ae\u0001\u0000\u0000"+
		"\u0000\u03ae\u03b0\u0001\u0000\u0000\u0000\u03af\u03b1\u0005 \u0000\u0000"+
		"\u03b0\u03af\u0001\u0000\u0000\u0000\u03b0\u03b1\u0001\u0000\u0000\u0000"+
		"\u03b1\u03b9\u0001\u0000\u0000\u0000\u03b2\u03b3\u00051\u0000\u0000\u03b3"+
		"\u03b6\u00057\u0000\u0000\u03b4\u03b7\u0003.\u0017\u0000\u03b5\u03b7\u0003"+
		"&\u0013\u0000\u03b6\u03b4\u0001\u0000\u0000\u0000\u03b6\u03b5\u0001\u0000"+
		"\u0000\u0000\u03b6\u03b7\u0001\u0000\u0000\u0000\u03b7\u03b9\u0001\u0000"+
		"\u0000\u0000\u03b8\u039c\u0001\u0000\u0000\u0000\u03b8\u03a1\u0001\u0000"+
		"\u0000\u0000\u03b8\u03ab\u0001\u0000\u0000\u0000\u03b8\u03b2\u0001\u0000"+
		"\u0000\u0000\u03b9/\u0001\u0000\u0000\u0000\u03ba\u03bb\u0003\u0080@\u0000"+
		"\u03bb\u03be\u0005\u001b\u0000\u0000\u03bc\u03bf\u00053\u0000\u0000\u03bd"+
		"\u03bf\u0003&\u0013\u0000\u03be\u03bc\u0001\u0000\u0000\u0000\u03be\u03bd"+
		"\u0001\u0000\u0000\u0000\u03bf\u03c0\u0001\u0000\u0000\u0000\u03c0\u03c2"+
		"\u0005\u001c\u0000\u0000\u03c1\u03c3\u00058\u0000\u0000\u03c2\u03c1\u0001"+
		"\u0000\u0000\u0000\u03c2\u03c3\u0001\u0000\u0000\u0000\u03c31\u0001\u0000"+
		"\u0000\u0000\u03c4\u03c5\u0003\u0080@\u0000\u03c5\u03c6\u00056\u0000\u0000"+
		"\u03c6\u03cc\u0005\u001d\u0000\u0000\u03c7\u03c8\u0003.\u0017\u0000\u03c8"+
		"\u03c9\u00059\u0000\u0000\u03c9\u03cb\u0001\u0000\u0000\u0000\u03ca\u03c7"+
		"\u0001\u0000\u0000\u0000\u03cb\u03ce\u0001\u0000\u0000\u0000\u03cc\u03ca"+
		"\u0001\u0000\u0000\u0000\u03cc\u03cd\u0001\u0000\u0000\u0000\u03cd\u03d0"+
		"\u0001\u0000\u0000\u0000\u03ce\u03cc\u0001\u0000\u0000\u0000\u03cf\u03d1"+
		"\u0003.\u0017\u0000\u03d0\u03cf\u0001\u0000\u0000\u0000\u03d0\u03d1\u0001"+
		"\u0000\u0000\u0000\u03d1\u03d8\u0001\u0000\u0000\u0000\u03d2\u03d4\u0003"+
		"\u000e\u0007\u0000\u03d3\u03d2\u0001\u0000\u0000\u0000\u03d4\u03d7\u0001"+
		"\u0000\u0000\u0000\u03d5\u03d3\u0001\u0000\u0000\u0000\u03d5\u03d6\u0001"+
		"\u0000\u0000\u0000\u03d6\u03d9\u0001\u0000\u0000\u0000\u03d7\u03d5\u0001"+
		"\u0000\u0000\u0000\u03d8\u03d5\u0001\u0000\u0000\u0000\u03d8\u03d9\u0001"+
		"\u0000\u0000\u0000\u03d9\u0400\u0001\u0000\u0000\u0000\u03da\u03db\u0003"+
		"\u0080@\u0000\u03db\u03dc\u00056\u0000\u0000\u03dc\u03dd\u00051\u0000"+
		"\u0000\u03dd\u03de\u0005\u0006\u0000\u0000\u03de\u03df\u00051\u0000\u0000"+
		"\u03df\u03e0\u0005\u0006\u0000\u0000\u03e0\u03e1\u0003D\"\u0000\u03e1"+
		"\u0400\u0001\u0000\u0000\u0000\u03e2\u03e3\u0003\u0080@\u0000\u03e3\u03e9"+
		"\u00056\u0000\u0000\u03e4\u03ea\u0003\u0080@\u0000\u03e5\u03e6\u00051"+
		"\u0000\u0000\u03e6\u03e7\u0005\u0006\u0000\u0000\u03e7\u03ea\u00051\u0000"+
		"\u0000\u03e8\u03ea\u0003&\u0013\u0000\u03e9\u03e4\u0001\u0000\u0000\u0000"+
		"\u03e9\u03e5\u0001\u0000\u0000\u0000\u03e9\u03e8\u0001\u0000\u0000\u0000"+
		"\u03e9\u03ea\u0001\u0000\u0000\u0000\u03ea\u03ec\u0001\u0000\u0000\u0000"+
		"\u03eb\u03ed\u00058\u0000\u0000\u03ec\u03eb\u0001\u0000\u0000\u0000\u03ec"+
		"\u03ed\u0001\u0000\u0000\u0000\u03ed\u03ef\u0001\u0000\u0000\u0000\u03ee"+
		"\u03f0\u00030\u0018\u0000\u03ef\u03ee\u0001\u0000\u0000\u0000\u03ef\u03f0"+
		"\u0001\u0000\u0000\u0000\u03f0\u03f2\u0001\u0000\u0000\u0000\u03f1\u03f3"+
		"\u0003\u000e\u0007\u0000\u03f2\u03f1\u0001\u0000\u0000\u0000\u03f2\u03f3"+
		"\u0001\u0000\u0000\u0000\u03f3\u03f5\u0001\u0000\u0000\u0000\u03f4\u03f6"+
		"\u00058\u0000\u0000\u03f5\u03f4\u0001\u0000\u0000\u0000\u03f5\u03f6\u0001"+
		"\u0000\u0000\u0000\u03f6\u0400\u0001\u0000\u0000\u0000\u03f7\u03f8\u0003"+
		"\u0080@\u0000\u03f8\u03f9\u0005\u001b\u0000\u0000\u03f9\u03fa\u0003&\u0013"+
		"\u0000\u03fa\u03fc\u0005\u001c\u0000\u0000\u03fb\u03fd\u00058\u0000\u0000"+
		"\u03fc\u03fb\u0001\u0000\u0000\u0000\u03fc\u03fd\u0001\u0000\u0000\u0000"+
		"\u03fd\u0400\u0001\u0000\u0000\u0000\u03fe\u0400\u0003\u0080@\u0000\u03ff"+
		"\u03c4\u0001\u0000\u0000\u0000\u03ff\u03da\u0001\u0000\u0000\u0000\u03ff"+
		"\u03e2\u0001\u0000\u0000\u0000\u03ff\u03f7\u0001\u0000\u0000\u0000\u03ff"+
		"\u03fe\u0001\u0000\u0000\u0000\u04003\u0001\u0000\u0000\u0000\u0401\u040a"+
		"\u0005\u001d\u0000\u0000\u0402\u0407\u00036\u001b\u0000\u0403\u0404\u0005"+
		"9\u0000\u0000\u0404\u0406\u00036\u001b\u0000\u0405\u0403\u0001\u0000\u0000"+
		"\u0000\u0406\u0409\u0001\u0000\u0000\u0000\u0407\u0405\u0001\u0000\u0000"+
		"\u0000\u0407\u0408\u0001\u0000\u0000\u0000\u0408\u040b\u0001\u0000\u0000"+
		"\u0000\u0409\u0407\u0001\u0000\u0000\u0000\u040a\u0402\u0001\u0000\u0000"+
		"\u0000\u040a\u040b\u0001\u0000\u0000\u0000\u040b\u040c\u0001\u0000\u0000"+
		"\u0000\u040c\u040d\u0005\u001e\u0000\u0000\u040d5\u0001\u0000\u0000\u0000"+
		"\u040e\u040f\u00051\u0000\u0000\u040f\u0410\u00057\u0000\u0000\u0410\u0412"+
		"\u0003&\u0013\u0000\u0411\u040e\u0001\u0000\u0000\u0000\u0411\u0412\u0001"+
		"\u0000\u0000\u0000\u04127\u0001\u0000\u0000\u0000\u0413\u041e\u0005\u001f"+
		"\u0000\u0000\u0414\u041b\u00053\u0000\u0000\u0415\u0417\u00059\u0000\u0000"+
		"\u0416\u0418\u00053\u0000\u0000\u0417\u0416\u0001\u0000\u0000\u0000\u0417"+
		"\u0418\u0001\u0000\u0000\u0000\u0418\u041a\u0001\u0000\u0000\u0000\u0419"+
		"\u0415\u0001\u0000\u0000\u0000\u041a\u041d\u0001\u0000\u0000\u0000\u041b"+
		"\u0419\u0001\u0000\u0000\u0000\u041b\u041c\u0001\u0000\u0000\u0000\u041c"+
		"\u041f\u0001\u0000\u0000\u0000\u041d\u041b\u0001\u0000\u0000\u0000\u041e"+
		"\u0414\u0001\u0000\u0000\u0000\u041e\u041f\u0001\u0000\u0000\u0000\u041f"+
		"\u0420\u0001\u0000\u0000\u0000\u0420\u0421\u0005 \u0000\u0000\u04219\u0001"+
		"\u0000\u0000\u0000\u0422\u0425\u0005\u000b\u0000\u0000\u0423\u0425\u0005"+
		"3\u0000\u0000\u0424\u0422\u0001\u0000\u0000\u0000\u0424\u0423\u0001\u0000"+
		"\u0000\u0000\u0425;\u0001\u0000\u0000\u0000\u0426\u042b\u0003>\u001f\u0000"+
		"\u0427\u0428\u00059\u0000\u0000\u0428\u042a\u0003>\u001f\u0000\u0429\u0427"+
		"\u0001\u0000\u0000\u0000\u042a\u042d\u0001\u0000\u0000\u0000\u042b\u0429"+
		"\u0001\u0000\u0000\u0000\u042b\u042c\u0001\u0000\u0000\u0000\u042c\u042f"+
		"\u0001\u0000\u0000\u0000\u042d\u042b\u0001\u0000\u0000\u0000\u042e\u0426"+
		"\u0001\u0000\u0000\u0000\u042e\u042f\u0001\u0000\u0000\u0000\u042f=\u0001"+
		"\u0000\u0000\u0000\u0430\u0431\u00051\u0000\u0000\u0431\u0432\u00057\u0000"+
		"\u0000\u0432\u043e\u0003\u001a\r\u0000\u0433\u0435\u0005\n\u0000\u0000"+
		"\u0434\u0433\u0001\u0000\u0000\u0000\u0434\u0435\u0001\u0000\u0000\u0000"+
		"\u0435\u0437\u0001\u0000\u0000\u0000\u0436\u0438\u00051\u0000\u0000\u0437"+
		"\u0436\u0001\u0000\u0000\u0000\u0437\u0438\u0001\u0000\u0000\u0000\u0438"+
		"\u043a\u0001\u0000\u0000\u0000\u0439\u043b\u00057\u0000\u0000\u043a\u0439"+
		"\u0001\u0000\u0000\u0000\u043a\u043b\u0001\u0000\u0000\u0000\u043b\u043c"+
		"\u0001\u0000\u0000\u0000\u043c\u043e\u0003\u001a\r\u0000\u043d\u0430\u0001"+
		"\u0000\u0000\u0000\u043d\u0434\u0001\u0000\u0000\u0000\u043e?\u0001\u0000"+
		"\u0000\u0000\u043f\u0440\u0005N\u0000\u0000\u0440\u0441\u00057\u0000\u0000"+
		"\u0441\u0442\u0005N\u0000\u0000\u0442A\u0001\u0000\u0000\u0000\u0443\u0444"+
		"\u0003\u0080@\u0000\u0444\u0445\u00056\u0000\u0000\u0445\u0446\u0003*"+
		"\u0015\u0000\u0446C\u0001\u0000\u0000\u0000\u0447\u0448\u00051\u0000\u0000"+
		"\u0448\u0450\u0005\u001b\u0000\u0000\u0449\u044a\u00051\u0000\u0000\u044a"+
		"\u044e\u00057\u0000\u0000\u044b\u044f\u00051\u0000\u0000\u044c\u044f\u0003"+
		"\u001c\u000e\u0000\u044d\u044f\u0003\u001a\r\u0000\u044e\u044b\u0001\u0000"+
		"\u0000\u0000\u044e\u044c\u0001\u0000\u0000\u0000\u044e\u044d\u0001\u0000"+
		"\u0000\u0000\u044e\u044f\u0001\u0000\u0000\u0000\u044f\u0451\u0001\u0000"+
		"\u0000\u0000\u0450\u0449\u0001\u0000\u0000\u0000\u0450\u0451\u0001\u0000"+
		"\u0000\u0000\u0451\u0453\u0001\u0000\u0000\u0000\u0452\u0454\u00053\u0000"+
		"\u0000\u0453\u0452\u0001\u0000\u0000\u0000\u0453\u0454\u0001\u0000\u0000"+
		"\u0000\u0454\u0459\u0001\u0000\u0000\u0000\u0455\u0456\u0005@\u0000\u0000"+
		"\u0456\u0458\u00053\u0000\u0000\u0457\u0455\u0001\u0000\u0000\u0000\u0458"+
		"\u045b\u0001\u0000\u0000\u0000\u0459\u0457\u0001\u0000\u0000\u0000\u0459"+
		"\u045a\u0001\u0000\u0000\u0000\u045a\u045c\u0001\u0000\u0000\u0000\u045b"+
		"\u0459\u0001\u0000\u0000\u0000\u045c\u045e\u0005\u001c\u0000\u0000\u045d"+
		"\u0447\u0001\u0000\u0000\u0000\u045d\u045e\u0001\u0000\u0000\u0000\u045e"+
		"\u0460\u0001\u0000\u0000\u0000\u045f\u0461\u0005\u001c\u0000\u0000\u0460"+
		"\u045f\u0001\u0000\u0000\u0000\u0460\u0461\u0001\u0000\u0000\u0000\u0461"+
		"\u0462\u0001\u0000\u0000\u0000\u0462\u049e\u0005\u001d\u0000\u0000\u0463"+
		"\u0469\u0003B!\u0000\u0464\u046a\u0003\u0080@\u0000\u0465\u0466\u0005"+
		"1\u0000\u0000\u0466\u0467\u0005\u0006\u0000\u0000\u0467\u046a\u00051\u0000"+
		"\u0000\u0468\u046a\u0003&\u0013\u0000\u0469\u0464\u0001\u0000\u0000\u0000"+
		"\u0469\u0465\u0001\u0000\u0000\u0000\u0469\u0468\u0001\u0000\u0000\u0000"+
		"\u0469\u046a\u0001\u0000\u0000\u0000\u046a\u046c\u0001\u0000\u0000\u0000"+
		"\u046b\u046d\u00058\u0000\u0000\u046c\u046b\u0001\u0000\u0000\u0000\u046c"+
		"\u046d\u0001\u0000\u0000\u0000\u046d\u0478\u0001\u0000\u0000\u0000\u046e"+
		"\u046f\u0003\u0080@\u0000\u046f\u0472\u0005\u001b\u0000\u0000\u0470\u0473"+
		"\u00053\u0000\u0000\u0471\u0473\u0003&\u0013\u0000\u0472\u0470\u0001\u0000"+
		"\u0000\u0000\u0472\u0471\u0001\u0000\u0000\u0000\u0473\u0474\u0001\u0000"+
		"\u0000\u0000\u0474\u0476\u0005\u001c\u0000\u0000\u0475\u0477\u00058\u0000"+
		"\u0000\u0476\u0475\u0001\u0000\u0000\u0000\u0476\u0477\u0001\u0000\u0000"+
		"\u0000\u0477\u0479\u0001\u0000\u0000\u0000\u0478\u046e\u0001\u0000\u0000"+
		"\u0000\u0478\u0479\u0001\u0000\u0000\u0000\u0479\u047b\u0001\u0000\u0000"+
		"\u0000\u047a\u047c\u0003\u000e\u0007\u0000\u047b\u047a\u0001\u0000\u0000"+
		"\u0000\u047b\u047c\u0001\u0000\u0000\u0000\u047c\u047e\u0001\u0000\u0000"+
		"\u0000\u047d\u047f\u0003\u0012\t\u0000\u047e\u047d\u0001\u0000\u0000\u0000"+
		"\u047e\u047f\u0001\u0000\u0000\u0000\u047f\u0481\u0001\u0000\u0000\u0000"+
		"\u0480\u0482\u00058\u0000\u0000\u0481\u0480\u0001\u0000\u0000\u0000\u0481"+
		"\u0482\u0001\u0000\u0000\u0000\u0482\u049d\u0001\u0000\u0000\u0000\u0483"+
		"\u049d\u00032\u0019\u0000\u0484\u0486\u0003.\u0017\u0000\u0485\u0484\u0001"+
		"\u0000\u0000\u0000\u0485\u0486\u0001\u0000\u0000\u0000\u0486\u0488\u0001"+
		"\u0000\u0000\u0000\u0487\u0489\u0005\n\u0000\u0000\u0488\u0487\u0001\u0000"+
		"\u0000\u0000\u0488\u0489\u0001\u0000\u0000\u0000\u0489\u048a\u0001\u0000"+
		"\u0000\u0000\u048a\u048b\u00051\u0000\u0000\u048b\u048d\u00056\u0000\u0000"+
		"\u048c\u048e\u0003&\u0013\u0000\u048d\u048c\u0001\u0000\u0000\u0000\u048d"+
		"\u048e\u0001\u0000\u0000\u0000\u048e\u0490\u0001\u0000\u0000\u0000\u048f"+
		"\u0491\u0003\u0080@\u0000\u0490\u048f\u0001\u0000\u0000\u0000\u0490\u0491"+
		"\u0001\u0000\u0000\u0000\u0491\u0493\u0001\u0000\u0000\u0000\u0492\u0494"+
		"\u0005\u0006\u0000\u0000\u0493\u0492\u0001\u0000\u0000\u0000\u0493\u0494"+
		"\u0001\u0000\u0000\u0000\u0494\u0496\u0001\u0000\u0000\u0000\u0495\u0497"+
		"\u00058\u0000\u0000\u0496\u0495\u0001\u0000\u0000\u0000\u0496\u0497\u0001"+
		"\u0000\u0000\u0000\u0497\u0499\u0001\u0000\u0000\u0000\u0498\u049a\u0005"+
		"\u001e\u0000\u0000\u0499\u0498\u0001\u0000\u0000\u0000\u0499\u049a\u0001"+
		"\u0000\u0000\u0000\u049a\u049d\u0001\u0000\u0000\u0000\u049b\u049d\u0003"+
		"F#\u0000\u049c\u0463\u0001\u0000\u0000\u0000\u049c\u0483\u0001\u0000\u0000"+
		"\u0000\u049c\u0485\u0001\u0000\u0000\u0000\u049c\u049b\u0001\u0000\u0000"+
		"\u0000\u049d\u04a0\u0001\u0000\u0000\u0000\u049e\u049c\u0001\u0000\u0000"+
		"\u0000\u049e\u049f\u0001\u0000\u0000\u0000\u049f\u04a1\u0001\u0000\u0000"+
		"\u0000\u04a0\u049e\u0001\u0000\u0000\u0000\u04a1\u04e1\u0005\u001e\u0000"+
		"\u0000\u04a2\u04a3\u00051\u0000\u0000\u04a3\u04ab\u0005\u001b\u0000\u0000"+
		"\u04a4\u04a5\u00051\u0000\u0000\u04a5\u04a9\u00057\u0000\u0000\u04a6\u04aa"+
		"\u00051\u0000\u0000\u04a7\u04aa\u0003\u001c\u000e\u0000\u04a8\u04aa\u0003"+
		"\u001a\r\u0000\u04a9\u04a6\u0001\u0000\u0000\u0000\u04a9\u04a7\u0001\u0000"+
		"\u0000\u0000\u04a9\u04a8\u0001\u0000\u0000\u0000\u04a9\u04aa\u0001\u0000"+
		"\u0000\u0000\u04aa\u04ac\u0001\u0000\u0000\u0000\u04ab\u04a4\u0001\u0000"+
		"\u0000\u0000\u04ab\u04ac\u0001\u0000\u0000\u0000\u04ac\u04ae\u0001\u0000"+
		"\u0000\u0000\u04ad\u04af\u00053\u0000\u0000\u04ae\u04ad\u0001\u0000\u0000"+
		"\u0000\u04ae\u04af\u0001\u0000\u0000\u0000\u04af\u04b4\u0001\u0000\u0000"+
		"\u0000\u04b0\u04b1\u0005@\u0000\u0000\u04b1\u04b3\u00053\u0000\u0000\u04b2"+
		"\u04b0\u0001\u0000\u0000\u0000\u04b3\u04b6\u0001\u0000\u0000\u0000\u04b4"+
		"\u04b2\u0001\u0000\u0000\u0000\u04b4\u04b5\u0001\u0000\u0000\u0000\u04b5"+
		"\u04b7\u0001\u0000\u0000\u0000\u04b6\u04b4\u0001\u0000\u0000\u0000\u04b7"+
		"\u04b8\u0005\u001c\u0000\u0000\u04b8\u04b9\u0005\u001d\u0000\u0000\u04b9"+
		"\u04ba\u0003$\u0012\u0000\u04ba\u04bb\u0005\u001e\u0000\u0000\u04bb\u04e1"+
		"\u0001\u0000\u0000\u0000\u04bc\u04bd\u0005\u001d\u0000\u0000\u04bd\u04be"+
		"\u00032\u0019\u0000\u04be\u04bf\u0005\u001e\u0000\u0000\u04bf\u04e1\u0001"+
		"\u0000\u0000\u0000\u04c0\u04c2\u00051\u0000\u0000\u04c1\u04c0\u0001\u0000"+
		"\u0000\u0000\u04c1\u04c2\u0001\u0000\u0000\u0000\u04c2\u04c3\u0001\u0000"+
		"\u0000\u0000\u04c3\u04c4\u0005\u001b\u0000\u0000\u04c4\u04c5\u0005;\u0000"+
		"\u0000\u04c5\u04c8\u00032\u0019\u0000\u04c6\u04c7\u0005\u0006\u0000\u0000"+
		"\u04c7\u04c9\u00051\u0000\u0000\u04c8\u04c6\u0001\u0000\u0000\u0000\u04c8"+
		"\u04c9\u0001\u0000\u0000\u0000\u04c9\u04ca\u0001\u0000\u0000\u0000\u04ca"+
		"\u04cb\u0005;\u0000\u0000\u04cb\u04ce\u00032\u0019\u0000\u04cc\u04cd\u0005"+
		"\u0006\u0000\u0000\u04cd\u04cf\u00051\u0000\u0000\u04ce\u04cc\u0001\u0000"+
		"\u0000\u0000\u04ce\u04cf\u0001\u0000\u0000\u0000\u04cf\u04d0\u0001\u0000"+
		"\u0000\u0000\u04d0\u04d1\u0005;\u0000\u0000\u04d1\u04d4\u00032\u0019\u0000"+
		"\u04d2\u04d3\u0005\u0006\u0000\u0000\u04d3\u04d5\u00051\u0000\u0000\u04d4"+
		"\u04d2\u0001\u0000\u0000\u0000\u04d4\u04d5\u0001\u0000\u0000\u0000\u04d5"+
		"\u04d6\u0001\u0000\u0000\u0000\u04d6\u04de\u0005\u001c\u0000\u0000\u04d7"+
		"\u04db\u0005%\u0000\u0000\u04d8\u04da\u0003\u000e\u0007\u0000\u04d9\u04d8"+
		"\u0001\u0000\u0000\u0000\u04da\u04dd\u0001\u0000\u0000\u0000\u04db\u04d9"+
		"\u0001\u0000\u0000\u0000\u04db\u04dc\u0001\u0000\u0000\u0000\u04dc\u04df"+
		"\u0001\u0000\u0000\u0000\u04dd\u04db\u0001\u0000\u0000\u0000\u04de\u04d7"+
		"\u0001\u0000\u0000\u0000\u04de\u04df\u0001\u0000\u0000\u0000\u04df\u04e1"+
		"\u0001\u0000\u0000\u0000\u04e0\u045d\u0001\u0000\u0000\u0000\u04e0\u04a2"+
		"\u0001\u0000\u0000\u0000\u04e0\u04bc\u0001\u0000\u0000\u0000\u04e0\u04c1"+
		"\u0001\u0000\u0000\u0000\u04e1E\u0001\u0000\u0000\u0000\u04e2\u04e3\u0005"+
		"1\u0000\u0000\u04e3\u04e4\u0005\u0006\u0000\u0000\u04e4\u04e5\u00051\u0000"+
		"\u0000\u04e5\u04e7\u00056\u0000\u0000\u04e6\u04e8\u0003\u000e\u0007\u0000"+
		"\u04e7\u04e6\u0001\u0000\u0000\u0000\u04e7\u04e8\u0001\u0000\u0000\u0000"+
		"\u04e8G\u0001\u0000\u0000\u0000\u04e9\u04ec\u0005C\u0000\u0000\u04ea\u04ec"+
		"\u0005D\u0000\u0000\u04eb\u04e9\u0001\u0000\u0000\u0000\u04eb\u04ea\u0001"+
		"\u0000\u0000\u0000\u04ecI\u0001\u0000\u0000\u0000\u04ed\u04ee\u0005\u0014"+
		"\u0000\u0000\u04ee\u04ef\u0005\u001b\u0000\u0000\u04ef\u04f0\u00051\u0000"+
		"\u0000\u04f0\u04f1\u0005\u001c\u0000\u0000\u04f1\u04f2\u00056\u0000\u0000"+
		"\u04f2\u04f3\u00053\u0000\u0000\u04f3\u04f4\u0005\u001f\u0000\u0000\u04f4"+
		"\u04f5\u0005\u000e\u0000\u0000\u04f5\u04f6\u0005\u0006\u0000\u0000\u04f6"+
		"\u04f7\u00051\u0000\u0000\u04f7\u04f8\u0005 \u0000\u0000\u04f8\u04f9\u0005"+
		"6\u0000\u0000\u04f9\u04fa\u00053\u0000\u0000\u04fa\u04fe\u0005\b\u0000"+
		"\u0000\u04fb\u04fd\u00051\u0000\u0000\u04fc\u04fb\u0001\u0000\u0000\u0000"+
		"\u04fd\u0500\u0001\u0000\u0000\u0000\u04fe\u04fc\u0001\u0000\u0000\u0000"+
		"\u04fe\u04ff\u0001\u0000\u0000\u0000\u04ff\u0501\u0001\u0000\u0000\u0000"+
		"\u0500\u04fe\u0001\u0000\u0000\u0000\u0501\u0502\u0005\u0016\u0000\u0000"+
		"\u0502K\u0001\u0000\u0000\u0000\u0503\u0504\u0003h4\u0000\u0504\u0505"+
		"\u00056\u0000\u0000\u0505\u0506\u00053\u0000\u0000\u0506\u050a\u0005\b"+
		"\u0000\u0000\u0507\u0509\u00051\u0000\u0000\u0508\u0507\u0001\u0000\u0000"+
		"\u0000\u0509\u050c\u0001\u0000\u0000\u0000\u050a\u0508\u0001\u0000\u0000"+
		"\u0000\u050a\u050b\u0001\u0000\u0000\u0000\u050b\u050d\u0001\u0000\u0000"+
		"\u0000\u050c\u050a\u0001\u0000\u0000\u0000\u050d\u050e\u0005\u0016\u0000"+
		"\u0000\u050e\u0621\u0001\u0000\u0000\u0000\u050f\u0510\u0005\u0014\u0000"+
		"\u0000\u0510\u0514\u0005\u0015\u0000\u0000\u0511\u0513\u00051\u0000\u0000"+
		"\u0512\u0511\u0001\u0000\u0000\u0000\u0513\u0516\u0001\u0000\u0000\u0000"+
		"\u0514\u0512\u0001\u0000\u0000\u0000\u0514\u0515\u0001\u0000\u0000\u0000"+
		"\u0515\u0517\u0001\u0000\u0000\u0000\u0516\u0514\u0001\u0000\u0000\u0000"+
		"\u0517\u0621\u0005\u0016\u0000\u0000\u0518\u0519\u0005\u0002\u0000\u0000"+
		"\u0519\u051a\u00056\u0000\u0000\u051a\u051e\u00053\u0000\u0000\u051b\u051d"+
		"\u0005\u001d\u0000\u0000\u051c\u051b\u0001\u0000\u0000\u0000\u051d\u0520"+
		"\u0001\u0000\u0000\u0000\u051e\u051c\u0001\u0000\u0000\u0000\u051e\u051f"+
		"\u0001\u0000\u0000\u0000\u051f\u0521\u0001\u0000\u0000\u0000\u0520\u051e"+
		"\u0001\u0000\u0000\u0000\u0521\u0522\u00051\u0000\u0000\u0522\u0526\u0005"+
		"\u0018\u0000\u0000\u0523\u0525\u0005\u001e\u0000\u0000\u0524\u0523\u0001"+
		"\u0000\u0000\u0000\u0525\u0528\u0001\u0000\u0000\u0000\u0526\u0524\u0001"+
		"\u0000\u0000\u0000\u0526\u0527\u0001\u0000\u0000\u0000\u0527\u0529\u0001"+
		"\u0000\u0000\u0000\u0528\u0526\u0001\u0000\u0000\u0000\u0529\u0621\u0005"+
		"\u0016\u0000\u0000\u052a\u052b\u0005\u0014\u0000\u0000\u052b\u052c\u0005"+
		"\u000e\u0000\u0000\u052c\u0530\u00056\u0000\u0000\u052d\u052f\u00053\u0000"+
		"\u0000\u052e\u052d\u0001\u0000\u0000\u0000\u052f\u0532\u0001\u0000\u0000"+
		"\u0000\u0530\u052e\u0001\u0000\u0000\u0000\u0530\u0531\u0001\u0000\u0000"+
		"\u0000\u0531\u0533\u0001\u0000\u0000\u0000\u0532\u0530\u0001\u0000\u0000"+
		"\u0000\u0533\u0535\u0005\u0015\u0000\u0000\u0534\u0536\u0003N\'\u0000"+
		"\u0535\u0534\u0001\u0000\u0000\u0000\u0535\u0536\u0001\u0000\u0000\u0000"+
		"\u0536\u0537\u0001\u0000\u0000\u0000\u0537\u0621\u0005\u0016\u0000\u0000"+
		"\u0538\u0539\u0005\u0014\u0000\u0000\u0539\u053f\u0005\u0012\u0000\u0000"+
		"\u053a\u053e\u0003\\.\u0000\u053b\u053e\u0003^/\u0000\u053c\u053e\u0003"+
		"d2\u0000\u053d\u053a\u0001\u0000\u0000\u0000\u053d\u053b\u0001\u0000\u0000"+
		"\u0000\u053d\u053c\u0001\u0000\u0000\u0000\u053e\u0541\u0001\u0000\u0000"+
		"\u0000\u053f\u053d\u0001\u0000\u0000\u0000\u053f\u0540\u0001\u0000\u0000"+
		"\u0000\u0540\u0542\u0001\u0000\u0000\u0000\u0541\u053f\u0001\u0000\u0000"+
		"\u0000\u0542\u0621\u0005\u0016\u0000\u0000\u0543\u0621\u0005\u0017\u0000"+
		"\u0000\u0544\u054b\u0003h4\u0000\u0545\u0547\u00051\u0000\u0000\u0546"+
		"\u0545\u0001\u0000\u0000\u0000\u0547\u054a\u0001\u0000\u0000\u0000\u0548"+
		"\u0546\u0001\u0000\u0000\u0000\u0548\u0549\u0001\u0000\u0000\u0000\u0549"+
		"\u054c\u0001\u0000\u0000\u0000\u054a\u0548\u0001\u0000\u0000\u0000\u054b"+
		"\u0548\u0001\u0000\u0000\u0000\u054b\u054c\u0001\u0000\u0000\u0000\u054c"+
		"\u0550\u0001\u0000\u0000\u0000\u054d\u054f\u0003J%\u0000\u054e\u054d\u0001"+
		"\u0000\u0000\u0000\u054f\u0552\u0001\u0000\u0000\u0000\u0550\u054e\u0001"+
		"\u0000\u0000\u0000\u0550\u0551\u0001\u0000\u0000\u0000\u0551\u0554\u0001"+
		"\u0000\u0000\u0000\u0552\u0550\u0001\u0000\u0000\u0000\u0553\u0555\u0003"+
		"R)\u0000\u0554\u0553\u0001\u0000\u0000\u0000\u0554\u0555\u0001\u0000\u0000"+
		"\u0000\u0555\u0556\u0001\u0000\u0000\u0000\u0556\u0557\u0005\u0016\u0000"+
		"\u0000\u0557\u0621\u0001\u0000\u0000\u0000\u0558\u0621\u0003N\'\u0000"+
		"\u0559\u0621\u0003P(\u0000\u055a\u055b\u0005\u0014\u0000\u0000\u055b\u055c"+
		"\u0005\u000e\u0000\u0000\u055c\u055d\u00056\u0000\u0000\u055d\u055e\u0005"+
		"3\u0000\u0000\u055e\u0621\u0005\u0015\u0000\u0000\u055f\u0560\u0005\u0014"+
		"\u0000\u0000\u0560\u0561\u0005\u0001\u0000\u0000\u0561\u0562\u00056\u0000"+
		"\u0000\u0562\u0563\u00053\u0000\u0000\u0563\u0564\u0005\u000e\u0000\u0000"+
		"\u0564\u0565\u00056\u0000\u0000\u0565\u0566\u00053\u0000\u0000\u0566\u0621"+
		"\u0005\b\u0000\u0000\u0567\u0568\u0005\u0014\u0000\u0000\u0568\u056c\u0005"+
		"\b\u0000\u0000\u0569\u056b\u00051\u0000\u0000\u056a\u0569\u0001\u0000"+
		"\u0000\u0000\u056b\u056e\u0001\u0000\u0000\u0000\u056c\u056a\u0001\u0000"+
		"\u0000\u0000\u056c\u056d\u0001\u0000\u0000\u0000\u056d\u056f\u0001\u0000"+
		"\u0000\u0000\u056e\u056c\u0001\u0000\u0000\u0000\u056f\u0621\u0005\u0016"+
		"\u0000\u0000\u0570\u0571\u0005\u0014\u0000\u0000\u0571\u0572\u0005\u0002"+
		"\u0000\u0000\u0572\u0573\u00056\u0000\u0000\u0573\u0575\u00053\u0000\u0000"+
		"\u0574\u0576\u0005\b\u0000\u0000\u0575\u0574\u0001\u0000\u0000\u0000\u0575"+
		"\u0576\u0001\u0000\u0000\u0000\u0576\u0577\u0001\u0000\u0000\u0000\u0577"+
		"\u0579\u0003d2\u0000\u0578\u057a\u0005\u0016\u0000\u0000\u0579\u0578\u0001"+
		"\u0000\u0000\u0000\u0579\u057a\u0001\u0000\u0000\u0000\u057a\u0584\u0001"+
		"\u0000\u0000\u0000\u057b\u057c\u00056\u0000\u0000\u057c\u057d\u00053\u0000"+
		"\u0000\u057d\u057e\u0005\u000e\u0000\u0000\u057e\u057f\u00056\u0000\u0000"+
		"\u057f\u0580\u00053\u0000\u0000\u0580\u0581\u00051\u0000\u0000\u0581\u0582"+
		"\u00056\u0000\u0000\u0582\u0583\u00053\u0000\u0000\u0583\u0585\u0005\b"+
		"\u0000\u0000\u0584\u057b\u0001\u0000\u0000\u0000\u0584\u0585\u0001\u0000"+
		"\u0000\u0000\u0585\u0621\u0001\u0000\u0000\u0000\u0586\u0587\u0005\u0014"+
		"\u0000\u0000\u0587\u0588\u0005\u001f\u0000\u0000\u0588\u0589\u00051\u0000"+
		"\u0000\u0589\u058a\u0005 \u0000\u0000\u058a\u058b\u00056\u0000\u0000\u058b"+
		"\u058c\u00053\u0000\u0000\u058c\u058d\u0005\u001f\u0000\u0000\u058d\u058e"+
		"\u00051\u0000\u0000\u058e\u058f\u0005 \u0000\u0000\u058f\u0590\u00056"+
		"\u0000\u0000\u0590\u0591\u00053\u0000\u0000\u0591\u0592\u00055\u0000\u0000"+
		"\u0592\u0621\u0005\b\u0000\u0000\u0593\u0594\u0005\u0014\u0000\u0000\u0594"+
		"\u0595\u0005\u001f\u0000\u0000\u0595\u0596\u00051\u0000\u0000\u0596\u0597"+
		"\u0005 \u0000\u0000\u0597\u0598\u00056\u0000\u0000\u0598\u0599\u00053"+
		"\u0000\u0000\u0599\u059a\u0005\u001f\u0000\u0000\u059a\u059b\u00051\u0000"+
		"\u0000\u059b\u059c\u0005 \u0000\u0000\u059c\u059d\u00056\u0000\u0000\u059d"+
		"\u059e\u00053\u0000\u0000\u059e\u059f\u0005\u000e\u0000\u0000\u059f\u05a0"+
		"\u00056\u0000\u0000\u05a0\u05a1\u00053\u0000\u0000\u05a1\u0621\u0005\u0018"+
		"\u0000\u0000\u05a2\u0621\u0005\u0016\u0000\u0000\u05a3\u05a4\u0005\u0014"+
		"\u0000\u0000\u05a4\u05a5\u0005\u001f\u0000\u0000\u05a5\u05a6\u00051\u0000"+
		"\u0000\u05a6\u05a7\u0005 \u0000\u0000\u05a7\u05a8\u00056\u0000\u0000\u05a8"+
		"\u05a9\u00053\u0000\u0000\u05a9\u05aa\u0005\u001f\u0000\u0000\u05aa\u05ab"+
		"\u00051\u0000\u0000\u05ab\u05ac\u0005 \u0000\u0000\u05ac\u05ad\u00056"+
		"\u0000\u0000\u05ad\u05ae\u00053\u0000\u0000\u05ae\u0621\u0005\u0018\u0000"+
		"\u0000\u05af\u05b0\u0005\u0014\u0000\u0000\u05b0\u05b1\u00051\u0000\u0000"+
		"\u05b1\u05b2\u00056\u0000\u0000\u05b2\u05b3\u00053\u0000\u0000\u05b3\u05b4"+
		"\u00051\u0000\u0000\u05b4\u05b5\u00056\u0000\u0000\u05b5\u05b6\u00053"+
		"\u0000\u0000\u05b6\u05b7\u0005\u001f\u0000\u0000\u05b7\u05b8\u0005\u001b"+
		"\u0000\u0000\u05b8\u05b9\u0005\u0011\u0000\u0000\u05b9\u05ba\u0005\u001c"+
		"\u0000\u0000\u05ba\u05bb\u0005 \u0000\u0000\u05bb\u05bc\u00056\u0000\u0000"+
		"\u05bc\u05bd\u00053\u0000\u0000\u05bd\u05be\u00051\u0000\u0000\u05be\u05bf"+
		"\u00056\u0000\u0000\u05bf\u05c0\u00053\u0000\u0000\u05c0\u05c1\u00051"+
		"\u0000\u0000\u05c1\u0621\u0005\u0018\u0000\u0000\u05c2\u05c3\u0005\u0014"+
		"\u0000\u0000\u05c3\u05c4\u00051\u0000\u0000\u05c4\u05c5\u00056\u0000\u0000"+
		"\u05c5\u05c6\u00053\u0000\u0000\u05c6\u05c7\u0005\u001f\u0000\u0000\u05c7"+
		"\u05c8\u0005\u001b\u0000\u0000\u05c8\u05c9\u0005\u0011\u0000\u0000\u05c9"+
		"\u05ca\u0005\u001c\u0000\u0000\u05ca\u05cb\u0005 \u0000\u0000\u05cb\u05cc"+
		"\u00056\u0000\u0000\u05cc\u05cd\u00053\u0000\u0000\u05cd\u05ce\u00051"+
		"\u0000\u0000\u05ce\u05cf\u00056\u0000\u0000\u05cf\u05d0\u00053\u0000\u0000"+
		"\u05d0\u05d1\u00051\u0000\u0000\u05d1\u05d2\u0005\b\u0000\u0000\u05d2"+
		"\u0621\u0005\u0016\u0000\u0000\u05d3\u05d4\u0005\u0014\u0000\u0000\u05d4"+
		"\u05d5\u00051\u0000\u0000\u05d5\u05d6\u00056\u0000\u0000\u05d6\u05d7\u0005"+
		"3\u0000\u0000\u05d7\u05db\u0005\b\u0000\u0000\u05d8\u05da\u0005\u001d"+
		"\u0000\u0000\u05d9\u05d8\u0001\u0000\u0000\u0000\u05da\u05dd\u0001\u0000"+
		"\u0000\u0000\u05db\u05d9\u0001\u0000\u0000\u0000\u05db\u05dc\u0001\u0000"+
		"\u0000\u0000\u05dc\u05de\u0001\u0000\u0000\u0000\u05dd\u05db\u0001\u0000"+
		"\u0000\u0000\u05de\u05df\u00051\u0000\u0000\u05df\u05e0\u0005\u001a\u0000"+
		"\u0000\u05e0\u05e1\u00053\u0000\u0000\u05e1\u05e2\u00057\u0000\u0000\u05e2"+
		"\u05e6\u00053\u0000\u0000\u05e3\u05e5\u0005\u001e\u0000\u0000\u05e4\u05e3"+
		"\u0001\u0000\u0000\u0000\u05e5\u05e8\u0001\u0000\u0000\u0000\u05e6\u05e4"+
		"\u0001\u0000\u0000\u0000\u05e6\u05e7\u0001\u0000\u0000\u0000\u05e7\u05e9"+
		"\u0001\u0000\u0000\u0000\u05e8\u05e6\u0001\u0000\u0000\u0000\u05e9\u0621"+
		"\u0005\u0016\u0000\u0000\u05ea\u05eb\u0005\u0014\u0000\u0000\u05eb\u05ec"+
		"\u0005\u001b\u0000\u0000\u05ec\u05ed\u00051\u0000\u0000\u05ed\u05ee\u0005"+
		"\u001c\u0000\u0000\u05ee\u05ef\u00056\u0000\u0000\u05ef\u05f0\u00053\u0000"+
		"\u0000\u05f0\u05f1\u0005:\u0000\u0000\u05f1\u05f2\u00051\u0000\u0000\u05f2"+
		"\u05f3\u00056\u0000\u0000\u05f3\u05f4\u00053\u0000\u0000\u05f4\u05f5\u0005"+
		"\b\u0000\u0000\u05f5\u05f9\u0001\u0000\u0000\u0000\u05f6\u05f7\u0005\b"+
		"\u0000\u0000\u05f7\u05f8\u00051\u0000\u0000\u05f8\u05fa\u0005\u0016\u0000"+
		"\u0000\u05f9\u05f6\u0001\u0000\u0000\u0000\u05f9\u05fa\u0001\u0000\u0000"+
		"\u0000\u05fa\u0621\u0001\u0000\u0000\u0000\u05fb\u05fc\u0005\u0014\u0000"+
		"\u0000\u05fc\u05fd\u0005\u001b\u0000\u0000\u05fd\u05fe\u00051\u0000\u0000"+
		"\u05fe\u05ff\u0005\u001c\u0000\u0000\u05ff\u0600\u00056\u0000\u0000\u0600"+
		"\u0601\u00053\u0000\u0000\u0601\u0602\u0005\b\u0000\u0000\u0602\u0603"+
		"\u00051\u0000\u0000\u0603\u0621\u0005\u0016\u0000\u0000\u0604\u0605\u0005"+
		"\u0013\u0000\u0000\u0605\u0606\u0005\u0004\u0000\u0000\u0606\u0607\u0005"+
		":\u0000\u0000\u0607\u0608\u00051\u0000\u0000\u0608\u0621\u0005\b\u0000"+
		"\u0000\u0609\u060a\u0005\u0019\u0000\u0000\u060a\u060b\u0005\u0004\u0000"+
		"\u0000\u060b\u0621\u0005\b\u0000\u0000\u060c\u060d\u0005\u0014\u0000\u0000"+
		"\u060d\u0611\u0005\b\u0000\u0000\u060e\u0610\u0005\u001d\u0000\u0000\u060f"+
		"\u060e\u0001\u0000\u0000\u0000\u0610\u0613\u0001\u0000\u0000\u0000\u0611"+
		"\u060f\u0001\u0000\u0000\u0000\u0611\u0612\u0001\u0000\u0000\u0000\u0612"+
		"\u0614\u0001\u0000\u0000\u0000\u0613\u0611\u0001\u0000\u0000\u0000\u0614"+
		"\u0615\u00051\u0000\u0000\u0615\u0616\u0005\u001a\u0000\u0000\u0616\u0617"+
		"\u00053\u0000\u0000\u0617\u0618\u00057\u0000\u0000\u0618\u061c\u00053"+
		"\u0000\u0000\u0619\u061b\u0005\u001e\u0000\u0000\u061a\u0619\u0001\u0000"+
		"\u0000\u0000\u061b\u061e\u0001\u0000\u0000\u0000\u061c\u061a\u0001\u0000"+
		"\u0000\u0000\u061c\u061d\u0001\u0000\u0000\u0000\u061d\u061f\u0001\u0000"+
		"\u0000\u0000\u061e\u061c\u0001\u0000\u0000\u0000\u061f\u0621\u0005\u0016"+
		"\u0000\u0000\u0620\u0503\u0001\u0000\u0000\u0000\u0620\u050f\u0001\u0000"+
		"\u0000\u0000\u0620\u0518\u0001\u0000\u0000\u0000\u0620\u052a\u0001\u0000"+
		"\u0000\u0000\u0620\u0538\u0001\u0000\u0000\u0000\u0620\u0543\u0001\u0000"+
		"\u0000\u0000\u0620\u0544\u0001\u0000\u0000\u0000\u0620\u0558\u0001\u0000"+
		"\u0000\u0000\u0620\u0559\u0001\u0000\u0000\u0000\u0620\u055a\u0001\u0000"+
		"\u0000\u0000\u0620\u055f\u0001\u0000\u0000\u0000\u0620\u0567\u0001\u0000"+
		"\u0000\u0000\u0620\u0570\u0001\u0000\u0000\u0000\u0620\u0586\u0001\u0000"+
		"\u0000\u0000\u0620\u0593\u0001\u0000\u0000\u0000\u0620\u05a2\u0001\u0000"+
		"\u0000\u0000\u0620\u05a3\u0001\u0000\u0000\u0000\u0620\u05af\u0001\u0000"+
		"\u0000\u0000\u0620\u05c2\u0001\u0000\u0000\u0000\u0620\u05d3\u0001\u0000"+
		"\u0000\u0000\u0620\u05ea\u0001\u0000\u0000\u0000\u0620\u05fb\u0001\u0000"+
		"\u0000\u0000\u0620\u0604\u0001\u0000\u0000\u0000\u0620\u0609\u0001\u0000"+
		"\u0000\u0000\u0620\u060c\u0001\u0000\u0000\u0000\u0621M\u0001\u0000\u0000"+
		"\u0000\u0622\u0623\u0005\u0014\u0000\u0000\u0623\u0624\u0005\u000e\u0000"+
		"\u0000\u0624\u0628\u00056\u0000\u0000\u0625\u0627\u00053\u0000\u0000\u0626"+
		"\u0625\u0001\u0000\u0000\u0000\u0627\u062a\u0001\u0000\u0000\u0000\u0628"+
		"\u0626\u0001\u0000\u0000\u0000\u0628\u0629\u0001\u0000\u0000\u0000\u0629"+
		"\u062b\u0001\u0000\u0000\u0000\u062a\u0628\u0001\u0000\u0000\u0000\u062b"+
		"\u062d\u0005\u0015\u0000\u0000\u062c\u062e\u00051\u0000\u0000\u062d\u062c"+
		"\u0001\u0000\u0000\u0000\u062d\u062e\u0001\u0000\u0000\u0000\u062e\u062f"+
		"\u0001\u0000\u0000\u0000\u062f\u0630\u0005\u0016\u0000\u0000\u0630O\u0001"+
		"\u0000\u0000\u0000\u0631\u0632\u0005\u0014\u0000\u0000\u0632\u0635\u0005"+
		"\u0004\u0000\u0000\u0633\u0634\u0005:\u0000\u0000\u0634\u0636\u00051\u0000"+
		"\u0000\u0635\u0633\u0001\u0000\u0000\u0000\u0635\u0636\u0001\u0000\u0000"+
		"\u0000\u0636\u0637\u0001\u0000\u0000\u0000\u0637\u0638\u0003R)\u0000\u0638"+
		"\u0639\u0005\u0016\u0000\u0000\u0639Q\u0001\u0000\u0000\u0000\u063a\u0640"+
		"\u0003L&\u0000\u063b\u0640\u0003d2\u0000\u063c\u0640\u0003H$\u0000\u063d"+
		"\u0640\u00053\u0000\u0000\u063e\u0640\u0005T\u0000\u0000\u063f\u063a\u0001"+
		"\u0000\u0000\u0000\u063f\u063b\u0001\u0000\u0000\u0000\u063f\u063c\u0001"+
		"\u0000\u0000\u0000\u063f\u063d\u0001\u0000\u0000\u0000\u063f\u063e\u0001"+
		"\u0000\u0000\u0000\u0640\u0641\u0001\u0000\u0000\u0000\u0641\u063f\u0001"+
		"\u0000\u0000\u0000\u0641\u0642\u0001\u0000\u0000\u0000\u0642S\u0001\u0000"+
		"\u0000\u0000\u0643\u0644\u0005,\u0000\u0000\u0644\u064b\u00051\u0000\u0000"+
		"\u0645\u0646\u0005\u001b\u0000\u0000\u0646\u0647\u0005\u001d\u0000\u0000"+
		"\u0647\u0648\u0003X,\u0000\u0648\u0649\u0005\u001e\u0000\u0000\u0649\u064a"+
		"\u0005\u001c\u0000\u0000\u064a\u064c\u0001\u0000\u0000\u0000\u064b\u0645"+
		"\u0001\u0000\u0000\u0000\u064b\u064c\u0001\u0000\u0000\u0000\u064c\u0651"+
		"\u0001\u0000\u0000\u0000\u064d\u0651\u0003V+\u0000\u064e\u0651\u0003r"+
		"9\u0000\u064f\u0651\u0003v;\u0000\u0650\u0643\u0001\u0000\u0000\u0000"+
		"\u0650\u064d\u0001\u0000\u0000\u0000\u0650\u064e\u0001\u0000\u0000\u0000"+
		"\u0650\u064f\u0001\u0000\u0000\u0000\u0651U\u0001\u0000\u0000\u0000\u0652"+
		"\u0654\u00051\u0000\u0000\u0653\u0652\u0001\u0000\u0000\u0000\u0653\u0654"+
		"\u0001\u0000\u0000\u0000\u0654\u0656\u0001\u0000\u0000\u0000\u0655\u0657"+
		"\u0005#\u0000\u0000\u0656\u0655\u0001\u0000\u0000\u0000\u0656\u0657\u0001"+
		"\u0000\u0000\u0000\u0657\u0658\u0001\u0000\u0000\u0000\u0658\u0659\u0005"+
		"7\u0000\u0000\u0659\u065a\u0005\u001f\u0000\u0000\u065a\u065f\u0003\n"+
		"\u0005\u0000\u065b\u065c\u00059\u0000\u0000\u065c\u065e\u0003\n\u0005"+
		"\u0000\u065d\u065b\u0001\u0000\u0000\u0000\u065e\u0661\u0001\u0000\u0000"+
		"\u0000\u065f\u065d\u0001\u0000\u0000\u0000\u065f\u0660\u0001\u0000\u0000"+
		"\u0000\u0660\u0663\u0001\u0000\u0000\u0000\u0661\u065f\u0001\u0000\u0000"+
		"\u0000\u0662\u0664\u00059\u0000\u0000\u0663\u0662\u0001\u0000\u0000\u0000"+
		"\u0663\u0664\u0001\u0000\u0000\u0000\u0664\u0665\u0001\u0000\u0000\u0000"+
		"\u0665\u0666\u0005 \u0000\u0000\u0666\u0667\u00059\u0000\u0000\u0667W"+
		"\u0001\u0000\u0000\u0000\u0668\u066e\u0003r9\u0000\u0669\u066e\u0003v"+
		";\u0000\u066a\u066e\u0003V+\u0000\u066b\u066e\u0003L&\u0000\u066c\u066e"+
		"\u0003^/\u0000\u066d\u0668\u0001\u0000\u0000\u0000\u066d\u0669\u0001\u0000"+
		"\u0000\u0000\u066d\u066a\u0001\u0000\u0000\u0000\u066d\u066b\u0001\u0000"+
		"\u0000\u0000\u066d\u066c\u0001\u0000\u0000\u0000\u066e\u0671\u0001\u0000"+
		"\u0000\u0000\u066f\u066d\u0001\u0000\u0000\u0000\u066f\u0670\u0001\u0000"+
		"\u0000\u0000\u0670\u0672\u0001\u0000\u0000\u0000\u0671\u066f\u0001\u0000"+
		"\u0000\u0000\u0672\u0682\u0005\u0000\u0000\u0001\u0673\u067c\u0003p8\u0000"+
		"\u0674\u067c\u0003Z-\u0000\u0675\u067c\u0003V+\u0000\u0676\u067c\u0003"+
		"\u000e\u0007\u0000\u0677\u067c\u0003r9\u0000\u0678\u067c\u0003v;\u0000"+
		"\u0679\u067c\u0003L&\u0000\u067a\u067c\u0003^/\u0000\u067b\u0673\u0001"+
		"\u0000\u0000\u0000\u067b\u0674\u0001\u0000\u0000\u0000\u067b\u0675\u0001"+
		"\u0000\u0000\u0000\u067b\u0676\u0001\u0000\u0000\u0000\u067b\u0677\u0001"+
		"\u0000\u0000\u0000\u067b\u0678\u0001\u0000\u0000\u0000\u067b\u0679\u0001"+
		"\u0000\u0000\u0000\u067b\u067a\u0001\u0000\u0000\u0000\u067c\u067f\u0001"+
		"\u0000\u0000\u0000\u067d\u067b\u0001\u0000\u0000\u0000\u067d\u067e\u0001"+
		"\u0000\u0000\u0000\u067e\u0680\u0001\u0000\u0000\u0000\u067f\u067d\u0001"+
		"\u0000\u0000\u0000\u0680\u0682\u0005\u0000\u0000\u0001\u0681\u066f\u0001"+
		"\u0000\u0000\u0000\u0681\u067d\u0001\u0000\u0000\u0000\u0682Y\u0001\u0000"+
		"\u0000\u0000\u0683\u0684\u0005U\u0000\u0000\u0684\u0685\u00057\u0000\u0000"+
		"\u0685\u0686\u0005(\u0000\u0000\u0686\u0687\u00059\u0000\u0000\u0687["+
		"\u0001\u0000\u0000\u0000\u0688\u0689\u0005A\u0000\u0000\u0689\u068a\u0005"+
		"6\u0000\u0000\u068a\u068f\u00053\u0000\u0000\u068b\u068c\u0005A\u0000"+
		"\u0000\u068c\u068d\u00056\u0000\u0000\u068d\u068f\u0005V\u0000\u0000\u068e"+
		"\u0688\u0001\u0000\u0000\u0000\u068e\u068b\u0001\u0000\u0000\u0000\u068f"+
		"]\u0001\u0000\u0000\u0000\u0690\u0695\u0003`0\u0000\u0691\u0695\u0003"+
		"b1\u0000\u0692\u0695\u0003x<\u0000\u0693\u0695\u0003z=\u0000\u0694\u0690"+
		"\u0001\u0000\u0000\u0000\u0694\u0691\u0001\u0000\u0000\u0000\u0694\u0692"+
		"\u0001\u0000\u0000\u0000\u0694\u0693\u0001\u0000\u0000\u0000\u0695_\u0001"+
		"\u0000\u0000\u0000\u0696\u0697\u0005\u0001\u0000\u0000\u0697\u069a\u0005"+
		"V\u0000\u0000\u0698\u0699\u0005\u0003\u0000\u0000\u0699\u069b\u0005V\u0000"+
		"\u0000\u069a\u0698\u0001\u0000\u0000\u0000\u069a\u069b\u0001\u0000\u0000"+
		"\u0000\u069b\u06a2\u0001\u0000\u0000\u0000\u069c\u069d\u0005\u0001\u0000"+
		"\u0000\u069d\u069e\u00057\u0000\u0000\u069e\u069f\u0005(\u0000\u0000\u069f"+
		"\u06a2\u00059\u0000\u0000\u06a0\u06a2\u0003V+\u0000\u06a1\u0696\u0001"+
		"\u0000\u0000\u0000\u06a1\u069c\u0001\u0000\u0000\u0000\u06a1\u06a0\u0001"+
		"\u0000\u0000\u0000\u06a2a\u0001\u0000\u0000\u0000\u06a3\u06a4\u0005\u0002"+
		"\u0000\u0000\u06a4\u06a5\u0005V\u0000\u0000\u06a5c\u0001\u0000\u0000\u0000"+
		"\u06a6\u06a7\u0005\u001d\u0000\u0000\u06a7\u06a8\u0003f3\u0000\u06a8\u06a9"+
		"\u0005\u001e\u0000\u0000\u06a9\u06b3\u0001\u0000\u0000\u0000\u06aa\u06ab"+
		"\u0005\u001f\u0000\u0000\u06ab\u06ac\u0003f3\u0000\u06ac\u06ad\u0005 "+
		"\u0000\u0000\u06ad\u06b3\u0001\u0000\u0000\u0000\u06ae\u06af\u0005\u001b"+
		"\u0000\u0000\u06af\u06b0\u0003f3\u0000\u06b0\u06b1\u0005\u001c\u0000\u0000"+
		"\u06b1\u06b3\u0001\u0000\u0000\u0000\u06b2\u06a6\u0001\u0000\u0000\u0000"+
		"\u06b2\u06aa\u0001\u0000\u0000\u0000\u06b2\u06ae\u0001\u0000\u0000\u0000"+
		"\u06b3e\u0001\u0000\u0000\u0000\u06b4\u06bd\u00051\u0000\u0000\u06b5\u06bd"+
		"\u00054\u0000\u0000\u06b6\u06bd\u00053\u0000\u0000\u06b7\u06bd\u0005("+
		"\u0000\u0000\u06b8\u06bd\u0003(\u0014\u0000\u06b9\u06bd\u0003*\u0015\u0000"+
		"\u06ba\u06bd\u0003d2\u0000\u06bb\u06bd\u0003\u0080@\u0000\u06bc\u06b4"+
		"\u0001\u0000\u0000\u0000\u06bc\u06b5\u0001\u0000\u0000\u0000\u06bc\u06b6"+
		"\u0001\u0000\u0000\u0000\u06bc\u06b7\u0001\u0000\u0000\u0000\u06bc\u06b8"+
		"\u0001\u0000\u0000\u0000\u06bc\u06b9\u0001\u0000\u0000\u0000\u06bc\u06ba"+
		"\u0001\u0000\u0000\u0000\u06bc\u06bb\u0001\u0000\u0000\u0000\u06bdg\u0001"+
		"\u0000\u0000\u0000\u06be\u06bf\u0005\u000e\u0000\u0000\u06bf\u06c0\u0005"+
		"1\u0000\u0000\u06c0\u06c5\u0005\u001d\u0000\u0000\u06c1\u06c4\u0003j5"+
		"\u0000\u06c2\u06c4\u0003.\u0017\u0000\u06c3\u06c1\u0001\u0000\u0000\u0000"+
		"\u06c3\u06c2\u0001\u0000\u0000\u0000\u06c4\u06c7\u0001\u0000\u0000\u0000"+
		"\u06c5\u06c3\u0001\u0000\u0000\u0000\u06c5\u06c6\u0001\u0000\u0000\u0000"+
		"\u06c6\u06c8\u0001\u0000\u0000\u0000\u06c7\u06c5\u0001\u0000\u0000\u0000"+
		"\u06c8\u06cf\u0005\u001e\u0000\u0000\u06c9\u06ca\u0005\u0014\u0000\u0000"+
		"\u06ca\u06cb\u0005\u000e\u0000\u0000\u06cb\u06cc\u00056\u0000\u0000\u06cc"+
		"\u06cd\u00053\u0000\u0000\u06cd\u06cf\u0005\b\u0000\u0000\u06ce\u06be"+
		"\u0001\u0000\u0000\u0000\u06ce\u06c9\u0001\u0000\u0000\u0000\u06cfi\u0001"+
		"\u0000\u0000\u0000\u06d0\u06d3\u0003l6\u0000\u06d1\u06d3\u0003n7\u0000"+
		"\u06d2\u06d0\u0001\u0000\u0000\u0000\u06d2\u06d1\u0001\u0000\u0000\u0000"+
		"\u06d3k\u0001\u0000\u0000\u0000\u06d4\u06d5\u00051\u0000\u0000\u06d5\u06d7"+
		"\u0005\u001b\u0000\u0000\u06d6\u06d8\u0003<\u001e\u0000\u06d7\u06d6\u0001"+
		"\u0000\u0000\u0000\u06d7\u06d8\u0001\u0000\u0000\u0000\u06d8\u06d9\u0001"+
		"\u0000\u0000\u0000\u06d9\u06da\u0005\u001c\u0000\u0000\u06da\u06db\u0003"+
		"D\"\u0000\u06dbm\u0001\u0000\u0000\u0000\u06dc\u06de\u00051\u0000\u0000"+
		"\u06dd\u06df\u0003\u001a\r\u0000\u06de\u06dd\u0001\u0000\u0000\u0000\u06de"+
		"\u06df\u0001\u0000\u0000\u0000\u06df\u06e0\u0001\u0000\u0000\u0000\u06e0"+
		"\u06f0\u00058\u0000\u0000\u06e1\u06e3\u0005\n\u0000\u0000\u06e2\u06e1"+
		"\u0001\u0000\u0000\u0000\u06e2\u06e3\u0001\u0000\u0000\u0000\u06e3\u06e4"+
		"\u0001\u0000\u0000\u0000\u06e4\u06e6\u00051\u0000\u0000\u06e5\u06e7\u0005"+
		"6\u0000\u0000\u06e6\u06e5\u0001\u0000\u0000\u0000\u06e6\u06e7\u0001\u0000"+
		"\u0000\u0000\u06e7\u06e9\u0001\u0000\u0000\u0000\u06e8\u06ea\u0003&\u0013"+
		"\u0000\u06e9\u06e8\u0001\u0000\u0000\u0000\u06e9\u06ea\u0001\u0000\u0000"+
		"\u0000\u06ea\u06ec\u0001\u0000\u0000\u0000\u06eb\u06ed\u0003\u001a\r\u0000"+
		"\u06ec\u06eb\u0001\u0000\u0000\u0000\u06ec\u06ed\u0001\u0000\u0000\u0000"+
		"\u06ed\u06ee\u0001\u0000\u0000\u0000\u06ee\u06f0\u00058\u0000\u0000\u06ef"+
		"\u06dc\u0001\u0000\u0000\u0000\u06ef\u06e2\u0001\u0000\u0000\u0000\u06f0"+
		"o\u0001\u0000\u0000\u0000\u06f1\u06f2\u0005-\u0000\u0000\u06f2\u06f3\u0005"+
		"7\u0000\u0000\u06f3\u06f4\u00053\u0000\u0000\u06f4\u06f5\u00059\u0000"+
		"\u0000\u06f5q\u0001\u0000\u0000\u0000\u06f6\u06f7\u0005.\u0000\u0000\u06f7"+
		"\u06f8\u00057\u0000\u0000\u06f8\u06fc\u00052\u0000\u0000\u06f9\u06fb\u0003"+
		"L&\u0000\u06fa\u06f9\u0001\u0000\u0000\u0000\u06fb\u06fe\u0001\u0000\u0000"+
		"\u0000\u06fc\u06fa\u0001\u0000\u0000\u0000\u06fc\u06fd\u0001\u0000\u0000"+
		"\u0000\u06fd\u06ff\u0001\u0000\u0000\u0000\u06fe\u06fc\u0001\u0000\u0000"+
		"\u0000\u06ff\u0700\u00052\u0000\u0000\u0700\u0708\u00059\u0000\u0000\u0701"+
		"\u0702\u0005.\u0000\u0000\u0702\u0703\u00057\u0000\u0000\u0703\u0704\u0005"+
		"3\u0000\u0000\u0704\u0705\u0003t:\u0000\u0705\u0706\u00059\u0000\u0000"+
		"\u0706\u0708\u0001\u0000\u0000\u0000\u0707\u06f6\u0001\u0000\u0000\u0000"+
		"\u0707\u0701\u0001\u0000\u0000\u0000\u0708s\u0001\u0000\u0000\u0000\u0709"+
		"\u070f\u0003L&\u0000\u070a\u070f\u0003^/\u0000\u070b\u070f\u0003d2\u0000"+
		"\u070c\u070f\u0003H$\u0000\u070d\u070f\u00053\u0000\u0000\u070e\u0709"+
		"\u0001\u0000\u0000\u0000\u070e\u070a\u0001\u0000\u0000\u0000\u070e\u070b"+
		"\u0001\u0000\u0000\u0000\u070e\u070c\u0001\u0000\u0000\u0000\u070e\u070d"+
		"\u0001\u0000\u0000\u0000\u070f\u0710\u0001\u0000\u0000\u0000\u0710\u070e"+
		"\u0001\u0000\u0000\u0000\u0710\u0711\u0001\u0000\u0000\u0000\u0711u\u0001"+
		"\u0000\u0000\u0000\u0712\u0713\u0005/\u0000\u0000\u0713\u0715\u00057\u0000"+
		"\u0000\u0714\u0716\u00059\u0000\u0000\u0715\u0714\u0001\u0000\u0000\u0000"+
		"\u0715\u0716\u0001\u0000\u0000\u0000\u0716\u0717\u0001\u0000\u0000\u0000"+
		"\u0717\u0718\u0005\u001f\u0000\u0000\u0718\u071d\u00053\u0000\u0000\u0719"+
		"\u071a\u00059\u0000\u0000\u071a\u071c\u00053\u0000\u0000\u071b\u0719\u0001"+
		"\u0000\u0000\u0000\u071c\u071f\u0001\u0000\u0000\u0000\u071d\u071b\u0001"+
		"\u0000\u0000\u0000\u071d\u071e\u0001\u0000\u0000\u0000\u071e\u0720\u0001"+
		"\u0000\u0000\u0000\u071f\u071d\u0001\u0000\u0000\u0000\u0720\u0722\u0005"+
		" \u0000\u0000\u0721\u0723\u00059\u0000\u0000\u0722\u0721\u0001\u0000\u0000"+
		"\u0000\u0722\u0723\u0001\u0000\u0000\u0000\u0723w\u0001\u0000\u0000\u0000"+
		"\u0724\u0725\u0005\u0002\u0000\u0000\u0725\u072b\u0005V\u0000\u0000\u0726"+
		"\u0727\u0005\u0001\u0000\u0000\u0727\u072b\u0005V\u0000\u0000\u0728\u0729"+
		"\u0005W\u0000\u0000\u0729\u072b\u0005V\u0000\u0000\u072a\u0724\u0001\u0000"+
		"\u0000\u0000\u072a\u0726\u0001\u0000\u0000\u0000\u072a\u0728\u0001\u0000"+
		"\u0000\u0000\u072by\u0001\u0000\u0000\u0000\u072c\u072d\u0005\u0005\u0000"+
		"\u0000\u072d\u072e\u0005V\u0000\u0000\u072e{\u0001\u0000\u0000\u0000\u072f"+
		"\u0730\u0005\u001f\u0000\u0000\u0730\u0735\u0003~?\u0000\u0731\u0732\u0005"+
		"9\u0000\u0000\u0732\u0734\u0003~?\u0000\u0733\u0731\u0001\u0000\u0000"+
		"\u0000\u0734\u0737\u0001\u0000\u0000\u0000\u0735\u0733\u0001\u0000\u0000"+
		"\u0000\u0735\u0736\u0001\u0000\u0000\u0000\u0736\u0738\u0001\u0000\u0000"+
		"\u0000\u0737\u0735\u0001\u0000\u0000\u0000\u0738\u0739\u0005 \u0000\u0000"+
		"\u0739\u0746\u0001\u0000\u0000\u0000\u073a\u073b\u0005\u001f\u0000\u0000"+
		"\u073b\u0740\u0003~?\u0000\u073c\u073d\u00059\u0000\u0000\u073d\u073f"+
		"\u0003~?\u0000\u073e\u073c\u0001\u0000\u0000\u0000\u073f\u0742\u0001\u0000"+
		"\u0000\u0000\u0740\u073e\u0001\u0000\u0000\u0000\u0740\u0741\u0001\u0000"+
		"\u0000\u0000\u0741\u0743\u0001\u0000\u0000\u0000\u0742\u0740\u0001\u0000"+
		"\u0000\u0000\u0743\u0744\u0005 \u0000\u0000\u0744\u0746\u0001\u0000\u0000"+
		"\u0000\u0745\u072f\u0001\u0000\u0000\u0000\u0745\u073a\u0001\u0000\u0000"+
		"\u0000\u0746}\u0001\u0000\u0000\u0000\u0747\u0749\u0005\u001d\u0000\u0000"+
		"\u0748\u0747\u0001\u0000\u0000\u0000\u0748\u0749\u0001\u0000\u0000\u0000"+
		"\u0749\u074a\u0001\u0000\u0000\u0000\u074a\u074f\u00036\u001b\u0000\u074b"+
		"\u074c\u00059\u0000\u0000\u074c\u074e\u00036\u001b\u0000\u074d\u074b\u0001"+
		"\u0000\u0000\u0000\u074e\u0751\u0001\u0000\u0000\u0000\u074f\u074d\u0001"+
		"\u0000\u0000\u0000\u074f\u0750\u0001\u0000\u0000\u0000\u0750\u0753\u0001"+
		"\u0000\u0000\u0000\u0751\u074f\u0001\u0000\u0000\u0000\u0752\u0754\u0005"+
		"\u001e\u0000\u0000\u0753\u0752\u0001\u0000\u0000\u0000\u0753\u0754\u0001"+
		"\u0000\u0000\u0000\u0754\u007f\u0001\u0000\u0000\u0000\u0755\u0757\u0003"+
		"F#\u0000\u0756\u0755\u0001\u0000\u0000\u0000\u0756\u0757\u0001\u0000\u0000"+
		"\u0000\u0757\u0758\u0001\u0000\u0000\u0000\u0758\u0759\u0005\u0007\u0000"+
		"\u0000\u0759\u075a\u0005\u0006\u0000\u0000\u075a\u075b\u00051\u0000\u0000"+
		"\u075b\u075c\u0005\u0006\u0000\u0000\u075c\u0766\u00051\u0000\u0000\u075d"+
		"\u075e\u0005\u0007\u0000\u0000\u075e\u075f\u0005\u0006\u0000\u0000\u075f"+
		"\u0760\u00051\u0000\u0000\u0760\u0761\u0005\u0006\u0000\u0000\u0761\u0766"+
		"\u0003\f\u0006\u0000\u0762\u0763\u0005\u0007\u0000\u0000\u0763\u0764\u0005"+
		"\u0006\u0000\u0000\u0764\u0766\u00051\u0000\u0000\u0765\u0756\u0001\u0000"+
		"\u0000\u0000\u0765\u075d\u0001\u0000\u0000\u0000\u0765\u0762\u0001\u0000"+
		"\u0000\u0000\u0766\u0081\u0001\u0000\u0000\u0000\u0767\u0768\u0005E\u0000"+
		"\u0000\u0768\u0769\u00051\u0000\u0000\u0769\u076d\u0005\u001d\u0000\u0000"+
		"\u076a\u076c\u0003\u0002\u0001\u0000\u076b\u076a\u0001\u0000\u0000\u0000"+
		"\u076c\u076f\u0001\u0000\u0000\u0000\u076d\u076b\u0001\u0000\u0000\u0000"+
		"\u076d\u076e\u0001\u0000\u0000\u0000\u076e\u0770\u0001\u0000\u0000\u0000"+
		"\u076f\u076d\u0001\u0000\u0000\u0000\u0770\u0771\u0005\u001e\u0000\u0000"+
		"\u0771\u0083\u0001\u0000\u0000\u0000\u0772\u0773\u0005F\u0000\u0000\u0773"+
		"\u0774\u00051\u0000\u0000\u0774\u0776\u0005\u001b\u0000\u0000\u0775\u0777"+
		"\u0003<\u001e\u0000\u0776\u0775\u0001\u0000\u0000\u0000\u0776\u0777\u0001"+
		"\u0000\u0000\u0000\u0777\u0778\u0001\u0000\u0000\u0000\u0778\u0779\u0005"+
		"\u001c\u0000\u0000\u0779\u077a\u0003D\"\u0000\u077a\u0085\u0001\u0000"+
		"\u0000\u0000\u077b\u077c\u0005G\u0000\u0000\u077c\u077d\u00051\u0000\u0000"+
		"\u077d\u0087\u0001\u0000\u0000\u0000\u077e\u077f\u0005H\u0000\u0000\u077f"+
		"\u0780\u00056\u0000\u0000\u0780\u0781\u00053\u0000\u0000\u0781\u0089\u0001"+
		"\u0000\u0000\u0000\u0782\u0783\u0005I\u0000\u0000\u0783\u0784\u0005J\u0000"+
		"\u0000\u0784\u0786\u0005\u001b\u0000\u0000\u0785\u0787\u0003<\u001e\u0000"+
		"\u0786\u0785\u0001\u0000\u0000\u0000\u0786\u0787\u0001\u0000\u0000\u0000"+
		"\u0787\u0788\u0001\u0000\u0000\u0000\u0788\u0789\u0005\u001c\u0000\u0000"+
		"\u0789\u078a\u00058\u0000\u0000\u078a\u008b\u0001\u0000\u0000\u0000\u078b"+
		"\u078c\u0005K\u0000\u0000\u078c\u078d\u00034\u001a\u0000\u078d\u078e\u0005"+
		"8\u0000\u0000\u078e\u008d\u0001\u0000\u0000\u0000\u078f\u0790\u0005L\u0000"+
		"\u0000\u0790\u0791\u00051\u0000\u0000\u0791\u0792\u00034\u001a\u0000\u0792"+
		"\u0793\u00058\u0000\u0000\u0793\u008f\u0001\u0000\u0000\u0000\u0794\u0795"+
		"\u0005M\u0000\u0000\u0795\u0796\u00051\u0000\u0000\u0796\u0797\u00058"+
		"\u0000\u0000\u0797\u0091\u0001\u0000\u0000\u0000\u0100\u0095\u00ad\u00b6"+
		"\u00bd\u00c6\u00d6\u00db\u00df\u00ed\u00f4\u0101\u010a\u0120\u0124\u012a"+
		"\u0131\u0141\u0144\u0149\u014c\u014f\u0152\u0155\u0159\u0160\u0162\u0166"+
		"\u016b\u016e\u0171\u0174\u0177\u0179\u0183\u0186\u0191\u0196\u019a\u019d"+
		"\u01a6\u01ab\u01ae\u01b1\u01b4\u01b7\u01de\u01ed\u01f6\u0205\u0215\u0222"+
		"\u022a\u0230\u0243\u024a\u0254\u0257\u025c\u0262\u0271\u027a\u027f\u0283"+
		"\u0288\u028b\u028e\u0291\u0294\u029f\u02a4\u02a8\u02ab\u02bf\u02c5\u02cc"+
		"\u02d0\u02d5\u02d9\u02e3\u02e5\u02ec\u02ef\u02f5\u02f8\u02fb\u0300\u0305"+
		"\u0308\u030d\u0312\u0318\u031e\u0321\u0323\u033b\u033e\u0340\u0347\u0350"+
		"\u0353\u035c\u035f\u0362\u0367\u036c\u0370\u037b\u037e\u0383\u0387\u038b"+
		"\u0390\u0395\u03a3\u03a9\u03ad\u03b0\u03b6\u03b8\u03be\u03c2\u03cc\u03d0"+
		"\u03d5\u03d8\u03e9\u03ec\u03ef\u03f2\u03f5\u03fc\u03ff\u0407\u040a\u0411"+
		"\u0417\u041b\u041e\u0424\u042b\u042e\u0434\u0437\u043a\u043d\u044e\u0450"+
		"\u0453\u0459\u045d\u0460\u0469\u046c\u0472\u0476\u0478\u047b\u047e\u0481"+
		"\u0485\u0488\u048d\u0490\u0493\u0496\u0499\u049c\u049e\u04a9\u04ab\u04ae"+
		"\u04b4\u04c1\u04c8\u04ce\u04d4\u04db\u04de\u04e0\u04e7\u04eb\u04fe\u050a"+
		"\u0514\u051e\u0526\u0530\u0535\u053d\u053f\u0548\u054b\u0550\u0554\u056c"+
		"\u0575\u0579\u0584\u05db\u05e6\u05f9\u0611\u061c\u0620\u0628\u062d\u0635"+
		"\u063f\u0641\u064b\u0650\u0653\u0656\u065f\u0663\u066d\u066f\u067b\u067d"+
		"\u0681\u068e\u0694\u069a\u06a1\u06b2\u06bc\u06c3\u06c5\u06ce\u06d2\u06d7"+
		"\u06de\u06e2\u06e6\u06e9\u06ec\u06ef\u06fc\u0707\u070e\u0710\u0715\u071d"+
		"\u0722\u072a\u0735\u0740\u0745\u0748\u074f\u0753\u0756\u0765\u076d\u0776"+
		"\u0786";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}