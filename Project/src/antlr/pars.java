// Generated from C:/Users/noor/IdeaProjects/compo3/src/antlr/pars.g4 by ANTLR 4.13.1
package antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class pars extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		FUNCTION=1, EXPORT=2, IMPORT=3, FROM=4, DEFAULT=5, LET=6, RETURN=7, CONST=8, 
		USE_STATE=9, USE_EFFECT=10, USE_REF=11, ARROW=12, REACT=13, CREATE_ELEMENT=14, 
		NUMBER=15, IDENTIFIER=16, STRING_LITERAL=17, HTML_ATTRIBUTES=18, JSX_OPENING_TAG=19, 
		JSX_CLOSING=20, JSX_CLOSING_TAG=21, JSX_SELF_CLOSING_TAG=22, JSX_ATTRIBUTE=23, 
		VAR=24, AND_AND=25, ASSIGN=26, PLUS=27, MINUS=28, SEMICOLON=29, PROP=30, 
		LPAREN=31, RPAREN=32, LCURLY=33, RCURLY=34, LBRACK=35, RBRACK=36, DOT=37, 
		COMMA=38, AS=39, WS=40;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_importStatement = 2, RULE_importHookStatement = 3, 
		RULE_hooks = 4, RULE_exportStatement = 5, RULE_variableDeclaration = 6, 
		RULE_expression = 7, RULE_functionDeclaration = 8, RULE_functionBody = 9, 
		RULE_returnStatement = 10, RULE_parameterList = 11, RULE_objectsParameter = 12, 
		RULE_htmlParamter = 13, RULE_parameter = 14, RULE_jsxParameter = 15, RULE_jsxElement = 16, 
		RULE_jsxAttribute = 17, RULE_jsxStatement = 18, RULE_useStateDeclaration = 19, 
		RULE_useStateCall = 20, RULE_arrowFunction = 21, RULE_arrowBody = 22, 
		RULE_useEffectDeclaration = 23, RULE_arrowFunctionCall = 24, RULE_array = 25, 
		RULE_jsxConditionalElement = 26, RULE_useRefDeclaration = 27, RULE_pureReactElement = 28;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "importStatement", "importHookStatement", "hooks", 
			"exportStatement", "variableDeclaration", "expression", "functionDeclaration", 
			"functionBody", "returnStatement", "parameterList", "objectsParameter", 
			"htmlParamter", "parameter", "jsxParameter", "jsxElement", "jsxAttribute", 
			"jsxStatement", "useStateDeclaration", "useStateCall", "arrowFunction", 
			"arrowBody", "useEffectDeclaration", "arrowFunctionCall", "array", "jsxConditionalElement", 
			"useRefDeclaration", "pureReactElement"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'function'", "'export'", "'import'", "'from'", "'default'", "'let'", 
			"'return'", "'const'", "'useState'", "'useEffect'", "'useRef'", "'=>'", 
			"'React'", "'createElement'", null, null, null, null, null, "'>'", null, 
			null, null, "'var'", "'&&'", "'='", "'+'", "'-'", "';'", "'prop'", "'('", 
			"')'", "'{'", "'}'", "'['", "']'", "'.'", "','", "'as'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "FUNCTION", "EXPORT", "IMPORT", "FROM", "DEFAULT", "LET", "RETURN", 
			"CONST", "USE_STATE", "USE_EFFECT", "USE_REF", "ARROW", "REACT", "CREATE_ELEMENT", 
			"NUMBER", "IDENTIFIER", "STRING_LITERAL", "HTML_ATTRIBUTES", "JSX_OPENING_TAG", 
			"JSX_CLOSING", "JSX_CLOSING_TAG", "JSX_SELF_CLOSING_TAG", "JSX_ATTRIBUTE", 
			"VAR", "AND_AND", "ASSIGN", "PLUS", "MINUS", "SEMICOLON", "PROP", "LPAREN", 
			"RPAREN", "LCURLY", "RCURLY", "LBRACK", "RBRACK", "DOT", "COMMA", "AS", 
			"WS"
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
	public String getGrammarFileName() { return "pars.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public pars(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitProgram(this);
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
			setState(59); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(58);
				statement();
				}
				}
				setState(61); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 591182L) != 0) );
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
	public static class StatementContext extends ParserRuleContext {
		public ImportStatementContext importStatement() {
			return getRuleContext(ImportStatementContext.class,0);
		}
		public ImportHookStatementContext importHookStatement() {
			return getRuleContext(ImportHookStatementContext.class,0);
		}
		public ExportStatementContext exportStatement() {
			return getRuleContext(ExportStatementContext.class,0);
		}
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public JsxStatementContext jsxStatement() {
			return getRuleContext(JsxStatementContext.class,0);
		}
		public UseStateDeclarationContext useStateDeclaration() {
			return getRuleContext(UseStateDeclarationContext.class,0);
		}
		public UseStateCallContext useStateCall() {
			return getRuleContext(UseStateCallContext.class,0);
		}
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public JsxElementContext jsxElement() {
			return getRuleContext(JsxElementContext.class,0);
		}
		public UseEffectDeclarationContext useEffectDeclaration() {
			return getRuleContext(UseEffectDeclarationContext.class,0);
		}
		public UseRefDeclarationContext useRefDeclaration() {
			return getRuleContext(UseRefDeclarationContext.class,0);
		}
		public PureReactElementContext pureReactElement() {
			return getRuleContext(PureReactElementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(76);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(63);
				importStatement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(64);
				importHookStatement();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(65);
				exportStatement();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(66);
				variableDeclaration();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(67);
				functionDeclaration();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(68);
				jsxStatement();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(69);
				useStateDeclaration();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(70);
				useStateCall();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(71);
				arrowFunction();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(72);
				jsxElement();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(73);
				useEffectDeclaration();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(74);
				useRefDeclaration();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(75);
				pureReactElement();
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
	public static class ImportStatementContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(pars.IMPORT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode FROM() { return getToken(pars.FROM, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(pars.STRING_LITERAL, 0); }
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterImportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitImportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitImportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_importStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(IMPORT);
			setState(79);
			match(IDENTIFIER);
			setState(80);
			match(FROM);
			setState(81);
			match(STRING_LITERAL);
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
	public static class ImportHookStatementContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(pars.IMPORT, 0); }
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public List<HooksContext> hooks() {
			return getRuleContexts(HooksContext.class);
		}
		public HooksContext hooks(int i) {
			return getRuleContext(HooksContext.class,i);
		}
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public TerminalNode FROM() { return getToken(pars.FROM, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(pars.STRING_LITERAL, 0); }
		public List<TerminalNode> COMMA() { return getTokens(pars.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(pars.COMMA, i);
		}
		public ImportHookStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importHookStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterImportHookStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitImportHookStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitImportHookStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportHookStatementContext importHookStatement() throws RecognitionException {
		ImportHookStatementContext _localctx = new ImportHookStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_importHookStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(83);
			match(IMPORT);
			setState(84);
			match(LCURLY);
			setState(85);
			hooks();
			setState(90);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(86);
				match(COMMA);
				setState(87);
				hooks();
				}
				}
				setState(92);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(93);
			match(RCURLY);
			setState(94);
			match(FROM);
			setState(95);
			match(STRING_LITERAL);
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
	public static class HooksContext extends ParserRuleContext {
		public TerminalNode USE_STATE() { return getToken(pars.USE_STATE, 0); }
		public TerminalNode USE_EFFECT() { return getToken(pars.USE_EFFECT, 0); }
		public TerminalNode USE_REF() { return getToken(pars.USE_REF, 0); }
		public HooksContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_hooks; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterHooks(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitHooks(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitHooks(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HooksContext hooks() throws RecognitionException {
		HooksContext _localctx = new HooksContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_hooks);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(97);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3584L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
		public TerminalNode EXPORT() { return getToken(pars.EXPORT, 0); }
		public TerminalNode DEFAULT() { return getToken(pars.DEFAULT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public ExportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterExportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitExportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitExportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportStatementContext exportStatement() throws RecognitionException {
		ExportStatementContext _localctx = new ExportStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_exportStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(99);
			match(EXPORT);
			setState(100);
			match(DEFAULT);
			setState(101);
			match(IDENTIFIER);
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
		public TerminalNode LET() { return getToken(pars.LET, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(pars.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(pars.SEMICOLON, 0); }
		public JsxElementContext jsxElement() {
			return getRuleContext(JsxElementContext.class,0);
		}
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_variableDeclaration);
		try {
			setState(113);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(103);
				match(LET);
				setState(104);
				match(IDENTIFIER);
				setState(105);
				match(ASSIGN);
				setState(106);
				expression(0);
				setState(107);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(109);
				match(LET);
				setState(110);
				match(IDENTIFIER);
				setState(111);
				match(ASSIGN);
				setState(112);
				jsxElement();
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
	public static class ExpressionContext extends ParserRuleContext {
		public TerminalNode STRING_LITERAL() { return getToken(pars.STRING_LITERAL, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode NUMBER() { return getToken(pars.NUMBER, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(pars.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(pars.MINUS, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 14;
		enterRecursionRule(_localctx, 14, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(119);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING_LITERAL:
				{
				setState(116);
				match(STRING_LITERAL);
				}
				break;
			case IDENTIFIER:
				{
				setState(117);
				match(IDENTIFIER);
				}
				break;
			case NUMBER:
				{
				setState(118);
				match(NUMBER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(129);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(127);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(121);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(122);
						match(PLUS);
						setState(123);
						expression(3);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(124);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(125);
						match(MINUS);
						setState(126);
						expression(2);
						}
						break;
					}
					} 
				}
				setState(131);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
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
	public static class FunctionDeclarationContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(pars.FUNCTION, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public FunctionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterFunctionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitFunctionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitFunctionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclarationContext functionDeclaration() throws RecognitionException {
		FunctionDeclarationContext _localctx = new FunctionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_functionDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(132);
			match(FUNCTION);
			setState(133);
			match(IDENTIFIER);
			setState(134);
			match(LPAREN);
			setState(135);
			parameterList();
			setState(136);
			match(RPAREN);
			setState(137);
			match(LCURLY);
			setState(138);
			functionBody();
			setState(139);
			match(RCURLY);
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
	public static class FunctionBodyContext extends ParserRuleContext {
		public List<VariableDeclarationContext> variableDeclaration() {
			return getRuleContexts(VariableDeclarationContext.class);
		}
		public VariableDeclarationContext variableDeclaration(int i) {
			return getRuleContext(VariableDeclarationContext.class,i);
		}
		public List<ReturnStatementContext> returnStatement() {
			return getRuleContexts(ReturnStatementContext.class);
		}
		public ReturnStatementContext returnStatement(int i) {
			return getRuleContext(ReturnStatementContext.class,i);
		}
		public List<UseStateDeclarationContext> useStateDeclaration() {
			return getRuleContexts(UseStateDeclarationContext.class);
		}
		public UseStateDeclarationContext useStateDeclaration(int i) {
			return getRuleContext(UseStateDeclarationContext.class,i);
		}
		public List<UseStateCallContext> useStateCall() {
			return getRuleContexts(UseStateCallContext.class);
		}
		public UseStateCallContext useStateCall(int i) {
			return getRuleContext(UseStateCallContext.class,i);
		}
		public List<ArrowFunctionContext> arrowFunction() {
			return getRuleContexts(ArrowFunctionContext.class);
		}
		public ArrowFunctionContext arrowFunction(int i) {
			return getRuleContext(ArrowFunctionContext.class,i);
		}
		public List<JsxConditionalElementContext> jsxConditionalElement() {
			return getRuleContexts(JsxConditionalElementContext.class);
		}
		public JsxConditionalElementContext jsxConditionalElement(int i) {
			return getRuleContext(JsxConditionalElementContext.class,i);
		}
		public List<UseEffectDeclarationContext> useEffectDeclaration() {
			return getRuleContexts(UseEffectDeclarationContext.class);
		}
		public UseEffectDeclarationContext useEffectDeclaration(int i) {
			return getRuleContext(UseEffectDeclarationContext.class,i);
		}
		public List<UseRefDeclarationContext> useRefDeclaration() {
			return getRuleContexts(UseRefDeclarationContext.class);
		}
		public UseRefDeclarationContext useRefDeclaration(int i) {
			return getRuleContext(UseRefDeclarationContext.class,i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public FunctionBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterFunctionBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitFunctionBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitFunctionBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionBodyContext functionBody() throws RecognitionException {
		FunctionBodyContext _localctx = new FunctionBodyContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_functionBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8590165440L) != 0)) {
				{
				setState(150);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
				case 1:
					{
					setState(141);
					variableDeclaration();
					}
					break;
				case 2:
					{
					setState(142);
					returnStatement();
					}
					break;
				case 3:
					{
					setState(143);
					useStateDeclaration();
					}
					break;
				case 4:
					{
					setState(144);
					useStateCall();
					}
					break;
				case 5:
					{
					setState(145);
					arrowFunction();
					}
					break;
				case 6:
					{
					setState(146);
					jsxConditionalElement();
					}
					break;
				case 7:
					{
					setState(147);
					useEffectDeclaration();
					}
					break;
				case 8:
					{
					setState(148);
					useRefDeclaration();
					}
					break;
				case 9:
					{
					setState(149);
					expression(0);
					}
					break;
				}
				}
				setState(154);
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
	public static class ReturnStatementContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(pars.RETURN, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(pars.STRING_LITERAL, 0); }
		public TerminalNode SEMICOLON() { return getToken(pars.SEMICOLON, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public JsxElementContext jsxElement() {
			return getRuleContext(JsxElementContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public JsxConditionalElementContext jsxConditionalElement() {
			return getRuleContext(JsxConditionalElementContext.class,0);
		}
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterReturnStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitReturnStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitReturnStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_returnStatement);
		try {
			setState(171);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(155);
				match(RETURN);
				setState(156);
				match(STRING_LITERAL);
				setState(157);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(158);
				match(RETURN);
				setState(159);
				match(IDENTIFIER);
				setState(160);
				match(SEMICOLON);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(161);
				match(RETURN);
				setState(162);
				match(LPAREN);
				setState(163);
				jsxElement();
				setState(164);
				match(RPAREN);
				setState(165);
				match(SEMICOLON);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(167);
				match(LCURLY);
				setState(168);
				jsxConditionalElement();
				setState(169);
				match(RCURLY);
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
	public static class ParameterListContext extends ParserRuleContext {
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(pars.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(pars.COMMA, i);
		}
		public ObjectsParameterContext objectsParameter() {
			return getRuleContext(ObjectsParameterContext.class,0);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_parameterList);
		int _la;
		try {
			setState(184);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(181);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENTIFIER || _la==LCURLY) {
					{
					setState(173);
					parameter();
					setState(178);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(174);
						match(COMMA);
						setState(175);
						parameter();
						}
						}
						setState(180);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(183);
				objectsParameter();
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
	public static class ObjectsParameterContext extends ParserRuleContext {
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(pars.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(pars.COMMA, i);
		}
		public ObjectsParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectsParameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterObjectsParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitObjectsParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitObjectsParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectsParameterContext objectsParameter() throws RecognitionException {
		ObjectsParameterContext _localctx = new ObjectsParameterContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_objectsParameter);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(186);
			match(LCURLY);
			setState(195);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER || _la==LCURLY) {
				{
				setState(187);
				parameter();
				setState(192);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(188);
					match(COMMA);
					setState(189);
					parameter();
					}
					}
					setState(194);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(197);
			match(RCURLY);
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
	public static class HtmlParamterContext extends ParserRuleContext {
		public TerminalNode HTML_ATTRIBUTES() { return getToken(pars.HTML_ATTRIBUTES, 0); }
		public HtmlParamterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlParamter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterHtmlParamter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitHtmlParamter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitHtmlParamter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlParamterContext htmlParamter() throws RecognitionException {
		HtmlParamterContext _localctx = new HtmlParamterContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_htmlParamter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(199);
			match(HTML_ATTRIBUTES);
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
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public JsxParameterContext jsxParameter() {
			return getRuleContext(JsxParameterContext.class,0);
		}
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_parameter);
		try {
			setState(203);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(201);
				match(IDENTIFIER);
				}
				break;
			case LCURLY:
				enterOuterAlt(_localctx, 2);
				{
				setState(202);
				jsxParameter();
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
	public static class JsxParameterContext extends ParserRuleContext {
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public JsxParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jsxParameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterJsxParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitJsxParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitJsxParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JsxParameterContext jsxParameter() throws RecognitionException {
		JsxParameterContext _localctx = new JsxParameterContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_jsxParameter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(205);
			match(LCURLY);
			setState(206);
			match(IDENTIFIER);
			setState(207);
			match(RCURLY);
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
	public static class JsxElementContext extends ParserRuleContext {
		public TerminalNode JSX_OPENING_TAG() { return getToken(pars.JSX_OPENING_TAG, 0); }
		public TerminalNode JSX_CLOSING() { return getToken(pars.JSX_CLOSING, 0); }
		public TerminalNode JSX_CLOSING_TAG() { return getToken(pars.JSX_CLOSING_TAG, 0); }
		public List<JsxAttributeContext> jsxAttribute() {
			return getRuleContexts(JsxAttributeContext.class);
		}
		public JsxAttributeContext jsxAttribute(int i) {
			return getRuleContext(JsxAttributeContext.class,i);
		}
		public List<HtmlParamterContext> htmlParamter() {
			return getRuleContexts(HtmlParamterContext.class);
		}
		public HtmlParamterContext htmlParamter(int i) {
			return getRuleContext(HtmlParamterContext.class,i);
		}
		public TerminalNode STRING_LITERAL() { return getToken(pars.STRING_LITERAL, 0); }
		public List<JsxElementContext> jsxElement() {
			return getRuleContexts(JsxElementContext.class);
		}
		public JsxElementContext jsxElement(int i) {
			return getRuleContext(JsxElementContext.class,i);
		}
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<JsxConditionalElementContext> jsxConditionalElement() {
			return getRuleContexts(JsxConditionalElementContext.class);
		}
		public JsxConditionalElementContext jsxConditionalElement(int i) {
			return getRuleContext(JsxConditionalElementContext.class,i);
		}
		public JsxElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jsxElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterJsxElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitJsxElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitJsxElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JsxElementContext jsxElement() throws RecognitionException {
		JsxElementContext _localctx = new JsxElementContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_jsxElement);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(209);
			match(JSX_OPENING_TAG);
			setState(213);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==JSX_ATTRIBUTE) {
				{
				{
				setState(210);
				jsxAttribute();
				}
				}
				setState(215);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(219);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==HTML_ATTRIBUTES) {
				{
				{
				setState(216);
				htmlParamter();
				}
				}
				setState(221);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(222);
			match(JSX_CLOSING);
			setState(224);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING_LITERAL) {
				{
				setState(223);
				match(STRING_LITERAL);
				}
			}

			setState(229);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==JSX_OPENING_TAG) {
				{
				{
				setState(226);
				jsxElement();
				}
				}
				setState(231);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(235);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(232);
					parameter();
					}
					} 
				}
				setState(237);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			setState(241);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LCURLY) {
				{
				{
				setState(238);
				jsxConditionalElement();
				}
				}
				setState(243);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(244);
			match(JSX_CLOSING_TAG);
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
	public static class JsxAttributeContext extends ParserRuleContext {
		public TerminalNode JSX_ATTRIBUTE() { return getToken(pars.JSX_ATTRIBUTE, 0); }
		public JsxAttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jsxAttribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterJsxAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitJsxAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitJsxAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JsxAttributeContext jsxAttribute() throws RecognitionException {
		JsxAttributeContext _localctx = new JsxAttributeContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_jsxAttribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(246);
			match(JSX_ATTRIBUTE);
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
	public static class JsxStatementContext extends ParserRuleContext {
		public TerminalNode JSX_OPENING_TAG() { return getToken(pars.JSX_OPENING_TAG, 0); }
		public TerminalNode JSX_CLOSING() { return getToken(pars.JSX_CLOSING, 0); }
		public List<JsxAttributeContext> jsxAttribute() {
			return getRuleContexts(JsxAttributeContext.class);
		}
		public JsxAttributeContext jsxAttribute(int i) {
			return getRuleContext(JsxAttributeContext.class,i);
		}
		public JsxStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jsxStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterJsxStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitJsxStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitJsxStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JsxStatementContext jsxStatement() throws RecognitionException {
		JsxStatementContext _localctx = new JsxStatementContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_jsxStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(248);
			match(JSX_OPENING_TAG);
			setState(252);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==JSX_ATTRIBUTE) {
				{
				{
				setState(249);
				jsxAttribute();
				}
				}
				setState(254);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(255);
			match(JSX_CLOSING);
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
	public static class UseStateDeclarationContext extends ParserRuleContext {
		public TerminalNode CONST() { return getToken(pars.CONST, 0); }
		public TerminalNode LBRACK() { return getToken(pars.LBRACK, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(pars.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(pars.IDENTIFIER, i);
		}
		public TerminalNode COMMA() { return getToken(pars.COMMA, 0); }
		public TerminalNode RBRACK() { return getToken(pars.RBRACK, 0); }
		public TerminalNode ASSIGN() { return getToken(pars.ASSIGN, 0); }
		public TerminalNode USE_STATE() { return getToken(pars.USE_STATE, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(pars.SEMICOLON, 0); }
		public UseStateDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_useStateDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterUseStateDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitUseStateDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitUseStateDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UseStateDeclarationContext useStateDeclaration() throws RecognitionException {
		UseStateDeclarationContext _localctx = new UseStateDeclarationContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_useStateDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(257);
			match(CONST);
			setState(258);
			match(LBRACK);
			setState(259);
			match(IDENTIFIER);
			setState(260);
			match(COMMA);
			setState(261);
			match(IDENTIFIER);
			setState(262);
			match(RBRACK);
			setState(263);
			match(ASSIGN);
			setState(264);
			match(USE_STATE);
			setState(265);
			match(LPAREN);
			setState(266);
			expression(0);
			setState(267);
			match(RPAREN);
			setState(268);
			match(SEMICOLON);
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
	public static class UseStateCallContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(pars.SEMICOLON, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<ArrowFunctionCallContext> arrowFunctionCall() {
			return getRuleContexts(ArrowFunctionCallContext.class);
		}
		public ArrowFunctionCallContext arrowFunctionCall(int i) {
			return getRuleContext(ArrowFunctionCallContext.class,i);
		}
		public UseStateCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_useStateCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterUseStateCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitUseStateCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitUseStateCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UseStateCallContext useStateCall() throws RecognitionException {
		UseStateCallContext _localctx = new UseStateCallContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_useStateCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(270);
			match(IDENTIFIER);
			setState(271);
			match(LPAREN);
			setState(276);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2147713024L) != 0)) {
				{
				setState(274);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case NUMBER:
				case IDENTIFIER:
				case STRING_LITERAL:
					{
					setState(272);
					expression(0);
					}
					break;
				case LPAREN:
					{
					setState(273);
					arrowFunctionCall();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(278);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(279);
			match(RPAREN);
			setState(280);
			match(SEMICOLON);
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
	public static class ArrowFunctionContext extends ParserRuleContext {
		public TerminalNode CONST() { return getToken(pars.CONST, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(pars.ASSIGN, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode ARROW() { return getToken(pars.ARROW, 0); }
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public ArrowBodyContext arrowBody() {
			return getRuleContext(ArrowBodyContext.class,0);
		}
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public TerminalNode SEMICOLON() { return getToken(pars.SEMICOLON, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public ArrowFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowFunction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterArrowFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitArrowFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitArrowFunction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowFunctionContext arrowFunction() throws RecognitionException {
		ArrowFunctionContext _localctx = new ArrowFunctionContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_arrowFunction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(282);
			match(CONST);
			setState(283);
			match(IDENTIFIER);
			setState(284);
			match(ASSIGN);
			setState(285);
			match(LPAREN);
			setState(289);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER || _la==LCURLY) {
				{
				{
				setState(286);
				parameter();
				}
				}
				setState(291);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(292);
			match(RPAREN);
			setState(293);
			match(ARROW);
			setState(294);
			match(LCURLY);
			setState(295);
			arrowBody();
			setState(296);
			match(RCURLY);
			setState(297);
			match(SEMICOLON);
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
	public static class ArrowBodyContext extends ParserRuleContext {
		public UseStateCallContext useStateCall() {
			return getRuleContext(UseStateCallContext.class,0);
		}
		public JsxElementContext jsxElement() {
			return getRuleContext(JsxElementContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ArrowBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterArrowBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitArrowBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitArrowBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowBodyContext arrowBody() throws RecognitionException {
		ArrowBodyContext _localctx = new ArrowBodyContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_arrowBody);
		try {
			setState(302);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,26,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(299);
				useStateCall();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(300);
				jsxElement();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(301);
				expression(0);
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
	public static class UseEffectDeclarationContext extends ParserRuleContext {
		public TerminalNode USE_EFFECT() { return getToken(pars.USE_EFFECT, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public ArrowFunctionCallContext arrowFunctionCall() {
			return getRuleContext(ArrowFunctionCallContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(pars.SEMICOLON, 0); }
		public List<TerminalNode> COMMA() { return getTokens(pars.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(pars.COMMA, i);
		}
		public List<ArrayContext> array() {
			return getRuleContexts(ArrayContext.class);
		}
		public ArrayContext array(int i) {
			return getRuleContext(ArrayContext.class,i);
		}
		public UseEffectDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_useEffectDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterUseEffectDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitUseEffectDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitUseEffectDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UseEffectDeclarationContext useEffectDeclaration() throws RecognitionException {
		UseEffectDeclarationContext _localctx = new UseEffectDeclarationContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_useEffectDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(304);
			match(USE_EFFECT);
			setState(305);
			match(LPAREN);
			setState(306);
			arrowFunctionCall();
			setState(311);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(307);
				match(COMMA);
				setState(308);
				array();
				}
				}
				setState(313);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(314);
			match(RPAREN);
			setState(315);
			match(SEMICOLON);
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
	public static class ArrowFunctionCallContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode ARROW() { return getToken(pars.ARROW, 0); }
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public ArrowBodyContext arrowBody() {
			return getRuleContext(ArrowBodyContext.class,0);
		}
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public ArrowFunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowFunctionCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterArrowFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitArrowFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitArrowFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowFunctionCallContext arrowFunctionCall() throws RecognitionException {
		ArrowFunctionCallContext _localctx = new ArrowFunctionCallContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_arrowFunctionCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(317);
			match(LPAREN);
			setState(321);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER || _la==LCURLY) {
				{
				{
				setState(318);
				parameter();
				}
				}
				setState(323);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(324);
			match(RPAREN);
			setState(325);
			match(ARROW);
			setState(326);
			match(LCURLY);
			setState(327);
			arrowBody();
			setState(328);
			match(RCURLY);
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
	public static class ArrayContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(pars.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(pars.RBRACK, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(pars.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(pars.COMMA, i);
		}
		public ArrayContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitArray(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayContext array() throws RecognitionException {
		ArrayContext _localctx = new ArrayContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_array);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(330);
			match(LBRACK);
			setState(339);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 229376L) != 0)) {
				{
				setState(331);
				expression(0);
				setState(336);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(332);
					match(COMMA);
					setState(333);
					expression(0);
					}
					}
					setState(338);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(341);
			match(RBRACK);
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
	public static class JsxConditionalElementContext extends ParserRuleContext {
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode AND_AND() { return getToken(pars.AND_AND, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public List<JsxElementContext> jsxElement() {
			return getRuleContexts(JsxElementContext.class);
		}
		public JsxElementContext jsxElement(int i) {
			return getRuleContext(JsxElementContext.class,i);
		}
		public JsxConditionalElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jsxConditionalElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterJsxConditionalElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitJsxConditionalElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitJsxConditionalElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JsxConditionalElementContext jsxConditionalElement() throws RecognitionException {
		JsxConditionalElementContext _localctx = new JsxConditionalElementContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_jsxConditionalElement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(343);
			match(LCURLY);
			setState(344);
			match(IDENTIFIER);
			setState(345);
			match(AND_AND);
			setState(346);
			match(LPAREN);
			setState(350);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==JSX_OPENING_TAG) {
				{
				{
				setState(347);
				jsxElement();
				}
				}
				setState(352);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(353);
			match(RPAREN);
			setState(354);
			match(RCURLY);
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
	public static class UseRefDeclarationContext extends ParserRuleContext {
		public TerminalNode CONST() { return getToken(pars.CONST, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(pars.ASSIGN, 0); }
		public TerminalNode USE_REF() { return getToken(pars.USE_REF, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(pars.SEMICOLON, 0); }
		public UseRefDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_useRefDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterUseRefDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitUseRefDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitUseRefDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UseRefDeclarationContext useRefDeclaration() throws RecognitionException {
		UseRefDeclarationContext _localctx = new UseRefDeclarationContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_useRefDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(356);
			match(CONST);
			setState(357);
			match(IDENTIFIER);
			setState(358);
			match(ASSIGN);
			setState(359);
			match(USE_REF);
			setState(360);
			match(LPAREN);
			setState(361);
			expression(0);
			setState(362);
			match(RPAREN);
			setState(363);
			match(SEMICOLON);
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
	public static class PureReactElementContext extends ParserRuleContext {
		public TerminalNode CONST() { return getToken(pars.CONST, 0); }
		public TerminalNode IDENTIFIER() { return getToken(pars.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(pars.ASSIGN, 0); }
		public TerminalNode REACT() { return getToken(pars.REACT, 0); }
		public TerminalNode DOT() { return getToken(pars.DOT, 0); }
		public TerminalNode CREATE_ELEMENT() { return getToken(pars.CREATE_ELEMENT, 0); }
		public TerminalNode LPAREN() { return getToken(pars.LPAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(pars.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(pars.COMMA, i);
		}
		public TerminalNode LCURLY() { return getToken(pars.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(pars.RCURLY, 0); }
		public TerminalNode RPAREN() { return getToken(pars.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(pars.SEMICOLON, 0); }
		public List<HtmlParamterContext> htmlParamter() {
			return getRuleContexts(HtmlParamterContext.class);
		}
		public HtmlParamterContext htmlParamter(int i) {
			return getRuleContext(HtmlParamterContext.class,i);
		}
		public PureReactElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pureReactElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).enterPureReactElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof parsListener ) ((parsListener)listener).exitPureReactElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof parsVisitor ) return ((parsVisitor<? extends T>)visitor).visitPureReactElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PureReactElementContext pureReactElement() throws RecognitionException {
		PureReactElementContext _localctx = new PureReactElementContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_pureReactElement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(365);
			match(CONST);
			setState(366);
			match(IDENTIFIER);
			setState(367);
			match(ASSIGN);
			setState(368);
			match(REACT);
			setState(369);
			match(DOT);
			setState(370);
			match(CREATE_ELEMENT);
			setState(371);
			match(LPAREN);
			setState(372);
			expression(0);
			setState(373);
			match(COMMA);
			setState(374);
			match(LCURLY);
			setState(385);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==HTML_ATTRIBUTES) {
				{
				{
				setState(375);
				htmlParamter();
				setState(380);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(376);
					match(COMMA);
					setState(377);
					htmlParamter();
					}
					}
					setState(382);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				}
				setState(387);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(388);
			match(RCURLY);
			setState(389);
			match(COMMA);
			setState(390);
			expression(0);
			setState(391);
			match(RPAREN);
			setState(392);
			match(SEMICOLON);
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
		case 7:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 2);
		case 1:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001(\u018b\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0001\u0000\u0004\u0000<\b\u0000\u000b\u0000"+
		"\f\u0000=\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0003\u0001M\b\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0005\u0003Y\b\u0003\n\u0003\f\u0003\\\t\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0003\u0006r\b\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0003\u0007x\b\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u0080\b\u0007"+
		"\n\u0007\f\u0007\u0083\t\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t\u0097\b\t\n\t\f\t\u009a\t\t"+
		"\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u00ac"+
		"\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u00b1\b\u000b\n\u000b"+
		"\f\u000b\u00b4\t\u000b\u0003\u000b\u00b6\b\u000b\u0001\u000b\u0003\u000b"+
		"\u00b9\b\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0005\f\u00bf\b\f\n\f\f"+
		"\f\u00c2\t\f\u0003\f\u00c4\b\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0003\u000e\u00cc\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u0010\u0001\u0010\u0005\u0010\u00d4\b\u0010\n\u0010"+
		"\f\u0010\u00d7\t\u0010\u0001\u0010\u0005\u0010\u00da\b\u0010\n\u0010\f"+
		"\u0010\u00dd\t\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u00e1\b\u0010"+
		"\u0001\u0010\u0005\u0010\u00e4\b\u0010\n\u0010\f\u0010\u00e7\t\u0010\u0001"+
		"\u0010\u0005\u0010\u00ea\b\u0010\n\u0010\f\u0010\u00ed\t\u0010\u0001\u0010"+
		"\u0005\u0010\u00f0\b\u0010\n\u0010\f\u0010\u00f3\t\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0005\u0012\u00fb"+
		"\b\u0012\n\u0012\f\u0012\u00fe\t\u0012\u0001\u0012\u0001\u0012\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014\u0113\b\u0014"+
		"\n\u0014\f\u0014\u0116\t\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0005\u0015\u0120"+
		"\b\u0015\n\u0015\f\u0015\u0123\t\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0003\u0016\u012f\b\u0016\u0001\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0017\u0005\u0017\u0136\b\u0017\n\u0017\f\u0017\u0139"+
		"\t\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0005"+
		"\u0018\u0140\b\u0018\n\u0018\f\u0018\u0143\t\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0005\u0019\u014f\b\u0019\n\u0019\f\u0019\u0152"+
		"\t\u0019\u0003\u0019\u0154\b\u0019\u0001\u0019\u0001\u0019\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0005\u001a\u015d\b\u001a"+
		"\n\u001a\f\u001a\u0160\t\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0005\u001c\u017b\b\u001c\n"+
		"\u001c\f\u001c\u017e\t\u001c\u0005\u001c\u0180\b\u001c\n\u001c\f\u001c"+
		"\u0183\t\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0000\u0001\u000e\u001d\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,."+
		"02468\u0000\u0001\u0001\u0000\t\u000b\u01a5\u0000;\u0001\u0000\u0000\u0000"+
		"\u0002L\u0001\u0000\u0000\u0000\u0004N\u0001\u0000\u0000\u0000\u0006S"+
		"\u0001\u0000\u0000\u0000\ba\u0001\u0000\u0000\u0000\nc\u0001\u0000\u0000"+
		"\u0000\fq\u0001\u0000\u0000\u0000\u000ew\u0001\u0000\u0000\u0000\u0010"+
		"\u0084\u0001\u0000\u0000\u0000\u0012\u0098\u0001\u0000\u0000\u0000\u0014"+
		"\u00ab\u0001\u0000\u0000\u0000\u0016\u00b8\u0001\u0000\u0000\u0000\u0018"+
		"\u00ba\u0001\u0000\u0000\u0000\u001a\u00c7\u0001\u0000\u0000\u0000\u001c"+
		"\u00cb\u0001\u0000\u0000\u0000\u001e\u00cd\u0001\u0000\u0000\u0000 \u00d1"+
		"\u0001\u0000\u0000\u0000\"\u00f6\u0001\u0000\u0000\u0000$\u00f8\u0001"+
		"\u0000\u0000\u0000&\u0101\u0001\u0000\u0000\u0000(\u010e\u0001\u0000\u0000"+
		"\u0000*\u011a\u0001\u0000\u0000\u0000,\u012e\u0001\u0000\u0000\u0000."+
		"\u0130\u0001\u0000\u0000\u00000\u013d\u0001\u0000\u0000\u00002\u014a\u0001"+
		"\u0000\u0000\u00004\u0157\u0001\u0000\u0000\u00006\u0164\u0001\u0000\u0000"+
		"\u00008\u016d\u0001\u0000\u0000\u0000:<\u0003\u0002\u0001\u0000;:\u0001"+
		"\u0000\u0000\u0000<=\u0001\u0000\u0000\u0000=;\u0001\u0000\u0000\u0000"+
		"=>\u0001\u0000\u0000\u0000>\u0001\u0001\u0000\u0000\u0000?M\u0003\u0004"+
		"\u0002\u0000@M\u0003\u0006\u0003\u0000AM\u0003\n\u0005\u0000BM\u0003\f"+
		"\u0006\u0000CM\u0003\u0010\b\u0000DM\u0003$\u0012\u0000EM\u0003&\u0013"+
		"\u0000FM\u0003(\u0014\u0000GM\u0003*\u0015\u0000HM\u0003 \u0010\u0000"+
		"IM\u0003.\u0017\u0000JM\u00036\u001b\u0000KM\u00038\u001c\u0000L?\u0001"+
		"\u0000\u0000\u0000L@\u0001\u0000\u0000\u0000LA\u0001\u0000\u0000\u0000"+
		"LB\u0001\u0000\u0000\u0000LC\u0001\u0000\u0000\u0000LD\u0001\u0000\u0000"+
		"\u0000LE\u0001\u0000\u0000\u0000LF\u0001\u0000\u0000\u0000LG\u0001\u0000"+
		"\u0000\u0000LH\u0001\u0000\u0000\u0000LI\u0001\u0000\u0000\u0000LJ\u0001"+
		"\u0000\u0000\u0000LK\u0001\u0000\u0000\u0000M\u0003\u0001\u0000\u0000"+
		"\u0000NO\u0005\u0003\u0000\u0000OP\u0005\u0010\u0000\u0000PQ\u0005\u0004"+
		"\u0000\u0000QR\u0005\u0011\u0000\u0000R\u0005\u0001\u0000\u0000\u0000"+
		"ST\u0005\u0003\u0000\u0000TU\u0005!\u0000\u0000UZ\u0003\b\u0004\u0000"+
		"VW\u0005&\u0000\u0000WY\u0003\b\u0004\u0000XV\u0001\u0000\u0000\u0000"+
		"Y\\\u0001\u0000\u0000\u0000ZX\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000"+
		"\u0000[]\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000]^\u0005\""+
		"\u0000\u0000^_\u0005\u0004\u0000\u0000_`\u0005\u0011\u0000\u0000`\u0007"+
		"\u0001\u0000\u0000\u0000ab\u0007\u0000\u0000\u0000b\t\u0001\u0000\u0000"+
		"\u0000cd\u0005\u0002\u0000\u0000de\u0005\u0005\u0000\u0000ef\u0005\u0010"+
		"\u0000\u0000f\u000b\u0001\u0000\u0000\u0000gh\u0005\u0006\u0000\u0000"+
		"hi\u0005\u0010\u0000\u0000ij\u0005\u001a\u0000\u0000jk\u0003\u000e\u0007"+
		"\u0000kl\u0005\u001d\u0000\u0000lr\u0001\u0000\u0000\u0000mn\u0005\u0006"+
		"\u0000\u0000no\u0005\u0010\u0000\u0000op\u0005\u001a\u0000\u0000pr\u0003"+
		" \u0010\u0000qg\u0001\u0000\u0000\u0000qm\u0001\u0000\u0000\u0000r\r\u0001"+
		"\u0000\u0000\u0000st\u0006\u0007\uffff\uffff\u0000tx\u0005\u0011\u0000"+
		"\u0000ux\u0005\u0010\u0000\u0000vx\u0005\u000f\u0000\u0000ws\u0001\u0000"+
		"\u0000\u0000wu\u0001\u0000\u0000\u0000wv\u0001\u0000\u0000\u0000x\u0081"+
		"\u0001\u0000\u0000\u0000yz\n\u0002\u0000\u0000z{\u0005\u001b\u0000\u0000"+
		"{\u0080\u0003\u000e\u0007\u0003|}\n\u0001\u0000\u0000}~\u0005\u001c\u0000"+
		"\u0000~\u0080\u0003\u000e\u0007\u0002\u007fy\u0001\u0000\u0000\u0000\u007f"+
		"|\u0001\u0000\u0000\u0000\u0080\u0083\u0001\u0000\u0000\u0000\u0081\u007f"+
		"\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u000f"+
		"\u0001\u0000\u0000\u0000\u0083\u0081\u0001\u0000\u0000\u0000\u0084\u0085"+
		"\u0005\u0001\u0000\u0000\u0085\u0086\u0005\u0010\u0000\u0000\u0086\u0087"+
		"\u0005\u001f\u0000\u0000\u0087\u0088\u0003\u0016\u000b\u0000\u0088\u0089"+
		"\u0005 \u0000\u0000\u0089\u008a\u0005!\u0000\u0000\u008a\u008b\u0003\u0012"+
		"\t\u0000\u008b\u008c\u0005\"\u0000\u0000\u008c\u0011\u0001\u0000\u0000"+
		"\u0000\u008d\u0097\u0003\f\u0006\u0000\u008e\u0097\u0003\u0014\n\u0000"+
		"\u008f\u0097\u0003&\u0013\u0000\u0090\u0097\u0003(\u0014\u0000\u0091\u0097"+
		"\u0003*\u0015\u0000\u0092\u0097\u00034\u001a\u0000\u0093\u0097\u0003."+
		"\u0017\u0000\u0094\u0097\u00036\u001b\u0000\u0095\u0097\u0003\u000e\u0007"+
		"\u0000\u0096\u008d\u0001\u0000\u0000\u0000\u0096\u008e\u0001\u0000\u0000"+
		"\u0000\u0096\u008f\u0001\u0000\u0000\u0000\u0096\u0090\u0001\u0000\u0000"+
		"\u0000\u0096\u0091\u0001\u0000\u0000\u0000\u0096\u0092\u0001\u0000\u0000"+
		"\u0000\u0096\u0093\u0001\u0000\u0000\u0000\u0096\u0094\u0001\u0000\u0000"+
		"\u0000\u0096\u0095\u0001\u0000\u0000\u0000\u0097\u009a\u0001\u0000\u0000"+
		"\u0000\u0098\u0096\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000\u0000"+
		"\u0000\u0099\u0013\u0001\u0000\u0000\u0000\u009a\u0098\u0001\u0000\u0000"+
		"\u0000\u009b\u009c\u0005\u0007\u0000\u0000\u009c\u009d\u0005\u0011\u0000"+
		"\u0000\u009d\u00ac\u0005\u001d\u0000\u0000\u009e\u009f\u0005\u0007\u0000"+
		"\u0000\u009f\u00a0\u0005\u0010\u0000\u0000\u00a0\u00ac\u0005\u001d\u0000"+
		"\u0000\u00a1\u00a2\u0005\u0007\u0000\u0000\u00a2\u00a3\u0005\u001f\u0000"+
		"\u0000\u00a3\u00a4\u0003 \u0010\u0000\u00a4\u00a5\u0005 \u0000\u0000\u00a5"+
		"\u00a6\u0005\u001d\u0000\u0000\u00a6\u00ac\u0001\u0000\u0000\u0000\u00a7"+
		"\u00a8\u0005!\u0000\u0000\u00a8\u00a9\u00034\u001a\u0000\u00a9\u00aa\u0005"+
		"\"\u0000\u0000\u00aa\u00ac\u0001\u0000\u0000\u0000\u00ab\u009b\u0001\u0000"+
		"\u0000\u0000\u00ab\u009e\u0001\u0000\u0000\u0000\u00ab\u00a1\u0001\u0000"+
		"\u0000\u0000\u00ab\u00a7\u0001\u0000\u0000\u0000\u00ac\u0015\u0001\u0000"+
		"\u0000\u0000\u00ad\u00b2\u0003\u001c\u000e\u0000\u00ae\u00af\u0005&\u0000"+
		"\u0000\u00af\u00b1\u0003\u001c\u000e\u0000\u00b0\u00ae\u0001\u0000\u0000"+
		"\u0000\u00b1\u00b4\u0001\u0000\u0000\u0000\u00b2\u00b0\u0001\u0000\u0000"+
		"\u0000\u00b2\u00b3\u0001\u0000\u0000\u0000\u00b3\u00b6\u0001\u0000\u0000"+
		"\u0000\u00b4\u00b2\u0001\u0000\u0000\u0000\u00b5\u00ad\u0001\u0000\u0000"+
		"\u0000\u00b5\u00b6\u0001\u0000\u0000\u0000\u00b6\u00b9\u0001\u0000\u0000"+
		"\u0000\u00b7\u00b9\u0003\u0018\f\u0000\u00b8\u00b5\u0001\u0000\u0000\u0000"+
		"\u00b8\u00b7\u0001\u0000\u0000\u0000\u00b9\u0017\u0001\u0000\u0000\u0000"+
		"\u00ba\u00c3\u0005!\u0000\u0000\u00bb\u00c0\u0003\u001c\u000e\u0000\u00bc"+
		"\u00bd\u0005&\u0000\u0000\u00bd\u00bf\u0003\u001c\u000e\u0000\u00be\u00bc"+
		"\u0001\u0000\u0000\u0000\u00bf\u00c2\u0001\u0000\u0000\u0000\u00c0\u00be"+
		"\u0001\u0000\u0000\u0000\u00c0\u00c1\u0001\u0000\u0000\u0000\u00c1\u00c4"+
		"\u0001\u0000\u0000\u0000\u00c2\u00c0\u0001\u0000\u0000\u0000\u00c3\u00bb"+
		"\u0001\u0000\u0000\u0000\u00c3\u00c4\u0001\u0000\u0000\u0000\u00c4\u00c5"+
		"\u0001\u0000\u0000\u0000\u00c5\u00c6\u0005\"\u0000\u0000\u00c6\u0019\u0001"+
		"\u0000\u0000\u0000\u00c7\u00c8\u0005\u0012\u0000\u0000\u00c8\u001b\u0001"+
		"\u0000\u0000\u0000\u00c9\u00cc\u0005\u0010\u0000\u0000\u00ca\u00cc\u0003"+
		"\u001e\u000f\u0000\u00cb\u00c9\u0001\u0000\u0000\u0000\u00cb\u00ca\u0001"+
		"\u0000\u0000\u0000\u00cc\u001d\u0001\u0000\u0000\u0000\u00cd\u00ce\u0005"+
		"!\u0000\u0000\u00ce\u00cf\u0005\u0010\u0000\u0000\u00cf\u00d0\u0005\""+
		"\u0000\u0000\u00d0\u001f\u0001\u0000\u0000\u0000\u00d1\u00d5\u0005\u0013"+
		"\u0000\u0000\u00d2\u00d4\u0003\"\u0011\u0000\u00d3\u00d2\u0001\u0000\u0000"+
		"\u0000\u00d4\u00d7\u0001\u0000\u0000\u0000\u00d5\u00d3\u0001\u0000\u0000"+
		"\u0000\u00d5\u00d6\u0001\u0000\u0000\u0000\u00d6\u00db\u0001\u0000\u0000"+
		"\u0000\u00d7\u00d5\u0001\u0000\u0000\u0000\u00d8\u00da\u0003\u001a\r\u0000"+
		"\u00d9\u00d8\u0001\u0000\u0000\u0000\u00da\u00dd\u0001\u0000\u0000\u0000"+
		"\u00db\u00d9\u0001\u0000\u0000\u0000\u00db\u00dc\u0001\u0000\u0000\u0000"+
		"\u00dc\u00de\u0001\u0000\u0000\u0000\u00dd\u00db\u0001\u0000\u0000\u0000"+
		"\u00de\u00e0\u0005\u0014\u0000\u0000\u00df\u00e1\u0005\u0011\u0000\u0000"+
		"\u00e0\u00df\u0001\u0000\u0000\u0000\u00e0\u00e1\u0001\u0000\u0000\u0000"+
		"\u00e1\u00e5\u0001\u0000\u0000\u0000\u00e2\u00e4\u0003 \u0010\u0000\u00e3"+
		"\u00e2\u0001\u0000\u0000\u0000\u00e4\u00e7\u0001\u0000\u0000\u0000\u00e5"+
		"\u00e3\u0001\u0000\u0000\u0000\u00e5\u00e6\u0001\u0000\u0000\u0000\u00e6"+
		"\u00eb\u0001\u0000\u0000\u0000\u00e7\u00e5\u0001\u0000\u0000\u0000\u00e8"+
		"\u00ea\u0003\u001c\u000e\u0000\u00e9\u00e8\u0001\u0000\u0000\u0000\u00ea"+
		"\u00ed\u0001\u0000\u0000\u0000\u00eb\u00e9\u0001\u0000\u0000\u0000\u00eb"+
		"\u00ec\u0001\u0000\u0000\u0000\u00ec\u00f1\u0001\u0000\u0000\u0000\u00ed"+
		"\u00eb\u0001\u0000\u0000\u0000\u00ee\u00f0\u00034\u001a\u0000\u00ef\u00ee"+
		"\u0001\u0000\u0000\u0000\u00f0\u00f3\u0001\u0000\u0000\u0000\u00f1\u00ef"+
		"\u0001\u0000\u0000\u0000\u00f1\u00f2\u0001\u0000\u0000\u0000\u00f2\u00f4"+
		"\u0001\u0000\u0000\u0000\u00f3\u00f1\u0001\u0000\u0000\u0000\u00f4\u00f5"+
		"\u0005\u0015\u0000\u0000\u00f5!\u0001\u0000\u0000\u0000\u00f6\u00f7\u0005"+
		"\u0017\u0000\u0000\u00f7#\u0001\u0000\u0000\u0000\u00f8\u00fc\u0005\u0013"+
		"\u0000\u0000\u00f9\u00fb\u0003\"\u0011\u0000\u00fa\u00f9\u0001\u0000\u0000"+
		"\u0000\u00fb\u00fe\u0001\u0000\u0000\u0000\u00fc\u00fa\u0001\u0000\u0000"+
		"\u0000\u00fc\u00fd\u0001\u0000\u0000\u0000\u00fd\u00ff\u0001\u0000\u0000"+
		"\u0000\u00fe\u00fc\u0001\u0000\u0000\u0000\u00ff\u0100\u0005\u0014\u0000"+
		"\u0000\u0100%\u0001\u0000\u0000\u0000\u0101\u0102\u0005\b\u0000\u0000"+
		"\u0102\u0103\u0005#\u0000\u0000\u0103\u0104\u0005\u0010\u0000\u0000\u0104"+
		"\u0105\u0005&\u0000\u0000\u0105\u0106\u0005\u0010\u0000\u0000\u0106\u0107"+
		"\u0005$\u0000\u0000\u0107\u0108\u0005\u001a\u0000\u0000\u0108\u0109\u0005"+
		"\t\u0000\u0000\u0109\u010a\u0005\u001f\u0000\u0000\u010a\u010b\u0003\u000e"+
		"\u0007\u0000\u010b\u010c\u0005 \u0000\u0000\u010c\u010d\u0005\u001d\u0000"+
		"\u0000\u010d\'\u0001\u0000\u0000\u0000\u010e\u010f\u0005\u0010\u0000\u0000"+
		"\u010f\u0114\u0005\u001f\u0000\u0000\u0110\u0113\u0003\u000e\u0007\u0000"+
		"\u0111\u0113\u00030\u0018\u0000\u0112\u0110\u0001\u0000\u0000\u0000\u0112"+
		"\u0111\u0001\u0000\u0000\u0000\u0113\u0116\u0001\u0000\u0000\u0000\u0114"+
		"\u0112\u0001\u0000\u0000\u0000\u0114\u0115\u0001\u0000\u0000\u0000\u0115"+
		"\u0117\u0001\u0000\u0000\u0000\u0116\u0114\u0001\u0000\u0000\u0000\u0117"+
		"\u0118\u0005 \u0000\u0000\u0118\u0119\u0005\u001d\u0000\u0000\u0119)\u0001"+
		"\u0000\u0000\u0000\u011a\u011b\u0005\b\u0000\u0000\u011b\u011c\u0005\u0010"+
		"\u0000\u0000\u011c\u011d\u0005\u001a\u0000\u0000\u011d\u0121\u0005\u001f"+
		"\u0000\u0000\u011e\u0120\u0003\u001c\u000e\u0000\u011f\u011e\u0001\u0000"+
		"\u0000\u0000\u0120\u0123\u0001\u0000\u0000\u0000\u0121\u011f\u0001\u0000"+
		"\u0000\u0000\u0121\u0122\u0001\u0000\u0000\u0000\u0122\u0124\u0001\u0000"+
		"\u0000\u0000\u0123\u0121\u0001\u0000\u0000\u0000\u0124\u0125\u0005 \u0000"+
		"\u0000\u0125\u0126\u0005\f\u0000\u0000\u0126\u0127\u0005!\u0000\u0000"+
		"\u0127\u0128\u0003,\u0016\u0000\u0128\u0129\u0005\"\u0000\u0000\u0129"+
		"\u012a\u0005\u001d\u0000\u0000\u012a+\u0001\u0000\u0000\u0000\u012b\u012f"+
		"\u0003(\u0014\u0000\u012c\u012f\u0003 \u0010\u0000\u012d\u012f\u0003\u000e"+
		"\u0007\u0000\u012e\u012b\u0001\u0000\u0000\u0000\u012e\u012c\u0001\u0000"+
		"\u0000\u0000\u012e\u012d\u0001\u0000\u0000\u0000\u012f-\u0001\u0000\u0000"+
		"\u0000\u0130\u0131\u0005\n\u0000\u0000\u0131\u0132\u0005\u001f\u0000\u0000"+
		"\u0132\u0137\u00030\u0018\u0000\u0133\u0134\u0005&\u0000\u0000\u0134\u0136"+
		"\u00032\u0019\u0000\u0135\u0133\u0001\u0000\u0000\u0000\u0136\u0139\u0001"+
		"\u0000\u0000\u0000\u0137\u0135\u0001\u0000\u0000\u0000\u0137\u0138\u0001"+
		"\u0000\u0000\u0000\u0138\u013a\u0001\u0000\u0000\u0000\u0139\u0137\u0001"+
		"\u0000\u0000\u0000\u013a\u013b\u0005 \u0000\u0000\u013b\u013c\u0005\u001d"+
		"\u0000\u0000\u013c/\u0001\u0000\u0000\u0000\u013d\u0141\u0005\u001f\u0000"+
		"\u0000\u013e\u0140\u0003\u001c\u000e\u0000\u013f\u013e\u0001\u0000\u0000"+
		"\u0000\u0140\u0143\u0001\u0000\u0000\u0000\u0141\u013f\u0001\u0000\u0000"+
		"\u0000\u0141\u0142\u0001\u0000\u0000\u0000\u0142\u0144\u0001\u0000\u0000"+
		"\u0000\u0143\u0141\u0001\u0000\u0000\u0000\u0144\u0145\u0005 \u0000\u0000"+
		"\u0145\u0146\u0005\f\u0000\u0000\u0146\u0147\u0005!\u0000\u0000\u0147"+
		"\u0148\u0003,\u0016\u0000\u0148\u0149\u0005\"\u0000\u0000\u01491\u0001"+
		"\u0000\u0000\u0000\u014a\u0153\u0005#\u0000\u0000\u014b\u0150\u0003\u000e"+
		"\u0007\u0000\u014c\u014d\u0005&\u0000\u0000\u014d\u014f\u0003\u000e\u0007"+
		"\u0000\u014e\u014c\u0001\u0000\u0000\u0000\u014f\u0152\u0001\u0000\u0000"+
		"\u0000\u0150\u014e\u0001\u0000\u0000\u0000\u0150\u0151\u0001\u0000\u0000"+
		"\u0000\u0151\u0154\u0001\u0000\u0000\u0000\u0152\u0150\u0001\u0000\u0000"+
		"\u0000\u0153\u014b\u0001\u0000\u0000\u0000\u0153\u0154\u0001\u0000\u0000"+
		"\u0000\u0154\u0155\u0001\u0000\u0000\u0000\u0155\u0156\u0005$\u0000\u0000"+
		"\u01563\u0001\u0000\u0000\u0000\u0157\u0158\u0005!\u0000\u0000\u0158\u0159"+
		"\u0005\u0010\u0000\u0000\u0159\u015a\u0005\u0019\u0000\u0000\u015a\u015e"+
		"\u0005\u001f\u0000\u0000\u015b\u015d\u0003 \u0010\u0000\u015c\u015b\u0001"+
		"\u0000\u0000\u0000\u015d\u0160\u0001\u0000\u0000\u0000\u015e\u015c\u0001"+
		"\u0000\u0000\u0000\u015e\u015f\u0001\u0000\u0000\u0000\u015f\u0161\u0001"+
		"\u0000\u0000\u0000\u0160\u015e\u0001\u0000\u0000\u0000\u0161\u0162\u0005"+
		" \u0000\u0000\u0162\u0163\u0005\"\u0000\u0000\u01635\u0001\u0000\u0000"+
		"\u0000\u0164\u0165\u0005\b\u0000\u0000\u0165\u0166\u0005\u0010\u0000\u0000"+
		"\u0166\u0167\u0005\u001a\u0000\u0000\u0167\u0168\u0005\u000b\u0000\u0000"+
		"\u0168\u0169\u0005\u001f\u0000\u0000\u0169\u016a\u0003\u000e\u0007\u0000"+
		"\u016a\u016b\u0005 \u0000\u0000\u016b\u016c\u0005\u001d\u0000\u0000\u016c"+
		"7\u0001\u0000\u0000\u0000\u016d\u016e\u0005\b\u0000\u0000\u016e\u016f"+
		"\u0005\u0010\u0000\u0000\u016f\u0170\u0005\u001a\u0000\u0000\u0170\u0171"+
		"\u0005\r\u0000\u0000\u0171\u0172\u0005%\u0000\u0000\u0172\u0173\u0005"+
		"\u000e\u0000\u0000\u0173\u0174\u0005\u001f\u0000\u0000\u0174\u0175\u0003"+
		"\u000e\u0007\u0000\u0175\u0176\u0005&\u0000\u0000\u0176\u0181\u0005!\u0000"+
		"\u0000\u0177\u017c\u0003\u001a\r\u0000\u0178\u0179\u0005&\u0000\u0000"+
		"\u0179\u017b\u0003\u001a\r\u0000\u017a\u0178\u0001\u0000\u0000\u0000\u017b"+
		"\u017e\u0001\u0000\u0000\u0000\u017c\u017a\u0001\u0000\u0000\u0000\u017c"+
		"\u017d\u0001\u0000\u0000\u0000\u017d\u0180\u0001\u0000\u0000\u0000\u017e"+
		"\u017c\u0001\u0000\u0000\u0000\u017f\u0177\u0001\u0000\u0000\u0000\u0180"+
		"\u0183\u0001\u0000\u0000\u0000\u0181\u017f\u0001\u0000\u0000\u0000\u0181"+
		"\u0182\u0001\u0000\u0000\u0000\u0182\u0184\u0001\u0000\u0000\u0000\u0183"+
		"\u0181\u0001\u0000\u0000\u0000\u0184\u0185\u0005\"\u0000\u0000\u0185\u0186"+
		"\u0005&\u0000\u0000\u0186\u0187\u0003\u000e\u0007\u0000\u0187\u0188\u0005"+
		" \u0000\u0000\u0188\u0189\u0005\u001d\u0000\u0000\u01899\u0001\u0000\u0000"+
		"\u0000\"=LZqw\u007f\u0081\u0096\u0098\u00ab\u00b2\u00b5\u00b8\u00c0\u00c3"+
		"\u00cb\u00d5\u00db\u00e0\u00e5\u00eb\u00f1\u00fc\u0112\u0114\u0121\u012e"+
		"\u0137\u0141\u0150\u0153\u015e\u017c\u0181";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}