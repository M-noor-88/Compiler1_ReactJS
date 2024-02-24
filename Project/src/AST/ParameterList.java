package AST;

import java.util.List;

public class ParameterList {
    List<Parameter> parameters;
    ParamterObject paramterObject;

    public List<Parameter> getParameters() {
        return parameters;
    }

    public void setParameters(List<Parameter> parameters) {
        this.parameters = parameters;
    }

    public ParamterObject getParamterObject() {
        return paramterObject;
    }

    public void setParamterObject(ParamterObject paramterObject) {
        this.paramterObject = paramterObject;
    }


    @Override
    public String toString() {
        if(paramterObject != null)
            return " List Object:{ "+ paramterObject.toString() + " }";
        return " List: " + parameters;
    }
}
