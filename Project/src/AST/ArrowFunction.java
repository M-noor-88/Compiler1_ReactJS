package AST;

import java.util.List;

public class ArrowFunction {
    String identifier;
    List<Parameter> parameters;

    List<ArrowBody> arrowBodyList;


    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public List<Parameter> getParameters() {
        return parameters;
    }

    public void setParameters(List<Parameter> parameters) {
        this.parameters = parameters;
    }

    public List<ArrowBody> getArrowBodyList() {
        return arrowBodyList;
    }

    public void setArrowBodyList(List<ArrowBody> arrowBodyList) {
        this.arrowBodyList = arrowBodyList;
    }

    @Override
    public String toString() {
        if(parameters != null)
            return "\n    Arrow Function Name:"+ identifier + "(: Parameters : "+ parameters.toString() +
                    ") =>  Arrow Body:  { "+ arrowBodyList.toString() + " } ";
        return "\n     Arrow Function Name:"+ identifier + " () => { Arrow Body:  "+ arrowBodyList.toString() + " }";
    }
}
