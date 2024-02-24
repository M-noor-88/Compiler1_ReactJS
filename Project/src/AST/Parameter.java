package AST;

import java.util.List;

public class Parameter {
    String parameter;

    JsxParameter jsxParameter;


    public String getParameter() {
        return parameter;
    }

    public void setParameter(String parameter) {
        this.parameter = parameter;
    }

    public JsxParameter getJsxParameter() {
        return jsxParameter;
    }

    public void setJsxParameter(JsxParameter jsxParameter) {
        this.jsxParameter = jsxParameter;
    }

    @Override
    public String toString() {
        if(jsxParameter != null)
            return "Jsx Parameter :"+ jsxParameter.toString();
        return "Parameter :" + parameter;
    }
}
