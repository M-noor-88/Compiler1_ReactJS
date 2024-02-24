package AST;

import java.util.List;

public class JsxConditionalElement {
    String identifier;

    List<JsxElement> jsxElements;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public List<JsxElement> getJsxElements() {
        return jsxElements;
    }

    public void setJsxElements(List<JsxElement> jsxElements) {
        this.jsxElements = jsxElements;
    }

    @Override
    public String toString() {
        return " Jsx Conditional Element :  id " +identifier + " inside it Elements: "+ jsxElements.toString();
    }
}
