package AST;

import java.util.List;

public class Array {
    List<Expression> expressions;

    public List<Expression> getExpressions() {
        return expressions;
    }

    public void setExpressions(List<Expression> expressions) {
        this.expressions = expressions;
    }

    @Override
    public String toString() {
        return "Array: "+ expressions.toString();
    }
}
