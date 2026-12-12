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
    | LPAREN expression RPAREN

    | expression DOT IDENTIFIER
    | expression LBRACKET expression RBRACKET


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

    program
        :(expression SEMI)* EOF
        ;