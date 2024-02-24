package AST;

public class ArrowBody {
    UseStateCall useStateCall;
    JsxElement jsxElement;
    Expression expression;

    public UseStateCall getUseStateCall() {
        return useStateCall;
    }

    public void setUseStateCall(UseStateCall useStateCall) {
        this.useStateCall = useStateCall;
    }

    public JsxElement getJsxElement() {
        return jsxElement;
    }

    public void setJsxElement(JsxElement jsxElement) {
        this.jsxElement = jsxElement;
    }

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public String toString() {
        if(jsxElement != null)
            return "Arrow Body : Jsx Element : "+ jsxElement.toString();
        if(useStateCall != null)
            return "Arrow Body " + useStateCall.toString();

        return "Arrow Body : Expression : "+expression.toString();
    }
}
