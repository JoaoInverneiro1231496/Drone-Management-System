package shodrone.pluginManagement.domain.dslPlugin;// Generated from shodrone.core\\src\\main\\resources\\plugin\\dslPlugin\\FigureDSL.g4 by ANTLR 4.13.0

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.tree.ParseTreeListener;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.List;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class FigureDSLParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.0", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, COLOR=34, VERSION_NUMBER=35, IDENTIFIER=36, NUMBER=37, 
		NEWLINE=38, TAB=39, WS=40;
	public static final int
		RULE_start = 0, RULE_versionDecl = 1, RULE_statements = 2, RULE_statement = 3, 
		RULE_droneTypeDecl = 4, RULE_positionDecl = 5, RULE_velocityDecl = 6, 
		RULE_distanceDecl = 7, RULE_rectangleDecl = 8, RULE_generalShape = 9, 
		RULE_generalShapeType = 10, RULE_actions = 11, RULE_action = 12, RULE_block = 13, 
		RULE_command = 14, RULE_expr = 15, RULE_position = 16, RULE_vector3 = 17;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "versionDecl", "statements", "statement", "droneTypeDecl", "positionDecl", 
			"velocityDecl", "distanceDecl", "rectangleDecl", "generalShape", "generalShapeType", 
			"actions", "action", "block", "command", "expr", "position", "vector3"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DSL'", "'version'", "';'", "'DroneType'", "'Position'", "'='", 
			"'Velocity'", "'Distance'", "'Rectangle'", "'('", "','", "')'", "'Line'", 
			"'Circle'", "'Circumference'", "'before'", "'endbefore'", "'after'", 
			"'endafter'", "'group'", "'endgroup'", "'.'", "'lightsOn'", "'lightsOff'", 
			"'move'", "'movePos'", "'rotate'", "'pause'", "'*'", "'/'", "'+'", "'-'", 
			"'PI'", null, null, null, null, null, "'\\t'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, "COLOR", 
			"VERSION_NUMBER", "IDENTIFIER", "NUMBER", "NEWLINE", "TAB", "WS"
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
	public String getGrammarFileName() { return "FigureDSL.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public FigureDSLParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public VersionDeclContext versionDecl() {
			return getRuleContext(VersionDeclContext.class,0);
		}
		public StatementsContext statements() {
			return getRuleContext(StatementsContext.class,0);
		}
		public ActionsContext actions() {
			return getRuleContext(ActionsContext.class,0);
		}
		public TerminalNode EOF() { return getToken(FigureDSLParser.EOF, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(FigureDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(FigureDSLParser.NEWLINE, i);
		}
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitStart(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitStart(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(36);
			versionDecl();
			setState(38); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(37);
				match(NEWLINE);
				}
				}
				setState(40); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(42);
			statements();
			setState(43);
			actions();
			setState(44);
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
	public static class VersionDeclContext extends ParserRuleContext {
		public TerminalNode VERSION_NUMBER() { return getToken(FigureDSLParser.VERSION_NUMBER, 0); }
		public VersionDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterVersionDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitVersionDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitVersionDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VersionDeclContext versionDecl() throws RecognitionException {
		VersionDeclContext _localctx = new VersionDeclContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_versionDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(46);
			match(T__0);
			setState(47);
			match(T__1);
			setState(48);
			match(VERSION_NUMBER);
			setState(49);
			match(T__2);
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
	public static class StatementsContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public StatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterStatements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitStatements(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitStatements(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementsContext statements() throws RecognitionException {
		StatementsContext _localctx = new StatementsContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_statements);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(54);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 58288L) != 0)) {
				{
				{
				setState(51);
				statement();
				}
				}
				setState(56);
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
	public static class StatementContext extends ParserRuleContext {
		public DroneTypeDeclContext droneTypeDecl() {
			return getRuleContext(DroneTypeDeclContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(FigureDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(FigureDSLParser.NEWLINE, i);
		}
		public PositionDeclContext positionDecl() {
			return getRuleContext(PositionDeclContext.class,0);
		}
		public VelocityDeclContext velocityDecl() {
			return getRuleContext(VelocityDeclContext.class,0);
		}
		public DistanceDeclContext distanceDecl() {
			return getRuleContext(DistanceDeclContext.class,0);
		}
		public RectangleDeclContext rectangleDecl() {
			return getRuleContext(RectangleDeclContext.class,0);
		}
		public GeneralShapeContext generalShape() {
			return getRuleContext(GeneralShapeContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_statement);
		int _la;
		try {
			setState(93);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__3:
				enterOuterAlt(_localctx, 1);
				{
				setState(57);
				droneTypeDecl();
				setState(59); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(58);
					match(NEWLINE);
					}
					}
					setState(61); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				}
				break;
			case T__4:
				enterOuterAlt(_localctx, 2);
				{
				setState(63);
				positionDecl();
				setState(65); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(64);
					match(NEWLINE);
					}
					}
					setState(67); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				}
				break;
			case T__6:
				enterOuterAlt(_localctx, 3);
				{
				setState(69);
				velocityDecl();
				setState(71); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(70);
					match(NEWLINE);
					}
					}
					setState(73); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				}
				break;
			case T__7:
				enterOuterAlt(_localctx, 4);
				{
				setState(75);
				distanceDecl();
				setState(77); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(76);
					match(NEWLINE);
					}
					}
					setState(79); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				}
				break;
			case T__8:
				enterOuterAlt(_localctx, 5);
				{
				setState(81);
				rectangleDecl();
				setState(83); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(82);
					match(NEWLINE);
					}
					}
					setState(85); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				}
				break;
			case T__12:
			case T__13:
			case T__14:
				enterOuterAlt(_localctx, 6);
				{
				setState(87);
				generalShape();
				setState(89); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(88);
					match(NEWLINE);
					}
					}
					setState(91); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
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
	public static class DroneTypeDeclContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(FigureDSLParser.IDENTIFIER, 0); }
		public DroneTypeDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneTypeDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterDroneTypeDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitDroneTypeDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitDroneTypeDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneTypeDeclContext droneTypeDecl() throws RecognitionException {
		DroneTypeDeclContext _localctx = new DroneTypeDeclContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_droneTypeDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(95);
			match(T__3);
			setState(96);
			match(IDENTIFIER);
			setState(97);
			match(T__2);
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
	public static class PositionDeclContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(FigureDSLParser.IDENTIFIER, 0); }
		public Vector3Context vector3() {
			return getRuleContext(Vector3Context.class,0);
		}
		public PositionDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_positionDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterPositionDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitPositionDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitPositionDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PositionDeclContext positionDecl() throws RecognitionException {
		PositionDeclContext _localctx = new PositionDeclContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_positionDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(99);
			match(T__4);
			setState(100);
			match(IDENTIFIER);
			setState(101);
			match(T__5);
			setState(102);
			vector3();
			setState(103);
			match(T__2);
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
	public static class VelocityDeclContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(FigureDSLParser.IDENTIFIER, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public VelocityDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_velocityDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterVelocityDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitVelocityDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitVelocityDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VelocityDeclContext velocityDecl() throws RecognitionException {
		VelocityDeclContext _localctx = new VelocityDeclContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_velocityDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			match(T__6);
			setState(106);
			match(IDENTIFIER);
			setState(107);
			match(T__5);
			setState(108);
			expr(0);
			setState(109);
			match(T__2);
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
	public static class DistanceDeclContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(FigureDSLParser.IDENTIFIER, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public DistanceDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_distanceDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterDistanceDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitDistanceDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitDistanceDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DistanceDeclContext distanceDecl() throws RecognitionException {
		DistanceDeclContext _localctx = new DistanceDeclContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_distanceDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(111);
			match(T__7);
			setState(112);
			match(IDENTIFIER);
			setState(113);
			match(T__5);
			setState(114);
			expr(0);
			setState(115);
			match(T__2);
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
	public static class RectangleDeclContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(FigureDSLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(FigureDSLParser.IDENTIFIER, i);
		}
		public PositionContext position() {
			return getRuleContext(PositionContext.class,0);
		}
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public RectangleDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rectangleDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterRectangleDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitRectangleDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitRectangleDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RectangleDeclContext rectangleDecl() throws RecognitionException {
		RectangleDeclContext _localctx = new RectangleDeclContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_rectangleDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			match(T__8);
			setState(118);
			match(IDENTIFIER);
			setState(119);
			match(T__9);
			setState(120);
			position();
			setState(121);
			match(T__10);
			setState(122);
			expr(0);
			setState(123);
			match(T__10);
			setState(124);
			expr(0);
			setState(125);
			match(T__10);
			setState(126);
			match(IDENTIFIER);
			setState(127);
			match(T__11);
			setState(128);
			match(T__2);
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
	public static class GeneralShapeContext extends ParserRuleContext {
		public GeneralShapeTypeContext generalShapeType() {
			return getRuleContext(GeneralShapeTypeContext.class,0);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(FigureDSLParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(FigureDSLParser.IDENTIFIER, i);
		}
		public PositionContext position() {
			return getRuleContext(PositionContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public GeneralShapeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_generalShape; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterGeneralShape(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitGeneralShape(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitGeneralShape(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GeneralShapeContext generalShape() throws RecognitionException {
		GeneralShapeContext _localctx = new GeneralShapeContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_generalShape);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(130);
			generalShapeType();
			setState(131);
			match(IDENTIFIER);
			setState(132);
			match(T__9);
			setState(133);
			position();
			setState(134);
			match(T__10);
			setState(135);
			expr(0);
			setState(136);
			match(T__10);
			setState(137);
			match(IDENTIFIER);
			setState(138);
			match(T__11);
			setState(139);
			match(T__2);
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
	public static class GeneralShapeTypeContext extends ParserRuleContext {
		public GeneralShapeTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_generalShapeType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterGeneralShapeType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitGeneralShapeType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitGeneralShapeType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GeneralShapeTypeContext generalShapeType() throws RecognitionException {
		GeneralShapeTypeContext _localctx = new GeneralShapeTypeContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_generalShapeType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 57344L) != 0)) ) {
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
	public static class ActionsContext extends ParserRuleContext {
		public List<ActionContext> action() {
			return getRuleContexts(ActionContext.class);
		}
		public ActionContext action(int i) {
			return getRuleContext(ActionContext.class,i);
		}
		public ActionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterActions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitActions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitActions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActionsContext actions() throws RecognitionException {
		ActionsContext _localctx = new ActionsContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_actions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 618745102336L) != 0)) {
				{
				{
				setState(143);
				action();
				}
				}
				setState(148);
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
	public static class ActionContext extends ParserRuleContext {
		public CommandContext command() {
			return getRuleContext(CommandContext.class,0);
		}
		public TerminalNode TAB() { return getToken(FigureDSLParser.TAB, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(FigureDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(FigureDSLParser.NEWLINE, i);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_action; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActionContext action() throws RecognitionException {
		ActionContext _localctx = new ActionContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_action);
		int _la;
		try {
			setState(168);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(150);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TAB) {
					{
					setState(149);
					match(TAB);
					}
				}

				setState(152);
				command();
				setState(154); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(153);
					match(NEWLINE);
					}
					}
					setState(156); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(159);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TAB) {
					{
					setState(158);
					match(TAB);
					}
				}

				setState(161);
				block();
				setState(165);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(162);
					match(NEWLINE);
					}
					}
					setState(167);
					_errHandler.sync(this);
					_la = _input.LA(1);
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
	public static class BlockContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(FigureDSLParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(FigureDSLParser.NEWLINE, i);
		}
		public List<ActionContext> action() {
			return getRuleContexts(ActionContext.class);
		}
		public ActionContext action(int i) {
			return getRuleContext(ActionContext.class,i);
		}
		public List<TerminalNode> TAB() { return getTokens(FigureDSLParser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(FigureDSLParser.TAB, i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_block);
		int _la;
		try {
			int _alt;
			setState(213);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__15:
				enterOuterAlt(_localctx, 1);
				{
				setState(170);
				match(T__15);
				setState(172); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(171);
					match(NEWLINE);
					}
					}
					setState(174); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				setState(179);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 618745102336L) != 0)) {
					{
					{
					setState(176);
					action();
					}
					}
					setState(181);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(182);
				match(T__16);
				}
				break;
			case T__17:
				enterOuterAlt(_localctx, 2);
				{
				setState(183);
				match(T__17);
				setState(185); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(184);
					match(NEWLINE);
					}
					}
					setState(187); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				setState(192);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 618745102336L) != 0)) {
					{
					{
					setState(189);
					action();
					}
					}
					setState(194);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(195);
				match(T__18);
				}
				break;
			case T__19:
				enterOuterAlt(_localctx, 3);
				{
				setState(196);
				match(T__19);
				setState(198); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(197);
					match(NEWLINE);
					}
					}
					setState(200); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NEWLINE );
				setState(206);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
				while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(202);
						match(TAB);
						setState(203);
						action();
						}
						} 
					}
					setState(208);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
				}
				setState(210);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TAB) {
					{
					setState(209);
					match(TAB);
					}
				}

				setState(212);
				match(T__20);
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
	public static class CommandContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(FigureDSLParser.IDENTIFIER, 0); }
		public TerminalNode COLOR() { return getToken(FigureDSLParser.COLOR, 0); }
		public List<PositionContext> position() {
			return getRuleContexts(PositionContext.class);
		}
		public PositionContext position(int i) {
			return getRuleContext(PositionContext.class,i);
		}
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public CommandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_command; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterCommand(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitCommand(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitCommand(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommandContext command() throws RecognitionException {
		CommandContext _localctx = new CommandContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_command);
		try {
			setState(268);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(215);
				match(IDENTIFIER);
				setState(216);
				match(T__21);
				setState(217);
				match(T__22);
				setState(218);
				match(T__9);
				setState(219);
				match(COLOR);
				setState(220);
				match(T__11);
				setState(221);
				match(T__2);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(222);
				match(IDENTIFIER);
				setState(223);
				match(T__21);
				setState(224);
				match(T__23);
				setState(225);
				match(T__2);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(226);
				match(IDENTIFIER);
				setState(227);
				match(T__21);
				setState(228);
				match(T__24);
				setState(229);
				match(T__9);
				setState(230);
				position();
				setState(231);
				match(T__10);
				setState(232);
				expr(0);
				setState(233);
				match(T__10);
				setState(234);
				expr(0);
				setState(235);
				match(T__11);
				setState(236);
				match(T__2);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(238);
				match(IDENTIFIER);
				setState(239);
				match(T__21);
				setState(240);
				match(T__25);
				setState(241);
				match(T__9);
				setState(242);
				position();
				setState(243);
				match(T__10);
				setState(244);
				expr(0);
				setState(245);
				match(T__11);
				setState(246);
				match(T__2);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(248);
				match(IDENTIFIER);
				setState(249);
				match(T__21);
				setState(250);
				match(T__26);
				setState(251);
				match(T__9);
				setState(252);
				position();
				setState(253);
				match(T__10);
				setState(254);
				position();
				setState(255);
				match(T__10);
				setState(256);
				expr(0);
				setState(257);
				match(T__10);
				setState(258);
				expr(0);
				setState(259);
				match(T__11);
				setState(260);
				match(T__2);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(262);
				match(T__27);
				setState(263);
				match(T__9);
				setState(264);
				expr(0);
				setState(265);
				match(T__11);
				setState(266);
				match(T__2);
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
	public static class ExprContext extends ParserRuleContext {
		public Token op;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode NUMBER() { return getToken(FigureDSLParser.NUMBER, 0); }
		public TerminalNode IDENTIFIER() { return getToken(FigureDSLParser.IDENTIFIER, 0); }
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		return expr(0);
	}

	private ExprContext expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprContext _localctx = new ExprContext(_ctx, _parentState);
		ExprContext _prevctx = _localctx;
		int _startState = 30;
		enterRecursionRule(_localctx, 30, RULE_expr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(280);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__31:
				{
				setState(271);
				match(T__31);
				setState(272);
				expr(5);
				}
				break;
			case NUMBER:
				{
				setState(273);
				match(NUMBER);
				}
				break;
			case IDENTIFIER:
				{
				setState(274);
				match(IDENTIFIER);
				}
				break;
			case T__32:
				{
				setState(275);
				match(T__32);
				}
				break;
			case T__9:
				{
				setState(276);
				match(T__9);
				setState(277);
				expr(0);
				setState(278);
				match(T__11);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(290);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,26,_ctx);
			while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(288);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
					case 1:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(282);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(283);
						((ExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__28 || _la==T__29) ) {
							((ExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(284);
						expr(8);
						}
						break;
					case 2:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(285);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(286);
						((ExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__30 || _la==T__31) ) {
							((ExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(287);
						expr(7);
						}
						break;
					}
					} 
				}
				setState(292);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,26,_ctx);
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
	public static class PositionContext extends ParserRuleContext {
		public Vector3Context vector3() {
			return getRuleContext(Vector3Context.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(FigureDSLParser.IDENTIFIER, 0); }
		public PositionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_position; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterPosition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitPosition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitPosition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PositionContext position() throws RecognitionException {
		PositionContext _localctx = new PositionContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_position);
		try {
			setState(295);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__9:
				enterOuterAlt(_localctx, 1);
				{
				setState(293);
				vector3();
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(294);
				match(IDENTIFIER);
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
	public static class Vector3Context extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public Vector3Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vector3; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).enterVector3(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FigureDSLListener) ((FigureDSLListener)listener).exitVector3(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FigureDSLVisitor) return ((FigureDSLVisitor<? extends T>)visitor).visitVector3(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Vector3Context vector3() throws RecognitionException {
		Vector3Context _localctx = new Vector3Context(_ctx, getState());
		enterRule(_localctx, 34, RULE_vector3);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(297);
			match(T__9);
			setState(298);
			expr(0);
			setState(299);
			match(T__10);
			setState(300);
			expr(0);
			setState(301);
			match(T__10);
			setState(302);
			expr(0);
			setState(303);
			match(T__11);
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
		case 15:
			return expr_sempred((ExprContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expr_sempred(ExprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 7);
		case 1:
			return precpred(_ctx, 6);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001(\u0132\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001\u0000\u0001\u0000"+
		"\u0004\u0000\'\b\u0000\u000b\u0000\f\u0000(\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0005\u00025\b\u0002\n\u0002\f\u00028\t\u0002\u0001"+
		"\u0003\u0001\u0003\u0004\u0003<\b\u0003\u000b\u0003\f\u0003=\u0001\u0003"+
		"\u0001\u0003\u0004\u0003B\b\u0003\u000b\u0003\f\u0003C\u0001\u0003\u0001"+
		"\u0003\u0004\u0003H\b\u0003\u000b\u0003\f\u0003I\u0001\u0003\u0001\u0003"+
		"\u0004\u0003N\b\u0003\u000b\u0003\f\u0003O\u0001\u0003\u0001\u0003\u0004"+
		"\u0003T\b\u0003\u000b\u0003\f\u0003U\u0001\u0003\u0001\u0003\u0004\u0003"+
		"Z\b\u0003\u000b\u0003\f\u0003[\u0003\u0003^\b\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0005\u000b\u0091\b\u000b\n\u000b"+
		"\f\u000b\u0094\t\u000b\u0001\f\u0003\f\u0097\b\f\u0001\f\u0001\f\u0004"+
		"\f\u009b\b\f\u000b\f\f\f\u009c\u0001\f\u0003\f\u00a0\b\f\u0001\f\u0001"+
		"\f\u0005\f\u00a4\b\f\n\f\f\f\u00a7\t\f\u0003\f\u00a9\b\f\u0001\r\u0001"+
		"\r\u0004\r\u00ad\b\r\u000b\r\f\r\u00ae\u0001\r\u0005\r\u00b2\b\r\n\r\f"+
		"\r\u00b5\t\r\u0001\r\u0001\r\u0001\r\u0004\r\u00ba\b\r\u000b\r\f\r\u00bb"+
		"\u0001\r\u0005\r\u00bf\b\r\n\r\f\r\u00c2\t\r\u0001\r\u0001\r\u0001\r\u0004"+
		"\r\u00c7\b\r\u000b\r\f\r\u00c8\u0001\r\u0001\r\u0005\r\u00cd\b\r\n\r\f"+
		"\r\u00d0\t\r\u0001\r\u0003\r\u00d3\b\r\u0001\r\u0003\r\u00d6\b\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u010d"+
		"\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u0119"+
		"\b\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0005\u000f\u0121\b\u000f\n\u000f\f\u000f\u0124\t\u000f\u0001\u0010"+
		"\u0001\u0010\u0003\u0010\u0128\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0000\u0001\u001e\u0012\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012"+
		"\u0014\u0016\u0018\u001a\u001c\u001e \"\u0000\u0003\u0001\u0000\r\u000f"+
		"\u0001\u0000\u001d\u001e\u0001\u0000\u001f \u0147\u0000$\u0001\u0000\u0000"+
		"\u0000\u0002.\u0001\u0000\u0000\u0000\u00046\u0001\u0000\u0000\u0000\u0006"+
		"]\u0001\u0000\u0000\u0000\b_\u0001\u0000\u0000\u0000\nc\u0001\u0000\u0000"+
		"\u0000\fi\u0001\u0000\u0000\u0000\u000eo\u0001\u0000\u0000\u0000\u0010"+
		"u\u0001\u0000\u0000\u0000\u0012\u0082\u0001\u0000\u0000\u0000\u0014\u008d"+
		"\u0001\u0000\u0000\u0000\u0016\u0092\u0001\u0000\u0000\u0000\u0018\u00a8"+
		"\u0001\u0000\u0000\u0000\u001a\u00d5\u0001\u0000\u0000\u0000\u001c\u010c"+
		"\u0001\u0000\u0000\u0000\u001e\u0118\u0001\u0000\u0000\u0000 \u0127\u0001"+
		"\u0000\u0000\u0000\"\u0129\u0001\u0000\u0000\u0000$&\u0003\u0002\u0001"+
		"\u0000%\'\u0005&\u0000\u0000&%\u0001\u0000\u0000\u0000\'(\u0001\u0000"+
		"\u0000\u0000(&\u0001\u0000\u0000\u0000()\u0001\u0000\u0000\u0000)*\u0001"+
		"\u0000\u0000\u0000*+\u0003\u0004\u0002\u0000+,\u0003\u0016\u000b\u0000"+
		",-\u0005\u0000\u0000\u0001-\u0001\u0001\u0000\u0000\u0000./\u0005\u0001"+
		"\u0000\u0000/0\u0005\u0002\u0000\u000001\u0005#\u0000\u000012\u0005\u0003"+
		"\u0000\u00002\u0003\u0001\u0000\u0000\u000035\u0003\u0006\u0003\u0000"+
		"43\u0001\u0000\u0000\u000058\u0001\u0000\u0000\u000064\u0001\u0000\u0000"+
		"\u000067\u0001\u0000\u0000\u00007\u0005\u0001\u0000\u0000\u000086\u0001"+
		"\u0000\u0000\u00009;\u0003\b\u0004\u0000:<\u0005&\u0000\u0000;:\u0001"+
		"\u0000\u0000\u0000<=\u0001\u0000\u0000\u0000=;\u0001\u0000\u0000\u0000"+
		"=>\u0001\u0000\u0000\u0000>^\u0001\u0000\u0000\u0000?A\u0003\n\u0005\u0000"+
		"@B\u0005&\u0000\u0000A@\u0001\u0000\u0000\u0000BC\u0001\u0000\u0000\u0000"+
		"CA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000D^\u0001\u0000\u0000"+
		"\u0000EG\u0003\f\u0006\u0000FH\u0005&\u0000\u0000GF\u0001\u0000\u0000"+
		"\u0000HI\u0001\u0000\u0000\u0000IG\u0001\u0000\u0000\u0000IJ\u0001\u0000"+
		"\u0000\u0000J^\u0001\u0000\u0000\u0000KM\u0003\u000e\u0007\u0000LN\u0005"+
		"&\u0000\u0000ML\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000OM\u0001"+
		"\u0000\u0000\u0000OP\u0001\u0000\u0000\u0000P^\u0001\u0000\u0000\u0000"+
		"QS\u0003\u0010\b\u0000RT\u0005&\u0000\u0000SR\u0001\u0000\u0000\u0000"+
		"TU\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000UV\u0001\u0000\u0000"+
		"\u0000V^\u0001\u0000\u0000\u0000WY\u0003\u0012\t\u0000XZ\u0005&\u0000"+
		"\u0000YX\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000\u0000[Y\u0001\u0000"+
		"\u0000\u0000[\\\u0001\u0000\u0000\u0000\\^\u0001\u0000\u0000\u0000]9\u0001"+
		"\u0000\u0000\u0000]?\u0001\u0000\u0000\u0000]E\u0001\u0000\u0000\u0000"+
		"]K\u0001\u0000\u0000\u0000]Q\u0001\u0000\u0000\u0000]W\u0001\u0000\u0000"+
		"\u0000^\u0007\u0001\u0000\u0000\u0000_`\u0005\u0004\u0000\u0000`a\u0005"+
		"$\u0000\u0000ab\u0005\u0003\u0000\u0000b\t\u0001\u0000\u0000\u0000cd\u0005"+
		"\u0005\u0000\u0000de\u0005$\u0000\u0000ef\u0005\u0006\u0000\u0000fg\u0003"+
		"\"\u0011\u0000gh\u0005\u0003\u0000\u0000h\u000b\u0001\u0000\u0000\u0000"+
		"ij\u0005\u0007\u0000\u0000jk\u0005$\u0000\u0000kl\u0005\u0006\u0000\u0000"+
		"lm\u0003\u001e\u000f\u0000mn\u0005\u0003\u0000\u0000n\r\u0001\u0000\u0000"+
		"\u0000op\u0005\b\u0000\u0000pq\u0005$\u0000\u0000qr\u0005\u0006\u0000"+
		"\u0000rs\u0003\u001e\u000f\u0000st\u0005\u0003\u0000\u0000t\u000f\u0001"+
		"\u0000\u0000\u0000uv\u0005\t\u0000\u0000vw\u0005$\u0000\u0000wx\u0005"+
		"\n\u0000\u0000xy\u0003 \u0010\u0000yz\u0005\u000b\u0000\u0000z{\u0003"+
		"\u001e\u000f\u0000{|\u0005\u000b\u0000\u0000|}\u0003\u001e\u000f\u0000"+
		"}~\u0005\u000b\u0000\u0000~\u007f\u0005$\u0000\u0000\u007f\u0080\u0005"+
		"\f\u0000\u0000\u0080\u0081\u0005\u0003\u0000\u0000\u0081\u0011\u0001\u0000"+
		"\u0000\u0000\u0082\u0083\u0003\u0014\n\u0000\u0083\u0084\u0005$\u0000"+
		"\u0000\u0084\u0085\u0005\n\u0000\u0000\u0085\u0086\u0003 \u0010\u0000"+
		"\u0086\u0087\u0005\u000b\u0000\u0000\u0087\u0088\u0003\u001e\u000f\u0000"+
		"\u0088\u0089\u0005\u000b\u0000\u0000\u0089\u008a\u0005$\u0000\u0000\u008a"+
		"\u008b\u0005\f\u0000\u0000\u008b\u008c\u0005\u0003\u0000\u0000\u008c\u0013"+
		"\u0001\u0000\u0000\u0000\u008d\u008e\u0007\u0000\u0000\u0000\u008e\u0015"+
		"\u0001\u0000\u0000\u0000\u008f\u0091\u0003\u0018\f\u0000\u0090\u008f\u0001"+
		"\u0000\u0000\u0000\u0091\u0094\u0001\u0000\u0000\u0000\u0092\u0090\u0001"+
		"\u0000\u0000\u0000\u0092\u0093\u0001\u0000\u0000\u0000\u0093\u0017\u0001"+
		"\u0000\u0000\u0000\u0094\u0092\u0001\u0000\u0000\u0000\u0095\u0097\u0005"+
		"\'\u0000\u0000\u0096\u0095\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000"+
		"\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098\u009a\u0003\u001c"+
		"\u000e\u0000\u0099\u009b\u0005&\u0000\u0000\u009a\u0099\u0001\u0000\u0000"+
		"\u0000\u009b\u009c\u0001\u0000\u0000\u0000\u009c\u009a\u0001\u0000\u0000"+
		"\u0000\u009c\u009d\u0001\u0000\u0000\u0000\u009d\u00a9\u0001\u0000\u0000"+
		"\u0000\u009e\u00a0\u0005\'\u0000\u0000\u009f\u009e\u0001\u0000\u0000\u0000"+
		"\u009f\u00a0\u0001\u0000\u0000\u0000\u00a0\u00a1\u0001\u0000\u0000\u0000"+
		"\u00a1\u00a5\u0003\u001a\r\u0000\u00a2\u00a4\u0005&\u0000\u0000\u00a3"+
		"\u00a2\u0001\u0000\u0000\u0000\u00a4\u00a7\u0001\u0000\u0000\u0000\u00a5"+
		"\u00a3\u0001\u0000\u0000\u0000\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6"+
		"\u00a9\u0001\u0000\u0000\u0000\u00a7\u00a5\u0001\u0000\u0000\u0000\u00a8"+
		"\u0096\u0001\u0000\u0000\u0000\u00a8\u009f\u0001\u0000\u0000\u0000\u00a9"+
		"\u0019\u0001\u0000\u0000\u0000\u00aa\u00ac\u0005\u0010\u0000\u0000\u00ab"+
		"\u00ad\u0005&\u0000\u0000\u00ac\u00ab\u0001\u0000\u0000\u0000\u00ad\u00ae"+
		"\u0001\u0000\u0000\u0000\u00ae\u00ac\u0001\u0000\u0000\u0000\u00ae\u00af"+
		"\u0001\u0000\u0000\u0000\u00af\u00b3\u0001\u0000\u0000\u0000\u00b0\u00b2"+
		"\u0003\u0018\f\u0000\u00b1\u00b0\u0001\u0000\u0000\u0000\u00b2\u00b5\u0001"+
		"\u0000\u0000\u0000\u00b3\u00b1\u0001\u0000\u0000\u0000\u00b3\u00b4\u0001"+
		"\u0000\u0000\u0000\u00b4\u00b6\u0001\u0000\u0000\u0000\u00b5\u00b3\u0001"+
		"\u0000\u0000\u0000\u00b6\u00d6\u0005\u0011\u0000\u0000\u00b7\u00b9\u0005"+
		"\u0012\u0000\u0000\u00b8\u00ba\u0005&\u0000\u0000\u00b9\u00b8\u0001\u0000"+
		"\u0000\u0000\u00ba\u00bb\u0001\u0000\u0000\u0000\u00bb\u00b9\u0001\u0000"+
		"\u0000\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00c0\u0001\u0000"+
		"\u0000\u0000\u00bd\u00bf\u0003\u0018\f\u0000\u00be\u00bd\u0001\u0000\u0000"+
		"\u0000\u00bf\u00c2\u0001\u0000\u0000\u0000\u00c0\u00be\u0001\u0000\u0000"+
		"\u0000\u00c0\u00c1\u0001\u0000\u0000\u0000\u00c1\u00c3\u0001\u0000\u0000"+
		"\u0000\u00c2\u00c0\u0001\u0000\u0000\u0000\u00c3\u00d6\u0005\u0013\u0000"+
		"\u0000\u00c4\u00c6\u0005\u0014\u0000\u0000\u00c5\u00c7\u0005&\u0000\u0000"+
		"\u00c6\u00c5\u0001\u0000\u0000\u0000\u00c7\u00c8\u0001\u0000\u0000\u0000"+
		"\u00c8\u00c6\u0001\u0000\u0000\u0000\u00c8\u00c9\u0001\u0000\u0000\u0000"+
		"\u00c9\u00ce\u0001\u0000\u0000\u0000\u00ca\u00cb\u0005\'\u0000\u0000\u00cb"+
		"\u00cd\u0003\u0018\f\u0000\u00cc\u00ca\u0001\u0000\u0000\u0000\u00cd\u00d0"+
		"\u0001\u0000\u0000\u0000\u00ce\u00cc\u0001\u0000\u0000\u0000\u00ce\u00cf"+
		"\u0001\u0000\u0000\u0000\u00cf\u00d2\u0001\u0000\u0000\u0000\u00d0\u00ce"+
		"\u0001\u0000\u0000\u0000\u00d1\u00d3\u0005\'\u0000\u0000\u00d2\u00d1\u0001"+
		"\u0000\u0000\u0000\u00d2\u00d3\u0001\u0000\u0000\u0000\u00d3\u00d4\u0001"+
		"\u0000\u0000\u0000\u00d4\u00d6\u0005\u0015\u0000\u0000\u00d5\u00aa\u0001"+
		"\u0000\u0000\u0000\u00d5\u00b7\u0001\u0000\u0000\u0000\u00d5\u00c4\u0001"+
		"\u0000\u0000\u0000\u00d6\u001b\u0001\u0000\u0000\u0000\u00d7\u00d8\u0005"+
		"$\u0000\u0000\u00d8\u00d9\u0005\u0016\u0000\u0000\u00d9\u00da\u0005\u0017"+
		"\u0000\u0000\u00da\u00db\u0005\n\u0000\u0000\u00db\u00dc\u0005\"\u0000"+
		"\u0000\u00dc\u00dd\u0005\f\u0000\u0000\u00dd\u010d\u0005\u0003\u0000\u0000"+
		"\u00de\u00df\u0005$\u0000\u0000\u00df\u00e0\u0005\u0016\u0000\u0000\u00e0"+
		"\u00e1\u0005\u0018\u0000\u0000\u00e1\u010d\u0005\u0003\u0000\u0000\u00e2"+
		"\u00e3\u0005$\u0000\u0000\u00e3\u00e4\u0005\u0016\u0000\u0000\u00e4\u00e5"+
		"\u0005\u0019\u0000\u0000\u00e5\u00e6\u0005\n\u0000\u0000\u00e6\u00e7\u0003"+
		" \u0010\u0000\u00e7\u00e8\u0005\u000b\u0000\u0000\u00e8\u00e9\u0003\u001e"+
		"\u000f\u0000\u00e9\u00ea\u0005\u000b\u0000\u0000\u00ea\u00eb\u0003\u001e"+
		"\u000f\u0000\u00eb\u00ec\u0005\f\u0000\u0000\u00ec\u00ed\u0005\u0003\u0000"+
		"\u0000\u00ed\u010d\u0001\u0000\u0000\u0000\u00ee\u00ef\u0005$\u0000\u0000"+
		"\u00ef\u00f0\u0005\u0016\u0000\u0000\u00f0\u00f1\u0005\u001a\u0000\u0000"+
		"\u00f1\u00f2\u0005\n\u0000\u0000\u00f2\u00f3\u0003 \u0010\u0000\u00f3"+
		"\u00f4\u0005\u000b\u0000\u0000\u00f4\u00f5\u0003\u001e\u000f\u0000\u00f5"+
		"\u00f6\u0005\f\u0000\u0000\u00f6\u00f7\u0005\u0003\u0000\u0000\u00f7\u010d"+
		"\u0001\u0000\u0000\u0000\u00f8\u00f9\u0005$\u0000\u0000\u00f9\u00fa\u0005"+
		"\u0016\u0000\u0000\u00fa\u00fb\u0005\u001b\u0000\u0000\u00fb\u00fc\u0005"+
		"\n\u0000\u0000\u00fc\u00fd\u0003 \u0010\u0000\u00fd\u00fe\u0005\u000b"+
		"\u0000\u0000\u00fe\u00ff\u0003 \u0010\u0000\u00ff\u0100\u0005\u000b\u0000"+
		"\u0000\u0100\u0101\u0003\u001e\u000f\u0000\u0101\u0102\u0005\u000b\u0000"+
		"\u0000\u0102\u0103\u0003\u001e\u000f\u0000\u0103\u0104\u0005\f\u0000\u0000"+
		"\u0104\u0105\u0005\u0003\u0000\u0000\u0105\u010d\u0001\u0000\u0000\u0000"+
		"\u0106\u0107\u0005\u001c\u0000\u0000\u0107\u0108\u0005\n\u0000\u0000\u0108"+
		"\u0109\u0003\u001e\u000f\u0000\u0109\u010a\u0005\f\u0000\u0000\u010a\u010b"+
		"\u0005\u0003\u0000\u0000\u010b\u010d\u0001\u0000\u0000\u0000\u010c\u00d7"+
		"\u0001\u0000\u0000\u0000\u010c\u00de\u0001\u0000\u0000\u0000\u010c\u00e2"+
		"\u0001\u0000\u0000\u0000\u010c\u00ee\u0001\u0000\u0000\u0000\u010c\u00f8"+
		"\u0001\u0000\u0000\u0000\u010c\u0106\u0001\u0000\u0000\u0000\u010d\u001d"+
		"\u0001\u0000\u0000\u0000\u010e\u010f\u0006\u000f\uffff\uffff\u0000\u010f"+
		"\u0110\u0005 \u0000\u0000\u0110\u0119\u0003\u001e\u000f\u0005\u0111\u0119"+
		"\u0005%\u0000\u0000\u0112\u0119\u0005$\u0000\u0000\u0113\u0119\u0005!"+
		"\u0000\u0000\u0114\u0115\u0005\n\u0000\u0000\u0115\u0116\u0003\u001e\u000f"+
		"\u0000\u0116\u0117\u0005\f\u0000\u0000\u0117\u0119\u0001\u0000\u0000\u0000"+
		"\u0118\u010e\u0001\u0000\u0000\u0000\u0118\u0111\u0001\u0000\u0000\u0000"+
		"\u0118\u0112\u0001\u0000\u0000\u0000\u0118\u0113\u0001\u0000\u0000\u0000"+
		"\u0118\u0114\u0001\u0000\u0000\u0000\u0119\u0122\u0001\u0000\u0000\u0000"+
		"\u011a\u011b\n\u0007\u0000\u0000\u011b\u011c\u0007\u0001\u0000\u0000\u011c"+
		"\u0121\u0003\u001e\u000f\b\u011d\u011e\n\u0006\u0000\u0000\u011e\u011f"+
		"\u0007\u0002\u0000\u0000\u011f\u0121\u0003\u001e\u000f\u0007\u0120\u011a"+
		"\u0001\u0000\u0000\u0000\u0120\u011d\u0001\u0000\u0000\u0000\u0121\u0124"+
		"\u0001\u0000\u0000\u0000\u0122\u0120\u0001\u0000\u0000\u0000\u0122\u0123"+
		"\u0001\u0000\u0000\u0000\u0123\u001f\u0001\u0000\u0000\u0000\u0124\u0122"+
		"\u0001\u0000\u0000\u0000\u0125\u0128\u0003\"\u0011\u0000\u0126\u0128\u0005"+
		"$\u0000\u0000\u0127\u0125\u0001\u0000\u0000\u0000\u0127\u0126\u0001\u0000"+
		"\u0000\u0000\u0128!\u0001\u0000\u0000\u0000\u0129\u012a\u0005\n\u0000"+
		"\u0000\u012a\u012b\u0003\u001e\u000f\u0000\u012b\u012c\u0005\u000b\u0000"+
		"\u0000\u012c\u012d\u0003\u001e\u000f\u0000\u012d\u012e\u0005\u000b\u0000"+
		"\u0000\u012e\u012f\u0003\u001e\u000f\u0000\u012f\u0130\u0005\f\u0000\u0000"+
		"\u0130#\u0001\u0000\u0000\u0000\u001c(6=CIOU[]\u0092\u0096\u009c\u009f"+
		"\u00a5\u00a8\u00ae\u00b3\u00bb\u00c0\u00c8\u00ce\u00d2\u00d5\u010c\u0118"+
		"\u0120\u0122\u0127";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}