// Generated from C:/Users/ASUS/Desktop/JS_compiler/JS_compiler/src/JavaScriptParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link JavaScriptParser}.
 */
public interface JavaScriptParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(JavaScriptParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(JavaScriptParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(JavaScriptParser.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(JavaScriptParser.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(JavaScriptParser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(JavaScriptParser.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBody(JavaScriptParser.FunctionBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBody(JavaScriptParser.FunctionBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#functionBodyStatement}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBodyStatement(JavaScriptParser.FunctionBodyStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#functionBodyStatement}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBodyStatement(JavaScriptParser.FunctionBodyStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JavaScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(JavaScriptParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link JavaScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(JavaScriptParser.ProgramContext ctx);
}