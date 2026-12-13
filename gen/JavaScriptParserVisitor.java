// Generated from C:/Users/ASUS/Desktop/JS_compiler/JS_compiler/src/JavaScriptParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link JavaScriptParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface JavaScriptParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(JavaScriptParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(JavaScriptParser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(JavaScriptParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#functionBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionBody(JavaScriptParser.FunctionBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#functionBodyStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionBodyStatement(JavaScriptParser.FunctionBodyStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JavaScriptParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(JavaScriptParser.ProgramContext ctx);
}