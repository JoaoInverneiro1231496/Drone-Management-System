// Generated from F:/Ambiente Trabalho/LAPR4/Projeto/sem4pi-2024-2025-sem4pi_2024_2025_g37/antlr4/ProposalTemplate.g4 by ANTLR 4.13.2
package shodrone.templateManagement.antrl;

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

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ProposalTemplateParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		GREETINGS=1, CUSTOMER_REPRESENTATIVE_NAME=2, COMPANY_NAME=3, ADDRESS=4, 
		VAT_NUMBER=5, REFERENCE=6, PROPOSAL_NUMBER_DATE=7, SHOW_PROPOSAL=8, INTRO=9, 
		BODY=10, LINK=11, VIDEO_TEXT=12, ENSURE=13, INSURANCE_AMOUNT=14, SHOW_DETAILS=15, 
		ENDING=16, DISPOSAL=17, REGARDS=18, CRM_MANAGER_NAME=19, CRM_MANAGER=20, 
		PAGE_BREAK=21, ATTACHMENT=22, SHOW_PROPOSAL_NUMBER=23, LOCATION=24, GPS_COORDINATES=25, 
		DATE=26, EVENT_DATE=27, TIME=28, EVENT_TIME=29, DURATION=30, DURATION_VALUE=31, 
		TIME_UNIT=32, DRONE_LIST=33, DRONE_MODEL=34, DASH=35, DRONE_QUANTITY=36, 
		UNIT=37, ELLIPSIS=38, FIGURE_LIST=39, FIGURE_POSITION=40, FIGURE_NAME=41, 
		NEWLINE=42, WS=43;
	public static final int
		RULE_template = 0, RULE_header = 1, RULE_body = 2, RULE_attachment = 3, 
		RULE_greetings = 4, RULE_companyInfo = 5, RULE_introHeader = 6, RULE_proposal = 7, 
		RULE_introBody = 8, RULE_ensurance = 9, RULE_ending = 10, RULE_managerName = 11, 
		RULE_pageBreak = 12, RULE_introAttachment = 13, RULE_lists = 14;
	private static String[] makeRuleNames() {
		return new String[] {
			"template", "header", "body", "attachment", "greetings", "companyInfo", 
			"introHeader", "proposal", "introBody", "ensurance", "ending", "managerName", 
			"pageBreak", "introAttachment", "lists"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, "'[Customer Representative Name]'", null, "'[Address with postal code and country]'", 
			"'[VAT Number]'", null, "'[proposal number] / [date]'", null, null, null, 
			null, null, null, null, null, null, null, null, "'[CRM Manager Name]'", 
			"'CRM Manager'", "'[page break]'", null, "'[show proposal number]'", 
			null, "'[GPS coordinates of the location]'", null, "'[date of the event]'", 
			null, "'[time of the event]'", null, "'[duration]'", null, null, "'[model]'", 
			"' \\u2013 '", "'[quantity]'", null, "'...'", null, "'[position in show]'", 
			"'[figure name]'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "GREETINGS", "CUSTOMER_REPRESENTATIVE_NAME", "COMPANY_NAME", "ADDRESS", 
			"VAT_NUMBER", "REFERENCE", "PROPOSAL_NUMBER_DATE", "SHOW_PROPOSAL", "INTRO", 
			"BODY", "LINK", "VIDEO_TEXT", "ENSURE", "INSURANCE_AMOUNT", "SHOW_DETAILS", 
			"ENDING", "DISPOSAL", "REGARDS", "CRM_MANAGER_NAME", "CRM_MANAGER", "PAGE_BREAK", 
			"ATTACHMENT", "SHOW_PROPOSAL_NUMBER", "LOCATION", "GPS_COORDINATES", 
			"DATE", "EVENT_DATE", "TIME", "EVENT_TIME", "DURATION", "DURATION_VALUE", 
			"TIME_UNIT", "DRONE_LIST", "DRONE_MODEL", "DASH", "DRONE_QUANTITY", "UNIT", 
			"ELLIPSIS", "FIGURE_LIST", "FIGURE_POSITION", "FIGURE_NAME", "NEWLINE", 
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
	public String getGrammarFileName() { return "ProposalTemplate.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ProposalTemplateParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContext extends ParserRuleContext {
		public HeaderContext header() {
			return getRuleContext(HeaderContext.class,0);
		}
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public AttachmentContext attachment() {
			return getRuleContext(AttachmentContext.class,0);
		}
		public TerminalNode EOF() { return getToken(ProposalTemplateParser.EOF, 0); }
		public TemplateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_template; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitTemplate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContext template() throws RecognitionException {
		TemplateContext _localctx = new TemplateContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_template);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(30);
			header();
			setState(31);
			body();
			setState(32);
			attachment();
			setState(33);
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
	public static class HeaderContext extends ParserRuleContext {
		public GreetingsContext greetings() {
			return getRuleContext(GreetingsContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public CompanyInfoContext companyInfo() {
			return getRuleContext(CompanyInfoContext.class,0);
		}
		public IntroHeaderContext introHeader() {
			return getRuleContext(IntroHeaderContext.class,0);
		}
		public ProposalContext proposal() {
			return getRuleContext(ProposalContext.class,0);
		}
		public HeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_header; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HeaderContext header() throws RecognitionException {
		HeaderContext _localctx = new HeaderContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_header);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(35);
			greetings();
			setState(36);
			match(NEWLINE);
			setState(37);
			companyInfo();
			setState(39); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(38);
				match(NEWLINE);
				}
				}
				setState(41); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(43);
			introHeader();
			setState(44);
			match(NEWLINE);
			setState(45);
			proposal();
			setState(47); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(46);
				match(NEWLINE);
				}
				}
				setState(49); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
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
	public static class BodyContext extends ParserRuleContext {
		public IntroBodyContext introBody() {
			return getRuleContext(IntroBodyContext.class,0);
		}
		public EnsuranceContext ensurance() {
			return getRuleContext(EnsuranceContext.class,0);
		}
		public EndingContext ending() {
			return getRuleContext(EndingContext.class,0);
		}
		public ManagerNameContext managerName() {
			return getRuleContext(ManagerNameContext.class,0);
		}
		public PageBreakContext pageBreak() {
			return getRuleContext(PageBreakContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public BodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BodyContext body() throws RecognitionException {
		BodyContext _localctx = new BodyContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_body);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(51);
			introBody();
			setState(53); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(52);
				match(NEWLINE);
				}
				}
				setState(55); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(57);
			ensurance();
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
			setState(63);
			ending();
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
			setState(69);
			managerName();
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
			setState(75);
			pageBreak();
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
	public static class AttachmentContext extends ParserRuleContext {
		public IntroAttachmentContext introAttachment() {
			return getRuleContext(IntroAttachmentContext.class,0);
		}
		public ListsContext lists() {
			return getRuleContext(ListsContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public AttachmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attachment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterAttachment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitAttachment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitAttachment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttachmentContext attachment() throws RecognitionException {
		AttachmentContext _localctx = new AttachmentContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_attachment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			introAttachment();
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
			setState(87);
			lists();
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
	public static class GreetingsContext extends ParserRuleContext {
		public TerminalNode GREETINGS() { return getToken(ProposalTemplateParser.GREETINGS, 0); }
		public GreetingsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_greetings; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterGreetings(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitGreetings(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitGreetings(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GreetingsContext greetings() throws RecognitionException {
		GreetingsContext _localctx = new GreetingsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_greetings);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(89);
			match(GREETINGS);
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
	public static class CompanyInfoContext extends ParserRuleContext {
		public TerminalNode COMPANY_NAME() { return getToken(ProposalTemplateParser.COMPANY_NAME, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode ADDRESS() { return getToken(ProposalTemplateParser.ADDRESS, 0); }
		public TerminalNode VAT_NUMBER() { return getToken(ProposalTemplateParser.VAT_NUMBER, 0); }
		public TerminalNode CUSTOMER_REPRESENTATIVE_NAME() { return getToken(ProposalTemplateParser.CUSTOMER_REPRESENTATIVE_NAME, 0); }
		public CompanyInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterCompanyInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitCompanyInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitCompanyInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyInfoContext companyInfo() throws RecognitionException {
		CompanyInfoContext _localctx = new CompanyInfoContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_companyInfo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CUSTOMER_REPRESENTATIVE_NAME) {
				{
				setState(91);
				match(CUSTOMER_REPRESENTATIVE_NAME);
				}
			}

			setState(95);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NEWLINE) {
				{
				setState(94);
				match(NEWLINE);
				}
			}

			setState(97);
			match(COMPANY_NAME);
			setState(98);
			match(NEWLINE);
			setState(99);
			match(ADDRESS);
			setState(100);
			match(NEWLINE);
			setState(101);
			match(VAT_NUMBER);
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
	public static class IntroHeaderContext extends ParserRuleContext {
		public TerminalNode REFERENCE() { return getToken(ProposalTemplateParser.REFERENCE, 0); }
		public TerminalNode PROPOSAL_NUMBER_DATE() { return getToken(ProposalTemplateParser.PROPOSAL_NUMBER_DATE, 0); }
		public IntroHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_introHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterIntroHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitIntroHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitIntroHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntroHeaderContext introHeader() throws RecognitionException {
		IntroHeaderContext _localctx = new IntroHeaderContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_introHeader);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(103);
			match(REFERENCE);
			setState(104);
			match(PROPOSAL_NUMBER_DATE);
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
	public static class ProposalContext extends ParserRuleContext {
		public TerminalNode SHOW_PROPOSAL() { return getToken(ProposalTemplateParser.SHOW_PROPOSAL, 0); }
		public ProposalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proposal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterProposal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitProposal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitProposal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProposalContext proposal() throws RecognitionException {
		ProposalContext _localctx = new ProposalContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_proposal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			match(SHOW_PROPOSAL);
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
	public static class IntroBodyContext extends ParserRuleContext {
		public TerminalNode INTRO() { return getToken(ProposalTemplateParser.INTRO, 0); }
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
		public TerminalNode BODY() { return getToken(ProposalTemplateParser.BODY, 0); }
		public TerminalNode LINK() { return getToken(ProposalTemplateParser.LINK, 0); }
		public TerminalNode VIDEO_TEXT() { return getToken(ProposalTemplateParser.VIDEO_TEXT, 0); }
		public TerminalNode COMPANY_NAME() { return getToken(ProposalTemplateParser.COMPANY_NAME, 0); }
		public IntroBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_introBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterIntroBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitIntroBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitIntroBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntroBodyContext introBody() throws RecognitionException {
		IntroBodyContext _localctx = new IntroBodyContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_introBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(109);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMPANY_NAME) {
				{
				setState(108);
				match(COMPANY_NAME);
				}
			}

			setState(111);
			match(INTRO);
			setState(112);
			match(NEWLINE);
			setState(113);
			match(BODY);
			setState(114);
			match(LINK);
			setState(115);
			match(VIDEO_TEXT);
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
	public static class EnsuranceContext extends ParserRuleContext {
		public TerminalNode ENSURE() { return getToken(ProposalTemplateParser.ENSURE, 0); }
		public TerminalNode INSURANCE_AMOUNT() { return getToken(ProposalTemplateParser.INSURANCE_AMOUNT, 0); }
		public TerminalNode SHOW_DETAILS() { return getToken(ProposalTemplateParser.SHOW_DETAILS, 0); }
		public EnsuranceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ensurance; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterEnsurance(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitEnsurance(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitEnsurance(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnsuranceContext ensurance() throws RecognitionException {
		EnsuranceContext _localctx = new EnsuranceContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_ensurance);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			match(ENSURE);
			setState(118);
			match(INSURANCE_AMOUNT);
			setState(119);
			match(SHOW_DETAILS);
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
	public static class EndingContext extends ParserRuleContext {
		public TerminalNode ENDING() { return getToken(ProposalTemplateParser.ENDING, 0); }
		public TerminalNode REGARDS() { return getToken(ProposalTemplateParser.REGARDS, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode DISPOSAL() { return getToken(ProposalTemplateParser.DISPOSAL, 0); }
		public EndingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ending; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterEnding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitEnding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitEnding(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndingContext ending() throws RecognitionException {
		EndingContext _localctx = new EndingContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_ending);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(121);
			match(ENDING);
			setState(123); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(122);
					match(NEWLINE);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(125); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			} while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER );
			setState(128);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DISPOSAL) {
				{
				setState(127);
				match(DISPOSAL);
				}
			}

			setState(131); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(130);
				match(NEWLINE);
				}
				}
				setState(133); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(135);
			match(REGARDS);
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
	public static class ManagerNameContext extends ParserRuleContext {
		public TerminalNode CRM_MANAGER_NAME() { return getToken(ProposalTemplateParser.CRM_MANAGER_NAME, 0); }
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
		public TerminalNode CRM_MANAGER() { return getToken(ProposalTemplateParser.CRM_MANAGER, 0); }
		public ManagerNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_managerName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterManagerName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitManagerName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitManagerName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ManagerNameContext managerName() throws RecognitionException {
		ManagerNameContext _localctx = new ManagerNameContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_managerName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(137);
			match(CRM_MANAGER_NAME);
			setState(138);
			match(NEWLINE);
			setState(139);
			match(CRM_MANAGER);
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
	public static class PageBreakContext extends ParserRuleContext {
		public TerminalNode PAGE_BREAK() { return getToken(ProposalTemplateParser.PAGE_BREAK, 0); }
		public PageBreakContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pageBreak; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterPageBreak(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitPageBreak(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitPageBreak(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PageBreakContext pageBreak() throws RecognitionException {
		PageBreakContext _localctx = new PageBreakContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_pageBreak);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			match(PAGE_BREAK);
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
	public static class IntroAttachmentContext extends ParserRuleContext {
		public TerminalNode ATTACHMENT() { return getToken(ProposalTemplateParser.ATTACHMENT, 0); }
		public TerminalNode SHOW_PROPOSAL_NUMBER() { return getToken(ProposalTemplateParser.SHOW_PROPOSAL_NUMBER, 0); }
		public TerminalNode LOCATION() { return getToken(ProposalTemplateParser.LOCATION, 0); }
		public TerminalNode GPS_COORDINATES() { return getToken(ProposalTemplateParser.GPS_COORDINATES, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode DATE() { return getToken(ProposalTemplateParser.DATE, 0); }
		public TerminalNode EVENT_DATE() { return getToken(ProposalTemplateParser.EVENT_DATE, 0); }
		public TerminalNode TIME() { return getToken(ProposalTemplateParser.TIME, 0); }
		public TerminalNode EVENT_TIME() { return getToken(ProposalTemplateParser.EVENT_TIME, 0); }
		public TerminalNode DURATION() { return getToken(ProposalTemplateParser.DURATION, 0); }
		public TerminalNode DURATION_VALUE() { return getToken(ProposalTemplateParser.DURATION_VALUE, 0); }
		public TerminalNode TIME_UNIT() { return getToken(ProposalTemplateParser.TIME_UNIT, 0); }
		public IntroAttachmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_introAttachment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterIntroAttachment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitIntroAttachment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitIntroAttachment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntroAttachmentContext introAttachment() throws RecognitionException {
		IntroAttachmentContext _localctx = new IntroAttachmentContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_introAttachment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(143);
			match(ATTACHMENT);
			setState(144);
			match(SHOW_PROPOSAL_NUMBER);
			setState(146); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(145);
				match(NEWLINE);
				}
				}
				setState(148); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(150);
			match(LOCATION);
			setState(151);
			match(GPS_COORDINATES);
			setState(152);
			match(NEWLINE);
			setState(153);
			match(DATE);
			setState(154);
			match(EVENT_DATE);
			setState(155);
			match(NEWLINE);
			setState(156);
			match(TIME);
			setState(157);
			match(EVENT_TIME);
			setState(158);
			match(NEWLINE);
			setState(159);
			match(DURATION);
			setState(160);
			match(DURATION_VALUE);
			setState(161);
			match(TIME_UNIT);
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
	public static class ListsContext extends ParserRuleContext {
		public TerminalNode DRONE_LIST() { return getToken(ProposalTemplateParser.DRONE_LIST, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode DRONE_MODEL() { return getToken(ProposalTemplateParser.DRONE_MODEL, 0); }
		public List<TerminalNode> DASH() { return getTokens(ProposalTemplateParser.DASH); }
		public TerminalNode DASH(int i) {
			return getToken(ProposalTemplateParser.DASH, i);
		}
		public TerminalNode DRONE_QUANTITY() { return getToken(ProposalTemplateParser.DRONE_QUANTITY, 0); }
		public TerminalNode UNIT() { return getToken(ProposalTemplateParser.UNIT, 0); }
		public List<TerminalNode> ELLIPSIS() { return getTokens(ProposalTemplateParser.ELLIPSIS); }
		public TerminalNode ELLIPSIS(int i) {
			return getToken(ProposalTemplateParser.ELLIPSIS, i);
		}
		public TerminalNode FIGURE_LIST() { return getToken(ProposalTemplateParser.FIGURE_LIST, 0); }
		public TerminalNode FIGURE_POSITION() { return getToken(ProposalTemplateParser.FIGURE_POSITION, 0); }
		public TerminalNode FIGURE_NAME() { return getToken(ProposalTemplateParser.FIGURE_NAME, 0); }
		public ListsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lists; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterLists(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitLists(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitLists(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListsContext lists() throws RecognitionException {
		ListsContext _localctx = new ListsContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_lists);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(163);
			match(DRONE_LIST);
			setState(164);
			match(NEWLINE);
			setState(165);
			match(DRONE_MODEL);
			setState(166);
			match(DASH);
			setState(167);
			match(DRONE_QUANTITY);
			setState(168);
			match(UNIT);
			setState(169);
			match(NEWLINE);
			setState(170);
			match(ELLIPSIS);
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
			setState(176);
			match(FIGURE_LIST);
			setState(177);
			match(NEWLINE);
			setState(178);
			match(FIGURE_POSITION);
			setState(179);
			match(DASH);
			setState(180);
			match(FIGURE_NAME);
			setState(181);
			match(NEWLINE);
			setState(182);
			match(ELLIPSIS);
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

	public static final String _serializedATN =
		"\u0004\u0001+\u00b9\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0004\u0001(\b\u0001\u000b\u0001\f\u0001)\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0004\u00010\b\u0001\u000b\u0001\f\u0001"+
		"1\u0001\u0002\u0001\u0002\u0004\u00026\b\u0002\u000b\u0002\f\u00027\u0001"+
		"\u0002\u0001\u0002\u0004\u0002<\b\u0002\u000b\u0002\f\u0002=\u0001\u0002"+
		"\u0001\u0002\u0004\u0002B\b\u0002\u000b\u0002\f\u0002C\u0001\u0002\u0001"+
		"\u0002\u0004\u0002H\b\u0002\u000b\u0002\f\u0002I\u0001\u0002\u0001\u0002"+
		"\u0004\u0002N\b\u0002\u000b\u0002\f\u0002O\u0001\u0003\u0001\u0003\u0004"+
		"\u0003T\b\u0003\u000b\u0003\f\u0003U\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0003\u0005]\b\u0005\u0001\u0005\u0003\u0005"+
		"`\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0003\bn\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0004\n|\b\n\u000b\n"+
		"\f\n}\u0001\n\u0003\n\u0081\b\n\u0001\n\u0004\n\u0084\b\n\u000b\n\f\n"+
		"\u0085\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0004\r\u0093\b\r\u000b\r\f\r"+
		"\u0094\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0004\u000e\u00ad\b\u000e\u000b\u000e\f\u000e\u00ae\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0000\u0000\u000f\u0000\u0002\u0004\u0006\b\n"+
		"\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u0000\u0000\u00b9\u0000"+
		"\u001e\u0001\u0000\u0000\u0000\u0002#\u0001\u0000\u0000\u0000\u00043\u0001"+
		"\u0000\u0000\u0000\u0006Q\u0001\u0000\u0000\u0000\bY\u0001\u0000\u0000"+
		"\u0000\n\\\u0001\u0000\u0000\u0000\fg\u0001\u0000\u0000\u0000\u000ej\u0001"+
		"\u0000\u0000\u0000\u0010m\u0001\u0000\u0000\u0000\u0012u\u0001\u0000\u0000"+
		"\u0000\u0014y\u0001\u0000\u0000\u0000\u0016\u0089\u0001\u0000\u0000\u0000"+
		"\u0018\u008d\u0001\u0000\u0000\u0000\u001a\u008f\u0001\u0000\u0000\u0000"+
		"\u001c\u00a3\u0001\u0000\u0000\u0000\u001e\u001f\u0003\u0002\u0001\u0000"+
		"\u001f \u0003\u0004\u0002\u0000 !\u0003\u0006\u0003\u0000!\"\u0005\u0000"+
		"\u0000\u0001\"\u0001\u0001\u0000\u0000\u0000#$\u0003\b\u0004\u0000$%\u0005"+
		"*\u0000\u0000%\'\u0003\n\u0005\u0000&(\u0005*\u0000\u0000\'&\u0001\u0000"+
		"\u0000\u0000()\u0001\u0000\u0000\u0000)\'\u0001\u0000\u0000\u0000)*\u0001"+
		"\u0000\u0000\u0000*+\u0001\u0000\u0000\u0000+,\u0003\f\u0006\u0000,-\u0005"+
		"*\u0000\u0000-/\u0003\u000e\u0007\u0000.0\u0005*\u0000\u0000/.\u0001\u0000"+
		"\u0000\u000001\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000012\u0001"+
		"\u0000\u0000\u00002\u0003\u0001\u0000\u0000\u000035\u0003\u0010\b\u0000"+
		"46\u0005*\u0000\u000054\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u0000"+
		"75\u0001\u0000\u0000\u000078\u0001\u0000\u0000\u000089\u0001\u0000\u0000"+
		"\u00009;\u0003\u0012\t\u0000:<\u0005*\u0000\u0000;:\u0001\u0000\u0000"+
		"\u0000<=\u0001\u0000\u0000\u0000=;\u0001\u0000\u0000\u0000=>\u0001\u0000"+
		"\u0000\u0000>?\u0001\u0000\u0000\u0000?A\u0003\u0014\n\u0000@B\u0005*"+
		"\u0000\u0000A@\u0001\u0000\u0000\u0000BC\u0001\u0000\u0000\u0000CA\u0001"+
		"\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000"+
		"EG\u0003\u0016\u000b\u0000FH\u0005*\u0000\u0000GF\u0001\u0000\u0000\u0000"+
		"HI\u0001\u0000\u0000\u0000IG\u0001\u0000\u0000\u0000IJ\u0001\u0000\u0000"+
		"\u0000JK\u0001\u0000\u0000\u0000KM\u0003\u0018\f\u0000LN\u0005*\u0000"+
		"\u0000ML\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000OM\u0001\u0000"+
		"\u0000\u0000OP\u0001\u0000\u0000\u0000P\u0005\u0001\u0000\u0000\u0000"+
		"QS\u0003\u001a\r\u0000RT\u0005*\u0000\u0000SR\u0001\u0000\u0000\u0000"+
		"TU\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000UV\u0001\u0000\u0000"+
		"\u0000VW\u0001\u0000\u0000\u0000WX\u0003\u001c\u000e\u0000X\u0007\u0001"+
		"\u0000\u0000\u0000YZ\u0005\u0001\u0000\u0000Z\t\u0001\u0000\u0000\u0000"+
		"[]\u0005\u0002\u0000\u0000\\[\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000"+
		"\u0000]_\u0001\u0000\u0000\u0000^`\u0005*\u0000\u0000_^\u0001\u0000\u0000"+
		"\u0000_`\u0001\u0000\u0000\u0000`a\u0001\u0000\u0000\u0000ab\u0005\u0003"+
		"\u0000\u0000bc\u0005*\u0000\u0000cd\u0005\u0004\u0000\u0000de\u0005*\u0000"+
		"\u0000ef\u0005\u0005\u0000\u0000f\u000b\u0001\u0000\u0000\u0000gh\u0005"+
		"\u0006\u0000\u0000hi\u0005\u0007\u0000\u0000i\r\u0001\u0000\u0000\u0000"+
		"jk\u0005\b\u0000\u0000k\u000f\u0001\u0000\u0000\u0000ln\u0005\u0003\u0000"+
		"\u0000ml\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000\u0000no\u0001\u0000"+
		"\u0000\u0000op\u0005\t\u0000\u0000pq\u0005*\u0000\u0000qr\u0005\n\u0000"+
		"\u0000rs\u0005\u000b\u0000\u0000st\u0005\f\u0000\u0000t\u0011\u0001\u0000"+
		"\u0000\u0000uv\u0005\r\u0000\u0000vw\u0005\u000e\u0000\u0000wx\u0005\u000f"+
		"\u0000\u0000x\u0013\u0001\u0000\u0000\u0000y{\u0005\u0010\u0000\u0000"+
		"z|\u0005*\u0000\u0000{z\u0001\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000"+
		"}{\u0001\u0000\u0000\u0000}~\u0001\u0000\u0000\u0000~\u0080\u0001\u0000"+
		"\u0000\u0000\u007f\u0081\u0005\u0011\u0000\u0000\u0080\u007f\u0001\u0000"+
		"\u0000\u0000\u0080\u0081\u0001\u0000\u0000\u0000\u0081\u0083\u0001\u0000"+
		"\u0000\u0000\u0082\u0084\u0005*\u0000\u0000\u0083\u0082\u0001\u0000\u0000"+
		"\u0000\u0084\u0085\u0001\u0000\u0000\u0000\u0085\u0083\u0001\u0000\u0000"+
		"\u0000\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0087\u0001\u0000\u0000"+
		"\u0000\u0087\u0088\u0005\u0012\u0000\u0000\u0088\u0015\u0001\u0000\u0000"+
		"\u0000\u0089\u008a\u0005\u0013\u0000\u0000\u008a\u008b\u0005*\u0000\u0000"+
		"\u008b\u008c\u0005\u0014\u0000\u0000\u008c\u0017\u0001\u0000\u0000\u0000"+
		"\u008d\u008e\u0005\u0015\u0000\u0000\u008e\u0019\u0001\u0000\u0000\u0000"+
		"\u008f\u0090\u0005\u0016\u0000\u0000\u0090\u0092\u0005\u0017\u0000\u0000"+
		"\u0091\u0093\u0005*\u0000\u0000\u0092\u0091\u0001\u0000\u0000\u0000\u0093"+
		"\u0094\u0001\u0000\u0000\u0000\u0094\u0092\u0001\u0000\u0000\u0000\u0094"+
		"\u0095\u0001\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000\u0000\u0096"+
		"\u0097\u0005\u0018\u0000\u0000\u0097\u0098\u0005\u0019\u0000\u0000\u0098"+
		"\u0099\u0005*\u0000\u0000\u0099\u009a\u0005\u001a\u0000\u0000\u009a\u009b"+
		"\u0005\u001b\u0000\u0000\u009b\u009c\u0005*\u0000\u0000\u009c\u009d\u0005"+
		"\u001c\u0000\u0000\u009d\u009e\u0005\u001d\u0000\u0000\u009e\u009f\u0005"+
		"*\u0000\u0000\u009f\u00a0\u0005\u001e\u0000\u0000\u00a0\u00a1\u0005\u001f"+
		"\u0000\u0000\u00a1\u00a2\u0005 \u0000\u0000\u00a2\u001b\u0001\u0000\u0000"+
		"\u0000\u00a3\u00a4\u0005!\u0000\u0000\u00a4\u00a5\u0005*\u0000\u0000\u00a5"+
		"\u00a6\u0005\"\u0000\u0000\u00a6\u00a7\u0005#\u0000\u0000\u00a7\u00a8"+
		"\u0005$\u0000\u0000\u00a8\u00a9\u0005%\u0000\u0000\u00a9\u00aa\u0005*"+
		"\u0000\u0000\u00aa\u00ac\u0005&\u0000\u0000\u00ab\u00ad\u0005*\u0000\u0000"+
		"\u00ac\u00ab\u0001\u0000\u0000\u0000\u00ad\u00ae\u0001\u0000\u0000\u0000"+
		"\u00ae\u00ac\u0001\u0000\u0000\u0000\u00ae\u00af\u0001\u0000\u0000\u0000"+
		"\u00af\u00b0\u0001\u0000\u0000\u0000\u00b0\u00b1\u0005\'\u0000\u0000\u00b1"+
		"\u00b2\u0005*\u0000\u0000\u00b2\u00b3\u0005(\u0000\u0000\u00b3\u00b4\u0005"+
		"#\u0000\u0000\u00b4\u00b5\u0005)\u0000\u0000\u00b5\u00b6\u0005*\u0000"+
		"\u0000\u00b6\u00b7\u0005&\u0000\u0000\u00b7\u001d\u0001\u0000\u0000\u0000"+
		"\u0010)17=CIOU\\_m}\u0080\u0085\u0094\u00ae";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}