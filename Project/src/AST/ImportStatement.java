package AST;

public class ImportStatement extends Statement{
    String identifier;
    String module;
    public ImportStatement(String identifier, String module) {
        this.identifier = identifier;
        this.module = module;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
    public String getModule() {
        return module;
    }
    public void setModule(String module) {
        this.module = module;
    }

    @Override
    public String toString() {
        return "Import Statement : " + identifier + " From " + module +" \n " ;
    }
}
