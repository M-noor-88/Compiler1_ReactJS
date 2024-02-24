parser grammar pars;

options {
    tokenVocab = lex;
}

program : statement+;

statement:  importStatement
          | importHookStatement
          | exportStatement
          | variableDeclaration
          | functionDeclaration
          | jsxStatement
          | useStateDeclaration
          | useStateCall
          | arrowFunction
          | jsxElement
          | useEffectDeclaration
          | useRefDeclaration
          | pureReactElement;



// IMPORT & EXPORT
importStatement : IMPORT IDENTIFIER FROM STRING_LITERAL;

importHookStatement: IMPORT LCURLY hooks(COMMA hooks)* RCURLY FROM STRING_LITERAL;

hooks: USE_STATE | USE_EFFECT | USE_REF;

exportStatement : EXPORT DEFAULT IDENTIFIER;
// ---------------------------------

variableDeclaration:  LET IDENTIFIER ASSIGN expression SEMICOLON
                    | LET IDENTIFIER ASSIGN jsxElement;

expression: STRING_LITERAL
            | IDENTIFIER
            | NUMBER
            | expression PLUS expression
            | expression MINUS expression;




// FUNCTION STUFF
functionDeclaration : FUNCTION IDENTIFIER LPAREN parameterList RPAREN LCURLY functionBody RCURLY;


functionBody : ( variableDeclaration
             |   returnStatement
             |   useStateDeclaration
             |   useStateCall
             |   arrowFunction
             |   jsxConditionalElement
             |   useEffectDeclaration
             |   useRefDeclaration
             |   expression )*;


returnStatement :  RETURN STRING_LITERAL SEMICOLON
                 | RETURN IDENTIFIER SEMICOLON
                 | RETURN LPAREN jsxElement RPAREN SEMICOLON
                 | LCURLY jsxConditionalElement RCURLY;
// -----------------------------------

// Parameters
parameterList : (parameter (COMMA parameter)*)?
                | objectsParameter;

objectsParameter: LCURLY (parameter (COMMA parameter)*)? RCURLY;

htmlParamter: HTML_ATTRIBUTES;

parameter : IDENTIFIER
          | jsxParameter;


jsxParameter: LCURLY IDENTIFIER RCURLY;

// ---------------------------------------


// JSX
//Here : htmlParamter for only to the Html Elements
jsxElement : JSX_OPENING_TAG jsxAttribute* htmlParamter* JSX_CLOSING STRING_LITERAL? jsxElement* parameter* jsxConditionalElement* JSX_CLOSING_TAG;

jsxAttribute : JSX_ATTRIBUTE;

jsxStatement : JSX_OPENING_TAG jsxAttribute* JSX_CLOSING;

// ---------------------------------------

// USE STATE
useStateDeclaration: CONST LBRACK IDENTIFIER COMMA IDENTIFIER RBRACK ASSIGN USE_STATE LPAREN expression RPAREN SEMICOLON;

useStateCall : IDENTIFIER LPAREN  (expression | arrowFunctionCall)* RPAREN SEMICOLON;



// const id = () => { arrowBody };
arrowFunction : CONST IDENTIFIER ASSIGN LPAREN parameter* RPAREN ARROW LCURLY arrowBody RCURLY SEMICOLON;

arrowBody: useStateCall
         | jsxElement
         | expression;


// USE EFFECT
useEffectDeclaration : USE_EFFECT LPAREN arrowFunctionCall (COMMA array)* RPAREN SEMICOLON;

// (parameter) => { arrowBody }
arrowFunctionCall: LPAREN parameter* RPAREN ARROW LCURLY arrowBody RCURLY;

// To Call In UseEffect(() => {} , [Array])
array : LBRACK (expression (COMMA expression)*)? RBRACK;

//--------------------------------------

jsxConditionalElement: LCURLY IDENTIFIER AND_AND LPAREN jsxElement* RPAREN RCURLY;

// USE REF
useRefDeclaration: CONST IDENTIFIER ASSIGN USE_REF LPAREN expression RPAREN SEMICOLON;

// Pure React element
pureReactElement: CONST IDENTIFIER ASSIGN REACT DOT CREATE_ELEMENT LPAREN expression COMMA LCURLY (htmlParamter(COMMA htmlParamter)*)* RCURLY COMMA expression RPAREN SEMICOLON;


