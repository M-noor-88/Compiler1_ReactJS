package AST;

public class VariableDeclaration extends Statement{
    String identifier;
    Expression expression;
    JsxElement jsxElement;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    public JsxElement getJsxElement() {
        return jsxElement;
    }

    public void setJsxElement(JsxElement jsxElement) {
        this.jsxElement = jsxElement;
    }

    @Override
    public String toString() {
        if(jsxElement != null)
            return " Var Declare JsxEl: "+ identifier + " = " + jsxElement.toString();
        if(expression !=null)
            return " Var Declare Exp: "+ identifier + " = "+ expression.toString();

        return " Var Declare: "+ identifier;
    }
}
