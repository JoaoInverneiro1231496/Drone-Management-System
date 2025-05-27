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
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, T__33=34, T__34=35, T__35=36, T__36=37, T__37=38, 
		T__38=39, T__39=40, T__40=41, T__41=42, T__42=43, T__43=44, DRONEUNITS=45, 
		DASH=46, COORDINATES=47, URL=48, NAME=49, LETTER=50, DIGIT=51, ENSURANCEPRICE=52, 
		DURATION=53, STREET=54, CITY=55, REFINFO=56, PROPOSALNUMBER=57, COMPANYCODE=58, 
		DATE=59, TIME=60, WS=61, NEWLINE=62;
	public static final int
		RULE_template = 0, RULE_header = 1, RULE_body = 2, RULE_attachment = 3, 
		RULE_greetings = 4, RULE_companyInfo = 5, RULE_companyName = 6, RULE_companyAddress = 7, 
		RULE_companyCode = 8, RULE_introHeader = 9, RULE_proposal = 10, RULE_introBody = 11, 
		RULE_ensurance = 12, RULE_ending = 13, RULE_managerName = 14, RULE_pageBreak = 15, 
		RULE_introAttachment = 16, RULE_lists = 17;
	private static String[] makeRuleNames() {
		return new String[] {
			"template", "header", "body", "attachment", "greetings", "companyInfo", 
			"companyName", "companyAddress", "companyCode", "introHeader", "proposal", 
			"introBody", "ensurance", "ending", "managerName", "pageBreak", "introAttachment", 
			"lists"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'Exmos. Senhores'", "'Dear,'", "'Dear Sirs,'", "'Refer\\u00EAncia '", 
			"'Reference '", "'Proposta de Show'", "'Show Proposal'", "'A Shodrone tem o prazer de submeter \\u00E0 V/ aprecia\\u00E7\\u00E3o uma proposta para execu\\u00E7\\u00E3o de um show a\\u00E9reo com drones, conforme descri\\u00E7\\u00E3o abaixo. '", 
			"'Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.'", 
			"'Example Name is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.'", 
			"'A Shodrone \\u00E9 uma empresa que d\\u00E1 prioridade \\u00E0 seguran\\u00E7a, pelo que usa a mais avan\\u00E7ada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows s\\u00E3o pr\\u00E9via e cuidadosamente testados/simulados com a tecnologia AI-Test\\u00A9 antes de serem apresentados ao cliente. No link '", 
			"'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test\\u00A9 technology before being presented to the client. In the link '", 
			"' encontra-se um v\\u00EDdeo com a simula\\u00E7\\u00E3o do show proposto.'", 
			"' there is a video with a simulation of the proposed show.'", "'Com a aplica\\u00E7\\u00E3o do AI-Test\\u00A9, um exclusivo da Shodrone, temos a confian\\u00E7a de oferecer um seguro de responsabilidade civil no valor de '", 
			"'With the application of AI-Test\\u00A9, a Shodrone exclusive, we are confident in offering liability insurance in the amount of '", 
			"' para o show. Os dados detalhados do show s\\u00E3o apresentados em anexo.'", 
			"' for the show. Detailed show data is presented in the attachment.'", 
			"'Estando certos que seremos alvo da V/ prefer\\u00EAncia.'", "'Being certain that we will be the target of your preference.'", 
			"'Looking forward to hearing from you soon.'", "'Subscrevemo-nos ao dispor.'", 
			"'We subscribe at your disposal.'", "'Melhores cumprimentos,'", "'Best regards,'", 
			"'CRM Manager'", "'[page break]'", "'Anexo '", "'Attachment '", "' Detalhes do Show '", 
			"' Show Details '", "'Local de realiza\\u00E7\\u00E3o \\u2013 '", "'Location \\u2013 '", 
			"'Data \\u2013 '", "'Date \\u2013 '", "'Hora '", "'Time '", "' '", "'Dura\\u00E7\\u00E3o '", 
			"'Duration '", "'#Lista de drones utilizados'", "'#List of used drones'", 
			"'#Lista de figuras'", "'#List of figures'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, "DRONEUNITS", "DASH", 
			"COORDINATES", "URL", "NAME", "LETTER", "DIGIT", "ENSURANCEPRICE", "DURATION", 
			"STREET", "CITY", "REFINFO", "PROPOSALNUMBER", "COMPANYCODE", "DATE", 
			"TIME", "WS", "NEWLINE"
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
			setState(36);
			header();
			setState(37);
			body();
			setState(38);
			attachment();
			setState(39);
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
		public CompanyInfoContext companyInfo() {
			return getRuleContext(CompanyInfoContext.class,0);
		}
		public IntroHeaderContext introHeader() {
			return getRuleContext(IntroHeaderContext.class,0);
		}
		public ProposalContext proposal() {
			return getRuleContext(ProposalContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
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
			setState(41);
			greetings();
			setState(42);
			companyInfo();
			setState(44); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(43);
				match(NEWLINE);
				}
				}
				setState(46); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(48);
			introHeader();
			setState(49);
			proposal();
			setState(51); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(50);
				match(NEWLINE);
				}
				}
				setState(53); 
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
			setState(55);
			introBody();
			setState(57); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(56);
				match(NEWLINE);
				}
				}
				setState(59); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(61);
			ensurance();
			setState(63); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(62);
				match(NEWLINE);
				}
				}
				setState(65); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(67);
			ending();
			setState(69); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(68);
				match(NEWLINE);
				}
				}
				setState(71); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(73);
			managerName();
			setState(75); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(74);
				match(NEWLINE);
				}
				}
				setState(77); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(79);
			pageBreak();
			setState(81); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(80);
				match(NEWLINE);
				}
				}
				setState(83); 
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
			setState(85);
			introAttachment();
			setState(87); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(86);
				match(NEWLINE);
				}
				}
				setState(89); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(91);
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
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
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
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(94);
			match(NEWLINE);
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
		public CompanyNameContext companyName() {
			return getRuleContext(CompanyNameContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public CompanyAddressContext companyAddress() {
			return getRuleContext(CompanyAddressContext.class,0);
		}
		public CompanyCodeContext companyCode() {
			return getRuleContext(CompanyCodeContext.class,0);
		}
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
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(96);
			companyName();
			setState(97);
			match(NEWLINE);
			setState(98);
			companyAddress();
			setState(99);
			match(NEWLINE);
			setState(100);
			companyCode();
			setState(101);
			match(NEWLINE);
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
	public static class CompanyNameContext extends ParserRuleContext {
		public List<TerminalNode> NAME() { return getTokens(ProposalTemplateParser.NAME); }
		public TerminalNode NAME(int i) {
			return getToken(ProposalTemplateParser.NAME, i);
		}
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
		public CompanyNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterCompanyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitCompanyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitCompanyName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyNameContext companyName() throws RecognitionException {
		CompanyNameContext _localctx = new CompanyNameContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_companyName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(104); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(103);
				match(NAME);
				}
				}
				setState(106); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NAME );
			setState(114);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(108);
				match(NEWLINE);
				setState(110); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(109);
					match(NAME);
					}
					}
					setState(112); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NAME );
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
	public static class CompanyAddressContext extends ParserRuleContext {
		public TerminalNode STREET() { return getToken(ProposalTemplateParser.STREET, 0); }
		public CompanyAddressContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyAddress; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterCompanyAddress(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitCompanyAddress(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitCompanyAddress(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyAddressContext companyAddress() throws RecognitionException {
		CompanyAddressContext _localctx = new CompanyAddressContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_companyAddress);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(116);
			match(STREET);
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
	public static class CompanyCodeContext extends ParserRuleContext {
		public TerminalNode COMPANYCODE() { return getToken(ProposalTemplateParser.COMPANYCODE, 0); }
		public CompanyCodeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyCode; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).enterCompanyCode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalTemplateListener) ((ProposalTemplateListener)listener).exitCompanyCode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalTemplateVisitor) return ((ProposalTemplateVisitor<? extends T>)visitor).visitCompanyCode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyCodeContext companyCode() throws RecognitionException {
		CompanyCodeContext _localctx = new CompanyCodeContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_companyCode);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(118);
			match(COMPANYCODE);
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
		public TerminalNode REFINFO() { return getToken(ProposalTemplateParser.REFINFO, 0); }
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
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
		enterRule(_localctx, 18, RULE_introHeader);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			_la = _input.LA(1);
			if ( !(_la==T__3 || _la==T__4) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(121);
			match(REFINFO);
			setState(122);
			match(NEWLINE);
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
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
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
		enterRule(_localctx, 20, RULE_proposal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			_la = _input.LA(1);
			if ( !(_la==T__5 || _la==T__6) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(125);
			match(NEWLINE);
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
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
		public TerminalNode URL() { return getToken(ProposalTemplateParser.URL, 0); }
		public List<TerminalNode> NAME() { return getTokens(ProposalTemplateParser.NAME); }
		public TerminalNode NAME(int i) {
			return getToken(ProposalTemplateParser.NAME, i);
		}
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
		enterRule(_localctx, 22, RULE_introBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(132);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME) {
				{
				setState(128); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(127);
					match(NAME);
					}
					}
					setState(130); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NAME );
				}
			}

			setState(134);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1792L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(135);
			match(NEWLINE);
			setState(136);
			_la = _input.LA(1);
			if ( !(_la==T__10 || _la==T__11) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(137);
			match(URL);
			setState(138);
			_la = _input.LA(1);
			if ( !(_la==T__12 || _la==T__13) ) {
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
	public static class EnsuranceContext extends ParserRuleContext {
		public TerminalNode ENSURANCEPRICE() { return getToken(ProposalTemplateParser.ENSURANCEPRICE, 0); }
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
		enterRule(_localctx, 24, RULE_ensurance);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			_la = _input.LA(1);
			if ( !(_la==T__14 || _la==T__15) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(141);
			match(ENSURANCEPRICE);
			setState(142);
			_la = _input.LA(1);
			if ( !(_la==T__16 || _la==T__17) ) {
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
	public static class EndingContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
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
		enterRule(_localctx, 26, RULE_ending);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3670016L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(146); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(145);
					match(NEWLINE);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(148); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			} while ( _alt!=2 && _alt!= ATN.INVALID_ALT_NUMBER );
			setState(151);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__21 || _la==T__22) {
				{
				setState(150);
				_la = _input.LA(1);
				if ( !(_la==T__21 || _la==T__22) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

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
			setState(158);
			_la = _input.LA(1);
			if ( !(_la==T__23 || _la==T__24) ) {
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
	public static class ManagerNameContext extends ParserRuleContext {
		public TerminalNode NAME() { return getToken(ProposalTemplateParser.NAME, 0); }
		public TerminalNode NEWLINE() { return getToken(ProposalTemplateParser.NEWLINE, 0); }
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
		enterRule(_localctx, 28, RULE_managerName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(160);
			match(NAME);
			setState(161);
			match(NEWLINE);
			setState(162);
			match(T__25);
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
		enterRule(_localctx, 30, RULE_pageBreak);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(164);
			match(T__26);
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
		public List<TerminalNode> DASH() { return getTokens(ProposalTemplateParser.DASH); }
		public TerminalNode DASH(int i) {
			return getToken(ProposalTemplateParser.DASH, i);
		}
		public TerminalNode PROPOSALNUMBER() { return getToken(ProposalTemplateParser.PROPOSALNUMBER, 0); }
		public TerminalNode COORDINATES() { return getToken(ProposalTemplateParser.COORDINATES, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public TerminalNode DATE() { return getToken(ProposalTemplateParser.DATE, 0); }
		public TerminalNode TIME() { return getToken(ProposalTemplateParser.TIME, 0); }
		public TerminalNode DURATION() { return getToken(ProposalTemplateParser.DURATION, 0); }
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
		enterRule(_localctx, 32, RULE_introAttachment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(166);
			_la = _input.LA(1);
			if ( !(_la==T__27 || _la==T__28) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(167);
			match(DASH);
			setState(168);
			_la = _input.LA(1);
			if ( !(_la==T__29 || _la==T__30) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(169);
			match(PROPOSALNUMBER);
			setState(171); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(170);
				match(NEWLINE);
				}
				}
				setState(173); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(175);
			_la = _input.LA(1);
			if ( !(_la==T__31 || _la==T__32) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(176);
			match(COORDINATES);
			setState(177);
			match(NEWLINE);
			setState(178);
			_la = _input.LA(1);
			if ( !(_la==T__33 || _la==T__34) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(179);
			match(DATE);
			setState(180);
			match(NEWLINE);
			setState(181);
			_la = _input.LA(1);
			if ( !(_la==T__35 || _la==T__36) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(182);
			match(DASH);
			setState(183);
			match(T__37);
			setState(184);
			match(TIME);
			setState(185);
			match(NEWLINE);
			setState(186);
			_la = _input.LA(1);
			if ( !(_la==T__38 || _la==T__39) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(187);
			match(DASH);
			setState(188);
			match(T__37);
			setState(189);
			match(DURATION);
			setState(190);
			match(NEWLINE);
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
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalTemplateParser.NEWLINE, i);
		}
		public List<TerminalNode> NAME() { return getTokens(ProposalTemplateParser.NAME); }
		public TerminalNode NAME(int i) {
			return getToken(ProposalTemplateParser.NAME, i);
		}
		public List<TerminalNode> DASH() { return getTokens(ProposalTemplateParser.DASH); }
		public TerminalNode DASH(int i) {
			return getToken(ProposalTemplateParser.DASH, i);
		}
		public List<TerminalNode> DRONEUNITS() { return getTokens(ProposalTemplateParser.DRONEUNITS); }
		public TerminalNode DRONEUNITS(int i) {
			return getToken(ProposalTemplateParser.DRONEUNITS, i);
		}
		public List<TerminalNode> DIGIT() { return getTokens(ProposalTemplateParser.DIGIT); }
		public TerminalNode DIGIT(int i) {
			return getToken(ProposalTemplateParser.DIGIT, i);
		}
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
		enterRule(_localctx, 34, RULE_lists);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(192);
			_la = _input.LA(1);
			if ( !(_la==T__40 || _la==T__41) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(193);
			match(NEWLINE);
			setState(200); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(194);
				match(NAME);
				setState(195);
				match(T__37);
				setState(196);
				match(DASH);
				setState(197);
				match(T__37);
				setState(198);
				match(DRONEUNITS);
				setState(199);
				match(NEWLINE);
				}
				}
				setState(202); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NAME );
			setState(205); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(204);
				match(NEWLINE);
				}
				}
				setState(207); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(209);
			_la = _input.LA(1);
			if ( !(_la==T__42 || _la==T__43) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(210);
			match(NEWLINE);
			setState(219); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(211);
				match(DIGIT);
				setState(212);
				match(T__37);
				setState(213);
				match(DASH);
				setState(214);
				match(T__37);
				setState(215);
				match(NAME);
				setState(217);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==NEWLINE) {
					{
					setState(216);
					match(NEWLINE);
					}
				}

				}
				}
				setState(221); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==DIGIT );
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
		"\u0004\u0001>\u00e0\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0004\u0001-\b\u0001\u000b\u0001\f\u0001.\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0004\u00014\b\u0001\u000b\u0001\f\u00015\u0001\u0002\u0001\u0002"+
		"\u0004\u0002:\b\u0002\u000b\u0002\f\u0002;\u0001\u0002\u0001\u0002\u0004"+
		"\u0002@\b\u0002\u000b\u0002\f\u0002A\u0001\u0002\u0001\u0002\u0004\u0002"+
		"F\b\u0002\u000b\u0002\f\u0002G\u0001\u0002\u0001\u0002\u0004\u0002L\b"+
		"\u0002\u000b\u0002\f\u0002M\u0001\u0002\u0001\u0002\u0004\u0002R\b\u0002"+
		"\u000b\u0002\f\u0002S\u0001\u0003\u0001\u0003\u0004\u0003X\b\u0003\u000b"+
		"\u0003\f\u0003Y\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0004\u0006i\b\u0006\u000b\u0006\f\u0006"+
		"j\u0001\u0006\u0001\u0006\u0004\u0006o\b\u0006\u000b\u0006\f\u0006p\u0003"+
		"\u0006s\b\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\u000b\u0004\u000b\u0081"+
		"\b\u000b\u000b\u000b\f\u000b\u0082\u0003\u000b\u0085\b\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\r\u0001\r\u0004\r\u0093\b\r\u000b\r\f\r\u0094"+
		"\u0001\r\u0003\r\u0098\b\r\u0001\r\u0004\r\u009b\b\r\u000b\r\f\r\u009c"+
		"\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0004\u0010\u00ac\b\u0010\u000b\u0010\f\u0010\u00ad\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0004\u0011\u00c9\b\u0011\u000b\u0011\f\u0011\u00ca\u0001\u0011\u0004"+
		"\u0011\u00ce\b\u0011\u000b\u0011\f\u0011\u00cf\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0003\u0011\u00da\b\u0011\u0004\u0011\u00dc\b\u0011\u000b\u0011\f\u0011"+
		"\u00dd\u0001\u0011\u0000\u0000\u0012\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"\u0000\u0013\u0001"+
		"\u0000\u0001\u0003\u0001\u0000\u0004\u0005\u0001\u0000\u0006\u0007\u0001"+
		"\u0000\b\n\u0001\u0000\u000b\f\u0001\u0000\r\u000e\u0001\u0000\u000f\u0010"+
		"\u0001\u0000\u0011\u0012\u0001\u0000\u0013\u0015\u0001\u0000\u0016\u0017"+
		"\u0001\u0000\u0018\u0019\u0001\u0000\u001c\u001d\u0001\u0000\u001e\u001f"+
		"\u0001\u0000 !\u0001\u0000\"#\u0001\u0000$%\u0001\u0000\'(\u0001\u0000"+
		")*\u0001\u0000+,\u00e2\u0000$\u0001\u0000\u0000\u0000\u0002)\u0001\u0000"+
		"\u0000\u0000\u00047\u0001\u0000\u0000\u0000\u0006U\u0001\u0000\u0000\u0000"+
		"\b]\u0001\u0000\u0000\u0000\n`\u0001\u0000\u0000\u0000\fh\u0001\u0000"+
		"\u0000\u0000\u000et\u0001\u0000\u0000\u0000\u0010v\u0001\u0000\u0000\u0000"+
		"\u0012x\u0001\u0000\u0000\u0000\u0014|\u0001\u0000\u0000\u0000\u0016\u0084"+
		"\u0001\u0000\u0000\u0000\u0018\u008c\u0001\u0000\u0000\u0000\u001a\u0090"+
		"\u0001\u0000\u0000\u0000\u001c\u00a0\u0001\u0000\u0000\u0000\u001e\u00a4"+
		"\u0001\u0000\u0000\u0000 \u00a6\u0001\u0000\u0000\u0000\"\u00c0\u0001"+
		"\u0000\u0000\u0000$%\u0003\u0002\u0001\u0000%&\u0003\u0004\u0002\u0000"+
		"&\'\u0003\u0006\u0003\u0000\'(\u0005\u0000\u0000\u0001(\u0001\u0001\u0000"+
		"\u0000\u0000)*\u0003\b\u0004\u0000*,\u0003\n\u0005\u0000+-\u0005>\u0000"+
		"\u0000,+\u0001\u0000\u0000\u0000-.\u0001\u0000\u0000\u0000.,\u0001\u0000"+
		"\u0000\u0000./\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u000001\u0003"+
		"\u0012\t\u000013\u0003\u0014\n\u000024\u0005>\u0000\u000032\u0001\u0000"+
		"\u0000\u000045\u0001\u0000\u0000\u000053\u0001\u0000\u0000\u000056\u0001"+
		"\u0000\u0000\u00006\u0003\u0001\u0000\u0000\u000079\u0003\u0016\u000b"+
		"\u00008:\u0005>\u0000\u000098\u0001\u0000\u0000\u0000:;\u0001\u0000\u0000"+
		"\u0000;9\u0001\u0000\u0000\u0000;<\u0001\u0000\u0000\u0000<=\u0001\u0000"+
		"\u0000\u0000=?\u0003\u0018\f\u0000>@\u0005>\u0000\u0000?>\u0001\u0000"+
		"\u0000\u0000@A\u0001\u0000\u0000\u0000A?\u0001\u0000\u0000\u0000AB\u0001"+
		"\u0000\u0000\u0000BC\u0001\u0000\u0000\u0000CE\u0003\u001a\r\u0000DF\u0005"+
		">\u0000\u0000ED\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GE\u0001"+
		"\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000"+
		"IK\u0003\u001c\u000e\u0000JL\u0005>\u0000\u0000KJ\u0001\u0000\u0000\u0000"+
		"LM\u0001\u0000\u0000\u0000MK\u0001\u0000\u0000\u0000MN\u0001\u0000\u0000"+
		"\u0000NO\u0001\u0000\u0000\u0000OQ\u0003\u001e\u000f\u0000PR\u0005>\u0000"+
		"\u0000QP\u0001\u0000\u0000\u0000RS\u0001\u0000\u0000\u0000SQ\u0001\u0000"+
		"\u0000\u0000ST\u0001\u0000\u0000\u0000T\u0005\u0001\u0000\u0000\u0000"+
		"UW\u0003 \u0010\u0000VX\u0005>\u0000\u0000WV\u0001\u0000\u0000\u0000X"+
		"Y\u0001\u0000\u0000\u0000YW\u0001\u0000\u0000\u0000YZ\u0001\u0000\u0000"+
		"\u0000Z[\u0001\u0000\u0000\u0000[\\\u0003\"\u0011\u0000\\\u0007\u0001"+
		"\u0000\u0000\u0000]^\u0007\u0000\u0000\u0000^_\u0005>\u0000\u0000_\t\u0001"+
		"\u0000\u0000\u0000`a\u0003\f\u0006\u0000ab\u0005>\u0000\u0000bc\u0003"+
		"\u000e\u0007\u0000cd\u0005>\u0000\u0000de\u0003\u0010\b\u0000ef\u0005"+
		">\u0000\u0000f\u000b\u0001\u0000\u0000\u0000gi\u00051\u0000\u0000hg\u0001"+
		"\u0000\u0000\u0000ij\u0001\u0000\u0000\u0000jh\u0001\u0000\u0000\u0000"+
		"jk\u0001\u0000\u0000\u0000kr\u0001\u0000\u0000\u0000ln\u0005>\u0000\u0000"+
		"mo\u00051\u0000\u0000nm\u0001\u0000\u0000\u0000op\u0001\u0000\u0000\u0000"+
		"pn\u0001\u0000\u0000\u0000pq\u0001\u0000\u0000\u0000qs\u0001\u0000\u0000"+
		"\u0000rl\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000\u0000s\r\u0001\u0000"+
		"\u0000\u0000tu\u00056\u0000\u0000u\u000f\u0001\u0000\u0000\u0000vw\u0005"+
		":\u0000\u0000w\u0011\u0001\u0000\u0000\u0000xy\u0007\u0001\u0000\u0000"+
		"yz\u00058\u0000\u0000z{\u0005>\u0000\u0000{\u0013\u0001\u0000\u0000\u0000"+
		"|}\u0007\u0002\u0000\u0000}~\u0005>\u0000\u0000~\u0015\u0001\u0000\u0000"+
		"\u0000\u007f\u0081\u00051\u0000\u0000\u0080\u007f\u0001\u0000\u0000\u0000"+
		"\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u0080\u0001\u0000\u0000\u0000"+
		"\u0082\u0083\u0001\u0000\u0000\u0000\u0083\u0085\u0001\u0000\u0000\u0000"+
		"\u0084\u0080\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000\u0000\u0000"+
		"\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0087\u0007\u0003\u0000\u0000"+
		"\u0087\u0088\u0005>\u0000\u0000\u0088\u0089\u0007\u0004\u0000\u0000\u0089"+
		"\u008a\u00050\u0000\u0000\u008a\u008b\u0007\u0005\u0000\u0000\u008b\u0017"+
		"\u0001\u0000\u0000\u0000\u008c\u008d\u0007\u0006\u0000\u0000\u008d\u008e"+
		"\u00054\u0000\u0000\u008e\u008f\u0007\u0007\u0000\u0000\u008f\u0019\u0001"+
		"\u0000\u0000\u0000\u0090\u0092\u0007\b\u0000\u0000\u0091\u0093\u0005>"+
		"\u0000\u0000\u0092\u0091\u0001\u0000\u0000\u0000\u0093\u0094\u0001\u0000"+
		"\u0000\u0000\u0094\u0092\u0001\u0000\u0000\u0000\u0094\u0095\u0001\u0000"+
		"\u0000\u0000\u0095\u0097\u0001\u0000\u0000\u0000\u0096\u0098\u0007\t\u0000"+
		"\u0000\u0097\u0096\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000\u0000"+
		"\u0000\u0098\u009a\u0001\u0000\u0000\u0000\u0099\u009b\u0005>\u0000\u0000"+
		"\u009a\u0099\u0001\u0000\u0000\u0000\u009b\u009c\u0001\u0000\u0000\u0000"+
		"\u009c\u009a\u0001\u0000\u0000\u0000\u009c\u009d\u0001\u0000\u0000\u0000"+
		"\u009d\u009e\u0001\u0000\u0000\u0000\u009e\u009f\u0007\n\u0000\u0000\u009f"+
		"\u001b\u0001\u0000\u0000\u0000\u00a0\u00a1\u00051\u0000\u0000\u00a1\u00a2"+
		"\u0005>\u0000\u0000\u00a2\u00a3\u0005\u001a\u0000\u0000\u00a3\u001d\u0001"+
		"\u0000\u0000\u0000\u00a4\u00a5\u0005\u001b\u0000\u0000\u00a5\u001f\u0001"+
		"\u0000\u0000\u0000\u00a6\u00a7\u0007\u000b\u0000\u0000\u00a7\u00a8\u0005"+
		".\u0000\u0000\u00a8\u00a9\u0007\f\u0000\u0000\u00a9\u00ab\u00059\u0000"+
		"\u0000\u00aa\u00ac\u0005>\u0000\u0000\u00ab\u00aa\u0001\u0000\u0000\u0000"+
		"\u00ac\u00ad\u0001\u0000\u0000\u0000\u00ad\u00ab\u0001\u0000\u0000\u0000"+
		"\u00ad\u00ae\u0001\u0000\u0000\u0000\u00ae\u00af\u0001\u0000\u0000\u0000"+
		"\u00af\u00b0\u0007\r\u0000\u0000\u00b0\u00b1\u0005/\u0000\u0000\u00b1"+
		"\u00b2\u0005>\u0000\u0000\u00b2\u00b3\u0007\u000e\u0000\u0000\u00b3\u00b4"+
		"\u0005;\u0000\u0000\u00b4\u00b5\u0005>\u0000\u0000\u00b5\u00b6\u0007\u000f"+
		"\u0000\u0000\u00b6\u00b7\u0005.\u0000\u0000\u00b7\u00b8\u0005&\u0000\u0000"+
		"\u00b8\u00b9\u0005<\u0000\u0000\u00b9\u00ba\u0005>\u0000\u0000\u00ba\u00bb"+
		"\u0007\u0010\u0000\u0000\u00bb\u00bc\u0005.\u0000\u0000\u00bc\u00bd\u0005"+
		"&\u0000\u0000\u00bd\u00be\u00055\u0000\u0000\u00be\u00bf\u0005>\u0000"+
		"\u0000\u00bf!\u0001\u0000\u0000\u0000\u00c0\u00c1\u0007\u0011\u0000\u0000"+
		"\u00c1\u00c8\u0005>\u0000\u0000\u00c2\u00c3\u00051\u0000\u0000\u00c3\u00c4"+
		"\u0005&\u0000\u0000\u00c4\u00c5\u0005.\u0000\u0000\u00c5\u00c6\u0005&"+
		"\u0000\u0000\u00c6\u00c7\u0005-\u0000\u0000\u00c7\u00c9\u0005>\u0000\u0000"+
		"\u00c8\u00c2\u0001\u0000\u0000\u0000\u00c9\u00ca\u0001\u0000\u0000\u0000"+
		"\u00ca\u00c8\u0001\u0000\u0000\u0000\u00ca\u00cb\u0001\u0000\u0000\u0000"+
		"\u00cb\u00cd\u0001\u0000\u0000\u0000\u00cc\u00ce\u0005>\u0000\u0000\u00cd"+
		"\u00cc\u0001\u0000\u0000\u0000\u00ce\u00cf\u0001\u0000\u0000\u0000\u00cf"+
		"\u00cd\u0001\u0000\u0000\u0000\u00cf\u00d0\u0001\u0000\u0000\u0000\u00d0"+
		"\u00d1\u0001\u0000\u0000\u0000\u00d1\u00d2\u0007\u0012\u0000\u0000\u00d2"+
		"\u00db\u0005>\u0000\u0000\u00d3\u00d4\u00053\u0000\u0000\u00d4\u00d5\u0005"+
		"&\u0000\u0000\u00d5\u00d6\u0005.\u0000\u0000\u00d6\u00d7\u0005&\u0000"+
		"\u0000\u00d7\u00d9\u00051\u0000\u0000\u00d8\u00da\u0005>\u0000\u0000\u00d9"+
		"\u00d8\u0001\u0000\u0000\u0000\u00d9\u00da\u0001\u0000\u0000\u0000\u00da"+
		"\u00dc\u0001\u0000\u0000\u0000\u00db\u00d3\u0001\u0000\u0000\u0000\u00dc"+
		"\u00dd\u0001\u0000\u0000\u0000\u00dd\u00db\u0001\u0000\u0000\u0000\u00dd"+
		"\u00de\u0001\u0000\u0000\u0000\u00de#\u0001\u0000\u0000\u0000\u0015.5"+
		";AGMSYjpr\u0082\u0084\u0094\u0097\u009c\u00ad\u00ca\u00cf\u00d9\u00dd";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}