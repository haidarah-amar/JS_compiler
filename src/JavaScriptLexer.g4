lexer grammar JavaScriptLexer;

tokens{
 REGEX_LITERAL
}
BREAK      : 'break';
CASE       : 'case';
CATCH      : 'catch';
CLASS      : 'class';
CONST      : 'const';
CONTINUE   : 'continue';
DEBUGGER   : 'debugger';
DEFAULT    : 'default';
DELETE     : 'delete';
DO         : 'do';
ELSE       : 'else' -> pushMode(REGEX_ALLOWED_MODE);
EXPORT     : 'export';
EXTENDS    : 'extends';
FINALLY    : 'finally';
FOR        : 'for';
IN:'in';
OF:'of';
FUNCTION   : 'function';
IF         : 'if';
IMPORT     : 'import';
INSTANCEOF : 'instanceof';
NEW        : 'new';
RETURN     : 'return' -> pushMode(REGEX_ALLOWED_MODE);
SUPER      : 'super';
SWITCH     : 'switch';
THIS       : 'this';
THROW      : 'throw' -> pushMode(REGEX_ALLOWED_MODE);
TRY        : 'try';
TYPEOF     : 'typeof';
VAR        : 'var';
VOID       : 'void';
WHILE      : 'while';
WITH       : 'with';
LET        : 'let';

TRUE  : 'true';
FALSE : 'false';
NULL  : 'null';

HEX_NUMBERS:'0' [xX] HexNumbers BigInt?;
OCT_NUMBERS:'0' [oO] OctNumber BigInt?;
BINAR_NUMBERS:'0' [bB] BinarNumber BigInt?;
FLOAT_NIMBERS : DecimalInteger '.' DecDigits? Exponent?|
               '.' DecDigits Exponent? |
               DecimalInteger Exponent;
DEC_NUMBERS:DecimalInteger BigInt?;


STRING_LITERAL
    : '"' (LINE_CONTINUATION | ESCAPE_SEQUENCE | ~["\\\r\n\u2028\u2029])* '"'
    | '\'' (LINE_CONTINUATION | ESCAPE_SEQUENCE | ~['\\\r\n\u2028\u2029])* '\''
    ;
UNTERMINATED_STRING
    : '"' (LINE_CONTINUATION | ESCAPE_SEQUENCE | ~["\\\r\n\u2028\u2029])*
    | '\'' (LINE_CONTINUATION | ESCAPE_SEQUENCE | ~['\\\r\n\u2028\u2029])*
    ;
  TEMPLATE_START
    : '`' -> pushMode(TEMPLATE_MODE)
    ;

ASYNC : 'async';

AWAIT : 'await' -> pushMode(REGEX_ALLOWED_MODE);

YIELD : 'yield' -> pushMode(REGEX_ALLOWED_MODE);

IDENTIFIER
    : [a-zA-Z_$] [a-zA-Z0-9_$]*
    ;

SINGLE_LINE_COMMENT
    : '//' ~[\r\n]* ->skip
    ;

MULTI_LINE_COMMENT
    : '/*' .*? '*/' ->skip
    ;

STRICT_EQ : '==='-> pushMode(REGEX_ALLOWED_MODE);
STRICT_NEQ: '!=='-> pushMode(REGEX_ALLOWED_MODE);
EQUAL     : '=='-> pushMode(REGEX_ALLOWED_MODE);
NOT_EQ    : '!='-> pushMode(REGEX_ALLOWED_MODE);
LTE       : '<='-> pushMode(REGEX_ALLOWED_MODE);
GTE       : '>=' -> pushMode(REGEX_ALLOWED_MODE);
AND : '&&' -> pushMode(REGEX_ALLOWED_MODE);
OR  : '||' -> pushMode(REGEX_ALLOWED_MODE);
BITWISE_AND : '&' -> pushMode(REGEX_ALLOWED_MODE);
BITWISE_OR  : '|' -> pushMode(REGEX_ALLOWED_MODE);INCREMENT : '++';
DECREMENT : '--';
COLON : ':' -> pushMode(REGEX_ALLOWED_MODE);
QUESTION : '?'-> pushMode(REGEX_ALLOWED_MODE);
ASSIGN : '=' -> pushMode(REGEX_ALLOWED_MODE);
PLUS_ASSIGN     : '+=' -> pushMode(REGEX_ALLOWED_MODE);
MINUS_ASSIGN    : '-='-> pushMode(REGEX_ALLOWED_MODE);
MULT_ASSIGN     : '*=' -> pushMode(REGEX_ALLOWED_MODE);
DIV_ASSIGN      : '/=' -> pushMode(REGEX_ALLOWED_MODE);
MOD_ASSIGN      : '%=' -> pushMode(REGEX_ALLOWED_MODE);
ARROW           : '=>'-> pushMode(REGEX_ALLOWED_MODE);
PLUS        : '+' -> pushMode(REGEX_ALLOWED_MODE);
MINUS       : '-'-> pushMode(REGEX_ALLOWED_MODE);
POWER : '**' -> pushMode(REGEX_ALLOWED_MODE);
MULTIPLY    : '*' -> pushMode(REGEX_ALLOWED_MODE);
DIVIDE      : '/'-> pushMode(REGEX_ALLOWED_MODE);
MODULUS     : '%' -> pushMode(REGEX_ALLOWED_MODE);
LESS_THAN   : '<' -> pushMode(REGEX_ALLOWED_MODE);
GREATER_THAN: '>'-> pushMode(REGEX_ALLOWED_MODE);
NOT         : '!' -> pushMode(REGEX_ALLOWED_MODE);
ELLIPSIS : '...';
LPAREN    : '(' -> pushMode(REGEX_ALLOWED_MODE);
RPAREN    : ')' ;
LBRACE : '{' -> pushMode(DEFAULT_MODE);
RBRACE : '}' -> popMode;
LBRACKET  : '[';
RBRACKET  : ']';
SEMI      : ';';
COMMA     : ','-> pushMode(REGEX_ALLOWED_MODE);
DOT       : '.';



WS
    : [ \t\r\n]+ -> skip
    ;


ERRCHAR
    : .;




fragment RegexFirstChar
    : ~[/\\\r\n\u2028\u2029]
    | '\\' ~[\r\n\u2028\u2029]
    ;

fragment RegexChar
    : ~[/\\\r\n\u2028\u2029]
    | '\\' ~[\r\n\u2028\u2029]
    | '[' RegexClassChar* ']'
    ;

fragment RegexClassChar
    : ~[\]\\\r\n\u2028\u2029]
    | '\\' ~[\r\n\u2028\u2029]
    ;

fragment RegexFlags
    : [dgimsuvy]*
    ;

fragment HEX_DIGIT
    : [0-9a-fA-F]
    ;

fragment LINE_CONTINUATION
    : '\\' ('\r\n' | [\r\n\u2028\u2029])
    ;

fragment ESCAPE_SEQUENCE
    : '\\' ~[\r\n\u2028\u2029]
    ;



    fragment HexNumbers:[0-9a-fA-F]+ ('_' [0-9a-fA-F]+)*;
    fragment OctNumber:[0-7]+ ('_' [0-7]+)*;
    fragment BinarNumber:[01]+ ('_' [01]+)*;
    fragment DecDigits : [0-9]+ ('_' [0-9]+)* ;
    fragment Exponent : [eE] [+-]? DecDigits;
    fragment BigInt:'n';
    fragment DecimalInteger
        : '0'
        | [1-9] [0-9]* ('_' [0-9]+)*
        ;

   mode TEMPLATE_MODE;

   TEMPLATE_END
       : '`' -> popMode
       ;

   TEMPLATE_EXPRESSION_START
       : '${' -> pushMode(DEFAULT_MODE)
       ;

   TEMPLATE_DOLLAR
       : '$' -> type(TEMPLATE_TEXT)
       ;

   TEMPLATE_TEXT
       : ~[`$]+
       ;


     mode REGEX_ALLOWED_MODE;

      REGEX_MODE_WS
       : [ \t\r\n]+ -> skip
       ;

       REGEX_MODE_INCREMENT
           : '++' -> type(INCREMENT), popMode
           ;

       REGEX_MODE_DECREMENT
           : '--' -> type(DECREMENT), popMode
           ;

       REGEX_MODE_NOT
           : '!' -> type(NOT), popMode
           ;

       REGEX_MODE_PLUS
           : '+' -> type(PLUS), popMode
           ;

       REGEX_MODE_POWER
       : '**' -> type(POWER), popMode
       ;

      REGEX_MODE_LET
       : 'let' -> type(LET), popMode
       ;

      REGEX_MODE_CONST
       : 'const' -> type(CONST), popMode
       ;

      REGEX_MODE_VAR
       : 'var' -> type(VAR), popMode
       ;

      REGEX_MODE_IF
       : 'if' -> type(IF), popMode
       ;
       REGEX_MODE_MINUS
           : '-' -> type(MINUS), popMode
           ;

       REGEX_MODE_RETURN : 'return' -> type(RETURN), popMode;

      REGEX_MODE_LITERAL
       : '/' RegexFirstChar RegexChar* '/' RegexFlags
         -> type( REGEX_LITERAL ), popMode
       ;
       REGEX_MODE_HEX
           : '0' [xX] HexNumbers BigInt?
             -> type(HEX_NUMBERS), popMode
           ;

       REGEX_MODE_OCT
           : '0' [oO] OctNumber BigInt?
             -> type(OCT_NUMBERS), popMode
           ;

       REGEX_MODE_BIN
           : '0' [bB] BinarNumber BigInt?
             -> type(BINAR_NUMBERS), popMode
           ;

       REGEX_MODE_FLOAT
           : (DecimalInteger '.' DecDigits? Exponent?
             | '.' DecDigits Exponent?
             | DecimalInteger Exponent)
             -> type(FLOAT_NIMBERS), popMode
           ;

       REGEX_MODE_DEC
           : DecimalInteger BigInt?
             -> type(DEC_NUMBERS), popMode
           ;
       REGEX_MODE_TRUE
           : 'true' -> type(TRUE), popMode
           ;

       REGEX_MODE_FALSE
           : 'false' -> type(FALSE), popMode
           ;

       REGEX_MODE_NULL
           : 'null' -> type(NULL), popMode
           ;

        REGEX_MODE_MULTIPLY
            : '*' -> type(MULTIPLY), popMode
            ;

        REGEX_MODE_LBRACKET
            : '[' -> type(LBRACKET), popMode
            ;

        REGEX_MODE_LPAREN
            : '(' -> type(LPAREN), popMode
            ;

        REGEX_MODE_RPAREN
            : ')' -> type(RPAREN), popMode
            ;

        REGEX_MODE_LBRACE
            : '{' -> type(LBRACE), popMode, pushMode(DEFAULT_MODE)
            ;

        REGEX_MODE_TEMPLATE_START
            : '`' -> type(TEMPLATE_START), mode(TEMPLATE_MODE)
            ;

        REGEX_MODE_FUNCTION
            : 'function' -> type(FUNCTION), popMode
            ;

        REGEX_MODE_ASYNC
            : 'async' -> type(ASYNC), popMode
            ;

        REGEX_MODE_AWAIT
            : 'await' -> type(AWAIT), popMode
            ;

        REGEX_MODE_SEMI
            : ';' -> type(SEMI), popMode
            ;

        REGEX_MODE_YIELD
            : 'yield' -> type(YIELD), popMode
            ;

        REGEX_MODE_TYPEOF
            : 'typeof' -> type(TYPEOF), popMode
            ;

        REGEX_MODE_ELLIPSIS
            : '...' -> type(ELLIPSIS), popMode
            ;

        REGEX_MODE_NEW
            : 'new' -> type(NEW), popMode
            ;

       REGEX_MODE_IDENTIFIER
           : [a-zA-Z_$] [a-zA-Z0-9_$]*
             -> type(IDENTIFIER), popMode
           ;

       REGEX_MODE_STRING
           : (
               '"' (LINE_CONTINUATION | ESCAPE_SEQUENCE | ~["\\\r\n\u2028\u2029])* '"'
               | '\'' (LINE_CONTINUATION | ESCAPE_SEQUENCE | ~['\\\r\n\u2028\u2029])* '\''
             )
             -> type(STRING_LITERAL), popMode
           ;

       REGEX_MODE_UNTERMINATED_STRING
           : (
               '"' (LINE_CONTINUATION | ESCAPE_SEQUENCE | ~["\\\r\n\u2028\u2029])*
               | '\'' (LINE_CONTINUATION | ESCAPE_SEQUENCE | ~['\\\r\n\u2028\u2029])*
             )
             -> type(UNTERMINATED_STRING), popMode
           ;

