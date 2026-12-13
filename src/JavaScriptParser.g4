parser grammar JavaScriptParser;
options {
  tokenVocab=JavaScriptLexer;
}
expression

    : DEC_NUMBERS
    | FLOAT_NIMBERS
    | HEX_NUMBERS
    | OCT_NUMBERS
    | BINAR_NUMBERS
    | IDENTIFIER
    |THIS
    | TRUE
    | FALSE
    | NULL
    | STRING_LITERAL
    | REGEX_LITERAL
    | functionExpression
    | arrowFunction
    | objectLiteral
    | templateLiteral
    | arrayLiteral
    | LPAREN expression RPAREN

    | expression DOT IDENTIFIER
    | expression LBRACKET expression RBRACKET
    | expression LPAREN argumentList? RPAREN


    | AWAIT expression
    | YIELD MULTIPLY expression
    | YIELD expression?

    | expression INCREMENT
    | expression DECREMENT

    | NOT expression
    | MINUS expression
    | TYPEOF expression


    | <assoc=right> expression POWER expression

    | expression (MULTIPLY | DIVIDE | MODULUS) expression

    | expression (PLUS | MINUS) expression

    | expression GREATER_THAN expression
    | expression LESS_THAN expression
    | expression GTE expression
    | expression LTE expression

    | expression EQUAL expression
    | expression NOT_EQ expression
    | expression STRICT_EQ expression
    | expression STRICT_NEQ expression


    | expression AND expression

    | expression OR expression

    | <assoc=right> expression QUESTION expression COLON expression

   | <assoc=right> expression ASSIGN expression
   | <assoc=right> expression PLUS_ASSIGN expression
   | <assoc=right> expression MINUS_ASSIGN expression
   | <assoc=right> expression MULT_ASSIGN expression
   | <assoc=right> expression DIV_ASSIGN expression
   | <assoc=right> expression MOD_ASSIGN expression
   ;

argumentList
     : argument (COMMA argument)*
     ;

 argument
     : ELLIPSIS? expression
     ;

functionDeclaration
    : ASYNC? FUNCTION MULTIPLY? IDENTIFIER
      LPAREN parameterList? RPAREN functionBody
    ;
functionExpression
    : ASYNC? FUNCTION MULTIPLY? IDENTIFIER?
      LPAREN parameterList? RPAREN functionBody
    ;
parameterList
    : parameter (COMMA parameter)*
    ;

parameter
    : ELLIPSIS? IDENTIFIER (ASSIGN expression)?
    ;

functionBody
    : LBRACE functionBodyStatement* RBRACE
    ;

functionBodyStatement
    : RETURN expression? SEMI
    | variableDeclaration SEMI
    | functionDeclaration
    | ifStatement
    | expression SEMI
    ;

ifStatement
    : IF LPAREN expression RPAREN functionBody
      (ELSE (functionBody | ifStatement))?
    ;

objectLiteral
    : LBRACE propertyList? RBRACE
    ;

propertyList
    : propertyDefinition (COMMA propertyDefinition)*
    ;

propertyDefinition
    : IDENTIFIER COLON expression
    | IDENTIFIER
    ;

templateLiteral
    : TEMPLATE_START templatePart* TEMPLATE_END
    ;

templatePart
    : TEMPLATE_TEXT
    | TEMPLATE_EXPRESSION_START expression RBRACE
    ;
arrayLiteral
    : LBRACKET argumentList? RBRACKET
    ;

arrowFunction
    : ASYNC? (IDENTIFIER | LPAREN parameterList? RPAREN)
      ARROW
      (expression | functionBody)
    ;

    program
        : statement* EOF
        ;

    statement
        : functionDeclaration
        | variableDeclaration SEMI
        | expression SEMI
        ;

    variableDeclaration
        : LET IDENTIFIER (ASSIGN expression)?
        ;