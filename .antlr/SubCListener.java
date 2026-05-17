// Generated from c:/Users/ASUS/Desktop/52123/SubC.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link SubCParser}.
 */
public interface SubCListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link SubCParser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(SubCParser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link SubCParser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(SubCParser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link SubCParser#instrucciones}.
	 * @param ctx the parse tree
	 */
	void enterInstrucciones(SubCParser.InstruccionesContext ctx);
	/**
	 * Exit a parse tree produced by {@link SubCParser#instrucciones}.
	 * @param ctx the parse tree
	 */
	void exitInstrucciones(SubCParser.InstruccionesContext ctx);
	/**
	 * Enter a parse tree produced by {@link SubCParser#instruccion}.
	 * @param ctx the parse tree
	 */
	void enterInstruccion(SubCParser.InstruccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SubCParser#instruccion}.
	 * @param ctx the parse tree
	 */
	void exitInstruccion(SubCParser.InstruccionContext ctx);
	/**
	 * Enter a parse tree produced by {@link SubCParser#bucle}.
	 * @param ctx the parse tree
	 */
	void enterBucle(SubCParser.BucleContext ctx);
	/**
	 * Exit a parse tree produced by {@link SubCParser#bucle}.
	 * @param ctx the parse tree
	 */
	void exitBucle(SubCParser.BucleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code soloSalida}
	 * labeled alternative in {@link SubCParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void enterSoloSalida(SubCParser.SoloSalidaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code soloSalida}
	 * labeled alternative in {@link SubCParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void exitSoloSalida(SubCParser.SoloSalidaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code salidaYSentencia}
	 * labeled alternative in {@link SubCParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void enterSalidaYSentencia(SubCParser.SalidaYSentenciaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code salidaYSentencia}
	 * labeled alternative in {@link SubCParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void exitSalidaYSentencia(SubCParser.SalidaYSentenciaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code soloTerminar}
	 * labeled alternative in {@link SubCParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void enterSoloTerminar(SubCParser.SoloTerminarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code soloTerminar}
	 * labeled alternative in {@link SubCParser#sentencia}.
	 * @param ctx the parse tree
	 */
	void exitSoloTerminar(SubCParser.SoloTerminarContext ctx);
	/**
	 * Enter a parse tree produced by {@link SubCParser#salida}.
	 * @param ctx the parse tree
	 */
	void enterSalida(SubCParser.SalidaContext ctx);
	/**
	 * Exit a parse tree produced by {@link SubCParser#salida}.
	 * @param ctx the parse tree
	 */
	void exitSalida(SubCParser.SalidaContext ctx);
	/**
	 * Enter a parse tree produced by {@link SubCParser#terminar}.
	 * @param ctx the parse tree
	 */
	void enterTerminar(SubCParser.TerminarContext ctx);
	/**
	 * Exit a parse tree produced by {@link SubCParser#terminar}.
	 * @param ctx the parse tree
	 */
	void exitTerminar(SubCParser.TerminarContext ctx);
	/**
	 * Enter a parse tree produced by {@link SubCParser#condicion}.
	 * @param ctx the parse tree
	 */
	void enterCondicion(SubCParser.CondicionContext ctx);
	/**
	 * Exit a parse tree produced by {@link SubCParser#condicion}.
	 * @param ctx the parse tree
	 */
	void exitCondicion(SubCParser.CondicionContext ctx);
}