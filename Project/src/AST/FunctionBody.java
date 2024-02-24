package AST;


import antlr.pars;

import java.util.List;

public class FunctionBody {

    List<VariableDeclaration> variableDeclaration;

    UseEffectDeclaration useEffectDeclaration;

    List<UseStateDeclare> useStateDeclare;

    UseRefDeclare useRefDeclare;

    ReturnStatement returnStatement;

    List<UseStateCall> useStateCall;

    List<ArrowFunction> arrowFunction;

    JsxConditionalElement jsxConditionalElement;

    Expression expression;


    public List<VariableDeclaration> getVariableDeclaration() {
        return variableDeclaration;
    }

    public void setVariableDeclaration(List<VariableDeclaration> variableDeclaration) {
        this.variableDeclaration = variableDeclaration;
    }

    public UseEffectDeclaration getUseEffectDeclaration() {
        return useEffectDeclaration;
    }

    public void setUseEffectDeclaration(UseEffectDeclaration useEffectDeclaration) {
        this.useEffectDeclaration = useEffectDeclaration;
    }


    public List<UseStateDeclare> getUseStateDeclare() {
        return useStateDeclare;
    }

    public void setUseStateDeclare(List<UseStateDeclare> useStateDeclare) {
        this.useStateDeclare = useStateDeclare;
    }

    public UseRefDeclare getUseRefDeclare() {
        return useRefDeclare;
    }

    public void setUseRefDeclare(UseRefDeclare useRefDeclare) {
        this.useRefDeclare = useRefDeclare;
    }

    public ReturnStatement getReturnStatement() {
        return returnStatement;
    }

    public void setReturnStatement(ReturnStatement returnStatement) {
        this.returnStatement = returnStatement;
    }


    public List<UseStateCall> getUseStateCall() {
        return useStateCall;
    }

    public void setUseStateCall(List<UseStateCall> useStateCall) {
        this.useStateCall = useStateCall;
    }

    public List<ArrowFunction> getArrowFunction() {
        return arrowFunction;
    }

    public void setArrowFunction(List<ArrowFunction> arrowFunction) {
        this.arrowFunction = arrowFunction;
    }

    public JsxConditionalElement getJsxConditionalElement() {
        return jsxConditionalElement;
    }

    public void setJsxConditionalElement(JsxConditionalElement jsxConditionalElement) {
        this.jsxConditionalElement = jsxConditionalElement;
    }

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        if (variableDeclaration != null) {
            result.append("\n * Function Body Variable Declare: ").append(variableDeclaration.toString()).append("\n");
        }
        if (useEffectDeclaration != null) {
            result.append("\n * Function Body Use Effect Declare: ").append(useEffectDeclaration.toString()).append("\n");
        }
        if (useRefDeclare != null) {
            result.append("\n * Function Body Use Ref Declare: ").append(useRefDeclare.toString()).append("\n");
        }
        if (useStateDeclare != null) {
            result.append("\n * Function Body Use State Declare: ").append("\n    ").append(useStateDeclare.toString()).append("\n");
        }
        if (jsxConditionalElement != null) {
            result.append("\n * Function Body Jsx Conditional: ").append(jsxConditionalElement.toString()).append("\n");
        }
        if (arrowFunction != null) {
            result.append("\n * Function Body Arrow Function: ").append(arrowFunction.toString()).append("\n");
        }
        if (expression != null) {
            result.append("\n * Function Body Expression: ").append(expression.toString()).append("\n");
        }
        if (useStateCall != null) {
            result.append("\n * Function Body UseState Call: ").append(useStateCall.toString()).append("\n");
        }
        if(returnStatement != null) {
            result.append("\n * Function Body Return statement: ").append("\n   ").append(returnStatement.toString()).append("\n");
        }

        return result.toString();

    }




}
