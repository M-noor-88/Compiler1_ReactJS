package AST;

public class UseEffectDeclaration extends Statement{

    ArrowFunctionCall arrowFunctionCall;

    Array array;

    public ArrowFunctionCall getArrowFunctionCall() {
        return arrowFunctionCall;
    }

    public void setArrowFunctionCall(ArrowFunctionCall arrowFunctionCall) {
        this.arrowFunctionCall = arrowFunctionCall;
    }

    public Array getArray() {
        return array;
    }

    public void setArray(Array array) {
        this.array = array;
    }

    @Override
    public String toString() {
        if(array != null)
            return "Use Effect Declaration :  Arrow Func : " + arrowFunctionCall.toString() +
                    "  With: " + array.toString();

        return " Use Effect Declaration :  Arrow Func : " + arrowFunctionCall.toString();
    }
}
