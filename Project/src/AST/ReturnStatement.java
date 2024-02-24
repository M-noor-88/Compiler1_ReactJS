package AST;

public class ReturnStatement {
    String string;
    String identifier;
    JsxElement jsxElement;
    JsxConditionalElement jsxConditionalElement;

    public String getString() {
        return string;
    }

    public void setString(String string) {
        this.string = string;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public JsxElement getJsxElement() {
        return jsxElement;
    }

    public void setJsxElement(JsxElement jsxElement) {
        this.jsxElement = jsxElement;
    }

    public JsxConditionalElement getJsxConditionalElement() {
        return jsxConditionalElement;
    }

    public void setJsxConditionalElement(JsxConditionalElement jsxConditionalElement) {
        this.jsxConditionalElement = jsxConditionalElement;
    }

    @Override
    public String toString() {
        if(jsxElement != null)
            return  " Return Statement : Jsx Element : " + jsxElement.toString() +" \n";
        if(jsxConditionalElement != null)
            return  " Return Statement :  \n Jsx Conditional Element : " + jsxConditionalElement.toString() +"\n";
        if(string !=null)
            return  " Return Statement : String : "+string;
        return  " Return Statement : Identifier : "+identifier;
    }
}
