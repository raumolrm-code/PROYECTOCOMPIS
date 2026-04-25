// Generated from Proyecto1RJR.g4 by ANTLR 4.13.2
 package compiladores.antlr; 
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Proyecto1RJRParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		CUCHARADA=1, CHORRITO=2, RECETARIO=3, FUEGO=4, ENCENDIDO=5, APAGADO=6, 
		RESERVA=7, MARINAR=8, JUNTAR=9, RETIRAR=10, BATIR=11, REPARTIR=12, MOLDE=13, 
		SE_PASA=14, SE_QUEDA=15, SABE_IGUAL=16, NO_SABE_IGUAL=17, NO_LE_FALTA=18, 
		NO_SE_PASA=19, Y_TAMBIEN=20, NI_DE_BROMA=21, PRUEBA_SAZON=22, PLAN_B=23, 
		A_FUEGO_LENTO=24, RITUAL_DE_COCINA=25, APAGA_FUEGO=26, SIGUE_REMOVIENDO=27, 
		SIRVE_YA=28, RECETA_MAESTRA=29, SIN_PLATO=30, INGREDIENTES=31, PREPARAR=32, 
		PREGUNTA_AL_CLIENTE=33, SACA_AL_MOSTRADOR=34, TRAE_UTENSILIOS=35, ASSIGN=36, 
		SEMI=37, COMMA=38, DOT=39, LPAREN=40, RPAREN=41, LBRACE=42, RBRACE=43, 
		ID=44, FLOAT=45, INT=46, STRING=47, LINE_COMMENT=48, BLOCK_COMMENT=49, 
		WS=50;
	public static final int
		RULE_prog = 0, RULE_importStmt = 1, RULE_importName = 2, RULE_funcDecl = 3, 
		RULE_returnType = 4, RULE_paramList = 5, RULE_params = 6, RULE_param = 7, 
		RULE_block = 8, RULE_statement = 9, RULE_varDecl = 10, RULE_assignStmt = 11, 
		RULE_type = 12, RULE_value = 13, RULE_boolValue = 14, RULE_ifStmt = 15, 
		RULE_whileStmt = 16, RULE_forStmt = 17, RULE_forInit = 18, RULE_forVarDecl = 19, 
		RULE_forUpdate = 20, RULE_assignExpr = 21, RULE_breakStmt = 22, RULE_continueStmt = 23, 
		RULE_returnStmt = 24, RULE_ioStmt = 25, RULE_printable = 26, RULE_callStmt = 27, 
		RULE_argList = 28, RULE_argument = 29, RULE_condition = 30, RULE_logicExpr = 31, 
		RULE_comparison = 32, RULE_expression = 33, RULE_term = 34, RULE_factor = 35;
	private static String[] makeRuleNames() {
		return new String[] {
			"prog", "importStmt", "importName", "funcDecl", "returnType", "paramList", 
			"params", "param", "block", "statement", "varDecl", "assignStmt", "type", 
			"value", "boolValue", "ifStmt", "whileStmt", "forStmt", "forInit", "forVarDecl", 
			"forUpdate", "assignExpr", "breakStmt", "continueStmt", "returnStmt", 
			"ioStmt", "printable", "callStmt", "argList", "argument", "condition", 
			"logicExpr", "comparison", "expression", "term", "factor"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'CUCHARADA'", "'CHORRITO'", "'RECETARIO'", "'FUEGO'", "'ENCENDIDO'", 
			"'APAGADO'", "'RESERVA'", "'MARINAR'", "'JUNTAR'", "'RETIRAR'", "'BATIR'", 
			"'REPARTIR'", "'MOLDE'", "'SE_PASA'", "'SE_QUEDA'", "'SABE_IGUAL'", "'NO_SABE_IGUAL'", 
			"'NO_LE_FALTA'", "'NO_SE_PASA'", "'Y_TAMBIEN'", "'NI_DE_BROMA'", "'PRUEBA_SAZON'", 
			"'PLAN_B'", "'A_FUEGO_LENTO'", "'RITUAL_DE_COCINA'", "'APAGA_FUEGO'", 
			"'SIGUE_REMOVIENDO'", "'SIRVE_YA'", "'RECETA_MAESTRA'", "'SIN_PLATO'", 
			"'INGREDIENTES'", "'PREPARAR'", "'PREGUNTA_AL_CLIENTE'", "'SACA_AL_MOSTRADOR'", 
			"'TRAE_UTENSILIOS'", "'='", "';'", "','", "'.'", "'('", "')'", "'{'", 
			"'}'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "CUCHARADA", "CHORRITO", "RECETARIO", "FUEGO", "ENCENDIDO", "APAGADO", 
			"RESERVA", "MARINAR", "JUNTAR", "RETIRAR", "BATIR", "REPARTIR", "MOLDE", 
			"SE_PASA", "SE_QUEDA", "SABE_IGUAL", "NO_SABE_IGUAL", "NO_LE_FALTA", 
			"NO_SE_PASA", "Y_TAMBIEN", "NI_DE_BROMA", "PRUEBA_SAZON", "PLAN_B", "A_FUEGO_LENTO", 
			"RITUAL_DE_COCINA", "APAGA_FUEGO", "SIGUE_REMOVIENDO", "SIRVE_YA", "RECETA_MAESTRA", 
			"SIN_PLATO", "INGREDIENTES", "PREPARAR", "PREGUNTA_AL_CLIENTE", "SACA_AL_MOSTRADOR", 
			"TRAE_UTENSILIOS", "ASSIGN", "SEMI", "COMMA", "DOT", "LPAREN", "RPAREN", 
			"LBRACE", "RBRACE", "ID", "FLOAT", "INT", "STRING", "LINE_COMMENT", "BLOCK_COMMENT", 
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
	public String getGrammarFileName() { return "Proyecto1RJR.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Proyecto1RJRParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(Proyecto1RJRParser.EOF, 0); }
		public List<ImportStmtContext> importStmt() {
			return getRuleContexts(ImportStmtContext.class);
		}
		public ImportStmtContext importStmt(int i) {
			return getRuleContext(ImportStmtContext.class,i);
		}
		public List<FuncDeclContext> funcDecl() {
			return getRuleContexts(FuncDeclContext.class);
		}
		public FuncDeclContext funcDecl(int i) {
			return getRuleContext(FuncDeclContext.class,i);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prog; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterProg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitProg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitProg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgContext prog() throws RecognitionException {
		ProgContext _localctx = new ProgContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_prog);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(77);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4463532179840L) != 0)) {
				{
				setState(75);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case TRAE_UTENSILIOS:
					{
					setState(72);
					importStmt();
					}
					break;
				case RECETA_MAESTRA:
					{
					setState(73);
					funcDecl();
					}
					break;
				case RESERVA:
				case MARINAR:
				case PRUEBA_SAZON:
				case A_FUEGO_LENTO:
				case RITUAL_DE_COCINA:
				case APAGA_FUEGO:
				case SIGUE_REMOVIENDO:
				case SIRVE_YA:
				case PREPARAR:
				case PREGUNTA_AL_CLIENTE:
				case SACA_AL_MOSTRADOR:
				case LBRACE:
					{
					setState(74);
					statement();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(79);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(80);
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
	public static class ImportStmtContext extends ParserRuleContext {
		public TerminalNode TRAE_UTENSILIOS() { return getToken(Proyecto1RJRParser.TRAE_UTENSILIOS, 0); }
		public TerminalNode COMMA() { return getToken(Proyecto1RJRParser.COMMA, 0); }
		public TerminalNode STRING() { return getToken(Proyecto1RJRParser.STRING, 0); }
		public ImportNameContext importName() {
			return getRuleContext(ImportNameContext.class,0);
		}
		public ImportStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterImportStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitImportStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitImportStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStmtContext importStmt() throws RecognitionException {
		ImportStmtContext _localctx = new ImportStmtContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_importStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(82);
			match(TRAE_UTENSILIOS);
			setState(85);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
				{
				setState(83);
				match(STRING);
				}
				break;
			case ID:
				{
				setState(84);
				importName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(87);
			match(COMMA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportNameContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(Proyecto1RJRParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(Proyecto1RJRParser.ID, i);
		}
		public List<TerminalNode> DOT() { return getTokens(Proyecto1RJRParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(Proyecto1RJRParser.DOT, i);
		}
		public ImportNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterImportName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitImportName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitImportName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportNameContext importName() throws RecognitionException {
		ImportNameContext _localctx = new ImportNameContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_importName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(89);
			match(ID);
			setState(94);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DOT) {
				{
				{
				setState(90);
				match(DOT);
				setState(91);
				match(ID);
				}
				}
				setState(96);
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
	public static class FuncDeclContext extends ParserRuleContext {
		public TerminalNode RECETA_MAESTRA() { return getToken(Proyecto1RJRParser.RECETA_MAESTRA, 0); }
		public ReturnTypeContext returnType() {
			return getRuleContext(ReturnTypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(Proyecto1RJRParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Proyecto1RJRParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public FuncDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterFuncDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitFuncDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitFuncDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FuncDeclContext funcDecl() throws RecognitionException {
		FuncDeclContext _localctx = new FuncDeclContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_funcDecl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(97);
			match(RECETA_MAESTRA);
			setState(98);
			returnType();
			setState(99);
			match(ID);
			setState(100);
			match(LPAREN);
			setState(102);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 30L) != 0)) {
				{
				setState(101);
				paramList();
				}
			}

			setState(104);
			match(RPAREN);
			setState(105);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnTypeContext extends ParserRuleContext {
		public TerminalNode SIN_PLATO() { return getToken(Proyecto1RJRParser.SIN_PLATO, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ReturnTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterReturnType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitReturnType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitReturnType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnTypeContext returnType() throws RecognitionException {
		ReturnTypeContext _localctx = new ReturnTypeContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_returnType);
		try {
			setState(109);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SIN_PLATO:
				enterOuterAlt(_localctx, 1);
				{
				setState(107);
				match(SIN_PLATO);
				}
				break;
			case CUCHARADA:
			case CHORRITO:
			case RECETARIO:
			case FUEGO:
				enterOuterAlt(_localctx, 2);
				{
				setState(108);
				type();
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
	public static class ParamListContext extends ParserRuleContext {
		public ParamsContext params() {
			return getRuleContext(ParamsContext.class,0);
		}
		public ParamListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paramList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterParamList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitParamList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitParamList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParamListContext paramList() throws RecognitionException {
		ParamListContext _localctx = new ParamListContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_paramList);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(111);
			params();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParamsContext extends ParserRuleContext {
		public List<ParamContext> param() {
			return getRuleContexts(ParamContext.class);
		}
		public ParamContext param(int i) {
			return getRuleContext(ParamContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Proyecto1RJRParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Proyecto1RJRParser.COMMA, i);
		}
		public ParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_params; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParamsContext params() throws RecognitionException {
		ParamsContext _localctx = new ParamsContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_params);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(113);
			param();
			setState(118);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(114);
				match(COMMA);
				setState(115);
				param();
				}
				}
				setState(120);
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
	public static class ParamContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public ParamContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_param; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterParam(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitParam(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitParam(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParamContext param() throws RecognitionException {
		ParamContext _localctx = new ParamContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_param);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(121);
			type();
			setState(122);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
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
		public TerminalNode LBRACE() { return getToken(Proyecto1RJRParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(Proyecto1RJRParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			match(LBRACE);
			setState(128);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4428635570560L) != 0)) {
				{
				{
				setState(125);
				statement();
				}
				}
				setState(130);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(131);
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
	public static class StatementContext extends ParserRuleContext {
		public VarDeclContext varDecl() {
			return getRuleContext(VarDeclContext.class,0);
		}
		public AssignStmtContext assignStmt() {
			return getRuleContext(AssignStmtContext.class,0);
		}
		public IfStmtContext ifStmt() {
			return getRuleContext(IfStmtContext.class,0);
		}
		public WhileStmtContext whileStmt() {
			return getRuleContext(WhileStmtContext.class,0);
		}
		public ForStmtContext forStmt() {
			return getRuleContext(ForStmtContext.class,0);
		}
		public IoStmtContext ioStmt() {
			return getRuleContext(IoStmtContext.class,0);
		}
		public ReturnStmtContext returnStmt() {
			return getRuleContext(ReturnStmtContext.class,0);
		}
		public BreakStmtContext breakStmt() {
			return getRuleContext(BreakStmtContext.class,0);
		}
		public ContinueStmtContext continueStmt() {
			return getRuleContext(ContinueStmtContext.class,0);
		}
		public CallStmtContext callStmt() {
			return getRuleContext(CallStmtContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_statement);
		try {
			setState(144);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RESERVA:
				enterOuterAlt(_localctx, 1);
				{
				setState(133);
				varDecl();
				}
				break;
			case MARINAR:
				enterOuterAlt(_localctx, 2);
				{
				setState(134);
				assignStmt();
				}
				break;
			case PRUEBA_SAZON:
				enterOuterAlt(_localctx, 3);
				{
				setState(135);
				ifStmt();
				}
				break;
			case A_FUEGO_LENTO:
				enterOuterAlt(_localctx, 4);
				{
				setState(136);
				whileStmt();
				}
				break;
			case RITUAL_DE_COCINA:
				enterOuterAlt(_localctx, 5);
				{
				setState(137);
				forStmt();
				}
				break;
			case PREGUNTA_AL_CLIENTE:
			case SACA_AL_MOSTRADOR:
				enterOuterAlt(_localctx, 6);
				{
				setState(138);
				ioStmt();
				}
				break;
			case SIRVE_YA:
				enterOuterAlt(_localctx, 7);
				{
				setState(139);
				returnStmt();
				}
				break;
			case APAGA_FUEGO:
				enterOuterAlt(_localctx, 8);
				{
				setState(140);
				breakStmt();
				}
				break;
			case SIGUE_REMOVIENDO:
				enterOuterAlt(_localctx, 9);
				{
				setState(141);
				continueStmt();
				}
				break;
			case PREPARAR:
				enterOuterAlt(_localctx, 10);
				{
				setState(142);
				callStmt();
				}
				break;
			case LBRACE:
				enterOuterAlt(_localctx, 11);
				{
				setState(143);
				block();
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
	public static class VarDeclContext extends ParserRuleContext {
		public TerminalNode RESERVA() { return getToken(Proyecto1RJRParser.RESERVA, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(Proyecto1RJRParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(Proyecto1RJRParser.COMMA, 0); }
		public VarDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterVarDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitVarDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitVarDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VarDeclContext varDecl() throws RecognitionException {
		VarDeclContext _localctx = new VarDeclContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_varDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			match(RESERVA);
			setState(147);
			type();
			setState(148);
			match(ID);
			setState(149);
			match(ASSIGN);
			setState(150);
			expression();
			setState(151);
			match(COMMA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignStmtContext extends ParserRuleContext {
		public TerminalNode MARINAR() { return getToken(Proyecto1RJRParser.MARINAR, 0); }
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(Proyecto1RJRParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(Proyecto1RJRParser.COMMA, 0); }
		public AssignStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterAssignStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitAssignStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitAssignStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignStmtContext assignStmt() throws RecognitionException {
		AssignStmtContext _localctx = new AssignStmtContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_assignStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(153);
			match(MARINAR);
			setState(154);
			match(ID);
			setState(155);
			match(ASSIGN);
			setState(156);
			expression();
			setState(157);
			match(COMMA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public TerminalNode CUCHARADA() { return getToken(Proyecto1RJRParser.CUCHARADA, 0); }
		public TerminalNode CHORRITO() { return getToken(Proyecto1RJRParser.CHORRITO, 0); }
		public TerminalNode RECETARIO() { return getToken(Proyecto1RJRParser.RECETARIO, 0); }
		public TerminalNode FUEGO() { return getToken(Proyecto1RJRParser.FUEGO, 0); }
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(159);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 30L) != 0)) ) {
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
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(Proyecto1RJRParser.INT, 0); }
		public TerminalNode FLOAT() { return getToken(Proyecto1RJRParser.FLOAT, 0); }
		public TerminalNode STRING() { return getToken(Proyecto1RJRParser.STRING, 0); }
		public BoolValueContext boolValue() {
			return getRuleContext(BoolValueContext.class,0);
		}
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_value);
		try {
			setState(165);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				enterOuterAlt(_localctx, 1);
				{
				setState(161);
				match(INT);
				}
				break;
			case FLOAT:
				enterOuterAlt(_localctx, 2);
				{
				setState(162);
				match(FLOAT);
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 3);
				{
				setState(163);
				match(STRING);
				}
				break;
			case ENCENDIDO:
			case APAGADO:
				enterOuterAlt(_localctx, 4);
				{
				setState(164);
				boolValue();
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
	public static class BoolValueContext extends ParserRuleContext {
		public TerminalNode ENCENDIDO() { return getToken(Proyecto1RJRParser.ENCENDIDO, 0); }
		public TerminalNode APAGADO() { return getToken(Proyecto1RJRParser.APAGADO, 0); }
		public BoolValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_boolValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterBoolValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitBoolValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitBoolValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BoolValueContext boolValue() throws RecognitionException {
		BoolValueContext _localctx = new BoolValueContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_boolValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(167);
			_la = _input.LA(1);
			if ( !(_la==ENCENDIDO || _la==APAGADO) ) {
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
	public static class IfStmtContext extends ParserRuleContext {
		public TerminalNode PRUEBA_SAZON() { return getToken(Proyecto1RJRParser.PRUEBA_SAZON, 0); }
		public TerminalNode LPAREN() { return getToken(Proyecto1RJRParser.LPAREN, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(Proyecto1RJRParser.RPAREN, 0); }
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public TerminalNode PLAN_B() { return getToken(Proyecto1RJRParser.PLAN_B, 0); }
		public IfStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterIfStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitIfStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitIfStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStmtContext ifStmt() throws RecognitionException {
		IfStmtContext _localctx = new IfStmtContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_ifStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(169);
			match(PRUEBA_SAZON);
			setState(170);
			match(LPAREN);
			setState(171);
			condition();
			setState(172);
			match(RPAREN);
			setState(173);
			block();
			setState(176);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PLAN_B) {
				{
				setState(174);
				match(PLAN_B);
				setState(175);
				block();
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
	public static class WhileStmtContext extends ParserRuleContext {
		public TerminalNode A_FUEGO_LENTO() { return getToken(Proyecto1RJRParser.A_FUEGO_LENTO, 0); }
		public TerminalNode LPAREN() { return getToken(Proyecto1RJRParser.LPAREN, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(Proyecto1RJRParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public WhileStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterWhileStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitWhileStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitWhileStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileStmtContext whileStmt() throws RecognitionException {
		WhileStmtContext _localctx = new WhileStmtContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_whileStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(178);
			match(A_FUEGO_LENTO);
			setState(179);
			match(LPAREN);
			setState(180);
			condition();
			setState(181);
			match(RPAREN);
			setState(182);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStmtContext extends ParserRuleContext {
		public TerminalNode RITUAL_DE_COCINA() { return getToken(Proyecto1RJRParser.RITUAL_DE_COCINA, 0); }
		public TerminalNode LPAREN() { return getToken(Proyecto1RJRParser.LPAREN, 0); }
		public List<TerminalNode> SEMI() { return getTokens(Proyecto1RJRParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(Proyecto1RJRParser.SEMI, i);
		}
		public TerminalNode RPAREN() { return getToken(Proyecto1RJRParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ForInitContext forInit() {
			return getRuleContext(ForInitContext.class,0);
		}
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public ForUpdateContext forUpdate() {
			return getRuleContext(ForUpdateContext.class,0);
		}
		public ForStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterForStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitForStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitForStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForStmtContext forStmt() throws RecognitionException {
		ForStmtContext _localctx = new ForStmtContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_forStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(184);
			match(RITUAL_DE_COCINA);
			setState(185);
			match(LPAREN);
			setState(187);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==RESERVA || _la==ID) {
				{
				setState(186);
				forInit();
				}
			}

			setState(189);
			match(SEMI);
			setState(191);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 264986599366752L) != 0)) {
				{
				setState(190);
				condition();
				}
			}

			setState(193);
			match(SEMI);
			setState(195);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(194);
				forUpdate();
				}
			}

			setState(197);
			match(RPAREN);
			setState(198);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForInitContext extends ParserRuleContext {
		public ForVarDeclContext forVarDecl() {
			return getRuleContext(ForVarDeclContext.class,0);
		}
		public AssignExprContext assignExpr() {
			return getRuleContext(AssignExprContext.class,0);
		}
		public ForInitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forInit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterForInit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitForInit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitForInit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForInitContext forInit() throws RecognitionException {
		ForInitContext _localctx = new ForInitContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_forInit);
		try {
			setState(202);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RESERVA:
				enterOuterAlt(_localctx, 1);
				{
				setState(200);
				forVarDecl();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(201);
				assignExpr();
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
	public static class ForVarDeclContext extends ParserRuleContext {
		public TerminalNode RESERVA() { return getToken(Proyecto1RJRParser.RESERVA, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(Proyecto1RJRParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForVarDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forVarDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterForVarDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitForVarDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitForVarDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForVarDeclContext forVarDecl() throws RecognitionException {
		ForVarDeclContext _localctx = new ForVarDeclContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_forVarDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			match(RESERVA);
			setState(205);
			type();
			setState(206);
			match(ID);
			setState(207);
			match(ASSIGN);
			setState(208);
			expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForUpdateContext extends ParserRuleContext {
		public AssignExprContext assignExpr() {
			return getRuleContext(AssignExprContext.class,0);
		}
		public ForUpdateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forUpdate; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterForUpdate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitForUpdate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitForUpdate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForUpdateContext forUpdate() throws RecognitionException {
		ForUpdateContext _localctx = new ForUpdateContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_forUpdate);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(210);
			assignExpr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignExprContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(Proyecto1RJRParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AssignExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterAssignExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitAssignExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitAssignExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignExprContext assignExpr() throws RecognitionException {
		AssignExprContext _localctx = new AssignExprContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_assignExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(212);
			match(ID);
			setState(213);
			match(ASSIGN);
			setState(214);
			expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BreakStmtContext extends ParserRuleContext {
		public TerminalNode APAGA_FUEGO() { return getToken(Proyecto1RJRParser.APAGA_FUEGO, 0); }
		public TerminalNode SEMI() { return getToken(Proyecto1RJRParser.SEMI, 0); }
		public BreakStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_breakStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterBreakStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitBreakStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitBreakStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BreakStmtContext breakStmt() throws RecognitionException {
		BreakStmtContext _localctx = new BreakStmtContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_breakStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(216);
			match(APAGA_FUEGO);
			setState(217);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContinueStmtContext extends ParserRuleContext {
		public TerminalNode SIGUE_REMOVIENDO() { return getToken(Proyecto1RJRParser.SIGUE_REMOVIENDO, 0); }
		public TerminalNode SEMI() { return getToken(Proyecto1RJRParser.SEMI, 0); }
		public ContinueStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_continueStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterContinueStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitContinueStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitContinueStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ContinueStmtContext continueStmt() throws RecognitionException {
		ContinueStmtContext _localctx = new ContinueStmtContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_continueStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(219);
			match(SIGUE_REMOVIENDO);
			setState(220);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStmtContext extends ParserRuleContext {
		public TerminalNode SIRVE_YA() { return getToken(Proyecto1RJRParser.SIRVE_YA, 0); }
		public TerminalNode SEMI() { return getToken(Proyecto1RJRParser.SEMI, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ReturnStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterReturnStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitReturnStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitReturnStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnStmtContext returnStmt() throws RecognitionException {
		ReturnStmtContext _localctx = new ReturnStmtContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_returnStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(222);
			match(SIRVE_YA);
			setState(224);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 264986599366752L) != 0)) {
				{
				setState(223);
				expression();
				}
			}

			setState(226);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IoStmtContext extends ParserRuleContext {
		public TerminalNode PREGUNTA_AL_CLIENTE() { return getToken(Proyecto1RJRParser.PREGUNTA_AL_CLIENTE, 0); }
		public TerminalNode LPAREN() { return getToken(Proyecto1RJRParser.LPAREN, 0); }
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public TerminalNode RPAREN() { return getToken(Proyecto1RJRParser.RPAREN, 0); }
		public TerminalNode COMMA() { return getToken(Proyecto1RJRParser.COMMA, 0); }
		public TerminalNode SACA_AL_MOSTRADOR() { return getToken(Proyecto1RJRParser.SACA_AL_MOSTRADOR, 0); }
		public PrintableContext printable() {
			return getRuleContext(PrintableContext.class,0);
		}
		public IoStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ioStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterIoStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitIoStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitIoStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IoStmtContext ioStmt() throws RecognitionException {
		IoStmtContext _localctx = new IoStmtContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_ioStmt);
		try {
			setState(239);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PREGUNTA_AL_CLIENTE:
				enterOuterAlt(_localctx, 1);
				{
				setState(228);
				match(PREGUNTA_AL_CLIENTE);
				setState(229);
				match(LPAREN);
				setState(230);
				match(ID);
				setState(231);
				match(RPAREN);
				setState(232);
				match(COMMA);
				}
				break;
			case SACA_AL_MOSTRADOR:
				enterOuterAlt(_localctx, 2);
				{
				setState(233);
				match(SACA_AL_MOSTRADOR);
				setState(234);
				match(LPAREN);
				setState(235);
				printable();
				setState(236);
				match(RPAREN);
				setState(237);
				match(COMMA);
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
	public static class PrintableContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public PrintableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_printable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterPrintable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitPrintable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitPrintable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrintableContext printable() throws RecognitionException {
		PrintableContext _localctx = new PrintableContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_printable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(241);
			expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CallStmtContext extends ParserRuleContext {
		public TerminalNode PREPARAR() { return getToken(Proyecto1RJRParser.PREPARAR, 0); }
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(Proyecto1RJRParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(Proyecto1RJRParser.RPAREN, 0); }
		public TerminalNode COMMA() { return getToken(Proyecto1RJRParser.COMMA, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public CallStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_callStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterCallStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitCallStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitCallStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CallStmtContext callStmt() throws RecognitionException {
		CallStmtContext _localctx = new CallStmtContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_callStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			match(PREPARAR);
			setState(244);
			match(ID);
			setState(245);
			match(LPAREN);
			setState(247);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 264986599366752L) != 0)) {
				{
				setState(246);
				argList();
				}
			}

			setState(249);
			match(RPAREN);
			setState(250);
			match(COMMA);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgListContext extends ParserRuleContext {
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(Proyecto1RJRParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(Proyecto1RJRParser.COMMA, i);
		}
		public ArgListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterArgList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitArgList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitArgList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgListContext argList() throws RecognitionException {
		ArgListContext _localctx = new ArgListContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_argList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(252);
			argument();
			setState(257);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(253);
				match(COMMA);
				setState(254);
				argument();
				}
				}
				setState(259);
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
	public static class ArgumentContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_argument);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(260);
			expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConditionContext extends ParserRuleContext {
		public LogicExprContext logicExpr() {
			return getRuleContext(LogicExprContext.class,0);
		}
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionContext condition() throws RecognitionException {
		ConditionContext _localctx = new ConditionContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_condition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(262);
			logicExpr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LogicExprContext extends ParserRuleContext {
		public List<ComparisonContext> comparison() {
			return getRuleContexts(ComparisonContext.class);
		}
		public ComparisonContext comparison(int i) {
			return getRuleContext(ComparisonContext.class,i);
		}
		public List<TerminalNode> Y_TAMBIEN() { return getTokens(Proyecto1RJRParser.Y_TAMBIEN); }
		public TerminalNode Y_TAMBIEN(int i) {
			return getToken(Proyecto1RJRParser.Y_TAMBIEN, i);
		}
		public LogicExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logicExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterLogicExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitLogicExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitLogicExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LogicExprContext logicExpr() throws RecognitionException {
		LogicExprContext _localctx = new LogicExprContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_logicExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(264);
			comparison();
			setState(269);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Y_TAMBIEN) {
				{
				{
				setState(265);
				match(Y_TAMBIEN);
				setState(266);
				comparison();
				}
				}
				setState(271);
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
	public static class ComparisonContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode SE_PASA() { return getToken(Proyecto1RJRParser.SE_PASA, 0); }
		public TerminalNode SE_QUEDA() { return getToken(Proyecto1RJRParser.SE_QUEDA, 0); }
		public TerminalNode SABE_IGUAL() { return getToken(Proyecto1RJRParser.SABE_IGUAL, 0); }
		public TerminalNode NO_SABE_IGUAL() { return getToken(Proyecto1RJRParser.NO_SABE_IGUAL, 0); }
		public TerminalNode NO_LE_FALTA() { return getToken(Proyecto1RJRParser.NO_LE_FALTA, 0); }
		public TerminalNode NO_SE_PASA() { return getToken(Proyecto1RJRParser.NO_SE_PASA, 0); }
		public ComparisonContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comparison; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterComparison(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitComparison(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitComparison(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComparisonContext comparison() throws RecognitionException {
		ComparisonContext _localctx = new ComparisonContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_comparison);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(272);
			expression();
			setState(275);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1032192L) != 0)) {
				{
				setState(273);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1032192L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(274);
				expression();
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
	public static class ExpressionContext extends ParserRuleContext {
		public List<TermContext> term() {
			return getRuleContexts(TermContext.class);
		}
		public TermContext term(int i) {
			return getRuleContext(TermContext.class,i);
		}
		public List<TerminalNode> JUNTAR() { return getTokens(Proyecto1RJRParser.JUNTAR); }
		public TerminalNode JUNTAR(int i) {
			return getToken(Proyecto1RJRParser.JUNTAR, i);
		}
		public List<TerminalNode> RETIRAR() { return getTokens(Proyecto1RJRParser.RETIRAR); }
		public TerminalNode RETIRAR(int i) {
			return getToken(Proyecto1RJRParser.RETIRAR, i);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_expression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(277);
			term();
			setState(282);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==JUNTAR || _la==RETIRAR) {
				{
				{
				setState(278);
				_la = _input.LA(1);
				if ( !(_la==JUNTAR || _la==RETIRAR) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(279);
				term();
				}
				}
				setState(284);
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
	public static class TermContext extends ParserRuleContext {
		public List<FactorContext> factor() {
			return getRuleContexts(FactorContext.class);
		}
		public FactorContext factor(int i) {
			return getRuleContext(FactorContext.class,i);
		}
		public List<TerminalNode> BATIR() { return getTokens(Proyecto1RJRParser.BATIR); }
		public TerminalNode BATIR(int i) {
			return getToken(Proyecto1RJRParser.BATIR, i);
		}
		public List<TerminalNode> REPARTIR() { return getTokens(Proyecto1RJRParser.REPARTIR); }
		public TerminalNode REPARTIR(int i) {
			return getToken(Proyecto1RJRParser.REPARTIR, i);
		}
		public TermContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_term; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterTerm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitTerm(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitTerm(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TermContext term() throws RecognitionException {
		TermContext _localctx = new TermContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_term);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(285);
			factor();
			setState(290);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==BATIR || _la==REPARTIR) {
				{
				{
				setState(286);
				_la = _input.LA(1);
				if ( !(_la==BATIR || _la==REPARTIR) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(287);
				factor();
				}
				}
				setState(292);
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
	public static class FactorContext extends ParserRuleContext {
		public TerminalNode NI_DE_BROMA() { return getToken(Proyecto1RJRParser.NI_DE_BROMA, 0); }
		public FactorContext factor() {
			return getRuleContext(FactorContext.class,0);
		}
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode ID() { return getToken(Proyecto1RJRParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(Proyecto1RJRParser.LPAREN, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(Proyecto1RJRParser.RPAREN, 0); }
		public List<TerminalNode> MOLDE() { return getTokens(Proyecto1RJRParser.MOLDE); }
		public TerminalNode MOLDE(int i) {
			return getToken(Proyecto1RJRParser.MOLDE, i);
		}
		public TerminalNode PREPARAR() { return getToken(Proyecto1RJRParser.PREPARAR, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public FactorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_factor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).enterFactor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Proyecto1RJRListener ) ((Proyecto1RJRListener)listener).exitFactor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Proyecto1RJRVisitor ) return ((Proyecto1RJRVisitor<? extends T>)visitor).visitFactor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FactorContext factor() throws RecognitionException {
		FactorContext _localctx = new FactorContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_factor);
		int _la;
		try {
			setState(312);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NI_DE_BROMA:
				enterOuterAlt(_localctx, 1);
				{
				setState(293);
				match(NI_DE_BROMA);
				setState(294);
				factor();
				}
				break;
			case ENCENDIDO:
			case APAGADO:
			case FLOAT:
			case INT:
			case STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(295);
				value();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 3);
				{
				setState(296);
				match(ID);
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 4);
				{
				setState(297);
				match(LPAREN);
				setState(298);
				condition();
				setState(299);
				match(RPAREN);
				}
				break;
			case MOLDE:
				enterOuterAlt(_localctx, 5);
				{
				setState(301);
				match(MOLDE);
				setState(302);
				condition();
				setState(303);
				match(MOLDE);
				}
				break;
			case PREPARAR:
				enterOuterAlt(_localctx, 6);
				{
				setState(305);
				match(PREPARAR);
				setState(306);
				match(ID);
				setState(307);
				match(LPAREN);
				setState(309);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 264986599366752L) != 0)) {
					{
					setState(308);
					argList();
					}
				}

				setState(311);
				match(RPAREN);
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

	public static final String _serializedATN =
		"\u0004\u00012\u013b\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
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
		"#\u0007#\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000L\b\u0000\n\u0000"+
		"\f\u0000O\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0003\u0001V\b\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0005\u0002]\b\u0002\n\u0002\f\u0002`\t\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003g\b"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0003"+
		"\u0004n\b\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006u\b\u0006\n\u0006\f\u0006x\t\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0005\b\u007f\b\b\n\b\f\b\u0082\t\b"+
		"\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u0091\b\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0003\r\u00a6\b\r\u0001\u000e\u0001\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003"+
		"\u000f\u00b1\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u00bc"+
		"\b\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u00c0\b\u0011\u0001\u0011"+
		"\u0001\u0011\u0003\u0011\u00c4\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0012\u0001\u0012\u0003\u0012\u00cb\b\u0012\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018"+
		"\u0003\u0018\u00e1\b\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u00f0\b\u0019\u0001\u001a"+
		"\u0001\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b"+
		"\u00f8\b\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0005\u001c\u0100\b\u001c\n\u001c\f\u001c\u0103\t\u001c\u0001"+
		"\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0005\u001f\u010c\b\u001f\n\u001f\f\u001f\u010f\t\u001f\u0001 "+
		"\u0001 \u0001 \u0003 \u0114\b \u0001!\u0001!\u0001!\u0005!\u0119\b!\n"+
		"!\f!\u011c\t!\u0001\"\u0001\"\u0001\"\u0005\"\u0121\b\"\n\"\f\"\u0124"+
		"\t\"\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0003#\u0136\b#\u0001#\u0003"+
		"#\u0139\b#\u0001#\u0000\u0000$\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010"+
		"\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDF\u0000"+
		"\u0005\u0001\u0000\u0001\u0004\u0001\u0000\u0005\u0006\u0001\u0000\u000e"+
		"\u0013\u0001\u0000\t\n\u0001\u0000\u000b\f\u013f\u0000M\u0001\u0000\u0000"+
		"\u0000\u0002R\u0001\u0000\u0000\u0000\u0004Y\u0001\u0000\u0000\u0000\u0006"+
		"a\u0001\u0000\u0000\u0000\bm\u0001\u0000\u0000\u0000\no\u0001\u0000\u0000"+
		"\u0000\fq\u0001\u0000\u0000\u0000\u000ey\u0001\u0000\u0000\u0000\u0010"+
		"|\u0001\u0000\u0000\u0000\u0012\u0090\u0001\u0000\u0000\u0000\u0014\u0092"+
		"\u0001\u0000\u0000\u0000\u0016\u0099\u0001\u0000\u0000\u0000\u0018\u009f"+
		"\u0001\u0000\u0000\u0000\u001a\u00a5\u0001\u0000\u0000\u0000\u001c\u00a7"+
		"\u0001\u0000\u0000\u0000\u001e\u00a9\u0001\u0000\u0000\u0000 \u00b2\u0001"+
		"\u0000\u0000\u0000\"\u00b8\u0001\u0000\u0000\u0000$\u00ca\u0001\u0000"+
		"\u0000\u0000&\u00cc\u0001\u0000\u0000\u0000(\u00d2\u0001\u0000\u0000\u0000"+
		"*\u00d4\u0001\u0000\u0000\u0000,\u00d8\u0001\u0000\u0000\u0000.\u00db"+
		"\u0001\u0000\u0000\u00000\u00de\u0001\u0000\u0000\u00002\u00ef\u0001\u0000"+
		"\u0000\u00004\u00f1\u0001\u0000\u0000\u00006\u00f3\u0001\u0000\u0000\u0000"+
		"8\u00fc\u0001\u0000\u0000\u0000:\u0104\u0001\u0000\u0000\u0000<\u0106"+
		"\u0001\u0000\u0000\u0000>\u0108\u0001\u0000\u0000\u0000@\u0110\u0001\u0000"+
		"\u0000\u0000B\u0115\u0001\u0000\u0000\u0000D\u011d\u0001\u0000\u0000\u0000"+
		"F\u0138\u0001\u0000\u0000\u0000HL\u0003\u0002\u0001\u0000IL\u0003\u0006"+
		"\u0003\u0000JL\u0003\u0012\t\u0000KH\u0001\u0000\u0000\u0000KI\u0001\u0000"+
		"\u0000\u0000KJ\u0001\u0000\u0000\u0000LO\u0001\u0000\u0000\u0000MK\u0001"+
		"\u0000\u0000\u0000MN\u0001\u0000\u0000\u0000NP\u0001\u0000\u0000\u0000"+
		"OM\u0001\u0000\u0000\u0000PQ\u0005\u0000\u0000\u0001Q\u0001\u0001\u0000"+
		"\u0000\u0000RU\u0005#\u0000\u0000SV\u0005/\u0000\u0000TV\u0003\u0004\u0002"+
		"\u0000US\u0001\u0000\u0000\u0000UT\u0001\u0000\u0000\u0000VW\u0001\u0000"+
		"\u0000\u0000WX\u0005&\u0000\u0000X\u0003\u0001\u0000\u0000\u0000Y^\u0005"+
		",\u0000\u0000Z[\u0005\'\u0000\u0000[]\u0005,\u0000\u0000\\Z\u0001\u0000"+
		"\u0000\u0000]`\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000^_\u0001"+
		"\u0000\u0000\u0000_\u0005\u0001\u0000\u0000\u0000`^\u0001\u0000\u0000"+
		"\u0000ab\u0005\u001d\u0000\u0000bc\u0003\b\u0004\u0000cd\u0005,\u0000"+
		"\u0000df\u0005(\u0000\u0000eg\u0003\n\u0005\u0000fe\u0001\u0000\u0000"+
		"\u0000fg\u0001\u0000\u0000\u0000gh\u0001\u0000\u0000\u0000hi\u0005)\u0000"+
		"\u0000ij\u0003\u0010\b\u0000j\u0007\u0001\u0000\u0000\u0000kn\u0005\u001e"+
		"\u0000\u0000ln\u0003\u0018\f\u0000mk\u0001\u0000\u0000\u0000ml\u0001\u0000"+
		"\u0000\u0000n\t\u0001\u0000\u0000\u0000op\u0003\f\u0006\u0000p\u000b\u0001"+
		"\u0000\u0000\u0000qv\u0003\u000e\u0007\u0000rs\u0005&\u0000\u0000su\u0003"+
		"\u000e\u0007\u0000tr\u0001\u0000\u0000\u0000ux\u0001\u0000\u0000\u0000"+
		"vt\u0001\u0000\u0000\u0000vw\u0001\u0000\u0000\u0000w\r\u0001\u0000\u0000"+
		"\u0000xv\u0001\u0000\u0000\u0000yz\u0003\u0018\f\u0000z{\u0005,\u0000"+
		"\u0000{\u000f\u0001\u0000\u0000\u0000|\u0080\u0005*\u0000\u0000}\u007f"+
		"\u0003\u0012\t\u0000~}\u0001\u0000\u0000\u0000\u007f\u0082\u0001\u0000"+
		"\u0000\u0000\u0080~\u0001\u0000\u0000\u0000\u0080\u0081\u0001\u0000\u0000"+
		"\u0000\u0081\u0083\u0001\u0000\u0000\u0000\u0082\u0080\u0001\u0000\u0000"+
		"\u0000\u0083\u0084\u0005+\u0000\u0000\u0084\u0011\u0001\u0000\u0000\u0000"+
		"\u0085\u0091\u0003\u0014\n\u0000\u0086\u0091\u0003\u0016\u000b\u0000\u0087"+
		"\u0091\u0003\u001e\u000f\u0000\u0088\u0091\u0003 \u0010\u0000\u0089\u0091"+
		"\u0003\"\u0011\u0000\u008a\u0091\u00032\u0019\u0000\u008b\u0091\u0003"+
		"0\u0018\u0000\u008c\u0091\u0003,\u0016\u0000\u008d\u0091\u0003.\u0017"+
		"\u0000\u008e\u0091\u00036\u001b\u0000\u008f\u0091\u0003\u0010\b\u0000"+
		"\u0090\u0085\u0001\u0000\u0000\u0000\u0090\u0086\u0001\u0000\u0000\u0000"+
		"\u0090\u0087\u0001\u0000\u0000\u0000\u0090\u0088\u0001\u0000\u0000\u0000"+
		"\u0090\u0089\u0001\u0000\u0000\u0000\u0090\u008a\u0001\u0000\u0000\u0000"+
		"\u0090\u008b\u0001\u0000\u0000\u0000\u0090\u008c\u0001\u0000\u0000\u0000"+
		"\u0090\u008d\u0001\u0000\u0000\u0000\u0090\u008e\u0001\u0000\u0000\u0000"+
		"\u0090\u008f\u0001\u0000\u0000\u0000\u0091\u0013\u0001\u0000\u0000\u0000"+
		"\u0092\u0093\u0005\u0007\u0000\u0000\u0093\u0094\u0003\u0018\f\u0000\u0094"+
		"\u0095\u0005,\u0000\u0000\u0095\u0096\u0005$\u0000\u0000\u0096\u0097\u0003"+
		"B!\u0000\u0097\u0098\u0005&\u0000\u0000\u0098\u0015\u0001\u0000\u0000"+
		"\u0000\u0099\u009a\u0005\b\u0000\u0000\u009a\u009b\u0005,\u0000\u0000"+
		"\u009b\u009c\u0005$\u0000\u0000\u009c\u009d\u0003B!\u0000\u009d\u009e"+
		"\u0005&\u0000\u0000\u009e\u0017\u0001\u0000\u0000\u0000\u009f\u00a0\u0007"+
		"\u0000\u0000\u0000\u00a0\u0019\u0001\u0000\u0000\u0000\u00a1\u00a6\u0005"+
		".\u0000\u0000\u00a2\u00a6\u0005-\u0000\u0000\u00a3\u00a6\u0005/\u0000"+
		"\u0000\u00a4\u00a6\u0003\u001c\u000e\u0000\u00a5\u00a1\u0001\u0000\u0000"+
		"\u0000\u00a5\u00a2\u0001\u0000\u0000\u0000\u00a5\u00a3\u0001\u0000\u0000"+
		"\u0000\u00a5\u00a4\u0001\u0000\u0000\u0000\u00a6\u001b\u0001\u0000\u0000"+
		"\u0000\u00a7\u00a8\u0007\u0001\u0000\u0000\u00a8\u001d\u0001\u0000\u0000"+
		"\u0000\u00a9\u00aa\u0005\u0016\u0000\u0000\u00aa\u00ab\u0005(\u0000\u0000"+
		"\u00ab\u00ac\u0003<\u001e\u0000\u00ac\u00ad\u0005)\u0000\u0000\u00ad\u00b0"+
		"\u0003\u0010\b\u0000\u00ae\u00af\u0005\u0017\u0000\u0000\u00af\u00b1\u0003"+
		"\u0010\b\u0000\u00b0\u00ae\u0001\u0000\u0000\u0000\u00b0\u00b1\u0001\u0000"+
		"\u0000\u0000\u00b1\u001f\u0001\u0000\u0000\u0000\u00b2\u00b3\u0005\u0018"+
		"\u0000\u0000\u00b3\u00b4\u0005(\u0000\u0000\u00b4\u00b5\u0003<\u001e\u0000"+
		"\u00b5\u00b6\u0005)\u0000\u0000\u00b6\u00b7\u0003\u0010\b\u0000\u00b7"+
		"!\u0001\u0000\u0000\u0000\u00b8\u00b9\u0005\u0019\u0000\u0000\u00b9\u00bb"+
		"\u0005(\u0000\u0000\u00ba\u00bc\u0003$\u0012\u0000\u00bb\u00ba\u0001\u0000"+
		"\u0000\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000"+
		"\u0000\u0000\u00bd\u00bf\u0005%\u0000\u0000\u00be\u00c0\u0003<\u001e\u0000"+
		"\u00bf\u00be\u0001\u0000\u0000\u0000\u00bf\u00c0\u0001\u0000\u0000\u0000"+
		"\u00c0\u00c1\u0001\u0000\u0000\u0000\u00c1\u00c3\u0005%\u0000\u0000\u00c2"+
		"\u00c4\u0003(\u0014\u0000\u00c3\u00c2\u0001\u0000\u0000\u0000\u00c3\u00c4"+
		"\u0001\u0000\u0000\u0000\u00c4\u00c5\u0001\u0000\u0000\u0000\u00c5\u00c6"+
		"\u0005)\u0000\u0000\u00c6\u00c7\u0003\u0010\b\u0000\u00c7#\u0001\u0000"+
		"\u0000\u0000\u00c8\u00cb\u0003&\u0013\u0000\u00c9\u00cb\u0003*\u0015\u0000"+
		"\u00ca\u00c8\u0001\u0000\u0000\u0000\u00ca\u00c9\u0001\u0000\u0000\u0000"+
		"\u00cb%\u0001\u0000\u0000\u0000\u00cc\u00cd\u0005\u0007\u0000\u0000\u00cd"+
		"\u00ce\u0003\u0018\f\u0000\u00ce\u00cf\u0005,\u0000\u0000\u00cf\u00d0"+
		"\u0005$\u0000\u0000\u00d0\u00d1\u0003B!\u0000\u00d1\'\u0001\u0000\u0000"+
		"\u0000\u00d2\u00d3\u0003*\u0015\u0000\u00d3)\u0001\u0000\u0000\u0000\u00d4"+
		"\u00d5\u0005,\u0000\u0000\u00d5\u00d6\u0005$\u0000\u0000\u00d6\u00d7\u0003"+
		"B!\u0000\u00d7+\u0001\u0000\u0000\u0000\u00d8\u00d9\u0005\u001a\u0000"+
		"\u0000\u00d9\u00da\u0005%\u0000\u0000\u00da-\u0001\u0000\u0000\u0000\u00db"+
		"\u00dc\u0005\u001b\u0000\u0000\u00dc\u00dd\u0005%\u0000\u0000\u00dd/\u0001"+
		"\u0000\u0000\u0000\u00de\u00e0\u0005\u001c\u0000\u0000\u00df\u00e1\u0003"+
		"B!\u0000\u00e0\u00df\u0001\u0000\u0000\u0000\u00e0\u00e1\u0001\u0000\u0000"+
		"\u0000\u00e1\u00e2\u0001\u0000\u0000\u0000\u00e2\u00e3\u0005%\u0000\u0000"+
		"\u00e31\u0001\u0000\u0000\u0000\u00e4\u00e5\u0005!\u0000\u0000\u00e5\u00e6"+
		"\u0005(\u0000\u0000\u00e6\u00e7\u0005,\u0000\u0000\u00e7\u00e8\u0005)"+
		"\u0000\u0000\u00e8\u00f0\u0005&\u0000\u0000\u00e9\u00ea\u0005\"\u0000"+
		"\u0000\u00ea\u00eb\u0005(\u0000\u0000\u00eb\u00ec\u00034\u001a\u0000\u00ec"+
		"\u00ed\u0005)\u0000\u0000\u00ed\u00ee\u0005&\u0000\u0000\u00ee\u00f0\u0001"+
		"\u0000\u0000\u0000\u00ef\u00e4\u0001\u0000\u0000\u0000\u00ef\u00e9\u0001"+
		"\u0000\u0000\u0000\u00f03\u0001\u0000\u0000\u0000\u00f1\u00f2\u0003B!"+
		"\u0000\u00f25\u0001\u0000\u0000\u0000\u00f3\u00f4\u0005 \u0000\u0000\u00f4"+
		"\u00f5\u0005,\u0000\u0000\u00f5\u00f7\u0005(\u0000\u0000\u00f6\u00f8\u0003"+
		"8\u001c\u0000\u00f7\u00f6\u0001\u0000\u0000\u0000\u00f7\u00f8\u0001\u0000"+
		"\u0000\u0000\u00f8\u00f9\u0001\u0000\u0000\u0000\u00f9\u00fa\u0005)\u0000"+
		"\u0000\u00fa\u00fb\u0005&\u0000\u0000\u00fb7\u0001\u0000\u0000\u0000\u00fc"+
		"\u0101\u0003:\u001d\u0000\u00fd\u00fe\u0005&\u0000\u0000\u00fe\u0100\u0003"+
		":\u001d\u0000\u00ff\u00fd\u0001\u0000\u0000\u0000\u0100\u0103\u0001\u0000"+
		"\u0000\u0000\u0101\u00ff\u0001\u0000\u0000\u0000\u0101\u0102\u0001\u0000"+
		"\u0000\u0000\u01029\u0001\u0000\u0000\u0000\u0103\u0101\u0001\u0000\u0000"+
		"\u0000\u0104\u0105\u0003B!\u0000\u0105;\u0001\u0000\u0000\u0000\u0106"+
		"\u0107\u0003>\u001f\u0000\u0107=\u0001\u0000\u0000\u0000\u0108\u010d\u0003"+
		"@ \u0000\u0109\u010a\u0005\u0014\u0000\u0000\u010a\u010c\u0003@ \u0000"+
		"\u010b\u0109\u0001\u0000\u0000\u0000\u010c\u010f\u0001\u0000\u0000\u0000"+
		"\u010d\u010b\u0001\u0000\u0000\u0000\u010d\u010e\u0001\u0000\u0000\u0000"+
		"\u010e?\u0001\u0000\u0000\u0000\u010f\u010d\u0001\u0000\u0000\u0000\u0110"+
		"\u0113\u0003B!\u0000\u0111\u0112\u0007\u0002\u0000\u0000\u0112\u0114\u0003"+
		"B!\u0000\u0113\u0111\u0001\u0000\u0000\u0000\u0113\u0114\u0001\u0000\u0000"+
		"\u0000\u0114A\u0001\u0000\u0000\u0000\u0115\u011a\u0003D\"\u0000\u0116"+
		"\u0117\u0007\u0003\u0000\u0000\u0117\u0119\u0003D\"\u0000\u0118\u0116"+
		"\u0001\u0000\u0000\u0000\u0119\u011c\u0001\u0000\u0000\u0000\u011a\u0118"+
		"\u0001\u0000\u0000\u0000\u011a\u011b\u0001\u0000\u0000\u0000\u011bC\u0001"+
		"\u0000\u0000\u0000\u011c\u011a\u0001\u0000\u0000\u0000\u011d\u0122\u0003"+
		"F#\u0000\u011e\u011f\u0007\u0004\u0000\u0000\u011f\u0121\u0003F#\u0000"+
		"\u0120\u011e\u0001\u0000\u0000\u0000\u0121\u0124\u0001\u0000\u0000\u0000"+
		"\u0122\u0120\u0001\u0000\u0000\u0000\u0122\u0123\u0001\u0000\u0000\u0000"+
		"\u0123E\u0001\u0000\u0000\u0000\u0124\u0122\u0001\u0000\u0000\u0000\u0125"+
		"\u0126\u0005\u0015\u0000\u0000\u0126\u0139\u0003F#\u0000\u0127\u0139\u0003"+
		"\u001a\r\u0000\u0128\u0139\u0005,\u0000\u0000\u0129\u012a\u0005(\u0000"+
		"\u0000\u012a\u012b\u0003<\u001e\u0000\u012b\u012c\u0005)\u0000\u0000\u012c"+
		"\u0139\u0001\u0000\u0000\u0000\u012d\u012e\u0005\r\u0000\u0000\u012e\u012f"+
		"\u0003<\u001e\u0000\u012f\u0130\u0005\r\u0000\u0000\u0130\u0139\u0001"+
		"\u0000\u0000\u0000\u0131\u0132\u0005 \u0000\u0000\u0132\u0133\u0005,\u0000"+
		"\u0000\u0133\u0135\u0005(\u0000\u0000\u0134\u0136\u00038\u001c\u0000\u0135"+
		"\u0134\u0001\u0000\u0000\u0000\u0135\u0136\u0001\u0000\u0000\u0000\u0136"+
		"\u0137\u0001\u0000\u0000\u0000\u0137\u0139\u0005)\u0000\u0000\u0138\u0125"+
		"\u0001\u0000\u0000\u0000\u0138\u0127\u0001\u0000\u0000\u0000\u0138\u0128"+
		"\u0001\u0000\u0000\u0000\u0138\u0129\u0001\u0000\u0000\u0000\u0138\u012d"+
		"\u0001\u0000\u0000\u0000\u0138\u0131\u0001\u0000\u0000\u0000\u0139G\u0001"+
		"\u0000\u0000\u0000\u0019KMU^fmv\u0080\u0090\u00a5\u00b0\u00bb\u00bf\u00c3"+
		"\u00ca\u00e0\u00ef\u00f7\u0101\u010d\u0113\u011a\u0122\u0135\u0138";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}