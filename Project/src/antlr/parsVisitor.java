// Generated from C:/Users/noor/IdeaProjects/compo3/src/antlr/pars.g4 by ANTLR 4.13.1
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link pars}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface parsVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link pars#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(pars.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(pars.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStatement(pars.ImportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#importHookStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportHookStatement(pars.ImportHookStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#hooks}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHooks(pars.HooksContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#exportStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportStatement(pars.ExportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(pars.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(pars.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(pars.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#functionBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionBody(pars.FunctionBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(pars.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(pars.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#objectsParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectsParameter(pars.ObjectsParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#htmlParamter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlParamter(pars.HtmlParamterContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(pars.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#jsxParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJsxParameter(pars.JsxParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#jsxElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJsxElement(pars.JsxElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#jsxAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJsxAttribute(pars.JsxAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#jsxStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJsxStatement(pars.JsxStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#useStateDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUseStateDeclaration(pars.UseStateDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#useStateCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUseStateCall(pars.UseStateCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunction(pars.ArrowFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#arrowBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowBody(pars.ArrowBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#useEffectDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUseEffectDeclaration(pars.UseEffectDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#arrowFunctionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunctionCall(pars.ArrowFunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#array}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray(pars.ArrayContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#jsxConditionalElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJsxConditionalElement(pars.JsxConditionalElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#useRefDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUseRefDeclaration(pars.UseRefDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link pars#pureReactElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPureReactElement(pars.PureReactElementContext ctx);
}