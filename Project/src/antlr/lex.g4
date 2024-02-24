lexer grammar lex;

FUNCTION : 'function';
EXPORT : 'export';
IMPORT : 'import';
FROM : 'from';
DEFAULT: 'default';
LET : 'let';
RETURN : 'return';
CONST : 'const';
USE_STATE : 'useState';
USE_EFFECT : 'useEffect';
USE_REF : 'useRef';
ARROW: '=>';
REACT: 'React';
CREATE_ELEMENT:'createElement';
NUMBER: [0-9]+;
IDENTIFIER : [a-zA-Z_][a-zA-Z0-9_]*;
STRING_LITERAL : '"' ~["\r\n]* '"';
HTML_ATTRIBUTES: IDENTIFIER '=' STRING_LITERAL;
JSX_OPENING_TAG : '<' IDENTIFIER;
JSX_CLOSING: '>';
JSX_CLOSING_TAG : '</' IDENTIFIER '>';
JSX_SELF_CLOSING_TAG : '<' IDENTIFIER '/>';
JSX_ATTRIBUTE : IDENTIFIER '=' '{' STRING_LITERAL? ([a-zA-Z_][a-zA-Z0-9_]*)? '}' ;


VAR : 'var';
AND_AND: '&&';
ASSIGN : '=';
PLUS: '+';
MINUS: '-';
SEMICOLON : ';';

PROP : 'prop';
LPAREN : '(';
RPAREN : ')';
LCURLY : '{';
RCURLY : '}';
LBRACK : '[';
RBRACK : ']';
DOT : '.';
COMMA: ',';
AS : 'as';
WS : [ \t\r\n]+ -> skip;
