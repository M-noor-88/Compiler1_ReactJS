package Visitors;

import AST.Program;
import AST.Statement;
import Symbol_Table.Row;
import Symbol_Table.SymbolTable;
import antlr.pars;
import antlr.parsBaseVisitor;
import AST.*;

import java.util.ArrayList;
import java.util.List;


public class MyVisitor extends parsBaseVisitor {


    SymbolTable symbolTable = new SymbolTable();

    @Override
    public Program visitProgram(pars.ProgramContext ctx) {
        List<Statement> statements = new ArrayList<>();
        Program program = new Program(statements);

        for(int i=0;i<ctx.statement().size(); i++) {
            if (ctx.statement(i) != null)
            {
                program.getStatements().add(visitStatement(ctx.statement(i)));
            }
        }
        // Symbol Table Print
        this.symbolTable.print();
        return program;

    }

    @Override
    public Statement visitStatement(pars.StatementContext ctx) {
        if(ctx.importStatement() != null) {
            return (Statement) visit(ctx.importStatement());
        }
        else if(ctx.importHookStatement() != null) {
            return (Statement) visit(ctx.importHookStatement());
        }
        else if(ctx.exportStatement() != null) {
            return (Statement) visit(ctx.exportStatement());
        }
        else if(ctx.variableDeclaration() != null) {
            return (Statement) visit(ctx.variableDeclaration());
        }
        else if(ctx.functionDeclaration() != null) {
            return (Statement) visit(ctx.functionDeclaration());
        }
        else if(ctx.jsxStatement() != null) {
            return (Statement) visit(ctx.jsxStatement());
        }
        else if (ctx.useStateDeclaration() != null) {
            return (Statement) visit(ctx.useStateDeclaration());
        }
        else if (ctx.useStateCall() != null) {
            return (Statement) visit(ctx.useStateCall());
        }
        else if(ctx.arrowFunction() != null) {
            return (Statement) visit(ctx.arrowFunction());
        }
        else if(ctx.jsxElement() != null) {
            return (Statement) visit(ctx.jsxElement());
        }
        else if(ctx.useEffectDeclaration() != null) {
            return (Statement) visit(ctx.useEffectDeclaration());
        }
        else if(ctx.useRefDeclaration() != null) {
            return (Statement) visit(ctx.useRefDeclaration());
        }
        else if(ctx.pureReactElement() != null) {
            return (Statement) visit(ctx.pureReactElement());
        }
        else {
            throw new RuntimeException("Invalid statement");
        }
    }

    @Override
    public ImportStatement visitImportStatement(pars.ImportStatementContext ctx) {
        String identifier = ctx.IDENTIFIER().getText();
        String module = ctx.STRING_LITERAL().getText();

        // Symbol Table
        Row row = new Row();
        row.setSymbol(identifier);
        row.setType("Import");
        row.setValue("----");
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);

        return new ImportStatement(identifier , module);
    }

    @Override
    public ImportHooksStatement visitImportHookStatement(pars.ImportHookStatementContext ctx) {
        String module = ctx.STRING_LITERAL().getText();
        List<String> hooks = new ArrayList<>();

        // Iterate over the hooks production
        for (pars.HooksContext hookContext : ctx.hooks()) {
            String hook = hookContext.getText();
            hooks.add(hook);

            // Symbol Table
            Row row = new Row();
            row.setSymbol(hook);
            row.setType("Imp/Hook");
            row.setValue("----");
            row.setLine(ctx.getStart().getLine());
            symbolTable.getRows().add(row);
        }

        return new ImportHooksStatement(hooks , module);
    }

    @Override
    public ExportStatement visitExportStatement(pars.ExportStatementContext ctx) {
        String module = ctx.IDENTIFIER().getText();

        // Symbol Table
        Row row = new Row();
        row.setSymbol(module);
        row.setType("Export");
        row.setValue("----");
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);

        return new ExportStatement(module);
    }

    @Override
    public VariableDeclaration visitVariableDeclaration(pars.VariableDeclarationContext ctx) {

        VariableDeclaration variableDeclaration = new VariableDeclaration();
        variableDeclaration.setIdentifier(ctx.IDENTIFIER().getText());


        if (ctx.expression() != null) {
            Expression expression = visitExpression(ctx.expression());
            variableDeclaration.setExpression(expression);

            // Symbol Table
            Row row = new Row();
            row.setSymbol(ctx.IDENTIFIER().getText());

            row.setType(expression.toString().split(":")[0].trim());
            row.setValue(expression.toString().split(":")[1].trim());
            row.setLine(ctx.getStart().getLine());
            symbolTable.getRows().add(row);
            //----------
        }

        if (ctx.jsxElement() != null) {
            // Symbol Table
            Row row = new Row();
            row.setSymbol(ctx.IDENTIFIER().getText());
            row.setType("JsxElem");
            row.setValue(ctx.jsxElement().JSX_OPENING_TAG().getText()+">");
            row.setLine(ctx.getStart().getLine());
            symbolTable.getRows().add(row);
            //----------

            JsxElement jsxElement = visitJsxElement(ctx.jsxElement());
            variableDeclaration.setJsxElement(jsxElement);


        }

        return variableDeclaration;

    }

    @Override
    public Expression visitExpression(pars.ExpressionContext ctx) {

        if (ctx.STRING_LITERAL() != null) {
            StringLitralExpression stringExpression = new StringLitralExpression();
            stringExpression.setValue(ctx.STRING_LITERAL().getText());

            return stringExpression;
        } else if (ctx.IDENTIFIER() != null) {
            IdentifierExpression identifierExpression = new IdentifierExpression();
            identifierExpression.setIdentifier(ctx.IDENTIFIER().getText());
            return identifierExpression;
        } else if (ctx.NUMBER() != null) {
            NumberExpression numberExpression = new NumberExpression();
            numberExpression.setValue(Integer.parseInt(ctx.NUMBER().getText()));
            return numberExpression;
        } else if (ctx.expression().size() == 2) {
            BinaryExpression binaryExpression = new BinaryExpression();
            binaryExpression.setLeft(visitExpression(ctx.expression(0)));
            binaryExpression.setRight(visitExpression(ctx.expression(1)));

            if (ctx.PLUS() != null) {
                binaryExpression.setOperator("+");
            } else if (ctx.MINUS() != null) {
                binaryExpression.setOperator("-");
            }

            return binaryExpression;
        }

        return null;
    }

    @Override
    public FunctionDeclaration visitFunctionDeclaration(pars.FunctionDeclarationContext ctx) {
        FunctionDeclaration functionDeclaration = new FunctionDeclaration();
        functionDeclaration.setIdentifier(ctx.IDENTIFIER().getText());

        // Symbol Table
        Row row = new Row();
        row.setSymbol(ctx.IDENTIFIER().getText());
        row.setType("Func");
        row.setValue("----");
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);
        //----------

        if (!ctx.parameterList().isEmpty()) {

            ParameterList parameterList = visitParameterList(ctx.parameterList());
            functionDeclaration.setParameterList(parameterList);
        }

        FunctionBody functionBody = visitFunctionBody(ctx.functionBody());
        functionDeclaration.setFunctionBody(functionBody);

        return functionDeclaration;
    }

    @Override
    public FunctionBody visitFunctionBody(pars.FunctionBodyContext ctx) {

        FunctionBody functionBody = new FunctionBody();

        if (!ctx.variableDeclaration().isEmpty()) {
            List<VariableDeclaration> list = new ArrayList<>();
            for(int i=0; i<ctx.variableDeclaration().size(); i++) {
                VariableDeclaration variableDeclare = visitVariableDeclaration(ctx.variableDeclaration(i));
                list.add(variableDeclare);
            }
            functionBody.setVariableDeclaration(list);
        }

        if (!ctx.arrowFunction().isEmpty()) {
            List<ArrowFunction> list = new ArrayList<>();
            for(int i=0; i<ctx.arrowFunction().size(); i++) {
                ArrowFunction arrFunc = visitArrowFunction(ctx.arrowFunction(i));
                list.add(arrFunc);
            }
            functionBody.setArrowFunction(list);
        }

        if (!ctx.useEffectDeclaration().isEmpty()) {
            UseEffectDeclaration useEffectDeclaration = visitUseEffectDeclaration(ctx.useEffectDeclaration(0));
            functionBody.setUseEffectDeclaration(useEffectDeclaration);
        }

        if (!ctx.useRefDeclaration().isEmpty()) {
            UseRefDeclare useRefDeclare = visitUseRefDeclaration(ctx.useRefDeclaration(0));
            functionBody.setUseRefDeclare(useRefDeclare);
        }

        if (!ctx.useStateDeclaration().isEmpty()) {
            List<UseStateDeclare> useStatelist = new ArrayList<>();
            for(int i=0; i<ctx.useStateDeclaration().size(); i++) {
                UseStateDeclare usestateDeclare = visitUseStateDeclaration(ctx.useStateDeclaration(i));
                useStatelist.add(usestateDeclare);
            }
            functionBody.setUseStateDeclare(useStatelist);

        }

        if (!ctx.returnStatement().isEmpty()) {
            ReturnStatement returnStatement = visitReturnStatement(ctx.returnStatement(0));
            functionBody.setReturnStatement(returnStatement);
        }

        if (!ctx.useStateCall().isEmpty()) {

            List<UseStateCall> useStateCallList = new ArrayList<>();
            for(int i=0; i<ctx.useStateCall().size(); i++) {
                UseStateCall useCall = visitUseStateCall(ctx.useStateCall(i));
                useStateCallList.add(useCall);
            }
            functionBody.setUseStateCall(useStateCallList);

        }


        if (!ctx.jsxConditionalElement().isEmpty()) {
            JsxConditionalElement jsxConditionalElement = visitJsxConditionalElement(ctx.jsxConditionalElement(0));
            functionBody.setJsxConditionalElement(jsxConditionalElement);
        }

        if (!ctx.expression().isEmpty()) {
            Expression expression = visitExpression(ctx.expression(0));
            functionBody.setExpression(expression);
        }

        return functionBody;
    }

    @Override
    public ReturnStatement visitReturnStatement(pars.ReturnStatementContext ctx) {
        ReturnStatement returnStatement = new ReturnStatement();

        if (ctx.STRING_LITERAL() != null) {
            returnStatement.setString(ctx.STRING_LITERAL().getText());
        } else if (ctx.IDENTIFIER() != null) {
            returnStatement.setIdentifier(ctx.IDENTIFIER().getText());
        } else if (ctx.jsxElement() != null) {
            JsxElement jsxElement = visitJsxElement(ctx.jsxElement());
            returnStatement.setJsxElement(jsxElement);
        } else if (ctx.jsxConditionalElement() != null) {
            JsxConditionalElement jsxConditionalElement = visitJsxConditionalElement(ctx.jsxConditionalElement());
            returnStatement.setJsxConditionalElement(jsxConditionalElement);
        }

        return returnStatement;
    }

    @Override
    public ParameterList visitParameterList(pars.ParameterListContext ctx) {
        ParameterList parameterList = new ParameterList();

        if (!ctx.parameter().isEmpty()) {
            List<Parameter> parameters = new ArrayList<>();
            for (pars.ParameterContext parameterContext : ctx.parameter()) {
                Parameter parameter = visitParameter(parameterContext);
                parameters.add(parameter);
            }
            parameterList.setParameters(parameters);
        }
        else if (ctx.objectsParameter() != null) {
            ParamterObject paramterObject = visitObjectsParameter(ctx.objectsParameter());
            parameterList.setParamterObject(paramterObject);
        }

        return parameterList;
    }

    @Override
    public ParamterObject visitObjectsParameter(pars.ObjectsParameterContext ctx) {

        ParamterObject paramterObject = new ParamterObject();

        if (ctx.parameter() != null) {
            List<Parameter> parameterList = new ArrayList<>();
            for (pars.ParameterContext parameterContext : ctx.parameter()) {
                Parameter parameter = visitParameter(parameterContext);
                parameterList.add(parameter);
            }
            paramterObject.setParameterList(parameterList);
        }

        return paramterObject;
    }

    @Override
    public ParameterHtml visitHtmlParamter(pars.HtmlParamterContext ctx) {
        ParameterHtml parameterHtml = new ParameterHtml();

        String htmlAttribute = ctx.HTML_ATTRIBUTES().getText();

        // Split the attribute into identifier and string parts using the '=' character
        String[] parts = htmlAttribute.split("=");
        if (parts.length == 2) {
            String identifier = parts[0].trim();
            String string = parts[1].trim();

            parameterHtml.setIdentifier(identifier);
            parameterHtml.setString(string);


            // Symbol Table
            Row row = new Row();
            row.setSymbol(identifier);
            row.setType("Html-Attr");
            row.setValue(string);
            row.setLine(ctx.getStart().getLine());
            symbolTable.getRows().add(row);
            //----------
        }

        return parameterHtml;
    }

    @Override
    public Parameter visitParameter(pars.ParameterContext ctx) {
        Parameter parameter = new Parameter();

        // Handle the different cases for parameter
        if (ctx.IDENTIFIER() != null) {
            String identifier = ctx.IDENTIFIER().getText();
            parameter.setParameter(identifier);

            //Symbol Table
            Row row = new Row();
            row.setSymbol(identifier);
            row.setType("Parameter");
            row.setValue("----");
            row.setLine(ctx.getStart().getLine());
            symbolTable.getRows().add(row);

        }
        else if (!ctx.jsxParameter().isEmpty()) {
            JsxParameter jsxParameter = visitJsxParameter(ctx.jsxParameter());
            parameter.setJsxParameter(jsxParameter);
        }

        return parameter;
    }

    @Override
    public JsxParameter visitJsxParameter(pars.JsxParameterContext ctx) {
        JsxParameter jsxParameter = new JsxParameter();

        String identifier = ctx.IDENTIFIER().getText();
        jsxParameter.setIdentifier(identifier);

        //Symbol Table
        Row row = new Row();
        row.setSymbol(identifier);
        row.setType("Jsx-Argum");
        row.setValue("----");
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);


        return jsxParameter;
    }

    @Override
    public JsxElement visitJsxElement(pars.JsxElementContext ctx) {
        JsxElement jsxElement = new JsxElement();

        // Set the tag name
        String tagName = ctx.JSX_OPENING_TAG().getText().substring(1);
        jsxElement.setTagName(tagName);


        // Symbol Table
        Row row = new Row();
        row.setSymbol(tagName);
        row.setType("JsxElem");
        row.setValue("----");
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);
        //----------
        // Set the content if available
        if (ctx.STRING_LITERAL() != null) {
            String content = ctx.STRING_LITERAL().getText();
            jsxElement.setContent(content);
        }

        // Visit and set the jsxAttribute list
        List<JsxAttribute> jsxAttributes = new ArrayList<>();
        for (pars.JsxAttributeContext jsxAttributeContext : ctx.jsxAttribute()) {
            JsxAttribute jsxAttribute = visitJsxAttribute(jsxAttributeContext);
            jsxAttributes.add(jsxAttribute);
        }
        jsxElement.setAttributes(jsxAttributes);

        // Visit and set the parameterHtml list if available
        if (ctx.htmlParamter() != null) {
            List<ParameterHtml> parameterHtmls = new ArrayList<>();
            for (pars.HtmlParamterContext htmlParamterContext : ctx.htmlParamter()) {
                ParameterHtml parameterHtml = visitHtmlParamter(htmlParamterContext);
                parameterHtmls.add(parameterHtml);
            }
            jsxElement.setParameterHtmls(parameterHtmls);
        }

        // Visit and set the jsxElement list if available
        if (ctx.jsxElement() != null) {
            List<JsxElement> jsxElements = new ArrayList<>();
            for (pars.JsxElementContext jsxElementContext : ctx.jsxElement()) {
                JsxElement childJsxElement = visitJsxElement(jsxElementContext);
                jsxElements.add(childJsxElement);
            }
            jsxElement.setChildren(jsxElements);
        }

        // Visit and set the parameter list if available
        if (ctx.parameter() != null) {
            List<Parameter> parameters = new ArrayList<>();
            for (pars.ParameterContext parameterContext : ctx.parameter()) {
                Parameter parameter = visitParameter(parameterContext);
                parameters.add(parameter);
            }
            jsxElement.setParameters(parameters);
        }

        // Visit and set the jsxConditionalElement list if available
        if (ctx.jsxConditionalElement() != null) {
            List<JsxConditionalElement> jsxConditionalElements = new ArrayList<>();
            for (pars.JsxConditionalElementContext jsxConditionalElementContext : ctx.jsxConditionalElement()) {
                JsxConditionalElement jsxConditionalElement = visitJsxConditionalElement(jsxConditionalElementContext);
                jsxConditionalElements.add(jsxConditionalElement);
            }
            jsxElement.setJsxConditionalElements(jsxConditionalElements);
        }

        return jsxElement;
    }

    @Override
    public JsxAttribute visitJsxAttribute(pars.JsxAttributeContext ctx) {
        JsxAttribute jsxAttribute = new JsxAttribute();

        // Set the identifier
        String identifier = ctx.JSX_ATTRIBUTE().getText();
        jsxAttribute.setIdentifier(identifier);

        // Symbol Table
        Row row = new Row();
        row.setSymbol(identifier.split("=")[0].trim());
        row.setType("Jsx-Attr");
        row.setLine(ctx.getStart().getLine());
        //----------

        // Set the string if available
        if (ctx.JSX_ATTRIBUTE() != null) {
            String string = ctx.JSX_ATTRIBUTE().getText();
            jsxAttribute.setString(string);

            row.setValue(string.split("=")[1].trim());
        }
        else { row.setValue("----"); }

        symbolTable.getRows().add(row);

        return jsxAttribute;

    }

    @Override
    public JsxStatmentCompo visitJsxStatement(pars.JsxStatementContext ctx) {
        JsxStatmentCompo jsxStatement = new JsxStatmentCompo();

        // Set the identifier
        String identifier = ctx.JSX_OPENING_TAG().getText().substring(1);
        jsxStatement.setIdentifier(identifier);


        // Symbol Table
        Row row = new Row();
        row.setSymbol(identifier);
        row.setType("Component");
        row.setValue("----");
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);

        // Visit and set the jsxAttribute list if available
        if (!ctx.jsxAttribute().isEmpty()) {
            List<JsxAttribute> jsxAttributes = new ArrayList<>();
            for (pars.JsxAttributeContext jsxAttributeContext : ctx.jsxAttribute()) {
                JsxAttribute jsxAttribute = visitJsxAttribute(jsxAttributeContext);
                jsxAttributes.add(jsxAttribute);
            }
            jsxStatement.setJsxAttributes(jsxAttributes);
        }

        return jsxStatement;
    }

    @Override
    public UseStateDeclare visitUseStateDeclaration(pars.UseStateDeclarationContext ctx) {
        UseStateDeclare useStateDeclare = new UseStateDeclare();

        // Set the state and setState identifiers
        String state = ctx.IDENTIFIER(0).getText();
        String setState = ctx.IDENTIFIER(1).getText();

        useStateDeclare.setState(state);
        useStateDeclare.setSetState(setState);

        // Visit and set the expression
        Expression expression = visitExpression(ctx.expression());
        useStateDeclare.setExpression(expression);

        //Symbol Table
        Row row = new Row();
        row.setSymbol(state);
        row.setType(expression.toString().split(":")[0].trim());
        row.setValue(expression.toString().split(":")[1].trim());
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);

        return useStateDeclare;
    }

    @Override
    public UseStateCall visitUseStateCall(pars.UseStateCallContext ctx) {
        UseStateCall useStateCall = new UseStateCall();

        // Set the identifier
        String identifier = ctx.IDENTIFIER().getText();
        useStateCall.setIdentifier(identifier);

        // Symbol Table
        Row row1 = new Row();
        row1.setSymbol(identifier);
        row1.setType("useState");
        row1.setValue("----");
        row1.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row1);
        //--------

        // Visit and set the expression or arrowFunctionCall
        if (ctx.expression() != null) {
            Expression expression = visitExpression(ctx.expression(0));
            useStateCall.setExpression(expression);


            // Symbol Table
            String type = expression.toString().split(":")[0].trim();
            String value = expression.toString().split(":")[1].trim();

            Row row = new Row();
            row.setSymbol(value);
            row.setType(type);
            row.setValue("----");
            row.setLine(ctx.getStart().getLine());
            symbolTable.getRows().add(row);
            //-------


        }
        else if (ctx.arrowFunctionCall() != null) {
            ArrowFunctionCall arrowFunctionCall = visitArrowFunctionCall(ctx.arrowFunctionCall(0));
            useStateCall.setArrowFunctionCall(arrowFunctionCall);
        }

        return useStateCall;
    }

    @Override
    public ArrowFunction visitArrowFunction(pars.ArrowFunctionContext ctx) {
        ArrowFunction arrowFunction = new ArrowFunction();

        // Set the identifier
        String identifier = ctx.IDENTIFIER().getText();
        arrowFunction.setIdentifier(identifier);


        // Symbol Table
        Row row = new Row();
        row.setSymbol(identifier);
        row.setType("Func");
        row.setValue("----");
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);
        //----------


        // Visit and set the parameters if available
        if(!ctx.parameter().isEmpty()) {
            List<Parameter> parameters = new ArrayList<>();
            for (pars.ParameterContext parameterContext : ctx.parameter()) {
                Parameter parameter = visitParameter(parameterContext);
                parameters.add(parameter);
            }
            arrowFunction.setParameters(parameters);
        }

        // Visit and set the arrowBodyList
        List<ArrowBody> arrowBodyList = new ArrayList<>();
        ArrowBody arrowBody = visitArrowBody(ctx.arrowBody());
        arrowBodyList.add(arrowBody);
        arrowFunction.setArrowBodyList(arrowBodyList);

        return arrowFunction;
    }

    @Override
    public ArrowBody visitArrowBody(pars.ArrowBodyContext ctx) {
        ArrowBody arrowBody = new ArrowBody();

        if (ctx.useStateCall() != null) {
            UseStateCall useStateCall = visitUseStateCall(ctx.useStateCall());
            arrowBody.setUseStateCall(useStateCall);
        } else if (ctx.jsxElement() != null) {
            JsxElement jsxElement = visitJsxElement(ctx.jsxElement());
            arrowBody.setJsxElement(jsxElement);
        } else if (ctx.expression() != null) {
            Expression expression = visitExpression(ctx.expression());
            arrowBody.setExpression(expression);
        }

        return arrowBody;
    }

    @Override
    public UseEffectDeclaration visitUseEffectDeclaration(pars.UseEffectDeclarationContext ctx) {

        UseEffectDeclaration useEffectDeclaration = new UseEffectDeclaration();

        // Visit and set the arrowFunctionCall
        ArrowFunctionCall arrowFunctionCall = visitArrowFunctionCall(ctx.arrowFunctionCall());
        useEffectDeclaration.setArrowFunctionCall(arrowFunctionCall);

        // Symbol Table
        Row row = new Row();
        row.setSymbol("useEffec");
        row.setType("Hook");
        row.setValue("Func");
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);


        // Visit and set the array if available
        if (ctx.array() != null) {
            Array array = visitArray(ctx.array(0));
            useEffectDeclaration.setArray(array);
        }

        return useEffectDeclaration;

    }

    @Override
    public ArrowFunctionCall visitArrowFunctionCall(pars.ArrowFunctionCallContext ctx) {
        ArrowFunctionCall arrowFunctionCall = new ArrowFunctionCall();



        // Visit and set the parameters if available
        if (!ctx.parameter().isEmpty()) {
            List<Parameter> parameters = new ArrayList<>();
            for (pars.ParameterContext parameterContext : ctx.parameter()) {
                Parameter parameter = visitParameter(parameterContext);
                parameters.add(parameter);
            }
            arrowFunctionCall.setParameters(parameters);
        }

        // Visit and set the arrowBody
        ArrowBody arrowBody = visitArrowBody(ctx.arrowBody());
        arrowFunctionCall.setArrowBody(arrowBody);

        return arrowFunctionCall;
    }

    @Override
    public Array visitArray(pars.ArrayContext ctx) {
        Array array = new Array();

        // Visit and set the expressions if available
        if (ctx.expression() != null) {
            List<Expression> expressions = new ArrayList<>();
            for (pars.ExpressionContext expressionContext : ctx.expression()) {
                Expression expression = visitExpression(expressionContext);

                // Symbol Table
                String type = expression.toString().split(":")[0].trim();
                String value = expression.toString().split(":")[1].trim();

                Row row = new Row();
                row.setSymbol("ArrElem");
                row.setType(type);
                row.setValue(value);
                row.setLine(ctx.getStart().getLine());
                symbolTable.getRows().add(row);
                //-------

                expressions.add(expression);
            }
            array.setExpressions(expressions);
        }

        return array;
    }

    @Override
    public JsxConditionalElement visitJsxConditionalElement(pars.JsxConditionalElementContext ctx) {

        JsxConditionalElement jsxConditionalElement = new JsxConditionalElement();

        // Set the identifier
        jsxConditionalElement.setIdentifier(ctx.IDENTIFIER().getText());

        // Visit and set the jsxElements if available
        if (ctx.jsxElement() != null) {
            List<JsxElement> jsxElements = new ArrayList<>();
            for (pars.JsxElementContext jsxElementContext : ctx.jsxElement()) {
                JsxElement jsxElement = visitJsxElement(jsxElementContext);
                jsxElements.add(jsxElement);
            }
            jsxConditionalElement.setJsxElements(jsxElements);
        }

        return jsxConditionalElement;
    }

    @Override
    public UseRefDeclare visitUseRefDeclaration(pars.UseRefDeclarationContext ctx) {
        UseRefDeclare useRefDeclaration = new UseRefDeclare();

        // Set the identifier
        useRefDeclaration.setIdentifier(ctx.IDENTIFIER().getText());

        // Visit and set the expression
        Expression expression = visitExpression(ctx.expression());
        List<Expression> expressions = new ArrayList<>();
        expressions.add(expression);
        useRefDeclaration.setExpressions(expressions);

        Row row = new Row();
        row.setSymbol(ctx.IDENTIFIER().getText());
        row.setType("useRef");
        row.setValue("["+expressions.toString().split(":")[1].trim());
        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);

        return useRefDeclaration;
    }

    @Override
    public PureReactElement visitPureReactElement(pars.PureReactElementContext ctx) {
        PureReactElement pureReactElement = new PureReactElement();

        // Set the identifier
        pureReactElement.setIdentifier(ctx.IDENTIFIER().getText());

        // Visit and set the elementName
        Expression elementName = visitExpression(ctx.expression(0));
        pureReactElement.setElementName(elementName);

        // Visit and set the content
        Expression content = visitExpression(ctx.expression(1));
        pureReactElement.setContent(content);


        // Symbol Table
        Row row = new Row();
        row.setSymbol(ctx.IDENTIFIER().getText());
        row.setType("ReactElem");
        row.setValue(elementName.toString().split(":")[1].trim());

        row.setLine(ctx.getStart().getLine());
        symbolTable.getRows().add(row);
        //----------

        // Visit and set the parameterHtmls if available
        if (ctx.htmlParamter() != null) {
            List<ParameterHtml> parameterHtmls = new ArrayList<>();
            for (pars.HtmlParamterContext htmlParameterContext : ctx.htmlParamter()) {
                ParameterHtml parameterHtml = visitHtmlParamter(htmlParameterContext);
                parameterHtmls.add(parameterHtml);
            }
            pureReactElement.setParameterHtmls(parameterHtmls);
        }

        return pureReactElement;
    }
}
