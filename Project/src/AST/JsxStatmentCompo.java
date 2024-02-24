package AST;

import java.util.List;

public class JsxStatmentCompo extends Statement {
    String identifier;
    List<JsxAttribute> jsxAttributes;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public List<JsxAttribute> getJsxAttributes() {
        return jsxAttributes;
    }

    public void setJsxAttributes(List<JsxAttribute> jsxAttributes) {
        this.jsxAttributes = jsxAttributes;
    }

    @Override
    public String toString() {
        if (jsxAttributes != null)
            return "Call Component : Name: " + identifier + " | Props " + jsxAttributes.toString();

        return "Call Component : "+ identifier;
    }
}
