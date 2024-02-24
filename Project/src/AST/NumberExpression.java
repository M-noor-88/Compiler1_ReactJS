package AST;

public class NumberExpression extends Expression{
    public int value;

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return " Integer:" + String.valueOf(value);
    }
}
