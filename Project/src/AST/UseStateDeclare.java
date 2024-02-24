package AST;

public class UseStateDeclare extends Statement{
    String state;
    String setState;

    Expression expression;

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getSetState() {
        return setState;
    }

    public void setSetState(String setState) {
        this.setState = setState;
    }

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public String toString() {
        return "Use State Hook : [ "+ state + " , "+ setState + " ], State=" +expression.toString();
    }
}
