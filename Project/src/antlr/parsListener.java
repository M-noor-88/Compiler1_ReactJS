// Generated from C:/Users/noor/IdeaProjects/compo3/src/antlr/pars.g4 by ANTLR 4.13.1
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link pars}.
 */
public interface parsListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link pars#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(pars.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(pars.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(pars.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(pars.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(pars.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(pars.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#importHookStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportHookStatement(pars.ImportHookStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#importHookStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportHookStatement(pars.ImportHookStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#hooks}.
	 * @param ctx the parse tree
	 */
	void enterHooks(pars.HooksContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#hooks}.
	 * @param ctx the parse tree
	 */
	void exitHooks(pars.HooksContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#exportStatement}.
	 * @param ctx the parse tree
	 */
	void enterExportStatement(pars.ExportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#exportStatement}.
	 * @param ctx the parse tree
	 */
	void exitExportStatement(pars.ExportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(pars.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(pars.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(pars.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(pars.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(pars.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(pars.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#functionBody}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBody(pars.FunctionBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#functionBody}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBody(pars.FunctionBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(pars.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(pars.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(pars.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(pars.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#objectsParameter}.
	 * @param ctx the parse tree
	 */
	void enterObjectsParameter(pars.ObjectsParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#objectsParameter}.
	 * @param ctx the parse tree
	 */
	void exitObjectsParameter(pars.ObjectsParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#htmlParamter}.
	 * @param ctx the parse tree
	 */
	void enterHtmlParamter(pars.HtmlParamterContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#htmlParamter}.
	 * @param ctx the parse tree
	 */
	void exitHtmlParamter(pars.HtmlParamterContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(pars.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(pars.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#jsxParameter}.
	 * @param ctx the parse tree
	 */
	void enterJsxParameter(pars.JsxParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#jsxParameter}.
	 * @param ctx the parse tree
	 */
	void exitJsxParameter(pars.JsxParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#jsxElement}.
	 * @param ctx the parse tree
	 */
	void enterJsxElement(pars.JsxElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#jsxElement}.
	 * @param ctx the parse tree
	 */
	void exitJsxElement(pars.JsxElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#jsxAttribute}.
	 * @param ctx the parse tree
	 */
	void enterJsxAttribute(pars.JsxAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#jsxAttribute}.
	 * @param ctx the parse tree
	 */
	void exitJsxAttribute(pars.JsxAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#jsxStatement}.
	 * @param ctx the parse tree
	 */
	void enterJsxStatement(pars.JsxStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#jsxStatement}.
	 * @param ctx the parse tree
	 */
	void exitJsxStatement(pars.JsxStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#useStateDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterUseStateDeclaration(pars.UseStateDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#useStateDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitUseStateDeclaration(pars.UseStateDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#useStateCall}.
	 * @param ctx the parse tree
	 */
	void enterUseStateCall(pars.UseStateCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#useStateCall}.
	 * @param ctx the parse tree
	 */
	void exitUseStateCall(pars.UseStateCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunction(pars.ArrowFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunction(pars.ArrowFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#arrowBody}.
	 * @param ctx the parse tree
	 */
	void enterArrowBody(pars.ArrowBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#arrowBody}.
	 * @param ctx the parse tree
	 */
	void exitArrowBody(pars.ArrowBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#useEffectDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterUseEffectDeclaration(pars.UseEffectDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#useEffectDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitUseEffectDeclaration(pars.UseEffectDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#arrowFunctionCall}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunctionCall(pars.ArrowFunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#arrowFunctionCall}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunctionCall(pars.ArrowFunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#array}.
	 * @param ctx the parse tree
	 */
	void enterArray(pars.ArrayContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#array}.
	 * @param ctx the parse tree
	 */
	void exitArray(pars.ArrayContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#jsxConditionalElement}.
	 * @param ctx the parse tree
	 */
	void enterJsxConditionalElement(pars.JsxConditionalElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#jsxConditionalElement}.
	 * @param ctx the parse tree
	 */
	void exitJsxConditionalElement(pars.JsxConditionalElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#useRefDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterUseRefDeclaration(pars.UseRefDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#useRefDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitUseRefDeclaration(pars.UseRefDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link pars#pureReactElement}.
	 * @param ctx the parse tree
	 */
	void enterPureReactElement(pars.PureReactElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link pars#pureReactElement}.
	 * @param ctx the parse tree
	 */
	void exitPureReactElement(pars.PureReactElementContext ctx);
}