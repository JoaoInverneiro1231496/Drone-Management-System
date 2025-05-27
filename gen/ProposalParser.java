// Generated from F:/Ambiente Trabalho/LAPR4/Projeto/sem4pi-2024-2025-sem4pi_2024_2025_g37/antlr4/Proposal.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ProposalParser extends Parser {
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
		T__38=39, T__39=40, T__40=41, T__41=42, T__42=43, T__43=44, T__44=45, 
		T__45=46, T__46=47, T__47=48, T__48=49, DRONEUNITS=50, DASH=51, COORDINATES=52, 
		URL=53, NAME=54, LETTER=55, DIGIT=56, ENSURANCEPRICE=57, DURATION=58, 
		STREET=59, CITY=60, REFINFO=61, PROPOSALNUMBER=62, COMPANYCODE=63, DATE=64, 
		TIME=65, WS=66, NEWLINE=67;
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
			null, "'Exmos. Senhores'", "'Dear,'", "'Dear Sirs,'", "'[Customer Representative Name]'", 
			"'[Company name]'", "'[Address with postal code and country]'", "'[VAT Number]'", 
			"'Refer\\u00EAncia '", "'Reference '", "'[proposal number] / [date]'", 
			"'Proposta de Show'", "'Show Proposal'", "'A Shodrone tem o prazer de submeter \\u00E0 V/ aprecia\\u00E7\\u00E3o uma proposta para execu\\u00E7\\u00E3o de um show a\\u00E9reo com drones, conforme descri\\u00E7\\u00E3o abaixo. '", 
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
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, "DRONEUNITS", "DASH", "COORDINATES", "URL", "NAME", "LETTER", 
			"DIGIT", "ENSURANCEPRICE", "DURATION", "STREET", "CITY", "REFINFO", "PROPOSALNUMBER", 
			"COMPANYCODE", "DATE", "TIME", "WS", "NEWLINE"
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
	public String getGrammarFileName() { return "Proposal.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ProposalParser(TokenStream input) {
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
		public TerminalNode EOF() { return getToken(ProposalParser.EOF, 0); }
		public TemplateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_template; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitTemplate(this);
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
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalParser.NEWLINE, i);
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
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitHeader(this);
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
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalParser.NEWLINE, i);
		}
		public BodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitBody(this);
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
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalParser.NEWLINE, i);
		}
		public AttachmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attachment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterAttachment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitAttachment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitAttachment(this);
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
		public GreetingsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_greetings; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterGreetings(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitGreetings(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitGreetings(this);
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
			setState(89);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0)) ) {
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
	public static class CompanyInfoContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalParser.NEWLINE, i);
		}
		public CompanyInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterCompanyInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitCompanyInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitCompanyInfo(this);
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
			if (_la==T__3) {
				{
				setState(91);
				match(T__3);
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
			match(T__4);
			setState(98);
			match(NEWLINE);
			setState(99);
			match(T__5);
			setState(100);
			match(NEWLINE);
			setState(101);
			match(T__6);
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
		public IntroHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_introHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterIntroHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitIntroHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitIntroHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntroHeaderContext introHeader() throws RecognitionException {
		IntroHeaderContext _localctx = new IntroHeaderContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_introHeader);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(103);
			_la = _input.LA(1);
			if ( !(_la==T__7 || _la==T__8) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(104);
			match(T__9);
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
		public ProposalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proposal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterProposal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitProposal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitProposal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProposalContext proposal() throws RecognitionException {
		ProposalContext _localctx = new ProposalContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_proposal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			_la = _input.LA(1);
			if ( !(_la==T__10 || _la==T__11) ) {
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
	public static class IntroBodyContext extends ParserRuleContext {
		public TerminalNode NEWLINE() { return getToken(ProposalParser.NEWLINE, 0); }
		public TerminalNode URL() { return getToken(ProposalParser.URL, 0); }
		public List<TerminalNode> NAME() { return getTokens(ProposalParser.NAME); }
		public TerminalNode NAME(int i) {
			return getToken(ProposalParser.NAME, i);
		}
		public IntroBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_introBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterIntroBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitIntroBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitIntroBody(this);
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
			setState(113);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NAME) {
				{
				setState(109); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(108);
					match(NAME);
					}
					}
					setState(111); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NAME );
				}
			}

			setState(115);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 57344L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(116);
			match(NEWLINE);
			setState(117);
			_la = _input.LA(1);
			if ( !(_la==T__15 || _la==T__16) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(118);
			match(URL);
			setState(119);
			_la = _input.LA(1);
			if ( !(_la==T__17 || _la==T__18) ) {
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
		public TerminalNode ENSURANCEPRICE() { return getToken(ProposalParser.ENSURANCEPRICE, 0); }
		public EnsuranceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ensurance; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterEnsurance(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitEnsurance(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitEnsurance(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnsuranceContext ensurance() throws RecognitionException {
		EnsuranceContext _localctx = new EnsuranceContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_ensurance);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(121);
			_la = _input.LA(1);
			if ( !(_la==T__19 || _la==T__20) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(122);
			match(ENSURANCEPRICE);
			setState(123);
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
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalParser.NEWLINE, i);
		}
		public EndingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ending; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterEnding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitEnding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitEnding(this);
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
			setState(125);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 117440512L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(127); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(126);
					match(NEWLINE);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(129); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(132);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__26 || _la==T__27) {
				{
				setState(131);
				_la = _input.LA(1);
				if ( !(_la==T__26 || _la==T__27) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(135); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(134);
				match(NEWLINE);
				}
				}
				setState(137); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(139);
			_la = _input.LA(1);
			if ( !(_la==T__28 || _la==T__29) ) {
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
		public TerminalNode NAME() { return getToken(ProposalParser.NAME, 0); }
		public TerminalNode NEWLINE() { return getToken(ProposalParser.NEWLINE, 0); }
		public ManagerNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_managerName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterManagerName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitManagerName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitManagerName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ManagerNameContext managerName() throws RecognitionException {
		ManagerNameContext _localctx = new ManagerNameContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_managerName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			match(NAME);
			setState(142);
			match(NEWLINE);
			setState(143);
			match(T__30);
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
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterPageBreak(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitPageBreak(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitPageBreak(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PageBreakContext pageBreak() throws RecognitionException {
		PageBreakContext _localctx = new PageBreakContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_pageBreak);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(145);
			match(T__31);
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
		public List<TerminalNode> DASH() { return getTokens(ProposalParser.DASH); }
		public TerminalNode DASH(int i) {
			return getToken(ProposalParser.DASH, i);
		}
		public TerminalNode PROPOSALNUMBER() { return getToken(ProposalParser.PROPOSALNUMBER, 0); }
		public TerminalNode COORDINATES() { return getToken(ProposalParser.COORDINATES, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalParser.NEWLINE, i);
		}
		public TerminalNode DATE() { return getToken(ProposalParser.DATE, 0); }
		public TerminalNode TIME() { return getToken(ProposalParser.TIME, 0); }
		public TerminalNode DURATION() { return getToken(ProposalParser.DURATION, 0); }
		public IntroAttachmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_introAttachment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterIntroAttachment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitIntroAttachment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitIntroAttachment(this);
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
			setState(147);
			_la = _input.LA(1);
			if ( !(_la==T__32 || _la==T__33) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(148);
			match(DASH);
			setState(149);
			_la = _input.LA(1);
			if ( !(_la==T__34 || _la==T__35) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(150);
			match(PROPOSALNUMBER);
			setState(152); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(151);
				match(NEWLINE);
				}
				}
				setState(154); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(156);
			_la = _input.LA(1);
			if ( !(_la==T__36 || _la==T__37) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(157);
			match(COORDINATES);
			setState(158);
			match(NEWLINE);
			setState(159);
			_la = _input.LA(1);
			if ( !(_la==T__38 || _la==T__39) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(160);
			match(DATE);
			setState(161);
			match(NEWLINE);
			setState(162);
			_la = _input.LA(1);
			if ( !(_la==T__40 || _la==T__41) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(163);
			match(DASH);
			setState(164);
			match(T__42);
			setState(165);
			match(TIME);
			setState(166);
			match(NEWLINE);
			setState(167);
			_la = _input.LA(1);
			if ( !(_la==T__43 || _la==T__44) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(168);
			match(DASH);
			setState(169);
			match(T__42);
			setState(170);
			match(DURATION);
			setState(171);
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
		public List<TerminalNode> NEWLINE() { return getTokens(ProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ProposalParser.NEWLINE, i);
		}
		public List<TerminalNode> NAME() { return getTokens(ProposalParser.NAME); }
		public TerminalNode NAME(int i) {
			return getToken(ProposalParser.NAME, i);
		}
		public List<TerminalNode> DASH() { return getTokens(ProposalParser.DASH); }
		public TerminalNode DASH(int i) {
			return getToken(ProposalParser.DASH, i);
		}
		public List<TerminalNode> DRONEUNITS() { return getTokens(ProposalParser.DRONEUNITS); }
		public TerminalNode DRONEUNITS(int i) {
			return getToken(ProposalParser.DRONEUNITS, i);
		}
		public List<TerminalNode> DIGIT() { return getTokens(ProposalParser.DIGIT); }
		public TerminalNode DIGIT(int i) {
			return getToken(ProposalParser.DIGIT, i);
		}
		public ListsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lists; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).enterLists(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ProposalListener ) ((ProposalListener)listener).exitLists(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ProposalVisitor ) return ((ProposalVisitor<? extends T>)visitor).visitLists(this);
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
			setState(173);
			_la = _input.LA(1);
			if ( !(_la==T__45 || _la==T__46) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(174);
			match(NEWLINE);
			setState(181); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(175);
				match(NAME);
				setState(176);
				match(T__42);
				setState(177);
				match(DASH);
				setState(178);
				match(T__42);
				setState(179);
				match(DRONEUNITS);
				setState(180);
				match(NEWLINE);
				}
				}
				setState(183); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NAME );
			setState(186); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(185);
				match(NEWLINE);
				}
				}
				setState(188); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(190);
			_la = _input.LA(1);
			if ( !(_la==T__47 || _la==T__48) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(191);
			match(NEWLINE);
			setState(200); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(192);
				match(DIGIT);
				setState(193);
				match(T__42);
				setState(194);
				match(DASH);
				setState(195);
				match(T__42);
				setState(196);
				match(NAME);
				setState(198);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==NEWLINE) {
					{
					setState(197);
					match(NEWLINE);
					}
				}

				}
				}
				setState(202); 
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
		"\u0004\u0001C\u00cd\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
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
		"\u0001\b\u0004\bn\b\b\u000b\b\f\bo\u0003\br\b\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001"+
		"\n\u0004\n\u0080\b\n\u000b\n\f\n\u0081\u0001\n\u0003\n\u0085\b\n\u0001"+
		"\n\u0004\n\u0088\b\n\u000b\n\f\n\u0089\u0001\n\u0001\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0001\r\u0004\r\u0099\b\r\u000b\r\f\r\u009a\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0004"+
		"\u000e\u00b6\b\u000e\u000b\u000e\f\u000e\u00b7\u0001\u000e\u0004\u000e"+
		"\u00bb\b\u000e\u000b\u000e\f\u000e\u00bc\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003"+
		"\u000e\u00c7\b\u000e\u0004\u000e\u00c9\b\u000e\u000b\u000e\f\u000e\u00ca"+
		"\u0001\u000e\u0000\u0000\u000f\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010"+
		"\u0012\u0014\u0016\u0018\u001a\u001c\u0000\u0013\u0001\u0000\u0001\u0003"+
		"\u0001\u0000\b\t\u0001\u0000\u000b\f\u0001\u0000\r\u000f\u0001\u0000\u0010"+
		"\u0011\u0001\u0000\u0012\u0013\u0001\u0000\u0014\u0015\u0001\u0000\u0016"+
		"\u0017\u0001\u0000\u0018\u001a\u0001\u0000\u001b\u001c\u0001\u0000\u001d"+
		"\u001e\u0001\u0000!\"\u0001\u0000#$\u0001\u0000%&\u0001\u0000\'(\u0001"+
		"\u0000)*\u0001\u0000,-\u0001\u0000./\u0001\u000001\u00d1\u0000\u001e\u0001"+
		"\u0000\u0000\u0000\u0002#\u0001\u0000\u0000\u0000\u00043\u0001\u0000\u0000"+
		"\u0000\u0006Q\u0001\u0000\u0000\u0000\bY\u0001\u0000\u0000\u0000\n\\\u0001"+
		"\u0000\u0000\u0000\fg\u0001\u0000\u0000\u0000\u000ej\u0001\u0000\u0000"+
		"\u0000\u0010q\u0001\u0000\u0000\u0000\u0012y\u0001\u0000\u0000\u0000\u0014"+
		"}\u0001\u0000\u0000\u0000\u0016\u008d\u0001\u0000\u0000\u0000\u0018\u0091"+
		"\u0001\u0000\u0000\u0000\u001a\u0093\u0001\u0000\u0000\u0000\u001c\u00ad"+
		"\u0001\u0000\u0000\u0000\u001e\u001f\u0003\u0002\u0001\u0000\u001f \u0003"+
		"\u0004\u0002\u0000 !\u0003\u0006\u0003\u0000!\"\u0005\u0000\u0000\u0001"+
		"\"\u0001\u0001\u0000\u0000\u0000#$\u0003\b\u0004\u0000$%\u0005C\u0000"+
		"\u0000%\'\u0003\n\u0005\u0000&(\u0005C\u0000\u0000\'&\u0001\u0000\u0000"+
		"\u0000()\u0001\u0000\u0000\u0000)\'\u0001\u0000\u0000\u0000)*\u0001\u0000"+
		"\u0000\u0000*+\u0001\u0000\u0000\u0000+,\u0003\f\u0006\u0000,-\u0005C"+
		"\u0000\u0000-/\u0003\u000e\u0007\u0000.0\u0005C\u0000\u0000/.\u0001\u0000"+
		"\u0000\u000001\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u000012\u0001"+
		"\u0000\u0000\u00002\u0003\u0001\u0000\u0000\u000035\u0003\u0010\b\u0000"+
		"46\u0005C\u0000\u000054\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u0000"+
		"75\u0001\u0000\u0000\u000078\u0001\u0000\u0000\u000089\u0001\u0000\u0000"+
		"\u00009;\u0003\u0012\t\u0000:<\u0005C\u0000\u0000;:\u0001\u0000\u0000"+
		"\u0000<=\u0001\u0000\u0000\u0000=;\u0001\u0000\u0000\u0000=>\u0001\u0000"+
		"\u0000\u0000>?\u0001\u0000\u0000\u0000?A\u0003\u0014\n\u0000@B\u0005C"+
		"\u0000\u0000A@\u0001\u0000\u0000\u0000BC\u0001\u0000\u0000\u0000CA\u0001"+
		"\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000"+
		"EG\u0003\u0016\u000b\u0000FH\u0005C\u0000\u0000GF\u0001\u0000\u0000\u0000"+
		"HI\u0001\u0000\u0000\u0000IG\u0001\u0000\u0000\u0000IJ\u0001\u0000\u0000"+
		"\u0000JK\u0001\u0000\u0000\u0000KM\u0003\u0018\f\u0000LN\u0005C\u0000"+
		"\u0000ML\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000OM\u0001\u0000"+
		"\u0000\u0000OP\u0001\u0000\u0000\u0000P\u0005\u0001\u0000\u0000\u0000"+
		"QS\u0003\u001a\r\u0000RT\u0005C\u0000\u0000SR\u0001\u0000\u0000\u0000"+
		"TU\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000UV\u0001\u0000\u0000"+
		"\u0000VW\u0001\u0000\u0000\u0000WX\u0003\u001c\u000e\u0000X\u0007\u0001"+
		"\u0000\u0000\u0000YZ\u0007\u0000\u0000\u0000Z\t\u0001\u0000\u0000\u0000"+
		"[]\u0005\u0004\u0000\u0000\\[\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000"+
		"\u0000]_\u0001\u0000\u0000\u0000^`\u0005C\u0000\u0000_^\u0001\u0000\u0000"+
		"\u0000_`\u0001\u0000\u0000\u0000`a\u0001\u0000\u0000\u0000ab\u0005\u0005"+
		"\u0000\u0000bc\u0005C\u0000\u0000cd\u0005\u0006\u0000\u0000de\u0005C\u0000"+
		"\u0000ef\u0005\u0007\u0000\u0000f\u000b\u0001\u0000\u0000\u0000gh\u0007"+
		"\u0001\u0000\u0000hi\u0005\n\u0000\u0000i\r\u0001\u0000\u0000\u0000jk"+
		"\u0007\u0002\u0000\u0000k\u000f\u0001\u0000\u0000\u0000ln\u00056\u0000"+
		"\u0000ml\u0001\u0000\u0000\u0000no\u0001\u0000\u0000\u0000om\u0001\u0000"+
		"\u0000\u0000op\u0001\u0000\u0000\u0000pr\u0001\u0000\u0000\u0000qm\u0001"+
		"\u0000\u0000\u0000qr\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000\u0000"+
		"st\u0007\u0003\u0000\u0000tu\u0005C\u0000\u0000uv\u0007\u0004\u0000\u0000"+
		"vw\u00055\u0000\u0000wx\u0007\u0005\u0000\u0000x\u0011\u0001\u0000\u0000"+
		"\u0000yz\u0007\u0006\u0000\u0000z{\u00059\u0000\u0000{|\u0007\u0007\u0000"+
		"\u0000|\u0013\u0001\u0000\u0000\u0000}\u007f\u0007\b\u0000\u0000~\u0080"+
		"\u0005C\u0000\u0000\u007f~\u0001\u0000\u0000\u0000\u0080\u0081\u0001\u0000"+
		"\u0000\u0000\u0081\u007f\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000"+
		"\u0000\u0000\u0082\u0084\u0001\u0000\u0000\u0000\u0083\u0085\u0007\t\u0000"+
		"\u0000\u0084\u0083\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000\u0000"+
		"\u0000\u0085\u0087\u0001\u0000\u0000\u0000\u0086\u0088\u0005C\u0000\u0000"+
		"\u0087\u0086\u0001\u0000\u0000\u0000\u0088\u0089\u0001\u0000\u0000\u0000"+
		"\u0089\u0087\u0001\u0000\u0000\u0000\u0089\u008a\u0001\u0000\u0000\u0000"+
		"\u008a\u008b\u0001\u0000\u0000\u0000\u008b\u008c\u0007\n\u0000\u0000\u008c"+
		"\u0015\u0001\u0000\u0000\u0000\u008d\u008e\u00056\u0000\u0000\u008e\u008f"+
		"\u0005C\u0000\u0000\u008f\u0090\u0005\u001f\u0000\u0000\u0090\u0017\u0001"+
		"\u0000\u0000\u0000\u0091\u0092\u0005 \u0000\u0000\u0092\u0019\u0001\u0000"+
		"\u0000\u0000\u0093\u0094\u0007\u000b\u0000\u0000\u0094\u0095\u00053\u0000"+
		"\u0000\u0095\u0096\u0007\f\u0000\u0000\u0096\u0098\u0005>\u0000\u0000"+
		"\u0097\u0099\u0005C\u0000\u0000\u0098\u0097\u0001\u0000\u0000\u0000\u0099"+
		"\u009a\u0001\u0000\u0000\u0000\u009a\u0098\u0001\u0000\u0000\u0000\u009a"+
		"\u009b\u0001\u0000\u0000\u0000\u009b\u009c\u0001\u0000\u0000\u0000\u009c"+
		"\u009d\u0007\r\u0000\u0000\u009d\u009e\u00054\u0000\u0000\u009e\u009f"+
		"\u0005C\u0000\u0000\u009f\u00a0\u0007\u000e\u0000\u0000\u00a0\u00a1\u0005"+
		"@\u0000\u0000\u00a1\u00a2\u0005C\u0000\u0000\u00a2\u00a3\u0007\u000f\u0000"+
		"\u0000\u00a3\u00a4\u00053\u0000\u0000\u00a4\u00a5\u0005+\u0000\u0000\u00a5"+
		"\u00a6\u0005A\u0000\u0000\u00a6\u00a7\u0005C\u0000\u0000\u00a7\u00a8\u0007"+
		"\u0010\u0000\u0000\u00a8\u00a9\u00053\u0000\u0000\u00a9\u00aa\u0005+\u0000"+
		"\u0000\u00aa\u00ab\u0005:\u0000\u0000\u00ab\u00ac\u0005C\u0000\u0000\u00ac"+
		"\u001b\u0001\u0000\u0000\u0000\u00ad\u00ae\u0007\u0011\u0000\u0000\u00ae"+
		"\u00b5\u0005C\u0000\u0000\u00af\u00b0\u00056\u0000\u0000\u00b0\u00b1\u0005"+
		"+\u0000\u0000\u00b1\u00b2\u00053\u0000\u0000\u00b2\u00b3\u0005+\u0000"+
		"\u0000\u00b3\u00b4\u00052\u0000\u0000\u00b4\u00b6\u0005C\u0000\u0000\u00b5"+
		"\u00af\u0001\u0000\u0000\u0000\u00b6\u00b7\u0001\u0000\u0000\u0000\u00b7"+
		"\u00b5\u0001\u0000\u0000\u0000\u00b7\u00b8\u0001\u0000\u0000\u0000\u00b8"+
		"\u00ba\u0001\u0000\u0000\u0000\u00b9\u00bb\u0005C\u0000\u0000\u00ba\u00b9"+
		"\u0001\u0000\u0000\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00ba"+
		"\u0001\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd\u00be"+
		"\u0001\u0000\u0000\u0000\u00be\u00bf\u0007\u0012\u0000\u0000\u00bf\u00c8"+
		"\u0005C\u0000\u0000\u00c0\u00c1\u00058\u0000\u0000\u00c1\u00c2\u0005+"+
		"\u0000\u0000\u00c2\u00c3\u00053\u0000\u0000\u00c3\u00c4\u0005+\u0000\u0000"+
		"\u00c4\u00c6\u00056\u0000\u0000\u00c5\u00c7\u0005C\u0000\u0000\u00c6\u00c5"+
		"\u0001\u0000\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00c9"+
		"\u0001\u0000\u0000\u0000\u00c8\u00c0\u0001\u0000\u0000\u0000\u00c9\u00ca"+
		"\u0001\u0000\u0000\u0000\u00ca\u00c8\u0001\u0000\u0000\u0000\u00ca\u00cb"+
		"\u0001\u0000\u0000\u0000\u00cb\u001d\u0001\u0000\u0000\u0000\u0014)17"+
		"=CIOU\\_oq\u0081\u0084\u0089\u009a\u00b7\u00bc\u00c6\u00ca";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}