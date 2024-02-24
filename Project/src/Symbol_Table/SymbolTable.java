package Symbol_Table;

import java.util.ArrayList;
import java.util.List;

public class SymbolTable {
    List<Row> rows = new ArrayList<>();

    public List<Row> getRows() {
        return rows;
    }

    public void setRows(List<Row> rows) {
        this.rows = rows;
    }

    public void print() {
        System.out.println("\n#################### SYMBOL TABLE #################### ");
        System.out.println("+______________________________+______________+__________________+________+");
        System.out.println("|              Symbol          |     Type     |       Value      |  Line  |");
        System.out.println("+______________________________+______________+__________________+________+");

        for (Row row : rows) {
            if (row != null) {
                System.out.printf("| %19s%-9s | %9s%-3s | %15s%-1s | %4s%-2s |\n",
                        row.getSymbol(), "", row.getType(), "", row.getValue(), "", row.getLine(), "");            }
        }

        System.out.println("+______________________________+______________+__________________+________+");
        System.out.println();
        System.out.println("\n####################### AST ######################### ");
    }
}
