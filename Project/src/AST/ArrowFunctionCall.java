package AST;

import java.util.List;

public class ArrowFunctionCall {
    List<Parameter> parameters;

    ArrowBody arrowBody;

    public List<Parameter> getParameters() {
        return parameters;
    }

    public void setParameters(List<Parameter> parameters) {
        this.parameters = parameters;
    }

    public ArrowBody getArrowBody() {
        return arrowBody;
    }

    public void setArrowBody(ArrowBody arrowBody) {
        this.arrowBody = arrowBody;
    }

    @Override
    public String toString() {
        if(parameters != null)
            return " " + parameters + " => Body : "+ arrowBody.toString();

        return " Arrow Body : " + arrowBody.toString();
    }
}

