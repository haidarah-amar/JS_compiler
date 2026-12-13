// Generated from C:/Users/ASUS/Desktop/JS_compiler/JS_compiler/src/JavaScriptParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class JavaScriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		REGEX_LITERAL=1, BREAK=2, CASE=3, CATCH=4, CLASS=5, CONST=6, CONTINUE=7, 
		DEBUGGER=8, DEFAULT=9, DELETE=10, DO=11, ELSE=12, EXPORT=13, EXTENDS=14, 
		FINALLY=15, FOR=16, FUNCTION=17, IF=18, IMPORT=19, IN=20, INSTANCEOF=21, 
		NEW=22, RETURN=23, SUPER=24, SWITCH=25, THIS=26, THROW=27, TRY=28, TYPEOF=29, 
		VAR=30, VOID=31, WHILE=32, WITH=33, YIELD=34, LET=35, TRUE=36, FALSE=37, 
		NULL=38, HEX_NUMBERS=39, OCT_NUMBERS=40, BINAR_NUMBERS=41, FLOAT_NIMBERS=42, 
		DEC_NUMBERS=43, STRING_LITERAL=44, UNTERMINATED_STRING=45, TEMPLATE_START=46, 
		IDENTIFIER=47, SINGLE_LINE_COMMENT=48, MULTI_LINE_COMMENT=49, STRICT_EQ=50, 
		STRICT_NEQ=51, EQUAL=52, NOT_EQ=53, LTE=54, GTE=55, AND=56, OR=57, INCREMENT=58, 
		DECREMENT=59, COLON=60, QUESTION=61, ASSIGN=62, PLUS_ASSIGN=63, MINUS_ASSIGN=64, 
		MULT_ASSIGN=65, DIV_ASSIGN=66, MOD_ASSIGN=67, ARROW=68, PLUS=69, MINUS=70, 
		POWER=71, MULTIPLY=72, DIVIDE=73, MODULUS=74, LESS_THAN=75, GREATER_THAN=76, 
		NOT=77, LPAREN=78, RPAREN=79, LBRACE=80, RBRACE=81, LBRACKET=82, RBRACKET=83, 
		SEMI=84, COMMA=85, DOT=86, WS=87, ERRCHAR=88, TEMPLATE_END=89, TEMPLATE_EXPRESSION_START=90, 
		TEMPLATE_TEXT=91, REGEX_MODE_WS=92, TEMPLATE_DOLLAR=93;
	public static final int
		RULE_expression = 0, RULE_functionDeclaration = 1, RULE_parameterList = 2, 
		RULE_functionBody = 3, RULE_functionBodyStatement = 4, RULE_program = 5;
	private static String[] makeRuleNames() {
		return new String[] {
			"expression", "functionDeclaration", "parameterList", "functionBody", 
			"functionBodyStatement", "program"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, "'break'", "'case'", "'catch'", "'class'", "'const'", "'continue'", 
			"'debugger'", "'default'", "'delete'", "'do'", "'else'", "'export'", 
			"'extends'", "'finally'", "'for'", "'function'", "'if'", "'import'", 
			"'in'", "'instanceof'", "'new'", "'return'", "'super'", "'switch'", "'this'", 
			"'throw'", "'try'", "'typeof'", "'var'", "'void'", "'while'", "'with'", 
			"'yield'", "'let'", null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, "'==='", "'!=='", "'=='", "'!='", "'<='", 
			"'>='", "'&&'", "'||'", "'++'", "'--'", "':'", "'?'", "'='", "'+='", 
			"'-='", "'*='", "'/='", "'%='", "'=>'", "'+'", null, null, "'*'", "'/'", 
			"'%'", "'<'", "'>'", "'!'", null, "')'", "'{'", "'}'", "'['", "']'", 
			"';'", "','", "'.'", null, null, null, "'${'", null, null, "'$'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "REGEX_LITERAL", "BREAK", "CASE", "CATCH", "CLASS", "CONST", "CONTINUE", 
			"DEBUGGER", "DEFAULT", "DELETE", "DO", "ELSE", "EXPORT", "EXTENDS", "FINALLY", 
			"FOR", "FUNCTION", "IF", "IMPORT", "IN", "INSTANCEOF", "NEW", "RETURN", 
			"SUPER", "SWITCH", "THIS", "THROW", "TRY", "TYPEOF", "VAR", "VOID", "WHILE", 
			"WITH", "YIELD", "LET", "TRUE", "FALSE", "NULL", "HEX_NUMBERS", "OCT_NUMBERS", 
			"BINAR_NUMBERS", "FLOAT_NIMBERS", "DEC_NUMBERS", "STRING_LITERAL", "UNTERMINATED_STRING", 
			"TEMPLATE_START", "IDENTIFIER", "SINGLE_LINE_COMMENT", "MULTI_LINE_COMMENT", 
			"STRICT_EQ", "STRICT_NEQ", "EQUAL", "NOT_EQ", "LTE", "GTE", "AND", "OR", 
			"INCREMENT", "DECREMENT", "COLON", "QUESTION", "ASSIGN", "PLUS_ASSIGN", 
			"MINUS_ASSIGN", "MULT_ASSIGN", "DIV_ASSIGN", "MOD_ASSIGN", "ARROW", "PLUS", 
			"MINUS", "POWER", "MULTIPLY", "DIVIDE", "MODULUS", "LESS_THAN", "GREATER_THAN", 
			"NOT", "LPAREN", "RPAREN", "LBRACE", "RBRACE", "LBRACKET", "RBRACKET", 
			"SEMI", "COMMA", "DOT", "WS", "ERRCHAR", "TEMPLATE_END", "TEMPLATE_EXPRESSION_START", 
			"TEMPLATE_TEXT", "REGEX_MODE_WS", "TEMPLATE_DOLLAR"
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
	public String getGrammarFileName() { return "JavaScriptParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public JavaScriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public TerminalNode DEC_NUMBERS() { return getToken(JavaScriptParser.DEC_NUMBERS, 0); }
		public TerminalNode FLOAT_NIMBERS() { return getToken(JavaScriptParser.FLOAT_NIMBERS, 0); }
		public TerminalNode HEX_NUMBERS() { return getToken(JavaScriptParser.HEX_NUMBERS, 0); }
		public TerminalNode OCT_NUMBERS() { return getToken(JavaScriptParser.OCT_NUMBERS, 0); }
		public TerminalNode BINAR_NUMBERS() { return getToken(JavaScriptParser.BINAR_NUMBERS, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode THIS() { return getToken(JavaScriptParser.THIS, 0); }
		public TerminalNode TRUE() { return getToken(JavaScriptParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(JavaScriptParser.FALSE, 0); }
		public TerminalNode NULL() { return getToken(JavaScriptParser.NULL, 0); }
		public TerminalNode STRING_LITERAL() { return getToken(JavaScriptParser.STRING_LITERAL, 0); }
		public TerminalNode REGEX_LITERAL() { return getToken(JavaScriptParser.REGEX_LITERAL, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public TerminalNode NOT() { return getToken(JavaScriptParser.NOT, 0); }
		public TerminalNode MINUS() { return getToken(JavaScriptParser.MINUS, 0); }
		public TerminalNode TYPEOF() { return getToken(JavaScriptParser.TYPEOF, 0); }
		public TerminalNode POWER() { return getToken(JavaScriptParser.POWER, 0); }
		public TerminalNode MULTIPLY() { return getToken(JavaScriptParser.MULTIPLY, 0); }
		public TerminalNode DIVIDE() { return getToken(JavaScriptParser.DIVIDE, 0); }
		public TerminalNode MODULUS() { return getToken(JavaScriptParser.MODULUS, 0); }
		public TerminalNode PLUS() { return getToken(JavaScriptParser.PLUS, 0); }
		public TerminalNode GREATER_THAN() { return getToken(JavaScriptParser.GREATER_THAN, 0); }
		public TerminalNode LESS_THAN() { return getToken(JavaScriptParser.LESS_THAN, 0); }
		public TerminalNode GTE() { return getToken(JavaScriptParser.GTE, 0); }
		public TerminalNode LTE() { return getToken(JavaScriptParser.LTE, 0); }
		public TerminalNode EQUAL() { return getToken(JavaScriptParser.EQUAL, 0); }
		public TerminalNode NOT_EQ() { return getToken(JavaScriptParser.NOT_EQ, 0); }
		public TerminalNode STRICT_EQ() { return getToken(JavaScriptParser.STRICT_EQ, 0); }
		public TerminalNode STRICT_NEQ() { return getToken(JavaScriptParser.STRICT_NEQ, 0); }
		public TerminalNode AND() { return getToken(JavaScriptParser.AND, 0); }
		public TerminalNode OR() { return getToken(JavaScriptParser.OR, 0); }
		public TerminalNode QUESTION() { return getToken(JavaScriptParser.QUESTION, 0); }
		public TerminalNode COLON() { return getToken(JavaScriptParser.COLON, 0); }
		public TerminalNode ASSIGN() { return getToken(JavaScriptParser.ASSIGN, 0); }
		public TerminalNode PLUS_ASSIGN() { return getToken(JavaScriptParser.PLUS_ASSIGN, 0); }
		public TerminalNode MINUS_ASSIGN() { return getToken(JavaScriptParser.MINUS_ASSIGN, 0); }
		public TerminalNode MULT_ASSIGN() { return getToken(JavaScriptParser.MULT_ASSIGN, 0); }
		public TerminalNode DIV_ASSIGN() { return getToken(JavaScriptParser.DIV_ASSIGN, 0); }
		public TerminalNode MOD_ASSIGN() { return getToken(JavaScriptParser.MOD_ASSIGN, 0); }
		public TerminalNode DOT() { return getToken(JavaScriptParser.DOT, 0); }
		public TerminalNode LBRACKET() { return getToken(JavaScriptParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(JavaScriptParser.RBRACKET, 0); }
		public TerminalNode INCREMENT() { return getToken(JavaScriptParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(JavaScriptParser.DECREMENT, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JavaScriptParserVisitor ) return ((JavaScriptParserVisitor<? extends T>)visitor).visitExpression(this);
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
		int _startState = 0;
		enterRecursionRule(_localctx, 0, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(35);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DEC_NUMBERS:
				{
				setState(13);
				match(DEC_NUMBERS);
				}
				break;
			case FLOAT_NIMBERS:
				{
				setState(14);
				match(FLOAT_NIMBERS);
				}
				break;
			case HEX_NUMBERS:
				{
				setState(15);
				match(HEX_NUMBERS);
				}
				break;
			case OCT_NUMBERS:
				{
				setState(16);
				match(OCT_NUMBERS);
				}
				break;
			case BINAR_NUMBERS:
				{
				setState(17);
				match(BINAR_NUMBERS);
				}
				break;
			case IDENTIFIER:
				{
				setState(18);
				match(IDENTIFIER);
				}
				break;
			case THIS:
				{
				setState(19);
				match(THIS);
				}
				break;
			case TRUE:
				{
				setState(20);
				match(TRUE);
				}
				break;
			case FALSE:
				{
				setState(21);
				match(FALSE);
				}
				break;
			case NULL:
				{
				setState(22);
				match(NULL);
				}
				break;
			case STRING_LITERAL:
				{
				setState(23);
				match(STRING_LITERAL);
				}
				break;
			case REGEX_LITERAL:
				{
				setState(24);
				match(REGEX_LITERAL);
				}
				break;
			case LPAREN:
				{
				setState(25);
				match(LPAREN);
				setState(26);
				expression(0);
				setState(27);
				match(RPAREN);
				}
				break;
			case NOT:
				{
				setState(29);
				match(NOT);
				setState(30);
				expression(23);
				}
				break;
			case MINUS:
				{
				setState(31);
				match(MINUS);
				setState(32);
				expression(22);
				}
				break;
			case TYPEOF:
				{
				setState(33);
				match(TYPEOF);
				setState(34);
				expression(21);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(114);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(112);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(37);
						if (!(precpred(_ctx, 20))) throw new FailedPredicateException(this, "precpred(_ctx, 20)");
						setState(38);
						match(POWER);
						setState(39);
						expression(20);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(40);
						if (!(precpred(_ctx, 19))) throw new FailedPredicateException(this, "precpred(_ctx, 19)");
						setState(41);
						_la = _input.LA(1);
						if ( !(((((_la - 72)) & ~0x3f) == 0 && ((1L << (_la - 72)) & 7L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(42);
						expression(20);
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(43);
						if (!(precpred(_ctx, 18))) throw new FailedPredicateException(this, "precpred(_ctx, 18)");
						setState(44);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(45);
						expression(19);
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(46);
						if (!(precpred(_ctx, 17))) throw new FailedPredicateException(this, "precpred(_ctx, 17)");
						setState(47);
						match(GREATER_THAN);
						setState(48);
						expression(18);
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(49);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(50);
						match(LESS_THAN);
						setState(51);
						expression(17);
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(52);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(53);
						match(GTE);
						setState(54);
						expression(16);
						}
						break;
					case 7:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(55);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(56);
						match(LTE);
						setState(57);
						expression(15);
						}
						break;
					case 8:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(58);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(59);
						match(EQUAL);
						setState(60);
						expression(14);
						}
						break;
					case 9:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(61);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(62);
						match(NOT_EQ);
						setState(63);
						expression(13);
						}
						break;
					case 10:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(64);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(65);
						match(STRICT_EQ);
						setState(66);
						expression(12);
						}
						break;
					case 11:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(67);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(68);
						match(STRICT_NEQ);
						setState(69);
						expression(11);
						}
						break;
					case 12:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(70);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(71);
						match(AND);
						setState(72);
						expression(10);
						}
						break;
					case 13:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(73);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(74);
						match(OR);
						setState(75);
						expression(9);
						}
						break;
					case 14:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(76);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(77);
						match(QUESTION);
						setState(78);
						expression(0);
						setState(79);
						match(COLON);
						setState(80);
						expression(7);
						}
						break;
					case 15:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(82);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(83);
						match(ASSIGN);
						setState(84);
						expression(6);
						}
						break;
					case 16:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(85);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(86);
						match(PLUS_ASSIGN);
						setState(87);
						expression(5);
						}
						break;
					case 17:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(88);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(89);
						match(MINUS_ASSIGN);
						setState(90);
						expression(4);
						}
						break;
					case 18:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(91);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(92);
						match(MULT_ASSIGN);
						setState(93);
						expression(3);
						}
						break;
					case 19:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(94);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(95);
						match(DIV_ASSIGN);
						setState(96);
						expression(2);
						}
						break;
					case 20:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(97);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(98);
						match(MOD_ASSIGN);
						setState(99);
						expression(1);
						}
						break;
					case 21:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(100);
						if (!(precpred(_ctx, 27))) throw new FailedPredicateException(this, "precpred(_ctx, 27)");
						setState(101);
						match(DOT);
						setState(102);
						match(IDENTIFIER);
						}
						break;
					case 22:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(103);
						if (!(precpred(_ctx, 26))) throw new FailedPredicateException(this, "precpred(_ctx, 26)");
						setState(104);
						match(LBRACKET);
						setState(105);
						expression(0);
						setState(106);
						match(RBRACKET);
						}
						break;
					case 23:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(108);
						if (!(precpred(_ctx, 25))) throw new FailedPredicateException(this, "precpred(_ctx, 25)");
						setState(109);
						match(INCREMENT);
						}
						break;
					case 24:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(110);
						if (!(precpred(_ctx, 24))) throw new FailedPredicateException(this, "precpred(_ctx, 24)");
						setState(111);
						match(DECREMENT);
						}
						break;
					}
					} 
				}
				setState(116);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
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
		public TerminalNode FUNCTION() { return getToken(JavaScriptParser.FUNCTION, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JavaScriptParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(JavaScriptParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JavaScriptParser.RPAREN, 0); }
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public FunctionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterFunctionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitFunctionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JavaScriptParserVisitor ) return ((JavaScriptParserVisitor<? extends T>)visitor).visitFunctionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclarationContext functionDeclaration() throws RecognitionException {
		FunctionDeclarationContext _localctx = new FunctionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_functionDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			match(FUNCTION);
			setState(118);
			match(IDENTIFIER);
			setState(119);
			match(LPAREN);
			setState(121);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(120);
				parameterList();
				}
			}

			setState(123);
			match(RPAREN);
			setState(124);
			functionBody();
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
		public List<TerminalNode> IDENTIFIER() { return getTokens(JavaScriptParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(JavaScriptParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JavaScriptParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JavaScriptParser.COMMA, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JavaScriptParserVisitor ) return ((JavaScriptParserVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_parameterList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(126);
			match(IDENTIFIER);
			setState(131);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(127);
				match(COMMA);
				setState(128);
				match(IDENTIFIER);
				}
				}
				setState(133);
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
	public static class FunctionBodyContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(JavaScriptParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(JavaScriptParser.RBRACE, 0); }
		public List<FunctionBodyStatementContext> functionBodyStatement() {
			return getRuleContexts(FunctionBodyStatementContext.class);
		}
		public FunctionBodyStatementContext functionBodyStatement(int i) {
			return getRuleContext(FunctionBodyStatementContext.class,i);
		}
		public FunctionBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterFunctionBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitFunctionBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JavaScriptParserVisitor ) return ((JavaScriptParserVisitor<? extends T>)visitor).visitFunctionBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionBodyContext functionBody() throws RecognitionException {
		FunctionBodyContext _localctx = new FunctionBodyContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_functionBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			match(LBRACE);
			setState(138);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 175853753466882L) != 0) || ((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 385L) != 0)) {
				{
				{
				setState(135);
				functionBodyStatement();
				}
				}
				setState(140);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(141);
			match(RBRACE);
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
	public static class FunctionBodyStatementContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(JavaScriptParser.RETURN, 0); }
		public TerminalNode SEMI() { return getToken(JavaScriptParser.SEMI, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public FunctionBodyStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionBodyStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterFunctionBodyStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitFunctionBodyStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JavaScriptParserVisitor ) return ((JavaScriptParserVisitor<? extends T>)visitor).visitFunctionBodyStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionBodyStatementContext functionBodyStatement() throws RecognitionException {
		FunctionBodyStatementContext _localctx = new FunctionBodyStatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_functionBodyStatement);
		int _la;
		try {
			setState(152);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RETURN:
				enterOuterAlt(_localctx, 1);
				{
				setState(143);
				match(RETURN);
				setState(145);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 175853744947202L) != 0) || ((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 385L) != 0)) {
					{
					setState(144);
					expression(0);
					}
				}

				setState(147);
				match(SEMI);
				}
				break;
			case FUNCTION:
				enterOuterAlt(_localctx, 2);
				{
				setState(148);
				functionDeclaration();
				}
				break;
			case REGEX_LITERAL:
			case THIS:
			case TYPEOF:
			case TRUE:
			case FALSE:
			case NULL:
			case HEX_NUMBERS:
			case OCT_NUMBERS:
			case BINAR_NUMBERS:
			case FLOAT_NIMBERS:
			case DEC_NUMBERS:
			case STRING_LITERAL:
			case IDENTIFIER:
			case MINUS:
			case NOT:
			case LPAREN:
				enterOuterAlt(_localctx, 3);
				{
				setState(149);
				expression(0);
				setState(150);
				match(SEMI);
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
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(JavaScriptParser.EOF, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> SEMI() { return getTokens(JavaScriptParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(JavaScriptParser.SEMI, i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JavaScriptParserListener ) ((JavaScriptParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JavaScriptParserVisitor ) return ((JavaScriptParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(159);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 175853744947202L) != 0) || ((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 385L) != 0)) {
				{
				{
				setState(154);
				expression(0);
				setState(155);
				match(SEMI);
				}
				}
				setState(161);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(162);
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 0:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 20);
		case 1:
			return precpred(_ctx, 19);
		case 2:
			return precpred(_ctx, 18);
		case 3:
			return precpred(_ctx, 17);
		case 4:
			return precpred(_ctx, 16);
		case 5:
			return precpred(_ctx, 15);
		case 6:
			return precpred(_ctx, 14);
		case 7:
			return precpred(_ctx, 13);
		case 8:
			return precpred(_ctx, 12);
		case 9:
			return precpred(_ctx, 11);
		case 10:
			return precpred(_ctx, 10);
		case 11:
			return precpred(_ctx, 9);
		case 12:
			return precpred(_ctx, 8);
		case 13:
			return precpred(_ctx, 7);
		case 14:
			return precpred(_ctx, 6);
		case 15:
			return precpred(_ctx, 5);
		case 16:
			return precpred(_ctx, 4);
		case 17:
			return precpred(_ctx, 3);
		case 18:
			return precpred(_ctx, 2);
		case 19:
			return precpred(_ctx, 1);
		case 20:
			return precpred(_ctx, 27);
		case 21:
			return precpred(_ctx, 26);
		case 22:
			return precpred(_ctx, 25);
		case 23:
			return precpred(_ctx, 24);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001]\u00a5\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0003\u0000$\b\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0005"+
		"\u0000q\b\u0000\n\u0000\f\u0000t\t\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0003\u0001z\b\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002\u0082\b\u0002\n"+
		"\u0002\f\u0002\u0085\t\u0002\u0001\u0003\u0001\u0003\u0005\u0003\u0089"+
		"\b\u0003\n\u0003\f\u0003\u008c\t\u0003\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0003\u0004\u0092\b\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0003\u0004\u0099\b\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0005\u0005\u009e\b\u0005\n\u0005\f\u0005\u00a1\t\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0000\u0001\u0000\u0006\u0000\u0002\u0004"+
		"\u0006\b\n\u0000\u0002\u0001\u0000HJ\u0001\u0000EF\u00cc\u0000#\u0001"+
		"\u0000\u0000\u0000\u0002u\u0001\u0000\u0000\u0000\u0004~\u0001\u0000\u0000"+
		"\u0000\u0006\u0086\u0001\u0000\u0000\u0000\b\u0098\u0001\u0000\u0000\u0000"+
		"\n\u009f\u0001\u0000\u0000\u0000\f\r\u0006\u0000\uffff\uffff\u0000\r$"+
		"\u0005+\u0000\u0000\u000e$\u0005*\u0000\u0000\u000f$\u0005\'\u0000\u0000"+
		"\u0010$\u0005(\u0000\u0000\u0011$\u0005)\u0000\u0000\u0012$\u0005/\u0000"+
		"\u0000\u0013$\u0005\u001a\u0000\u0000\u0014$\u0005$\u0000\u0000\u0015"+
		"$\u0005%\u0000\u0000\u0016$\u0005&\u0000\u0000\u0017$\u0005,\u0000\u0000"+
		"\u0018$\u0005\u0001\u0000\u0000\u0019\u001a\u0005N\u0000\u0000\u001a\u001b"+
		"\u0003\u0000\u0000\u0000\u001b\u001c\u0005O\u0000\u0000\u001c$\u0001\u0000"+
		"\u0000\u0000\u001d\u001e\u0005M\u0000\u0000\u001e$\u0003\u0000\u0000\u0017"+
		"\u001f \u0005F\u0000\u0000 $\u0003\u0000\u0000\u0016!\"\u0005\u001d\u0000"+
		"\u0000\"$\u0003\u0000\u0000\u0015#\f\u0001\u0000\u0000\u0000#\u000e\u0001"+
		"\u0000\u0000\u0000#\u000f\u0001\u0000\u0000\u0000#\u0010\u0001\u0000\u0000"+
		"\u0000#\u0011\u0001\u0000\u0000\u0000#\u0012\u0001\u0000\u0000\u0000#"+
		"\u0013\u0001\u0000\u0000\u0000#\u0014\u0001\u0000\u0000\u0000#\u0015\u0001"+
		"\u0000\u0000\u0000#\u0016\u0001\u0000\u0000\u0000#\u0017\u0001\u0000\u0000"+
		"\u0000#\u0018\u0001\u0000\u0000\u0000#\u0019\u0001\u0000\u0000\u0000#"+
		"\u001d\u0001\u0000\u0000\u0000#\u001f\u0001\u0000\u0000\u0000#!\u0001"+
		"\u0000\u0000\u0000$r\u0001\u0000\u0000\u0000%&\n\u0014\u0000\u0000&\'"+
		"\u0005G\u0000\u0000\'q\u0003\u0000\u0000\u0014()\n\u0013\u0000\u0000)"+
		"*\u0007\u0000\u0000\u0000*q\u0003\u0000\u0000\u0014+,\n\u0012\u0000\u0000"+
		",-\u0007\u0001\u0000\u0000-q\u0003\u0000\u0000\u0013./\n\u0011\u0000\u0000"+
		"/0\u0005L\u0000\u00000q\u0003\u0000\u0000\u001212\n\u0010\u0000\u0000"+
		"23\u0005K\u0000\u00003q\u0003\u0000\u0000\u001145\n\u000f\u0000\u0000"+
		"56\u00057\u0000\u00006q\u0003\u0000\u0000\u001078\n\u000e\u0000\u0000"+
		"89\u00056\u0000\u00009q\u0003\u0000\u0000\u000f:;\n\r\u0000\u0000;<\u0005"+
		"4\u0000\u0000<q\u0003\u0000\u0000\u000e=>\n\f\u0000\u0000>?\u00055\u0000"+
		"\u0000?q\u0003\u0000\u0000\r@A\n\u000b\u0000\u0000AB\u00052\u0000\u0000"+
		"Bq\u0003\u0000\u0000\fCD\n\n\u0000\u0000DE\u00053\u0000\u0000Eq\u0003"+
		"\u0000\u0000\u000bFG\n\t\u0000\u0000GH\u00058\u0000\u0000Hq\u0003\u0000"+
		"\u0000\nIJ\n\b\u0000\u0000JK\u00059\u0000\u0000Kq\u0003\u0000\u0000\t"+
		"LM\n\u0007\u0000\u0000MN\u0005=\u0000\u0000NO\u0003\u0000\u0000\u0000"+
		"OP\u0005<\u0000\u0000PQ\u0003\u0000\u0000\u0007Qq\u0001\u0000\u0000\u0000"+
		"RS\n\u0006\u0000\u0000ST\u0005>\u0000\u0000Tq\u0003\u0000\u0000\u0006"+
		"UV\n\u0005\u0000\u0000VW\u0005?\u0000\u0000Wq\u0003\u0000\u0000\u0005"+
		"XY\n\u0004\u0000\u0000YZ\u0005@\u0000\u0000Zq\u0003\u0000\u0000\u0004"+
		"[\\\n\u0003\u0000\u0000\\]\u0005A\u0000\u0000]q\u0003\u0000\u0000\u0003"+
		"^_\n\u0002\u0000\u0000_`\u0005B\u0000\u0000`q\u0003\u0000\u0000\u0002"+
		"ab\n\u0001\u0000\u0000bc\u0005C\u0000\u0000cq\u0003\u0000\u0000\u0001"+
		"de\n\u001b\u0000\u0000ef\u0005V\u0000\u0000fq\u0005/\u0000\u0000gh\n\u001a"+
		"\u0000\u0000hi\u0005R\u0000\u0000ij\u0003\u0000\u0000\u0000jk\u0005S\u0000"+
		"\u0000kq\u0001\u0000\u0000\u0000lm\n\u0019\u0000\u0000mq\u0005:\u0000"+
		"\u0000no\n\u0018\u0000\u0000oq\u0005;\u0000\u0000p%\u0001\u0000\u0000"+
		"\u0000p(\u0001\u0000\u0000\u0000p+\u0001\u0000\u0000\u0000p.\u0001\u0000"+
		"\u0000\u0000p1\u0001\u0000\u0000\u0000p4\u0001\u0000\u0000\u0000p7\u0001"+
		"\u0000\u0000\u0000p:\u0001\u0000\u0000\u0000p=\u0001\u0000\u0000\u0000"+
		"p@\u0001\u0000\u0000\u0000pC\u0001\u0000\u0000\u0000pF\u0001\u0000\u0000"+
		"\u0000pI\u0001\u0000\u0000\u0000pL\u0001\u0000\u0000\u0000pR\u0001\u0000"+
		"\u0000\u0000pU\u0001\u0000\u0000\u0000pX\u0001\u0000\u0000\u0000p[\u0001"+
		"\u0000\u0000\u0000p^\u0001\u0000\u0000\u0000pa\u0001\u0000\u0000\u0000"+
		"pd\u0001\u0000\u0000\u0000pg\u0001\u0000\u0000\u0000pl\u0001\u0000\u0000"+
		"\u0000pn\u0001\u0000\u0000\u0000qt\u0001\u0000\u0000\u0000rp\u0001\u0000"+
		"\u0000\u0000rs\u0001\u0000\u0000\u0000s\u0001\u0001\u0000\u0000\u0000"+
		"tr\u0001\u0000\u0000\u0000uv\u0005\u0011\u0000\u0000vw\u0005/\u0000\u0000"+
		"wy\u0005N\u0000\u0000xz\u0003\u0004\u0002\u0000yx\u0001\u0000\u0000\u0000"+
		"yz\u0001\u0000\u0000\u0000z{\u0001\u0000\u0000\u0000{|\u0005O\u0000\u0000"+
		"|}\u0003\u0006\u0003\u0000}\u0003\u0001\u0000\u0000\u0000~\u0083\u0005"+
		"/\u0000\u0000\u007f\u0080\u0005U\u0000\u0000\u0080\u0082\u0005/\u0000"+
		"\u0000\u0081\u007f\u0001\u0000\u0000\u0000\u0082\u0085\u0001\u0000\u0000"+
		"\u0000\u0083\u0081\u0001\u0000\u0000\u0000\u0083\u0084\u0001\u0000\u0000"+
		"\u0000\u0084\u0005\u0001\u0000\u0000\u0000\u0085\u0083\u0001\u0000\u0000"+
		"\u0000\u0086\u008a\u0005P\u0000\u0000\u0087\u0089\u0003\b\u0004\u0000"+
		"\u0088\u0087\u0001\u0000\u0000\u0000\u0089\u008c\u0001\u0000\u0000\u0000"+
		"\u008a\u0088\u0001\u0000\u0000\u0000\u008a\u008b\u0001\u0000\u0000\u0000"+
		"\u008b\u008d\u0001\u0000\u0000\u0000\u008c\u008a\u0001\u0000\u0000\u0000"+
		"\u008d\u008e\u0005Q\u0000\u0000\u008e\u0007\u0001\u0000\u0000\u0000\u008f"+
		"\u0091\u0005\u0017\u0000\u0000\u0090\u0092\u0003\u0000\u0000\u0000\u0091"+
		"\u0090\u0001\u0000\u0000\u0000\u0091\u0092\u0001\u0000\u0000\u0000\u0092"+
		"\u0093\u0001\u0000\u0000\u0000\u0093\u0099\u0005T\u0000\u0000\u0094\u0099"+
		"\u0003\u0002\u0001\u0000\u0095\u0096\u0003\u0000\u0000\u0000\u0096\u0097"+
		"\u0005T\u0000\u0000\u0097\u0099\u0001\u0000\u0000\u0000\u0098\u008f\u0001"+
		"\u0000\u0000\u0000\u0098\u0094\u0001\u0000\u0000\u0000\u0098\u0095\u0001"+
		"\u0000\u0000\u0000\u0099\t\u0001\u0000\u0000\u0000\u009a\u009b\u0003\u0000"+
		"\u0000\u0000\u009b\u009c\u0005T\u0000\u0000\u009c\u009e\u0001\u0000\u0000"+
		"\u0000\u009d\u009a\u0001\u0000\u0000\u0000\u009e\u00a1\u0001\u0000\u0000"+
		"\u0000\u009f\u009d\u0001\u0000\u0000\u0000\u009f\u00a0\u0001\u0000\u0000"+
		"\u0000\u00a0\u00a2\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000\u0000"+
		"\u0000\u00a2\u00a3\u0005\u0000\u0000\u0001\u00a3\u000b\u0001\u0000\u0000"+
		"\u0000\t#pry\u0083\u008a\u0091\u0098\u009f";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}