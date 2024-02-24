package AST;

public class ExportStatement extends Statement{
    String identifier;

    public ExportStatement(String identifier) {
        this.identifier = identifier;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public String toString() {
        return "Export Statement : " + identifier;
    }
}
