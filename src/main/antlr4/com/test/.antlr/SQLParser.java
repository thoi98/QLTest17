// Generated from /Users/laishramthoungamba/IdeaProjects/test17/src/main/antlr4/com/test/SQL.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class SQLParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, ID=31, INT=32, 
		NEWLINE=33, WS=34;
	public static final int
		RULE_prog = 0, RULE_query = 1, RULE_insert = 2, RULE_select = 3, RULE_whereClause = 4, 
		RULE_orderByClause = 5, RULE_colOrderBy = 6, RULE_limitClause = 7, RULE_columnConditions = 8, 
		RULE_columnEquation = 9, RULE_columns = 10, RULE_commaSeparatedParams = 11, 
		RULE_param = 12;
	private static String[] makeRuleNames() {
		return new String[] {
			"prog", "query", "insert", "select", "whereClause", "orderByClause", 
			"colOrderBy", "limitClause", "columnConditions", "columnEquation", "columns", 
			"commaSeparatedParams", "param"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'INSERT'", "'INTO'", "'('", "')'", "'VALUES'", "'SELECT'", "'*'", 
			"'FROM'", "'FOR'", "'UPDATE'", "'WHERE'", "'ORDER BY'", "','", "'ASC'", 
			"'DESC'", "'LIMIT'", "':'", "'AND'", "'OR'", "'='", "'<>'", "'!='", "'>'", 
			"'=>'", "'<'", "'<='", "'IN'", "'NOT'", "'IS'", "'NULL'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, "ID", "INT", "NEWLINE", "WS"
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
	public String getGrammarFileName() { return "SQL.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public SQLParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgContext extends ParserRuleContext {
		public QueryContext query() {
			return getRuleContext(QueryContext.class,0);
		}
		public ProgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prog; }
	}

	public final ProgContext prog() throws RecognitionException {
		ProgContext _localctx = new ProgContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_prog);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(26);
			query();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class QueryContext extends ParserRuleContext {
		public QueryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_query; }
	 
		public QueryContext() { }
		public void copyFrom(QueryContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InsertQueryContext extends QueryContext {
		public InsertContext insert() {
			return getRuleContext(InsertContext.class,0);
		}
		public InsertQueryContext(QueryContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelectQueryContext extends QueryContext {
		public SelectContext select() {
			return getRuleContext(SelectContext.class,0);
		}
		public SelectQueryContext(QueryContext ctx) { copyFrom(ctx); }
	}

	public final QueryContext query() throws RecognitionException {
		QueryContext _localctx = new QueryContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_query);
		try {
			setState(30);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__5:
				_localctx = new SelectQueryContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(28);
				select();
				}
				break;
			case T__0:
				_localctx = new InsertQueryContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(29);
				insert();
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
	public static class InsertContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(SQLParser.ID, 0); }
		public ColumnsContext columns() {
			return getRuleContext(ColumnsContext.class,0);
		}
		public CommaSeparatedParamsContext commaSeparatedParams() {
			return getRuleContext(CommaSeparatedParamsContext.class,0);
		}
		public InsertContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_insert; }
	}

	public final InsertContext insert() throws RecognitionException {
		InsertContext _localctx = new InsertContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_insert);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(32);
			match(T__0);
			setState(33);
			match(T__1);
			setState(34);
			match(ID);
			setState(35);
			match(T__2);
			setState(36);
			columns();
			setState(37);
			match(T__3);
			setState(38);
			match(T__4);
			setState(39);
			match(T__2);
			setState(40);
			commaSeparatedParams();
			setState(41);
			match(T__3);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(SQLParser.ID, 0); }
		public ColumnsContext columns() {
			return getRuleContext(ColumnsContext.class,0);
		}
		public WhereClauseContext whereClause() {
			return getRuleContext(WhereClauseContext.class,0);
		}
		public OrderByClauseContext orderByClause() {
			return getRuleContext(OrderByClauseContext.class,0);
		}
		public LimitClauseContext limitClause() {
			return getRuleContext(LimitClauseContext.class,0);
		}
		public SelectContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_select; }
	}

	public final SelectContext select() throws RecognitionException {
		SelectContext _localctx = new SelectContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_select);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(43);
			match(T__5);
			setState(46);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__6:
				{
				setState(44);
				match(T__6);
				}
				break;
			case ID:
				{
				setState(45);
				columns();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(48);
			match(T__7);
			setState(49);
			match(ID);
			setState(51);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__10) {
				{
				setState(50);
				whereClause();
				}
			}

			setState(54);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__11) {
				{
				setState(53);
				orderByClause();
				}
			}

			setState(57);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__15) {
				{
				setState(56);
				limitClause();
				}
			}

			setState(61);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__8) {
				{
				setState(59);
				match(T__8);
				setState(60);
				match(T__9);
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
	public static class WhereClauseContext extends ParserRuleContext {
		public ColumnConditionsContext columnConditions() {
			return getRuleContext(ColumnConditionsContext.class,0);
		}
		public WhereClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whereClause; }
	}

	public final WhereClauseContext whereClause() throws RecognitionException {
		WhereClauseContext _localctx = new WhereClauseContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_whereClause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(63);
			match(T__10);
			setState(64);
			columnConditions();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OrderByClauseContext extends ParserRuleContext {
		public List<ColOrderByContext> colOrderBy() {
			return getRuleContexts(ColOrderByContext.class);
		}
		public ColOrderByContext colOrderBy(int i) {
			return getRuleContext(ColOrderByContext.class,i);
		}
		public OrderByClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_orderByClause; }
	}

	public final OrderByClauseContext orderByClause() throws RecognitionException {
		OrderByClauseContext _localctx = new OrderByClauseContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_orderByClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(66);
			match(T__11);
			setState(67);
			colOrderBy();
			setState(72);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__12) {
				{
				{
				setState(68);
				match(T__12);
				setState(69);
				colOrderBy();
				}
				}
				setState(74);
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
	public static class ColOrderByContext extends ParserRuleContext {
		public Token op;
		public TerminalNode ID() { return getToken(SQLParser.ID, 0); }
		public ColOrderByContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_colOrderBy; }
	}

	public final ColOrderByContext colOrderBy() throws RecognitionException {
		ColOrderByContext _localctx = new ColOrderByContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_colOrderBy);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			match(ID);
			setState(77);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__13 || _la==T__14) {
				{
				setState(76);
				((ColOrderByContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==T__13 || _la==T__14) ) {
					((ColOrderByContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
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
	public static class LimitClauseContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(SQLParser.INT, 0); }
		public TerminalNode ID() { return getToken(SQLParser.ID, 0); }
		public LimitClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_limitClause; }
	}

	public final LimitClauseContext limitClause() throws RecognitionException {
		LimitClauseContext _localctx = new LimitClauseContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_limitClause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(79);
			match(T__15);
			setState(83);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				{
				setState(80);
				match(INT);
				}
				break;
			case T__16:
				{
				setState(81);
				match(T__16);
				setState(82);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class ColumnConditionsContext extends ParserRuleContext {
		public Token op;
		public List<ColumnEquationContext> columnEquation() {
			return getRuleContexts(ColumnEquationContext.class);
		}
		public ColumnEquationContext columnEquation(int i) {
			return getRuleContext(ColumnEquationContext.class,i);
		}
		public List<ColumnConditionsContext> columnConditions() {
			return getRuleContexts(ColumnConditionsContext.class);
		}
		public ColumnConditionsContext columnConditions(int i) {
			return getRuleContext(ColumnConditionsContext.class,i);
		}
		public ColumnConditionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_columnConditions; }
	}

	public final ColumnConditionsContext columnConditions() throws RecognitionException {
		ColumnConditionsContext _localctx = new ColumnConditionsContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_columnConditions);
		int _la;
		try {
			int _alt;
			setState(104);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__16:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(85);
				columnEquation();
				setState(90);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(86);
						((ColumnConditionsContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__17 || _la==T__18) ) {
							((ColumnConditionsContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(87);
						columnEquation();
						}
						} 
					}
					setState(92);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
				}
				setState(97);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(93);
						((ColumnConditionsContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__17 || _la==T__18) ) {
							((ColumnConditionsContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(94);
						columnConditions();
						}
						} 
					}
					setState(99);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
				}
				}
				break;
			case T__2:
				enterOuterAlt(_localctx, 2);
				{
				setState(100);
				match(T__2);
				setState(101);
				columnConditions();
				setState(102);
				match(T__3);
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
	public static class ColumnEquationContext extends ParserRuleContext {
		public ColumnEquationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_columnEquation; }
	 
		public ColumnEquationContext() { }
		public void copyFrom(ColumnEquationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NotInOpContext extends ColumnEquationContext {
		public List<TerminalNode> ID() { return getTokens(SQLParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(SQLParser.ID, i);
		}
		public NotInOpContext(ColumnEquationContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IsNotNullOpContext extends ColumnEquationContext {
		public TerminalNode ID() { return getToken(SQLParser.ID, 0); }
		public IsNotNullOpContext(ColumnEquationContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InOpContext extends ColumnEquationContext {
		public List<TerminalNode> ID() { return getTokens(SQLParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(SQLParser.ID, i);
		}
		public InOpContext(ColumnEquationContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IsNullOpContext extends ColumnEquationContext {
		public TerminalNode ID() { return getToken(SQLParser.ID, 0); }
		public IsNullOpContext(ColumnEquationContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComparisonOpContext extends ColumnEquationContext {
		public Token op;
		public List<TerminalNode> ID() { return getTokens(SQLParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(SQLParser.ID, i);
		}
		public ComparisonOpContext(ColumnEquationContext ctx) { copyFrom(ctx); }
	}

	public final ColumnEquationContext columnEquation() throws RecognitionException {
		ColumnEquationContext _localctx = new ColumnEquationContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_columnEquation);
		int _la;
		try {
			setState(136);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				_localctx = new ComparisonOpContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(106);
				match(ID);
				setState(107);
				((ComparisonOpContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 133169152L) != 0)) ) {
					((ComparisonOpContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(108);
				match(T__16);
				setState(109);
				match(ID);
				}
				break;
			case 2:
				_localctx = new InOpContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(110);
				match(ID);
				setState(111);
				match(T__26);
				setState(112);
				match(T__2);
				setState(113);
				match(T__16);
				setState(114);
				match(ID);
				setState(115);
				match(T__3);
				}
				break;
			case 3:
				_localctx = new NotInOpContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(116);
				match(ID);
				setState(117);
				match(T__27);
				setState(118);
				match(T__26);
				setState(119);
				match(T__2);
				setState(120);
				match(T__16);
				setState(121);
				match(ID);
				setState(122);
				match(T__3);
				}
				break;
			case 4:
				_localctx = new IsNullOpContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(124);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__16) {
					{
					setState(123);
					match(T__16);
					}
				}

				setState(126);
				match(ID);
				setState(127);
				match(T__28);
				setState(128);
				match(T__29);
				}
				break;
			case 5:
				_localctx = new IsNotNullOpContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(130);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__16) {
					{
					setState(129);
					match(T__16);
					}
				}

				setState(132);
				match(ID);
				setState(133);
				match(T__28);
				setState(134);
				match(T__27);
				setState(135);
				match(T__29);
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
	public static class ColumnsContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(SQLParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(SQLParser.ID, i);
		}
		public ColumnsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_columns; }
	}

	public final ColumnsContext columns() throws RecognitionException {
		ColumnsContext _localctx = new ColumnsContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_columns);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(138);
			match(ID);
			setState(143);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__12) {
				{
				{
				setState(139);
				match(T__12);
				setState(140);
				match(ID);
				}
				}
				setState(145);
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
	public static class CommaSeparatedParamsContext extends ParserRuleContext {
		public List<ParamContext> param() {
			return getRuleContexts(ParamContext.class);
		}
		public ParamContext param(int i) {
			return getRuleContext(ParamContext.class,i);
		}
		public CommaSeparatedParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commaSeparatedParams; }
	}

	public final CommaSeparatedParamsContext commaSeparatedParams() throws RecognitionException {
		CommaSeparatedParamsContext _localctx = new CommaSeparatedParamsContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_commaSeparatedParams);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			param();
			setState(151);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__12) {
				{
				{
				setState(147);
				match(T__12);
				setState(148);
				param();
				}
				}
				setState(153);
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
		public TerminalNode ID() { return getToken(SQLParser.ID, 0); }
		public ParamContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_param; }
	}

	public final ParamContext param() throws RecognitionException {
		ParamContext _localctx = new ParamContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_param);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(154);
			match(T__16);
			setState(155);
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

	public static final String _serializedATN =
		"\u0004\u0001\"\u009e\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0003\u0001"+
		"\u001f\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003/\b\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0003\u00034\b\u0003\u0001\u0003\u0003\u0003"+
		"7\b\u0003\u0001\u0003\u0003\u0003:\b\u0003\u0001\u0003\u0001\u0003\u0003"+
		"\u0003>\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0005\u0005G\b\u0005\n\u0005\f\u0005J\t"+
		"\u0005\u0001\u0006\u0001\u0006\u0003\u0006N\b\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0003\u0007T\b\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0005\bY\b\b\n\b\f\b\\\t\b\u0001\b\u0001\b\u0005\b`\b\b\n\b\f\bc\t"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\bi\b\b\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t}\b\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0003\t\u0083\b\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0003\t\u0089\b\t\u0001\n\u0001\n\u0001\n\u0005\n\u008e\b\n\n\n\f\n"+
		"\u0091\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u0096\b\u000b"+
		"\n\u000b\f\u000b\u0099\t\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0000\u0000"+
		"\r\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u0000"+
		"\u0003\u0001\u0000\u000e\u000f\u0001\u0000\u0012\u0013\u0001\u0000\u0014"+
		"\u001a\u00a4\u0000\u001a\u0001\u0000\u0000\u0000\u0002\u001e\u0001\u0000"+
		"\u0000\u0000\u0004 \u0001\u0000\u0000\u0000\u0006+\u0001\u0000\u0000\u0000"+
		"\b?\u0001\u0000\u0000\u0000\nB\u0001\u0000\u0000\u0000\fK\u0001\u0000"+
		"\u0000\u0000\u000eO\u0001\u0000\u0000\u0000\u0010h\u0001\u0000\u0000\u0000"+
		"\u0012\u0088\u0001\u0000\u0000\u0000\u0014\u008a\u0001\u0000\u0000\u0000"+
		"\u0016\u0092\u0001\u0000\u0000\u0000\u0018\u009a\u0001\u0000\u0000\u0000"+
		"\u001a\u001b\u0003\u0002\u0001\u0000\u001b\u0001\u0001\u0000\u0000\u0000"+
		"\u001c\u001f\u0003\u0006\u0003\u0000\u001d\u001f\u0003\u0004\u0002\u0000"+
		"\u001e\u001c\u0001\u0000\u0000\u0000\u001e\u001d\u0001\u0000\u0000\u0000"+
		"\u001f\u0003\u0001\u0000\u0000\u0000 !\u0005\u0001\u0000\u0000!\"\u0005"+
		"\u0002\u0000\u0000\"#\u0005\u001f\u0000\u0000#$\u0005\u0003\u0000\u0000"+
		"$%\u0003\u0014\n\u0000%&\u0005\u0004\u0000\u0000&\'\u0005\u0005\u0000"+
		"\u0000\'(\u0005\u0003\u0000\u0000()\u0003\u0016\u000b\u0000)*\u0005\u0004"+
		"\u0000\u0000*\u0005\u0001\u0000\u0000\u0000+.\u0005\u0006\u0000\u0000"+
		",/\u0005\u0007\u0000\u0000-/\u0003\u0014\n\u0000.,\u0001\u0000\u0000\u0000"+
		".-\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u000001\u0005\b\u0000\u0000"+
		"13\u0005\u001f\u0000\u000024\u0003\b\u0004\u000032\u0001\u0000\u0000\u0000"+
		"34\u0001\u0000\u0000\u000046\u0001\u0000\u0000\u000057\u0003\n\u0005\u0000"+
		"65\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u000079\u0001\u0000\u0000"+
		"\u00008:\u0003\u000e\u0007\u000098\u0001\u0000\u0000\u00009:\u0001\u0000"+
		"\u0000\u0000:=\u0001\u0000\u0000\u0000;<\u0005\t\u0000\u0000<>\u0005\n"+
		"\u0000\u0000=;\u0001\u0000\u0000\u0000=>\u0001\u0000\u0000\u0000>\u0007"+
		"\u0001\u0000\u0000\u0000?@\u0005\u000b\u0000\u0000@A\u0003\u0010\b\u0000"+
		"A\t\u0001\u0000\u0000\u0000BC\u0005\f\u0000\u0000CH\u0003\f\u0006\u0000"+
		"DE\u0005\r\u0000\u0000EG\u0003\f\u0006\u0000FD\u0001\u0000\u0000\u0000"+
		"GJ\u0001\u0000\u0000\u0000HF\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000"+
		"\u0000I\u000b\u0001\u0000\u0000\u0000JH\u0001\u0000\u0000\u0000KM\u0005"+
		"\u001f\u0000\u0000LN\u0007\u0000\u0000\u0000ML\u0001\u0000\u0000\u0000"+
		"MN\u0001\u0000\u0000\u0000N\r\u0001\u0000\u0000\u0000OS\u0005\u0010\u0000"+
		"\u0000PT\u0005 \u0000\u0000QR\u0005\u0011\u0000\u0000RT\u0005\u001f\u0000"+
		"\u0000SP\u0001\u0000\u0000\u0000SQ\u0001\u0000\u0000\u0000T\u000f\u0001"+
		"\u0000\u0000\u0000UZ\u0003\u0012\t\u0000VW\u0007\u0001\u0000\u0000WY\u0003"+
		"\u0012\t\u0000XV\u0001\u0000\u0000\u0000Y\\\u0001\u0000\u0000\u0000ZX"+
		"\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000\u0000[a\u0001\u0000\u0000"+
		"\u0000\\Z\u0001\u0000\u0000\u0000]^\u0007\u0001\u0000\u0000^`\u0003\u0010"+
		"\b\u0000_]\u0001\u0000\u0000\u0000`c\u0001\u0000\u0000\u0000a_\u0001\u0000"+
		"\u0000\u0000ab\u0001\u0000\u0000\u0000bi\u0001\u0000\u0000\u0000ca\u0001"+
		"\u0000\u0000\u0000de\u0005\u0003\u0000\u0000ef\u0003\u0010\b\u0000fg\u0005"+
		"\u0004\u0000\u0000gi\u0001\u0000\u0000\u0000hU\u0001\u0000\u0000\u0000"+
		"hd\u0001\u0000\u0000\u0000i\u0011\u0001\u0000\u0000\u0000jk\u0005\u001f"+
		"\u0000\u0000kl\u0007\u0002\u0000\u0000lm\u0005\u0011\u0000\u0000m\u0089"+
		"\u0005\u001f\u0000\u0000no\u0005\u001f\u0000\u0000op\u0005\u001b\u0000"+
		"\u0000pq\u0005\u0003\u0000\u0000qr\u0005\u0011\u0000\u0000rs\u0005\u001f"+
		"\u0000\u0000s\u0089\u0005\u0004\u0000\u0000tu\u0005\u001f\u0000\u0000"+
		"uv\u0005\u001c\u0000\u0000vw\u0005\u001b\u0000\u0000wx\u0005\u0003\u0000"+
		"\u0000xy\u0005\u0011\u0000\u0000yz\u0005\u001f\u0000\u0000z\u0089\u0005"+
		"\u0004\u0000\u0000{}\u0005\u0011\u0000\u0000|{\u0001\u0000\u0000\u0000"+
		"|}\u0001\u0000\u0000\u0000}~\u0001\u0000\u0000\u0000~\u007f\u0005\u001f"+
		"\u0000\u0000\u007f\u0080\u0005\u001d\u0000\u0000\u0080\u0089\u0005\u001e"+
		"\u0000\u0000\u0081\u0083\u0005\u0011\u0000\u0000\u0082\u0081\u0001\u0000"+
		"\u0000\u0000\u0082\u0083\u0001\u0000\u0000\u0000\u0083\u0084\u0001\u0000"+
		"\u0000\u0000\u0084\u0085\u0005\u001f\u0000\u0000\u0085\u0086\u0005\u001d"+
		"\u0000\u0000\u0086\u0087\u0005\u001c\u0000\u0000\u0087\u0089\u0005\u001e"+
		"\u0000\u0000\u0088j\u0001\u0000\u0000\u0000\u0088n\u0001\u0000\u0000\u0000"+
		"\u0088t\u0001\u0000\u0000\u0000\u0088|\u0001\u0000\u0000\u0000\u0088\u0082"+
		"\u0001\u0000\u0000\u0000\u0089\u0013\u0001\u0000\u0000\u0000\u008a\u008f"+
		"\u0005\u001f\u0000\u0000\u008b\u008c\u0005\r\u0000\u0000\u008c\u008e\u0005"+
		"\u001f\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008e\u0091\u0001"+
		"\u0000\u0000\u0000\u008f\u008d\u0001\u0000\u0000\u0000\u008f\u0090\u0001"+
		"\u0000\u0000\u0000\u0090\u0015\u0001\u0000\u0000\u0000\u0091\u008f\u0001"+
		"\u0000\u0000\u0000\u0092\u0097\u0003\u0018\f\u0000\u0093\u0094\u0005\r"+
		"\u0000\u0000\u0094\u0096\u0003\u0018\f\u0000\u0095\u0093\u0001\u0000\u0000"+
		"\u0000\u0096\u0099\u0001\u0000\u0000\u0000\u0097\u0095\u0001\u0000\u0000"+
		"\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098\u0017\u0001\u0000\u0000"+
		"\u0000\u0099\u0097\u0001\u0000\u0000\u0000\u009a\u009b\u0005\u0011\u0000"+
		"\u0000\u009b\u009c\u0005\u001f\u0000\u0000\u009c\u0019\u0001\u0000\u0000"+
		"\u0000\u0011\u001e.369=HMSZah|\u0082\u0088\u008f\u0097";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}