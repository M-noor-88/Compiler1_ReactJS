package AST;

public class FunctionDeclaration extends Statement{
    String identifier;
    ParameterList parameterList;

    FunctionBody functionBody;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public ParameterList getParameterList() {
        return parameterList;
    }

    public void setParameterList(ParameterList parameterList) {
        this.parameterList = parameterList;
    }

    public FunctionBody getFunctionBody() {
        return functionBody;
    }

    public void setFunctionBody(FunctionBody functionBody) {
        this.functionBody = functionBody;
    }

    @Override
    public String toString() {
        if(parameterList != null)
            return "\nFunction Declare \nComponent Name:" + identifier +" \nParameters: " + parameterList.toString() + " \nFunction Body: { " +
                    functionBody.toString() +"  } \n";

        return "Function Declaration:  \nName: "+ identifier + " \nFunction Body:{ "+ functionBody.toString() +" }";
    }
}
