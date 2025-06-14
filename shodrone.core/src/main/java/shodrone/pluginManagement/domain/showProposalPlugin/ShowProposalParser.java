// Generated from F:\Ambiente Trabalho\LAPR4\Projeto\sem4pi-2024-2025-sem4pi_2024_2025_g37\shodrone.core\src\main\resources\plugin\showProposalPlugin\ShowProposal.g4 by ANTLR 4.13.0
package shodrone.pluginManagement.domain.showProposalPlugin;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class ShowProposalParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.0", RuntimeMetaData.VERSION); }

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
		T__45=46, T__46=47, T__47=48, T__48=49, T__49=50, T__50=51, T__51=52, 
		T__52=53, DIGITS=54, COORDINATES=55, URL=56, NAME=57, ENSURANCEPRICE=58, 
		PTREFERENCE=59, ENREFERENCE=60, PTDURATION=61, DRONEUNITS=62, PTDRONEUNITS=63, 
		ENDURATION=64, ENDRONEUNITS=65, ENVIPBODY=66, PHPROPOSALNUMBER=67, PHDATE=68, 
		PHDURATION=69, PHDRONEUNITS=70, COMPANYNAME=71, PHMODELNAME=72, PHPOSITION=73, 
		PHLINK=74, COMPANYCODE=75, MODELFIGURESNAME=76, STREET=77, CITY=78, DATE=79, 
		TIME=80, LETTER=81, DIGIT=82, WS=83, NEWLINE=84;
	public static final int
		RULE_start = 0, RULE_ptVersion = 1, RULE_enVersion = 2, RULE_enVIPVersion = 3, 
		RULE_ptHeader = 4, RULE_ptBody = 5, RULE_ptAttachment = 6, RULE_enHeader = 7, 
		RULE_enBody = 8, RULE_enAttachment = 9, RULE_enVIPHeader = 10, RULE_enVIPBody = 11, 
		RULE_ptGreetings = 12, RULE_enGreetings = 13, RULE_enVIPGreetings = 14, 
		RULE_companyInfo = 15, RULE_representativeName = 16, RULE_companyName = 17, 
		RULE_companyAddress = 18, RULE_companyCode = 19, RULE_ptIntroHeader = 20, 
		RULE_enIntroHeader = 21, RULE_ptProposal = 22, RULE_enProposal = 23, RULE_ptIntroBody = 24, 
		RULE_enIntroBody = 25, RULE_enVIPIntroBody = 26, RULE_enBodyPart = 27, 
		RULE_ptEnsurance = 28, RULE_enEnsurance = 29, RULE_ptEnding = 30, RULE_enEnding = 31, 
		RULE_enVIPEnding = 32, RULE_pageBreak = 33, RULE_ptAttachmentInfo = 34, 
		RULE_enAttachmentInfo = 35, RULE_ptLists = 36, RULE_enLists = 37, RULE_droneLine = 38, 
		RULE_droneList = 39, RULE_figureLine = 40, RULE_figureList = 41;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "ptVersion", "enVersion", "enVIPVersion", "ptHeader", "ptBody", 
			"ptAttachment", "enHeader", "enBody", "enAttachment", "enVIPHeader", 
			"enVIPBody", "ptGreetings", "enGreetings", "enVIPGreetings", "companyInfo", 
			"representativeName", "companyName", "companyAddress", "companyCode", 
			"ptIntroHeader", "enIntroHeader", "ptProposal", "enProposal", "ptIntroBody", 
			"enIntroBody", "enVIPIntroBody", "enBodyPart", "ptEnsurance", "enEnsurance", 
			"ptEnding", "enEnding", "enVIPEnding", "pageBreak", "ptAttachmentInfo", 
			"enAttachmentInfo", "ptLists", "enLists", "droneLine", "droneList", "figureLine", 
			"figureList"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'Exmos. Senhores'", "'Dear Sirs,'", "'Dear,'", "'[Customer Representative Name]'", 
			"'[Company name]'", "'[Address with postal code and country]'", "'[VAT Number]'", 
			"'Proposta de Show'", "'Show Proposal'", "'A Shodrone tem o prazer de submeter \\u00E0 V/ aprecia\\u00E7\\u00E3o uma proposta para execu\\u00E7\\u00E3o de um show a\\u00E9reo com drones, conforme descri\\u00E7\\u00E3o abaixo.'", 
			"'A Shodrone \\u00E9 uma empresa que d\\u00E1 prioridade \\u00E0 seguran\\u00E7a, pelo que usa a mais avan\\u00E7ada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows s\\u00E3o pr\\u00E9via e cuidadosamente testados/simulados com a tecnologia AI-Test\\u00A9 antes de serem apresentados ao cliente. No link '", 
			"' encontra-se um v\\u00EDdeo com a simula\\u00E7\\u00E3o do show proposto.'", 
			"'Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.'", 
			"'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test\\u00A9 technology before being presented to the client. In the link '", 
			"' there is a video with a simulation of the proposed show.'", "'Com a aplica\\u00E7\\u00E3o do AI-Test\\u00A9, um exclusivo da Shodrone, temos a confian\\u00E7a de oferecer um seguro de responsabilidade civil no valor de '", 
			"'[valor do seguro]'", "' para o show. Os dados detalhados do show s\\u00E3o apresentados em anexo.'", 
			"'With the application of AI-Test\\u00A9, a Shodrone exclusive, we are confident in offering liability insurance in the amount of '", 
			"'[insurance amount]'", "' for the show. Detailed show data is presented in the attachment.'", 
			"'Estando certos que seremos alvo da V/ prefer\\u00EAncia.'", "'Subscrevemo-nos ao dispor.'", 
			"'Melhores cumprimentos,'", "'[CRM Manager Name]'", "'CRM Manager'", 
			"'Being certain that we will be the target of your preference.'", "'We subscribe at your disposal.'", 
			"'Best regards,'", "'Looking forward to hearing from you soon.'", "'[page break]'", 
			"'\\f'", "'Anexo \\u2013 Detalhes do Show '", "'[show proposal number]'", 
			"'Local de realiza\\u00E7\\u00E3o \\u2013 '", "'[GPS coordinates of the location]'", 
			"'Data \\u2013 '", "'[date of the event]'", "'Hora \\u2013 '", "'[time of the event]'", 
			"'Dura\\u00E7\\u00E3o \\u2013 '", "'Attachment \\u2013 Show Details '", 
			"'Location \\u2013 '", "'Date \\u2013 '", "'Time \\u2013 '", "'Duration \\u2013 '", 
			"'#Lista de drones utilizados'", "'#Lista de figuras'", "'#List of used drones'", 
			"'#List of figures'", "' \\u2013 '", "'...'", "'[figure name]'", null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			"'[proposal number]'", "'[date]'", "'[duration]'", "'[quantity]'", "'[Company Name]'", 
			"'[model]'", "'[position in show]'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, "DIGITS", "COORDINATES", "URL", "NAME", 
			"ENSURANCEPRICE", "PTREFERENCE", "ENREFERENCE", "PTDURATION", "DRONEUNITS", 
			"PTDRONEUNITS", "ENDURATION", "ENDRONEUNITS", "ENVIPBODY", "PHPROPOSALNUMBER", 
			"PHDATE", "PHDURATION", "PHDRONEUNITS", "COMPANYNAME", "PHMODELNAME", 
			"PHPOSITION", "PHLINK", "COMPANYCODE", "MODELFIGURESNAME", "STREET", 
			"CITY", "DATE", "TIME", "LETTER", "DIGIT", "WS", "NEWLINE"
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
	public String getGrammarFileName() { return "ShowProposal.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ShowProposalParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(ShowProposalParser.EOF, 0); }
		public PtVersionContext ptVersion() {
			return getRuleContext(PtVersionContext.class,0);
		}
		public EnVersionContext enVersion() {
			return getRuleContext(EnVersionContext.class,0);
		}
		public EnVIPVersionContext enVIPVersion() {
			return getRuleContext(EnVIPVersionContext.class,0);
		}
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitStart(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitStart(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(87);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__0:
				{
				setState(84);
				ptVersion();
				}
				break;
			case T__1:
				{
				setState(85);
				enVersion();
				}
				break;
			case T__2:
				{
				setState(86);
				enVIPVersion();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(89);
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
	public static class PtVersionContext extends ParserRuleContext {
		public PtHeaderContext ptHeader() {
			return getRuleContext(PtHeaderContext.class,0);
		}
		public PtBodyContext ptBody() {
			return getRuleContext(PtBodyContext.class,0);
		}
		public PageBreakContext pageBreak() {
			return getRuleContext(PageBreakContext.class,0);
		}
		public PtAttachmentContext ptAttachment() {
			return getRuleContext(PtAttachmentContext.class,0);
		}
		public PtVersionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptVersion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtVersion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtVersion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtVersion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtVersionContext ptVersion() throws RecognitionException {
		PtVersionContext _localctx = new PtVersionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_ptVersion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(91);
			ptHeader();
			setState(92);
			ptBody();
			setState(93);
			pageBreak();
			setState(94);
			ptAttachment();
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
	public static class EnVersionContext extends ParserRuleContext {
		public EnHeaderContext enHeader() {
			return getRuleContext(EnHeaderContext.class,0);
		}
		public EnBodyContext enBody() {
			return getRuleContext(EnBodyContext.class,0);
		}
		public PageBreakContext pageBreak() {
			return getRuleContext(PageBreakContext.class,0);
		}
		public EnAttachmentContext enAttachment() {
			return getRuleContext(EnAttachmentContext.class,0);
		}
		public EnVersionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enVersion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnVersion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnVersion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnVersion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnVersionContext enVersion() throws RecognitionException {
		EnVersionContext _localctx = new EnVersionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_enVersion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(96);
			enHeader();
			setState(97);
			enBody();
			setState(98);
			pageBreak();
			setState(99);
			enAttachment();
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
	public static class EnVIPVersionContext extends ParserRuleContext {
		public EnVIPHeaderContext enVIPHeader() {
			return getRuleContext(EnVIPHeaderContext.class,0);
		}
		public EnVIPBodyContext enVIPBody() {
			return getRuleContext(EnVIPBodyContext.class,0);
		}
		public PageBreakContext pageBreak() {
			return getRuleContext(PageBreakContext.class,0);
		}
		public EnAttachmentContext enAttachment() {
			return getRuleContext(EnAttachmentContext.class,0);
		}
		public EnVIPVersionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enVIPVersion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnVIPVersion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnVIPVersion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnVIPVersion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnVIPVersionContext enVIPVersion() throws RecognitionException {
		EnVIPVersionContext _localctx = new EnVIPVersionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_enVIPVersion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(101);
			enVIPHeader();
			setState(102);
			enVIPBody();
			setState(103);
			pageBreak();
			setState(104);
			enAttachment();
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
	public static class PtHeaderContext extends ParserRuleContext {
		public PtGreetingsContext ptGreetings() {
			return getRuleContext(PtGreetingsContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public CompanyInfoContext companyInfo() {
			return getRuleContext(CompanyInfoContext.class,0);
		}
		public PtIntroHeaderContext ptIntroHeader() {
			return getRuleContext(PtIntroHeaderContext.class,0);
		}
		public PtProposalContext ptProposal() {
			return getRuleContext(PtProposalContext.class,0);
		}
		public PtHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtHeaderContext ptHeader() throws RecognitionException {
		PtHeaderContext _localctx = new PtHeaderContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_ptHeader);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			ptGreetings();
			setState(107);
			match(NEWLINE);
			setState(108);
			companyInfo();
			setState(110); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(109);
				match(NEWLINE);
				}
				}
				setState(112); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(114);
			ptIntroHeader();
			setState(115);
			match(NEWLINE);
			setState(116);
			ptProposal();
			setState(118); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(117);
				match(NEWLINE);
				}
				}
				setState(120); 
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
	public static class PtBodyContext extends ParserRuleContext {
		public PtIntroBodyContext ptIntroBody() {
			return getRuleContext(PtIntroBodyContext.class,0);
		}
		public PtEnsuranceContext ptEnsurance() {
			return getRuleContext(PtEnsuranceContext.class,0);
		}
		public PtEndingContext ptEnding() {
			return getRuleContext(PtEndingContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public PtBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtBodyContext ptBody() throws RecognitionException {
		PtBodyContext _localctx = new PtBodyContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_ptBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(122);
			ptIntroBody();
			setState(124); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(123);
				match(NEWLINE);
				}
				}
				setState(126); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(128);
			ptEnsurance();
			setState(130); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(129);
				match(NEWLINE);
				}
				}
				setState(132); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(134);
			ptEnding();
			setState(136); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(135);
				match(NEWLINE);
				}
				}
				setState(138); 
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
	public static class PtAttachmentContext extends ParserRuleContext {
		public PtAttachmentInfoContext ptAttachmentInfo() {
			return getRuleContext(PtAttachmentInfoContext.class,0);
		}
		public PtListsContext ptLists() {
			return getRuleContext(PtListsContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public PtAttachmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptAttachment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtAttachment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtAttachment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtAttachment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtAttachmentContext ptAttachment() throws RecognitionException {
		PtAttachmentContext _localctx = new PtAttachmentContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_ptAttachment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			ptAttachmentInfo();
			setState(142); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(141);
				match(NEWLINE);
				}
				}
				setState(144); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(146);
			ptLists();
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
	public static class EnHeaderContext extends ParserRuleContext {
		public EnGreetingsContext enGreetings() {
			return getRuleContext(EnGreetingsContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public CompanyInfoContext companyInfo() {
			return getRuleContext(CompanyInfoContext.class,0);
		}
		public EnIntroHeaderContext enIntroHeader() {
			return getRuleContext(EnIntroHeaderContext.class,0);
		}
		public EnProposalContext enProposal() {
			return getRuleContext(EnProposalContext.class,0);
		}
		public EnHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnHeaderContext enHeader() throws RecognitionException {
		EnHeaderContext _localctx = new EnHeaderContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_enHeader);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(148);
			enGreetings();
			setState(149);
			match(NEWLINE);
			setState(150);
			companyInfo();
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
			enIntroHeader();
			setState(157);
			match(NEWLINE);
			setState(158);
			enProposal();
			setState(160); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(159);
				match(NEWLINE);
				}
				}
				setState(162); 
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
	public static class EnBodyContext extends ParserRuleContext {
		public EnIntroBodyContext enIntroBody() {
			return getRuleContext(EnIntroBodyContext.class,0);
		}
		public EnEnsuranceContext enEnsurance() {
			return getRuleContext(EnEnsuranceContext.class,0);
		}
		public EnEndingContext enEnding() {
			return getRuleContext(EnEndingContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public EnBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnBodyContext enBody() throws RecognitionException {
		EnBodyContext _localctx = new EnBodyContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_enBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(164);
			enIntroBody();
			setState(166); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(165);
				match(NEWLINE);
				}
				}
				setState(168); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(170);
			enEnsurance();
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
			enEnding();
			setState(178); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(177);
				match(NEWLINE);
				}
				}
				setState(180); 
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
	public static class EnAttachmentContext extends ParserRuleContext {
		public EnAttachmentInfoContext enAttachmentInfo() {
			return getRuleContext(EnAttachmentInfoContext.class,0);
		}
		public EnListsContext enLists() {
			return getRuleContext(EnListsContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public EnAttachmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enAttachment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnAttachment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnAttachment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnAttachment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnAttachmentContext enAttachment() throws RecognitionException {
		EnAttachmentContext _localctx = new EnAttachmentContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_enAttachment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(182);
			enAttachmentInfo();
			setState(184); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(183);
				match(NEWLINE);
				}
				}
				setState(186); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(188);
			enLists();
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
	public static class EnVIPHeaderContext extends ParserRuleContext {
		public EnVIPGreetingsContext enVIPGreetings() {
			return getRuleContext(EnVIPGreetingsContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public CompanyInfoContext companyInfo() {
			return getRuleContext(CompanyInfoContext.class,0);
		}
		public EnIntroHeaderContext enIntroHeader() {
			return getRuleContext(EnIntroHeaderContext.class,0);
		}
		public EnProposalContext enProposal() {
			return getRuleContext(EnProposalContext.class,0);
		}
		public EnVIPHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enVIPHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnVIPHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnVIPHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnVIPHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnVIPHeaderContext enVIPHeader() throws RecognitionException {
		EnVIPHeaderContext _localctx = new EnVIPHeaderContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_enVIPHeader);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(190);
			enVIPGreetings();
			setState(191);
			match(NEWLINE);
			setState(192);
			companyInfo();
			setState(194); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(193);
				match(NEWLINE);
				}
				}
				setState(196); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(198);
			enIntroHeader();
			setState(199);
			match(NEWLINE);
			setState(200);
			enProposal();
			setState(202); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(201);
				match(NEWLINE);
				}
				}
				setState(204); 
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
	public static class EnVIPBodyContext extends ParserRuleContext {
		public EnVIPIntroBodyContext enVIPIntroBody() {
			return getRuleContext(EnVIPIntroBodyContext.class,0);
		}
		public EnEnsuranceContext enEnsurance() {
			return getRuleContext(EnEnsuranceContext.class,0);
		}
		public EnVIPEndingContext enVIPEnding() {
			return getRuleContext(EnVIPEndingContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public EnVIPBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enVIPBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnVIPBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnVIPBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnVIPBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnVIPBodyContext enVIPBody() throws RecognitionException {
		EnVIPBodyContext _localctx = new EnVIPBodyContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_enVIPBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(206);
			enVIPIntroBody();
			setState(208); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(207);
				match(NEWLINE);
				}
				}
				setState(210); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(212);
			enEnsurance();
			setState(214); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(213);
				match(NEWLINE);
				}
				}
				setState(216); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(218);
			enVIPEnding();
			setState(220); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(219);
				match(NEWLINE);
				}
				}
				setState(222); 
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
	public static class PtGreetingsContext extends ParserRuleContext {
		public PtGreetingsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptGreetings; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtGreetings(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtGreetings(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtGreetings(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtGreetingsContext ptGreetings() throws RecognitionException {
		PtGreetingsContext _localctx = new PtGreetingsContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_ptGreetings);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(224);
			match(T__0);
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
	public static class EnGreetingsContext extends ParserRuleContext {
		public EnGreetingsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enGreetings; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnGreetings(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnGreetings(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnGreetings(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnGreetingsContext enGreetings() throws RecognitionException {
		EnGreetingsContext _localctx = new EnGreetingsContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_enGreetings);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(226);
			match(T__1);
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
	public static class EnVIPGreetingsContext extends ParserRuleContext {
		public EnVIPGreetingsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enVIPGreetings; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnVIPGreetings(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnVIPGreetings(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnVIPGreetings(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnVIPGreetingsContext enVIPGreetings() throws RecognitionException {
		EnVIPGreetingsContext _localctx = new EnVIPGreetingsContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_enVIPGreetings);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(228);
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
	public static class CompanyInfoContext extends ParserRuleContext {
		public CompanyNameContext companyName() {
			return getRuleContext(CompanyNameContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public CompanyAddressContext companyAddress() {
			return getRuleContext(CompanyAddressContext.class,0);
		}
		public CompanyCodeContext companyCode() {
			return getRuleContext(CompanyCodeContext.class,0);
		}
		public RepresentativeNameContext representativeName() {
			return getRuleContext(RepresentativeNameContext.class,0);
		}
		public CompanyInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterCompanyInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitCompanyInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitCompanyInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyInfoContext companyInfo() throws RecognitionException {
		CompanyInfoContext _localctx = new CompanyInfoContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_companyInfo);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(233);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				{
				setState(230);
				representativeName();
				setState(231);
				match(NEWLINE);
				}
				break;
			}
			setState(235);
			companyName();
			setState(236);
			match(NEWLINE);
			setState(237);
			companyAddress();
			setState(238);
			match(NEWLINE);
			setState(239);
			companyCode();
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
	public static class RepresentativeNameContext extends ParserRuleContext {
		public TerminalNode NAME() { return getToken(ShowProposalParser.NAME, 0); }
		public RepresentativeNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_representativeName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterRepresentativeName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitRepresentativeName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitRepresentativeName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RepresentativeNameContext representativeName() throws RecognitionException {
		RepresentativeNameContext _localctx = new RepresentativeNameContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_representativeName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(241);
			_la = _input.LA(1);
			if ( !(_la==T__3 || _la==NAME) ) {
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
	public static class CompanyNameContext extends ParserRuleContext {
		public TerminalNode NAME() { return getToken(ShowProposalParser.NAME, 0); }
		public CompanyNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterCompanyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitCompanyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitCompanyName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyNameContext companyName() throws RecognitionException {
		CompanyNameContext _localctx = new CompanyNameContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_companyName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			_la = _input.LA(1);
			if ( !(_la==T__4 || _la==NAME) ) {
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
	public static class CompanyAddressContext extends ParserRuleContext {
		public TerminalNode STREET() { return getToken(ShowProposalParser.STREET, 0); }
		public CompanyAddressContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyAddress; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterCompanyAddress(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitCompanyAddress(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitCompanyAddress(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyAddressContext companyAddress() throws RecognitionException {
		CompanyAddressContext _localctx = new CompanyAddressContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_companyAddress);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			_la = _input.LA(1);
			if ( !(_la==T__5 || _la==STREET) ) {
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
	public static class CompanyCodeContext extends ParserRuleContext {
		public TerminalNode COMPANYCODE() { return getToken(ShowProposalParser.COMPANYCODE, 0); }
		public CompanyCodeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_companyCode; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterCompanyCode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitCompanyCode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitCompanyCode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyCodeContext companyCode() throws RecognitionException {
		CompanyCodeContext _localctx = new CompanyCodeContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_companyCode);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(247);
			_la = _input.LA(1);
			if ( !(_la==T__6 || _la==COMPANYCODE) ) {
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
	public static class PtIntroHeaderContext extends ParserRuleContext {
		public TerminalNode PTREFERENCE() { return getToken(ShowProposalParser.PTREFERENCE, 0); }
		public PtIntroHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptIntroHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtIntroHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtIntroHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtIntroHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtIntroHeaderContext ptIntroHeader() throws RecognitionException {
		PtIntroHeaderContext _localctx = new PtIntroHeaderContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_ptIntroHeader);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(249);
			match(PTREFERENCE);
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
	public static class EnIntroHeaderContext extends ParserRuleContext {
		public TerminalNode ENREFERENCE() { return getToken(ShowProposalParser.ENREFERENCE, 0); }
		public EnIntroHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enIntroHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnIntroHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnIntroHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnIntroHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnIntroHeaderContext enIntroHeader() throws RecognitionException {
		EnIntroHeaderContext _localctx = new EnIntroHeaderContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_enIntroHeader);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(251);
			match(ENREFERENCE);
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
	public static class PtProposalContext extends ParserRuleContext {
		public PtProposalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptProposal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtProposal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtProposal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtProposal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtProposalContext ptProposal() throws RecognitionException {
		PtProposalContext _localctx = new PtProposalContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_ptProposal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(253);
			match(T__7);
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
	public static class EnProposalContext extends ParserRuleContext {
		public EnProposalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enProposal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnProposal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnProposal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnProposal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnProposalContext enProposal() throws RecognitionException {
		EnProposalContext _localctx = new EnProposalContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_enProposal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(255);
			match(T__8);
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
	public static class PtIntroBodyContext extends ParserRuleContext {
		public TerminalNode NEWLINE() { return getToken(ShowProposalParser.NEWLINE, 0); }
		public TerminalNode URL() { return getToken(ShowProposalParser.URL, 0); }
		public TerminalNode PHLINK() { return getToken(ShowProposalParser.PHLINK, 0); }
		public PtIntroBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptIntroBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtIntroBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtIntroBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtIntroBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtIntroBodyContext ptIntroBody() throws RecognitionException {
		PtIntroBodyContext _localctx = new PtIntroBodyContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_ptIntroBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(257);
			match(T__9);
			setState(258);
			match(NEWLINE);
			setState(259);
			match(T__10);
			setState(260);
			_la = _input.LA(1);
			if ( !(_la==URL || _la==PHLINK) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(261);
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

	@SuppressWarnings("CheckReturnValue")
	public static class EnIntroBodyContext extends ParserRuleContext {
		public TerminalNode NEWLINE() { return getToken(ShowProposalParser.NEWLINE, 0); }
		public EnBodyPartContext enBodyPart() {
			return getRuleContext(EnBodyPartContext.class,0);
		}
		public EnIntroBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enIntroBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnIntroBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnIntroBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnIntroBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnIntroBodyContext enIntroBody() throws RecognitionException {
		EnIntroBodyContext _localctx = new EnIntroBodyContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_enIntroBody);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(263);
			match(T__12);
			setState(264);
			match(NEWLINE);
			setState(265);
			enBodyPart();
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
	public static class EnVIPIntroBodyContext extends ParserRuleContext {
		public TerminalNode ENVIPBODY() { return getToken(ShowProposalParser.ENVIPBODY, 0); }
		public TerminalNode NEWLINE() { return getToken(ShowProposalParser.NEWLINE, 0); }
		public EnBodyPartContext enBodyPart() {
			return getRuleContext(EnBodyPartContext.class,0);
		}
		public EnVIPIntroBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enVIPIntroBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnVIPIntroBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnVIPIntroBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnVIPIntroBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnVIPIntroBodyContext enVIPIntroBody() throws RecognitionException {
		EnVIPIntroBodyContext _localctx = new EnVIPIntroBodyContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_enVIPIntroBody);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(267);
			match(ENVIPBODY);
			setState(268);
			match(NEWLINE);
			setState(269);
			enBodyPart();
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
	public static class EnBodyPartContext extends ParserRuleContext {
		public TerminalNode URL() { return getToken(ShowProposalParser.URL, 0); }
		public TerminalNode PHLINK() { return getToken(ShowProposalParser.PHLINK, 0); }
		public EnBodyPartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enBodyPart; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnBodyPart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnBodyPart(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnBodyPart(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnBodyPartContext enBodyPart() throws RecognitionException {
		EnBodyPartContext _localctx = new EnBodyPartContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_enBodyPart);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(271);
			match(T__13);
			setState(272);
			_la = _input.LA(1);
			if ( !(_la==URL || _la==PHLINK) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(273);
			match(T__14);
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
	public static class PtEnsuranceContext extends ParserRuleContext {
		public TerminalNode ENSURANCEPRICE() { return getToken(ShowProposalParser.ENSURANCEPRICE, 0); }
		public PtEnsuranceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptEnsurance; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtEnsurance(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtEnsurance(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtEnsurance(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtEnsuranceContext ptEnsurance() throws RecognitionException {
		PtEnsuranceContext _localctx = new PtEnsuranceContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_ptEnsurance);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(275);
			match(T__15);
			setState(276);
			_la = _input.LA(1);
			if ( !(_la==T__16 || _la==ENSURANCEPRICE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(277);
			match(T__17);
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
	public static class EnEnsuranceContext extends ParserRuleContext {
		public TerminalNode ENSURANCEPRICE() { return getToken(ShowProposalParser.ENSURANCEPRICE, 0); }
		public EnEnsuranceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enEnsurance; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnEnsurance(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnEnsurance(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnEnsurance(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnEnsuranceContext enEnsurance() throws RecognitionException {
		EnEnsuranceContext _localctx = new EnEnsuranceContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_enEnsurance);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(279);
			match(T__18);
			setState(280);
			_la = _input.LA(1);
			if ( !(_la==T__19 || _la==ENSURANCEPRICE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(281);
			match(T__20);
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
	public static class PtEndingContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public TerminalNode NAME() { return getToken(ShowProposalParser.NAME, 0); }
		public PtEndingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptEnding; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtEnding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtEnding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtEnding(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtEndingContext ptEnding() throws RecognitionException {
		PtEndingContext _localctx = new PtEndingContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_ptEnding);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(283);
			match(T__21);
			setState(285); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(284);
				match(NEWLINE);
				}
				}
				setState(287); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(289);
			match(T__22);
			setState(291); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(290);
				match(NEWLINE);
				}
				}
				setState(293); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(295);
			match(T__23);
			setState(297); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(296);
				match(NEWLINE);
				}
				}
				setState(299); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(301);
			_la = _input.LA(1);
			if ( !(_la==T__24 || _la==NAME) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(302);
			match(NEWLINE);
			setState(303);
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
	public static class EnEndingContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public TerminalNode NAME() { return getToken(ShowProposalParser.NAME, 0); }
		public EnEndingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enEnding; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnEnding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnEnding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnEnding(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnEndingContext enEnding() throws RecognitionException {
		EnEndingContext _localctx = new EnEndingContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_enEnding);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(305);
			match(T__26);
			setState(307); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(306);
				match(NEWLINE);
				}
				}
				setState(309); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(311);
			match(T__27);
			setState(313); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(312);
				match(NEWLINE);
				}
				}
				setState(315); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(317);
			match(T__28);
			setState(319); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(318);
				match(NEWLINE);
				}
				}
				setState(321); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(323);
			_la = _input.LA(1);
			if ( !(_la==T__24 || _la==NAME) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(324);
			match(NEWLINE);
			setState(325);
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
	public static class EnVIPEndingContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public TerminalNode NAME() { return getToken(ShowProposalParser.NAME, 0); }
		public EnVIPEndingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enVIPEnding; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnVIPEnding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnVIPEnding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnVIPEnding(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnVIPEndingContext enVIPEnding() throws RecognitionException {
		EnVIPEndingContext _localctx = new EnVIPEndingContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_enVIPEnding);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(327);
			match(T__29);
			setState(329); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(328);
				match(NEWLINE);
				}
				}
				setState(331); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(333);
			match(T__28);
			setState(335); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(334);
				match(NEWLINE);
				}
				}
				setState(337); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(339);
			_la = _input.LA(1);
			if ( !(_la==T__24 || _la==NAME) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(340);
			match(NEWLINE);
			setState(341);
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
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public PageBreakContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pageBreak; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPageBreak(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPageBreak(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPageBreak(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PageBreakContext pageBreak() throws RecognitionException {
		PageBreakContext _localctx = new PageBreakContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_pageBreak);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(343);
			_la = _input.LA(1);
			if ( !(_la==T__30 || _la==T__31) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(345); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(344);
				match(NEWLINE);
				}
				}
				setState(347); 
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
	public static class PtAttachmentInfoContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public TerminalNode PTDURATION() { return getToken(ShowProposalParser.PTDURATION, 0); }
		public TerminalNode DIGITS() { return getToken(ShowProposalParser.DIGITS, 0); }
		public TerminalNode COORDINATES() { return getToken(ShowProposalParser.COORDINATES, 0); }
		public TerminalNode DATE() { return getToken(ShowProposalParser.DATE, 0); }
		public TerminalNode TIME() { return getToken(ShowProposalParser.TIME, 0); }
		public PtAttachmentInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptAttachmentInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtAttachmentInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtAttachmentInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtAttachmentInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtAttachmentInfoContext ptAttachmentInfo() throws RecognitionException {
		PtAttachmentInfoContext _localctx = new PtAttachmentInfoContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_ptAttachmentInfo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(349);
			match(T__32);
			setState(350);
			_la = _input.LA(1);
			if ( !(_la==T__33 || _la==DIGITS) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(352); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(351);
				match(NEWLINE);
				}
				}
				setState(354); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(356);
			match(T__34);
			setState(357);
			_la = _input.LA(1);
			if ( !(_la==T__35 || _la==COORDINATES) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(358);
			match(NEWLINE);
			setState(359);
			match(T__36);
			setState(360);
			_la = _input.LA(1);
			if ( !(_la==T__37 || _la==DATE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(361);
			match(NEWLINE);
			setState(362);
			match(T__38);
			setState(363);
			_la = _input.LA(1);
			if ( !(_la==T__39 || _la==TIME) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(364);
			match(NEWLINE);
			setState(365);
			match(T__40);
			setState(366);
			match(PTDURATION);
			setState(367);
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
	public static class EnAttachmentInfoContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public TerminalNode DIGITS() { return getToken(ShowProposalParser.DIGITS, 0); }
		public TerminalNode COORDINATES() { return getToken(ShowProposalParser.COORDINATES, 0); }
		public TerminalNode DATE() { return getToken(ShowProposalParser.DATE, 0); }
		public TerminalNode TIME() { return getToken(ShowProposalParser.TIME, 0); }
		public TerminalNode ENDURATION() { return getToken(ShowProposalParser.ENDURATION, 0); }
		public TerminalNode PHDURATION() { return getToken(ShowProposalParser.PHDURATION, 0); }
		public EnAttachmentInfoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enAttachmentInfo; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnAttachmentInfo(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnAttachmentInfo(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnAttachmentInfo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnAttachmentInfoContext enAttachmentInfo() throws RecognitionException {
		EnAttachmentInfoContext _localctx = new EnAttachmentInfoContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_enAttachmentInfo);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(369);
			match(T__41);
			setState(370);
			_la = _input.LA(1);
			if ( !(_la==T__33 || _la==DIGITS) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(372); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(371);
				match(NEWLINE);
				}
				}
				setState(374); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			setState(376);
			match(T__42);
			setState(377);
			_la = _input.LA(1);
			if ( !(_la==T__35 || _la==COORDINATES) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(378);
			match(NEWLINE);
			setState(379);
			match(T__43);
			setState(380);
			_la = _input.LA(1);
			if ( !(_la==T__37 || _la==DATE) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(381);
			match(NEWLINE);
			setState(382);
			match(T__44);
			setState(383);
			_la = _input.LA(1);
			if ( !(_la==T__39 || _la==TIME) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(384);
			match(NEWLINE);
			setState(385);
			match(T__45);
			setState(386);
			_la = _input.LA(1);
			if ( !(_la==ENDURATION || _la==PHDURATION) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(387);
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
	public static class PtListsContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public DroneListContext droneList() {
			return getRuleContext(DroneListContext.class,0);
		}
		public FigureListContext figureList() {
			return getRuleContext(FigureListContext.class,0);
		}
		public PtListsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ptLists; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterPtLists(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitPtLists(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitPtLists(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PtListsContext ptLists() throws RecognitionException {
		PtListsContext _localctx = new PtListsContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_ptLists);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(389);
			match(T__46);
			setState(390);
			match(NEWLINE);
			setState(391);
			droneList();
			setState(392);
			match(T__47);
			setState(393);
			match(NEWLINE);
			setState(394);
			figureList();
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
	public static class EnListsContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public DroneListContext droneList() {
			return getRuleContext(DroneListContext.class,0);
		}
		public FigureListContext figureList() {
			return getRuleContext(FigureListContext.class,0);
		}
		public EnListsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enLists; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterEnLists(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitEnLists(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitEnLists(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnListsContext enLists() throws RecognitionException {
		EnListsContext _localctx = new EnListsContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_enLists);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(396);
			match(T__48);
			setState(397);
			match(NEWLINE);
			setState(398);
			droneList();
			setState(399);
			match(T__49);
			setState(400);
			match(NEWLINE);
			setState(401);
			figureList();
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
	public static class DroneLineContext extends ParserRuleContext {
		public TerminalNode DRONEUNITS() { return getToken(ShowProposalParser.DRONEUNITS, 0); }
		public TerminalNode NEWLINE() { return getToken(ShowProposalParser.NEWLINE, 0); }
		public TerminalNode NAME() { return getToken(ShowProposalParser.NAME, 0); }
		public TerminalNode MODELFIGURESNAME() { return getToken(ShowProposalParser.MODELFIGURESNAME, 0); }
		public TerminalNode PHMODELNAME() { return getToken(ShowProposalParser.PHMODELNAME, 0); }
		public DroneLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterDroneLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitDroneLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitDroneLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneLineContext droneLine() throws RecognitionException {
		DroneLineContext _localctx = new DroneLineContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_droneLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(403);
			_la = _input.LA(1);
			if ( !(((((_la - 57)) & ~0x3f) == 0 && ((1L << (_la - 57)) & 557057L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(404);
			match(T__50);
			setState(405);
			match(DRONEUNITS);
			setState(406);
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
	public static class DroneListContext extends ParserRuleContext {
		public List<DroneLineContext> droneLine() {
			return getRuleContexts(DroneLineContext.class);
		}
		public DroneLineContext droneLine(int i) {
			return getRuleContext(DroneLineContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalParser.NEWLINE, i);
		}
		public DroneListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterDroneList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitDroneList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitDroneList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneListContext droneList() throws RecognitionException {
		DroneListContext _localctx = new DroneListContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_droneList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(409); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(408);
				droneLine();
				}
				}
				setState(411); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( ((((_la - 57)) & ~0x3f) == 0 && ((1L << (_la - 57)) & 557057L) != 0) );
			setState(414);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__51) {
				{
				setState(413);
				match(T__51);
				}
			}

			setState(417); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(416);
				match(NEWLINE);
				}
				}
				setState(419); 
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
	public static class FigureLineContext extends ParserRuleContext {
		public TerminalNode DIGITS() { return getToken(ShowProposalParser.DIGITS, 0); }
		public TerminalNode PHPOSITION() { return getToken(ShowProposalParser.PHPOSITION, 0); }
		public TerminalNode NAME() { return getToken(ShowProposalParser.NAME, 0); }
		public TerminalNode MODELFIGURESNAME() { return getToken(ShowProposalParser.MODELFIGURESNAME, 0); }
		public TerminalNode NEWLINE() { return getToken(ShowProposalParser.NEWLINE, 0); }
		public FigureLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterFigureLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitFigureLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitFigureLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureLineContext figureLine() throws RecognitionException {
		FigureLineContext _localctx = new FigureLineContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_figureLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(421);
			_la = _input.LA(1);
			if ( !(_la==DIGITS || _la==PHPOSITION) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(422);
			match(T__50);
			setState(423);
			_la = _input.LA(1);
			if ( !(((((_la - 53)) & ~0x3f) == 0 && ((1L << (_la - 53)) & 8388625L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(425);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NEWLINE) {
				{
				setState(424);
				match(NEWLINE);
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
	public static class FigureListContext extends ParserRuleContext {
		public List<FigureLineContext> figureLine() {
			return getRuleContexts(FigureLineContext.class);
		}
		public FigureLineContext figureLine(int i) {
			return getRuleContext(FigureLineContext.class,i);
		}
		public FigureListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).enterFigureList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalListener ) ((ShowProposalListener)listener).exitFigureList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalVisitor ) return ((ShowProposalVisitor<? extends T>)visitor).visitFigureList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureListContext figureList() throws RecognitionException {
		FigureListContext _localctx = new FigureListContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_figureList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(428); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(427);
				figureLine();
				}
				}
				setState(430); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==DIGITS || _la==PHPOSITION );
			setState(433);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__51) {
				{
				setState(432);
				match(T__51);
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

	public static final String _serializedATN =
		"\u0004\u0001T\u01b4\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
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
		"(\u0007(\u0002)\u0007)\u0001\u0000\u0001\u0000\u0001\u0000\u0003\u0000"+
		"X\b\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0004\u0004o\b\u0004"+
		"\u000b\u0004\f\u0004p\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0004\u0004w\b\u0004\u000b\u0004\f\u0004x\u0001\u0005\u0001\u0005\u0004"+
		"\u0005}\b\u0005\u000b\u0005\f\u0005~\u0001\u0005\u0001\u0005\u0004\u0005"+
		"\u0083\b\u0005\u000b\u0005\f\u0005\u0084\u0001\u0005\u0001\u0005\u0004"+
		"\u0005\u0089\b\u0005\u000b\u0005\f\u0005\u008a\u0001\u0006\u0001\u0006"+
		"\u0004\u0006\u008f\b\u0006\u000b\u0006\f\u0006\u0090\u0001\u0006\u0001"+
		"\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0004\u0007\u0099"+
		"\b\u0007\u000b\u0007\f\u0007\u009a\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0004\u0007\u00a1\b\u0007\u000b\u0007\f\u0007\u00a2\u0001"+
		"\b\u0001\b\u0004\b\u00a7\b\b\u000b\b\f\b\u00a8\u0001\b\u0001\b\u0004\b"+
		"\u00ad\b\b\u000b\b\f\b\u00ae\u0001\b\u0001\b\u0004\b\u00b3\b\b\u000b\b"+
		"\f\b\u00b4\u0001\t\u0001\t\u0004\t\u00b9\b\t\u000b\t\f\t\u00ba\u0001\t"+
		"\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0004\n\u00c3\b\n\u000b\n\f\n"+
		"\u00c4\u0001\n\u0001\n\u0001\n\u0001\n\u0004\n\u00cb\b\n\u000b\n\f\n\u00cc"+
		"\u0001\u000b\u0001\u000b\u0004\u000b\u00d1\b\u000b\u000b\u000b\f\u000b"+
		"\u00d2\u0001\u000b\u0001\u000b\u0004\u000b\u00d7\b\u000b\u000b\u000b\f"+
		"\u000b\u00d8\u0001\u000b\u0001\u000b\u0004\u000b\u00dd\b\u000b\u000b\u000b"+
		"\f\u000b\u00de\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u00ea\b\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010"+
		"\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0013"+
		"\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0001\u0016"+
		"\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001e"+
		"\u0001\u001e\u0004\u001e\u011e\b\u001e\u000b\u001e\f\u001e\u011f\u0001"+
		"\u001e\u0001\u001e\u0004\u001e\u0124\b\u001e\u000b\u001e\f\u001e\u0125"+
		"\u0001\u001e\u0001\u001e\u0004\u001e\u012a\b\u001e\u000b\u001e\f\u001e"+
		"\u012b\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001"+
		"\u001f\u0004\u001f\u0134\b\u001f\u000b\u001f\f\u001f\u0135\u0001\u001f"+
		"\u0001\u001f\u0004\u001f\u013a\b\u001f\u000b\u001f\f\u001f\u013b\u0001"+
		"\u001f\u0001\u001f\u0004\u001f\u0140\b\u001f\u000b\u001f\f\u001f\u0141"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001 \u0001 \u0004 "+
		"\u014a\b \u000b \f \u014b\u0001 \u0001 \u0004 \u0150\b \u000b \f \u0151"+
		"\u0001 \u0001 \u0001 \u0001 \u0001!\u0001!\u0004!\u015a\b!\u000b!\f!\u015b"+
		"\u0001\"\u0001\"\u0001\"\u0004\"\u0161\b\"\u000b\"\f\"\u0162\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001#\u0001#\u0001#\u0004#\u0175\b#\u000b#\f#\u0176"+
		"\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001\'\u0004\'\u019a\b\'\u000b\'\f\'\u019b\u0001\'\u0003"+
		"\'\u019f\b\'\u0001\'\u0004\'\u01a2\b\'\u000b\'\f\'\u01a3\u0001(\u0001"+
		"(\u0001(\u0001(\u0003(\u01aa\b(\u0001)\u0004)\u01ad\b)\u000b)\f)\u01ae"+
		"\u0001)\u0003)\u01b2\b)\u0001)\u0000\u0000*\u0000\u0002\u0004\u0006\b"+
		"\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02"+
		"468:<>@BDFHJLNPR\u0000\u0011\u0002\u0000\u0004\u000499\u0002\u0000\u0005"+
		"\u000599\u0002\u0000\u0006\u0006MM\u0002\u0000\u0007\u0007KK\u0002\u0000"+
		"88JJ\u0002\u0000\u0011\u0011::\u0002\u0000\u0014\u0014::\u0002\u0000\u0019"+
		"\u001999\u0001\u0000\u001f \u0002\u0000\"\"66\u0002\u0000$$77\u0002\u0000"+
		"&&OO\u0002\u0000((PP\u0002\u0000@@EE\u0003\u000099HHLL\u0002\u000066I"+
		"I\u0003\u00005599LL\u01ae\u0000W\u0001\u0000\u0000\u0000\u0002[\u0001"+
		"\u0000\u0000\u0000\u0004`\u0001\u0000\u0000\u0000\u0006e\u0001\u0000\u0000"+
		"\u0000\bj\u0001\u0000\u0000\u0000\nz\u0001\u0000\u0000\u0000\f\u008c\u0001"+
		"\u0000\u0000\u0000\u000e\u0094\u0001\u0000\u0000\u0000\u0010\u00a4\u0001"+
		"\u0000\u0000\u0000\u0012\u00b6\u0001\u0000\u0000\u0000\u0014\u00be\u0001"+
		"\u0000\u0000\u0000\u0016\u00ce\u0001\u0000\u0000\u0000\u0018\u00e0\u0001"+
		"\u0000\u0000\u0000\u001a\u00e2\u0001\u0000\u0000\u0000\u001c\u00e4\u0001"+
		"\u0000\u0000\u0000\u001e\u00e9\u0001\u0000\u0000\u0000 \u00f1\u0001\u0000"+
		"\u0000\u0000\"\u00f3\u0001\u0000\u0000\u0000$\u00f5\u0001\u0000\u0000"+
		"\u0000&\u00f7\u0001\u0000\u0000\u0000(\u00f9\u0001\u0000\u0000\u0000*"+
		"\u00fb\u0001\u0000\u0000\u0000,\u00fd\u0001\u0000\u0000\u0000.\u00ff\u0001"+
		"\u0000\u0000\u00000\u0101\u0001\u0000\u0000\u00002\u0107\u0001\u0000\u0000"+
		"\u00004\u010b\u0001\u0000\u0000\u00006\u010f\u0001\u0000\u0000\u00008"+
		"\u0113\u0001\u0000\u0000\u0000:\u0117\u0001\u0000\u0000\u0000<\u011b\u0001"+
		"\u0000\u0000\u0000>\u0131\u0001\u0000\u0000\u0000@\u0147\u0001\u0000\u0000"+
		"\u0000B\u0157\u0001\u0000\u0000\u0000D\u015d\u0001\u0000\u0000\u0000F"+
		"\u0171\u0001\u0000\u0000\u0000H\u0185\u0001\u0000\u0000\u0000J\u018c\u0001"+
		"\u0000\u0000\u0000L\u0193\u0001\u0000\u0000\u0000N\u0199\u0001\u0000\u0000"+
		"\u0000P\u01a5\u0001\u0000\u0000\u0000R\u01ac\u0001\u0000\u0000\u0000T"+
		"X\u0003\u0002\u0001\u0000UX\u0003\u0004\u0002\u0000VX\u0003\u0006\u0003"+
		"\u0000WT\u0001\u0000\u0000\u0000WU\u0001\u0000\u0000\u0000WV\u0001\u0000"+
		"\u0000\u0000XY\u0001\u0000\u0000\u0000YZ\u0005\u0000\u0000\u0001Z\u0001"+
		"\u0001\u0000\u0000\u0000[\\\u0003\b\u0004\u0000\\]\u0003\n\u0005\u0000"+
		"]^\u0003B!\u0000^_\u0003\f\u0006\u0000_\u0003\u0001\u0000\u0000\u0000"+
		"`a\u0003\u000e\u0007\u0000ab\u0003\u0010\b\u0000bc\u0003B!\u0000cd\u0003"+
		"\u0012\t\u0000d\u0005\u0001\u0000\u0000\u0000ef\u0003\u0014\n\u0000fg"+
		"\u0003\u0016\u000b\u0000gh\u0003B!\u0000hi\u0003\u0012\t\u0000i\u0007"+
		"\u0001\u0000\u0000\u0000jk\u0003\u0018\f\u0000kl\u0005T\u0000\u0000ln"+
		"\u0003\u001e\u000f\u0000mo\u0005T\u0000\u0000nm\u0001\u0000\u0000\u0000"+
		"op\u0001\u0000\u0000\u0000pn\u0001\u0000\u0000\u0000pq\u0001\u0000\u0000"+
		"\u0000qr\u0001\u0000\u0000\u0000rs\u0003(\u0014\u0000st\u0005T\u0000\u0000"+
		"tv\u0003,\u0016\u0000uw\u0005T\u0000\u0000vu\u0001\u0000\u0000\u0000w"+
		"x\u0001\u0000\u0000\u0000xv\u0001\u0000\u0000\u0000xy\u0001\u0000\u0000"+
		"\u0000y\t\u0001\u0000\u0000\u0000z|\u00030\u0018\u0000{}\u0005T\u0000"+
		"\u0000|{\u0001\u0000\u0000\u0000}~\u0001\u0000\u0000\u0000~|\u0001\u0000"+
		"\u0000\u0000~\u007f\u0001\u0000\u0000\u0000\u007f\u0080\u0001\u0000\u0000"+
		"\u0000\u0080\u0082\u00038\u001c\u0000\u0081\u0083\u0005T\u0000\u0000\u0082"+
		"\u0081\u0001\u0000\u0000\u0000\u0083\u0084\u0001\u0000\u0000\u0000\u0084"+
		"\u0082\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000\u0000\u0000\u0085"+
		"\u0086\u0001\u0000\u0000\u0000\u0086\u0088\u0003<\u001e\u0000\u0087\u0089"+
		"\u0005T\u0000\u0000\u0088\u0087\u0001\u0000\u0000\u0000\u0089\u008a\u0001"+
		"\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000\u008a\u008b\u0001"+
		"\u0000\u0000\u0000\u008b\u000b\u0001\u0000\u0000\u0000\u008c\u008e\u0003"+
		"D\"\u0000\u008d\u008f\u0005T\u0000\u0000\u008e\u008d\u0001\u0000\u0000"+
		"\u0000\u008f\u0090\u0001\u0000\u0000\u0000\u0090\u008e\u0001\u0000\u0000"+
		"\u0000\u0090\u0091\u0001\u0000\u0000\u0000\u0091\u0092\u0001\u0000\u0000"+
		"\u0000\u0092\u0093\u0003H$\u0000\u0093\r\u0001\u0000\u0000\u0000\u0094"+
		"\u0095\u0003\u001a\r\u0000\u0095\u0096\u0005T\u0000\u0000\u0096\u0098"+
		"\u0003\u001e\u000f\u0000\u0097\u0099\u0005T\u0000\u0000\u0098\u0097\u0001"+
		"\u0000\u0000\u0000\u0099\u009a\u0001\u0000\u0000\u0000\u009a\u0098\u0001"+
		"\u0000\u0000\u0000\u009a\u009b\u0001\u0000\u0000\u0000\u009b\u009c\u0001"+
		"\u0000\u0000\u0000\u009c\u009d\u0003*\u0015\u0000\u009d\u009e\u0005T\u0000"+
		"\u0000\u009e\u00a0\u0003.\u0017\u0000\u009f\u00a1\u0005T\u0000\u0000\u00a0"+
		"\u009f\u0001\u0000\u0000\u0000\u00a1\u00a2\u0001\u0000\u0000\u0000\u00a2"+
		"\u00a0\u0001\u0000\u0000\u0000\u00a2\u00a3\u0001\u0000\u0000\u0000\u00a3"+
		"\u000f\u0001\u0000\u0000\u0000\u00a4\u00a6\u00032\u0019\u0000\u00a5\u00a7"+
		"\u0005T\u0000\u0000\u00a6\u00a5\u0001\u0000\u0000\u0000\u00a7\u00a8\u0001"+
		"\u0000\u0000\u0000\u00a8\u00a6\u0001\u0000\u0000\u0000\u00a8\u00a9\u0001"+
		"\u0000\u0000\u0000\u00a9\u00aa\u0001\u0000\u0000\u0000\u00aa\u00ac\u0003"+
		":\u001d\u0000\u00ab\u00ad\u0005T\u0000\u0000\u00ac\u00ab\u0001\u0000\u0000"+
		"\u0000\u00ad\u00ae\u0001\u0000\u0000\u0000\u00ae\u00ac\u0001\u0000\u0000"+
		"\u0000\u00ae\u00af\u0001\u0000\u0000\u0000\u00af\u00b0\u0001\u0000\u0000"+
		"\u0000\u00b0\u00b2\u0003>\u001f\u0000\u00b1\u00b3\u0005T\u0000\u0000\u00b2"+
		"\u00b1\u0001\u0000\u0000\u0000\u00b3\u00b4\u0001\u0000\u0000\u0000\u00b4"+
		"\u00b2\u0001\u0000\u0000\u0000\u00b4\u00b5\u0001\u0000\u0000\u0000\u00b5"+
		"\u0011\u0001\u0000\u0000\u0000\u00b6\u00b8\u0003F#\u0000\u00b7\u00b9\u0005"+
		"T\u0000\u0000\u00b8\u00b7\u0001\u0000\u0000\u0000\u00b9\u00ba\u0001\u0000"+
		"\u0000\u0000\u00ba\u00b8\u0001\u0000\u0000\u0000\u00ba\u00bb\u0001\u0000"+
		"\u0000\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00bd\u0003J%\u0000"+
		"\u00bd\u0013\u0001\u0000\u0000\u0000\u00be\u00bf\u0003\u001c\u000e\u0000"+
		"\u00bf\u00c0\u0005T\u0000\u0000\u00c0\u00c2\u0003\u001e\u000f\u0000\u00c1"+
		"\u00c3\u0005T\u0000\u0000\u00c2\u00c1\u0001\u0000\u0000\u0000\u00c3\u00c4"+
		"\u0001\u0000\u0000\u0000\u00c4\u00c2\u0001\u0000\u0000\u0000\u00c4\u00c5"+
		"\u0001\u0000\u0000\u0000\u00c5\u00c6\u0001\u0000\u0000\u0000\u00c6\u00c7"+
		"\u0003*\u0015\u0000\u00c7\u00c8\u0005T\u0000\u0000\u00c8\u00ca\u0003."+
		"\u0017\u0000\u00c9\u00cb\u0005T\u0000\u0000\u00ca\u00c9\u0001\u0000\u0000"+
		"\u0000\u00cb\u00cc\u0001\u0000\u0000\u0000\u00cc\u00ca\u0001\u0000\u0000"+
		"\u0000\u00cc\u00cd\u0001\u0000\u0000\u0000\u00cd\u0015\u0001\u0000\u0000"+
		"\u0000\u00ce\u00d0\u00034\u001a\u0000\u00cf\u00d1\u0005T\u0000\u0000\u00d0"+
		"\u00cf\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001\u0000\u0000\u0000\u00d2"+
		"\u00d0\u0001\u0000\u0000\u0000\u00d2\u00d3\u0001\u0000\u0000\u0000\u00d3"+
		"\u00d4\u0001\u0000\u0000\u0000\u00d4\u00d6\u0003:\u001d\u0000\u00d5\u00d7"+
		"\u0005T\u0000\u0000\u00d6\u00d5\u0001\u0000\u0000\u0000\u00d7\u00d8\u0001"+
		"\u0000\u0000\u0000\u00d8\u00d6\u0001\u0000\u0000\u0000\u00d8\u00d9\u0001"+
		"\u0000\u0000\u0000\u00d9\u00da\u0001\u0000\u0000\u0000\u00da\u00dc\u0003"+
		"@ \u0000\u00db\u00dd\u0005T\u0000\u0000\u00dc\u00db\u0001\u0000\u0000"+
		"\u0000\u00dd\u00de\u0001\u0000\u0000\u0000\u00de\u00dc\u0001\u0000\u0000"+
		"\u0000\u00de\u00df\u0001\u0000\u0000\u0000\u00df\u0017\u0001\u0000\u0000"+
		"\u0000\u00e0\u00e1\u0005\u0001\u0000\u0000\u00e1\u0019\u0001\u0000\u0000"+
		"\u0000\u00e2\u00e3\u0005\u0002\u0000\u0000\u00e3\u001b\u0001\u0000\u0000"+
		"\u0000\u00e4\u00e5\u0005\u0003\u0000\u0000\u00e5\u001d\u0001\u0000\u0000"+
		"\u0000\u00e6\u00e7\u0003 \u0010\u0000\u00e7\u00e8\u0005T\u0000\u0000\u00e8"+
		"\u00ea\u0001\u0000\u0000\u0000\u00e9\u00e6\u0001\u0000\u0000\u0000\u00e9"+
		"\u00ea\u0001\u0000\u0000\u0000\u00ea\u00eb\u0001\u0000\u0000\u0000\u00eb"+
		"\u00ec\u0003\"\u0011\u0000\u00ec\u00ed\u0005T\u0000\u0000\u00ed\u00ee"+
		"\u0003$\u0012\u0000\u00ee\u00ef\u0005T\u0000\u0000\u00ef\u00f0\u0003&"+
		"\u0013\u0000\u00f0\u001f\u0001\u0000\u0000\u0000\u00f1\u00f2\u0007\u0000"+
		"\u0000\u0000\u00f2!\u0001\u0000\u0000\u0000\u00f3\u00f4\u0007\u0001\u0000"+
		"\u0000\u00f4#\u0001\u0000\u0000\u0000\u00f5\u00f6\u0007\u0002\u0000\u0000"+
		"\u00f6%\u0001\u0000\u0000\u0000\u00f7\u00f8\u0007\u0003\u0000\u0000\u00f8"+
		"\'\u0001\u0000\u0000\u0000\u00f9\u00fa\u0005;\u0000\u0000\u00fa)\u0001"+
		"\u0000\u0000\u0000\u00fb\u00fc\u0005<\u0000\u0000\u00fc+\u0001\u0000\u0000"+
		"\u0000\u00fd\u00fe\u0005\b\u0000\u0000\u00fe-\u0001\u0000\u0000\u0000"+
		"\u00ff\u0100\u0005\t\u0000\u0000\u0100/\u0001\u0000\u0000\u0000\u0101"+
		"\u0102\u0005\n\u0000\u0000\u0102\u0103\u0005T\u0000\u0000\u0103\u0104"+
		"\u0005\u000b\u0000\u0000\u0104\u0105\u0007\u0004\u0000\u0000\u0105\u0106"+
		"\u0005\f\u0000\u0000\u01061\u0001\u0000\u0000\u0000\u0107\u0108\u0005"+
		"\r\u0000\u0000\u0108\u0109\u0005T\u0000\u0000\u0109\u010a\u00036\u001b"+
		"\u0000\u010a3\u0001\u0000\u0000\u0000\u010b\u010c\u0005B\u0000\u0000\u010c"+
		"\u010d\u0005T\u0000\u0000\u010d\u010e\u00036\u001b\u0000\u010e5\u0001"+
		"\u0000\u0000\u0000\u010f\u0110\u0005\u000e\u0000\u0000\u0110\u0111\u0007"+
		"\u0004\u0000\u0000\u0111\u0112\u0005\u000f\u0000\u0000\u01127\u0001\u0000"+
		"\u0000\u0000\u0113\u0114\u0005\u0010\u0000\u0000\u0114\u0115\u0007\u0005"+
		"\u0000\u0000\u0115\u0116\u0005\u0012\u0000\u0000\u01169\u0001\u0000\u0000"+
		"\u0000\u0117\u0118\u0005\u0013\u0000\u0000\u0118\u0119\u0007\u0006\u0000"+
		"\u0000\u0119\u011a\u0005\u0015\u0000\u0000\u011a;\u0001\u0000\u0000\u0000"+
		"\u011b\u011d\u0005\u0016\u0000\u0000\u011c\u011e\u0005T\u0000\u0000\u011d"+
		"\u011c\u0001\u0000\u0000\u0000\u011e\u011f\u0001\u0000\u0000\u0000\u011f"+
		"\u011d\u0001\u0000\u0000\u0000\u011f\u0120\u0001\u0000\u0000\u0000\u0120"+
		"\u0121\u0001\u0000\u0000\u0000\u0121\u0123\u0005\u0017\u0000\u0000\u0122"+
		"\u0124\u0005T\u0000\u0000\u0123\u0122\u0001\u0000\u0000\u0000\u0124\u0125"+
		"\u0001\u0000\u0000\u0000\u0125\u0123\u0001\u0000\u0000\u0000\u0125\u0126"+
		"\u0001\u0000\u0000\u0000\u0126\u0127\u0001\u0000\u0000\u0000\u0127\u0129"+
		"\u0005\u0018\u0000\u0000\u0128\u012a\u0005T\u0000\u0000\u0129\u0128\u0001"+
		"\u0000\u0000\u0000\u012a\u012b\u0001\u0000\u0000\u0000\u012b\u0129\u0001"+
		"\u0000\u0000\u0000\u012b\u012c\u0001\u0000\u0000\u0000\u012c\u012d\u0001"+
		"\u0000\u0000\u0000\u012d\u012e\u0007\u0007\u0000\u0000\u012e\u012f\u0005"+
		"T\u0000\u0000\u012f\u0130\u0005\u001a\u0000\u0000\u0130=\u0001\u0000\u0000"+
		"\u0000\u0131\u0133\u0005\u001b\u0000\u0000\u0132\u0134\u0005T\u0000\u0000"+
		"\u0133\u0132\u0001\u0000\u0000\u0000\u0134\u0135\u0001\u0000\u0000\u0000"+
		"\u0135\u0133\u0001\u0000\u0000\u0000\u0135\u0136\u0001\u0000\u0000\u0000"+
		"\u0136\u0137\u0001\u0000\u0000\u0000\u0137\u0139\u0005\u001c\u0000\u0000"+
		"\u0138\u013a\u0005T\u0000\u0000\u0139\u0138\u0001\u0000\u0000\u0000\u013a"+
		"\u013b\u0001\u0000\u0000\u0000\u013b\u0139\u0001\u0000\u0000\u0000\u013b"+
		"\u013c\u0001\u0000\u0000\u0000\u013c\u013d\u0001\u0000\u0000\u0000\u013d"+
		"\u013f\u0005\u001d\u0000\u0000\u013e\u0140\u0005T\u0000\u0000\u013f\u013e"+
		"\u0001\u0000\u0000\u0000\u0140\u0141\u0001\u0000\u0000\u0000\u0141\u013f"+
		"\u0001\u0000\u0000\u0000\u0141\u0142\u0001\u0000\u0000\u0000\u0142\u0143"+
		"\u0001\u0000\u0000\u0000\u0143\u0144\u0007\u0007\u0000\u0000\u0144\u0145"+
		"\u0005T\u0000\u0000\u0145\u0146\u0005\u001a\u0000\u0000\u0146?\u0001\u0000"+
		"\u0000\u0000\u0147\u0149\u0005\u001e\u0000\u0000\u0148\u014a\u0005T\u0000"+
		"\u0000\u0149\u0148\u0001\u0000\u0000\u0000\u014a\u014b\u0001\u0000\u0000"+
		"\u0000\u014b\u0149\u0001\u0000\u0000\u0000\u014b\u014c\u0001\u0000\u0000"+
		"\u0000\u014c\u014d\u0001\u0000\u0000\u0000\u014d\u014f\u0005\u001d\u0000"+
		"\u0000\u014e\u0150\u0005T\u0000\u0000\u014f\u014e\u0001\u0000\u0000\u0000"+
		"\u0150\u0151\u0001\u0000\u0000\u0000\u0151\u014f\u0001\u0000\u0000\u0000"+
		"\u0151\u0152\u0001\u0000\u0000\u0000\u0152\u0153\u0001\u0000\u0000\u0000"+
		"\u0153\u0154\u0007\u0007\u0000\u0000\u0154\u0155\u0005T\u0000\u0000\u0155"+
		"\u0156\u0005\u001a\u0000\u0000\u0156A\u0001\u0000\u0000\u0000\u0157\u0159"+
		"\u0007\b\u0000\u0000\u0158\u015a\u0005T\u0000\u0000\u0159\u0158\u0001"+
		"\u0000\u0000\u0000\u015a\u015b\u0001\u0000\u0000\u0000\u015b\u0159\u0001"+
		"\u0000\u0000\u0000\u015b\u015c\u0001\u0000\u0000\u0000\u015cC\u0001\u0000"+
		"\u0000\u0000\u015d\u015e\u0005!\u0000\u0000\u015e\u0160\u0007\t\u0000"+
		"\u0000\u015f\u0161\u0005T\u0000\u0000\u0160\u015f\u0001\u0000\u0000\u0000"+
		"\u0161\u0162\u0001\u0000\u0000\u0000\u0162\u0160\u0001\u0000\u0000\u0000"+
		"\u0162\u0163\u0001\u0000\u0000\u0000\u0163\u0164\u0001\u0000\u0000\u0000"+
		"\u0164\u0165\u0005#\u0000\u0000\u0165\u0166\u0007\n\u0000\u0000\u0166"+
		"\u0167\u0005T\u0000\u0000\u0167\u0168\u0005%\u0000\u0000\u0168\u0169\u0007"+
		"\u000b\u0000\u0000\u0169\u016a\u0005T\u0000\u0000\u016a\u016b\u0005\'"+
		"\u0000\u0000\u016b\u016c\u0007\f\u0000\u0000\u016c\u016d\u0005T\u0000"+
		"\u0000\u016d\u016e\u0005)\u0000\u0000\u016e\u016f\u0005=\u0000\u0000\u016f"+
		"\u0170\u0005T\u0000\u0000\u0170E\u0001\u0000\u0000\u0000\u0171\u0172\u0005"+
		"*\u0000\u0000\u0172\u0174\u0007\t\u0000\u0000\u0173\u0175\u0005T\u0000"+
		"\u0000\u0174\u0173\u0001\u0000\u0000\u0000\u0175\u0176\u0001\u0000\u0000"+
		"\u0000\u0176\u0174\u0001\u0000\u0000\u0000\u0176\u0177\u0001\u0000\u0000"+
		"\u0000\u0177\u0178\u0001\u0000\u0000\u0000\u0178\u0179\u0005+\u0000\u0000"+
		"\u0179\u017a\u0007\n\u0000\u0000\u017a\u017b\u0005T\u0000\u0000\u017b"+
		"\u017c\u0005,\u0000\u0000\u017c\u017d\u0007\u000b\u0000\u0000\u017d\u017e"+
		"\u0005T\u0000\u0000\u017e\u017f\u0005-\u0000\u0000\u017f\u0180\u0007\f"+
		"\u0000\u0000\u0180\u0181\u0005T\u0000\u0000\u0181\u0182\u0005.\u0000\u0000"+
		"\u0182\u0183\u0007\r\u0000\u0000\u0183\u0184\u0005T\u0000\u0000\u0184"+
		"G\u0001\u0000\u0000\u0000\u0185\u0186\u0005/\u0000\u0000\u0186\u0187\u0005"+
		"T\u0000\u0000\u0187\u0188\u0003N\'\u0000\u0188\u0189\u00050\u0000\u0000"+
		"\u0189\u018a\u0005T\u0000\u0000\u018a\u018b\u0003R)\u0000\u018bI\u0001"+
		"\u0000\u0000\u0000\u018c\u018d\u00051\u0000\u0000\u018d\u018e\u0005T\u0000"+
		"\u0000\u018e\u018f\u0003N\'\u0000\u018f\u0190\u00052\u0000\u0000\u0190"+
		"\u0191\u0005T\u0000\u0000\u0191\u0192\u0003R)\u0000\u0192K\u0001\u0000"+
		"\u0000\u0000\u0193\u0194\u0007\u000e\u0000\u0000\u0194\u0195\u00053\u0000"+
		"\u0000\u0195\u0196\u0005>\u0000\u0000\u0196\u0197\u0005T\u0000\u0000\u0197"+
		"M\u0001\u0000\u0000\u0000\u0198\u019a\u0003L&\u0000\u0199\u0198\u0001"+
		"\u0000\u0000\u0000\u019a\u019b\u0001\u0000\u0000\u0000\u019b\u0199\u0001"+
		"\u0000\u0000\u0000\u019b\u019c\u0001\u0000\u0000\u0000\u019c\u019e\u0001"+
		"\u0000\u0000\u0000\u019d\u019f\u00054\u0000\u0000\u019e\u019d\u0001\u0000"+
		"\u0000\u0000\u019e\u019f\u0001\u0000\u0000\u0000\u019f\u01a1\u0001\u0000"+
		"\u0000\u0000\u01a0\u01a2\u0005T\u0000\u0000\u01a1\u01a0\u0001\u0000\u0000"+
		"\u0000\u01a2\u01a3\u0001\u0000\u0000\u0000\u01a3\u01a1\u0001\u0000\u0000"+
		"\u0000\u01a3\u01a4\u0001\u0000\u0000\u0000\u01a4O\u0001\u0000\u0000\u0000"+
		"\u01a5\u01a6\u0007\u000f\u0000\u0000\u01a6\u01a7\u00053\u0000\u0000\u01a7"+
		"\u01a9\u0007\u0010\u0000\u0000\u01a8\u01aa\u0005T\u0000\u0000\u01a9\u01a8"+
		"\u0001\u0000\u0000\u0000\u01a9\u01aa\u0001\u0000\u0000\u0000\u01aaQ\u0001"+
		"\u0000\u0000\u0000\u01ab\u01ad\u0003P(\u0000\u01ac\u01ab\u0001\u0000\u0000"+
		"\u0000\u01ad\u01ae\u0001\u0000\u0000\u0000\u01ae\u01ac\u0001\u0000\u0000"+
		"\u0000\u01ae\u01af\u0001\u0000\u0000\u0000\u01af\u01b1\u0001\u0000\u0000"+
		"\u0000\u01b0\u01b2\u00054\u0000\u0000\u01b1\u01b0\u0001\u0000\u0000\u0000"+
		"\u01b1\u01b2\u0001\u0000\u0000\u0000\u01b2S\u0001\u0000\u0000\u0000$W"+
		"px~\u0084\u008a\u0090\u009a\u00a2\u00a8\u00ae\u00b4\u00ba\u00c4\u00cc"+
		"\u00d2\u00d8\u00de\u00e9\u011f\u0125\u012b\u0135\u013b\u0141\u014b\u0151"+
		"\u015b\u0162\u0176\u019b\u019e\u01a3\u01a9\u01ae\u01b1";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}