package AST;

public class UseStateCall {

    String identifier;
    Expression expression;

    ArrowFunctionCall arrowFunctionCall;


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

    public ArrowFunctionCall getArrowFunctionCall() {
        return arrowFunctionCall;
    }

    public void setArrowFunctionCall(ArrowFunctionCall arrowFunctionCall) {
        this.arrowFunctionCall = arrowFunctionCall;
    }

    @Override
    public String toString() {
        if(arrowFunctionCall != null)
            return " : "+ identifier +" Call : Arrow Func "+ arrowFunctionCall.toString() ;

        return " : "+ identifier +" Call:Exp "+ expression.toString() ;

    }
}
