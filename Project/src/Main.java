import AST.Program;
import Visitors.MyVisitor;
import antlr.lex;
import antlr.pars;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;

import static org.antlr.v4.runtime.CharStreams.fromFileName;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws IOException {

        String source = "Test/products.jsx";

        CharStream charStream = fromFileName(source);

        lex lexer = new lex(charStream);

        CommonTokenStream tokens =  new CommonTokenStream(lexer);

        pars parser = new pars(tokens);

        ParseTree ast = parser.program();

        MyVisitor example1Visitors = new MyVisitor();

        Program program = (Program) example1Visitors.visit(ast);

        System.out.print(program.toString());
        }
    }