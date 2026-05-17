// Generated from c:/Users/ASUS/Desktop/52123/SubC.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class SubCLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		DO=1, WHILE=2, PUTS=3, BREAK=4, LPAREN=5, RPAREN=6, LBRACE=7, RBRACE=8, 
		SEMICOLON=9, CERO=10, UNO=11, CADENA=12, WS=13;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"DO", "WHILE", "PUTS", "BREAK", "LPAREN", "RPAREN", "LBRACE", "RBRACE", 
			"SEMICOLON", "CERO", "UNO", "CADENA", "CARACTER", "LETRA", "DIGITO_F", 
			"SIMBOLO", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'do'", "'while'", "'puts'", "'break'", "'('", "')'", "'{'", "'}'", 
			"';'", "'0'", "'1'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "DO", "WHILE", "PUTS", "BREAK", "LPAREN", "RPAREN", "LBRACE", "RBRACE", 
			"SEMICOLON", "CERO", "UNO", "CADENA", "WS"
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


	public SubCLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "SubC.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\r_\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\u000b\u0001\u000b\u0004\u000bH\b\u000b\u000b\u000b\f\u000bI\u0001\u000b"+
		"\u0001\u000b\u0001\f\u0001\f\u0001\f\u0003\fQ\b\f\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u0010\u0004\u0010Z\b"+
		"\u0010\u000b\u0010\f\u0010[\u0001\u0010\u0001\u0010\u0000\u0000\u0011"+
		"\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r"+
		"\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\u0000\u001b\u0000"+
		"\u001d\u0000\u001f\u0000!\r\u0001\u0000\u0004\u0002\u0000AZaz\u0001\u0000"+
		"09\u0004\u0000 !,.::??\u0003\u0000\t\n\r\r  ^\u0000\u0001\u0001\u0000"+
		"\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000"+
		"\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000"+
		"\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000"+
		"\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000"+
		"\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000"+
		"\u0000\u0017\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0001"+
		"#\u0001\u0000\u0000\u0000\u0003&\u0001\u0000\u0000\u0000\u0005,\u0001"+
		"\u0000\u0000\u0000\u00071\u0001\u0000\u0000\u0000\t7\u0001\u0000\u0000"+
		"\u0000\u000b9\u0001\u0000\u0000\u0000\r;\u0001\u0000\u0000\u0000\u000f"+
		"=\u0001\u0000\u0000\u0000\u0011?\u0001\u0000\u0000\u0000\u0013A\u0001"+
		"\u0000\u0000\u0000\u0015C\u0001\u0000\u0000\u0000\u0017E\u0001\u0000\u0000"+
		"\u0000\u0019P\u0001\u0000\u0000\u0000\u001bR\u0001\u0000\u0000\u0000\u001d"+
		"T\u0001\u0000\u0000\u0000\u001fV\u0001\u0000\u0000\u0000!Y\u0001\u0000"+
		"\u0000\u0000#$\u0005d\u0000\u0000$%\u0005o\u0000\u0000%\u0002\u0001\u0000"+
		"\u0000\u0000&\'\u0005w\u0000\u0000\'(\u0005h\u0000\u0000()\u0005i\u0000"+
		"\u0000)*\u0005l\u0000\u0000*+\u0005e\u0000\u0000+\u0004\u0001\u0000\u0000"+
		"\u0000,-\u0005p\u0000\u0000-.\u0005u\u0000\u0000./\u0005t\u0000\u0000"+
		"/0\u0005s\u0000\u00000\u0006\u0001\u0000\u0000\u000012\u0005b\u0000\u0000"+
		"23\u0005r\u0000\u000034\u0005e\u0000\u000045\u0005a\u0000\u000056\u0005"+
		"k\u0000\u00006\b\u0001\u0000\u0000\u000078\u0005(\u0000\u00008\n\u0001"+
		"\u0000\u0000\u00009:\u0005)\u0000\u0000:\f\u0001\u0000\u0000\u0000;<\u0005"+
		"{\u0000\u0000<\u000e\u0001\u0000\u0000\u0000=>\u0005}\u0000\u0000>\u0010"+
		"\u0001\u0000\u0000\u0000?@\u0005;\u0000\u0000@\u0012\u0001\u0000\u0000"+
		"\u0000AB\u00050\u0000\u0000B\u0014\u0001\u0000\u0000\u0000CD\u00051\u0000"+
		"\u0000D\u0016\u0001\u0000\u0000\u0000EG\u0005\"\u0000\u0000FH\u0003\u0019"+
		"\f\u0000GF\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000IG\u0001\u0000"+
		"\u0000\u0000IJ\u0001\u0000\u0000\u0000JK\u0001\u0000\u0000\u0000KL\u0005"+
		"\"\u0000\u0000L\u0018\u0001\u0000\u0000\u0000MQ\u0003\u001b\r\u0000NQ"+
		"\u0003\u001d\u000e\u0000OQ\u0003\u001f\u000f\u0000PM\u0001\u0000\u0000"+
		"\u0000PN\u0001\u0000\u0000\u0000PO\u0001\u0000\u0000\u0000Q\u001a\u0001"+
		"\u0000\u0000\u0000RS\u0007\u0000\u0000\u0000S\u001c\u0001\u0000\u0000"+
		"\u0000TU\u0007\u0001\u0000\u0000U\u001e\u0001\u0000\u0000\u0000VW\u0007"+
		"\u0002\u0000\u0000W \u0001\u0000\u0000\u0000XZ\u0007\u0003\u0000\u0000"+
		"YX\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000\u0000[Y\u0001\u0000\u0000"+
		"\u0000[\\\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000\u0000]^\u0006\u0010"+
		"\u0000\u0000^\"\u0001\u0000\u0000\u0000\u0004\u0000IP[\u0001\u0006\u0000"+
		"\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}