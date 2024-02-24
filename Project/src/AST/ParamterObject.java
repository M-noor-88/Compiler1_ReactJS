package AST;

import java.util.List;
public class ParamterObject {
    List<Parameter> parameterList;

    public List<Parameter> getParameterList() {
        return parameterList;
    }

    public void setParameterList(List<Parameter> parameterList) {
        this.parameterList = parameterList;
    }

    @Override
    public String toString() {
        return " Object destructuring: "+ parameterList.toString();
    }
}
