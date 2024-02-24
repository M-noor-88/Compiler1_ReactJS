package AST;

import java.util.List;

public class PureReactElement extends Statement{
    String identifier;

    Expression elementName;
    Expression content;

    List<ParameterHtml> parameterHtmls;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public Expression getElementName() {
        return elementName;
    }

    public void setElementName(Expression elementName) {
        this.elementName = elementName;
    }

    public Expression getContent() {
        return content;
    }

    public void setContent(Expression content) {
        this.content = content;
    }

    public List<ParameterHtml> getParameterHtmls() {
        return parameterHtmls;
    }

    public void setParameterHtmls(List<ParameterHtml> parameterHtmls) {
        this.parameterHtmls = parameterHtmls;
    }


    @Override
    public String toString() {
        if(parameterHtmls != null)
            return "Pure React : Variable:" + identifier + " Element-Tag:"+ elementName.toString() +
                    "  Html-Attributes:"+ parameterHtmls.toString() +
                    "  Content:" + content.toString();
        return "Pure React :  Variable:"+ identifier + " Element-Tag:"+ elementName.toString() +
                " Content:" + content.toString();
    }
}
