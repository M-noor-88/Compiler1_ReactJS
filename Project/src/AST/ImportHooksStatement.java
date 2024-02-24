package AST;

import java.util.List;

public class ImportHooksStatement extends Statement{
    List<String> hooks;
    String module;

    public ImportHooksStatement(List<String> hooks, String module) {
        this.hooks = hooks;
        this.module = module;
    }

    public List<String> getHooks() {
        return hooks;
    }

    public void setHooks(List<String> hooks) {
        this.hooks = hooks;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    @Override
    public String toString() {
        return  "Import Hooks : " + hooks + " From " + module +"\n";
    }
}
