package AST;

import java.util.List;

public class UseRefDeclare extends Statement{
    String identifier;

    List<Expression> expressions;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public List<Expression> getExpressions() {
        return expressions;
    }

    public void setExpressions(List<Expression> expressions) {
        this.expressions = expressions;
    }

    @Override
    public String toString() {
        return "Use Ref Declaration : Variable:"+ identifier +
                "  Expression :"+expressions.toString();
    }
}
