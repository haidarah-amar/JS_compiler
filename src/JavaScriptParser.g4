parser grammar JavaScriptParser;
options {
  tokenVocab=JavaScriptLexer;
}
   program
        : statement* EOF
        ;
        statement
            : block
            |functionDeclaration
            | variableDeclarationList SEMI?
            | returnStatement
            | expression SEMI?
            | ifStatement
            | whileStatement
            | doWhileStatement
            | forStatement
            | switchStatement
            | forInStatement
            | forOfStatement
            | breakStatement
            | continueStatement
            | variableDeclaration SEMI
            | expression SEMI
            |functionBody
            ;
            returnStatement
                : RETURN expression? SEMI?
                ;
            block
                : LBRACE statement* RBRACE
                ;

            ifStatement
                : IF LPAREN expression RPAREN statement
                  (ELSE IF LPAREN expression RPAREN statement)*
                  (ELSE statement)?
                ;

            switchStatement
                : SWITCH LPAREN expression RPAREN LBRACE caseClause* defaultClause? caseClause* RBRACE
                ;

            caseClause
                : CASE expression COLON statement*
                ;

            defaultClause
                : DEFAULT COLON statement*
                ;

            breakStatement
                : BREAK IDENTIFIER? SEMI?
                ;

            continueStatement
                : CONTINUE IDENTIFIER? SEMI?
                ;

            forStatement
                : FOR LPAREN forInit? SEMI expression? SEMI expression? RPAREN statement
                ;

            forInStatement
                : FOR LPAREN forBinding IN expression RPAREN statement
                ;

            forOfStatement
                : FOR LPAREN forBinding OF expression RPAREN statement
                ;



            whileStatement
                : WHILE LPAREN expression RPAREN statement
                ;

            doWhileStatement
                : DO statement WHILE LPAREN expression RPAREN SEMI?
                ;

            forInit
                : variableDeclarationList
                | expression
                ;

            forBinding
                : varModifier? (IDENTIFIER | arrayBinding | objectBinding)
                | expression
                ;

            arrayBinding
                : LBRACKET (IDENTIFIER (COMMA IDENTIFIER)*)? RBRACKET
                ;

            objectBinding
                : LBRACE (IDENTIFIER (COMMA IDENTIFIER)*)? RBRACE
                ;

            varModifier
                : VAR
                | LET
                | CONST
                ;

            variableDeclarationList
                : varModifier variableDeclaration (COMMA variableDeclaration)*
                ;

            variableDeclaration
                : IDENTIFIER (ASSIGN expression)?
                ;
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
    | INCREMENT expression
    | DECREMENT expression

    | NOT expression
    | MINUS expression
    | TYPEOF expression
    |PLUS expression
    |NEW expression



    | <assoc=right> expression POWER expression

    | expression (MULTIPLY | DIVIDE | MODULUS) expression

    | expression (PLUS | MINUS) expression

    | expression GREATER_THAN expression
    | expression LESS_THAN expression
    | expression GTE expression
    | expression LTE expression
    | expression INSTANCEOF expression

    | expression EQUAL expression
    | expression NOT_EQ expression
    | expression STRICT_EQ expression
    | expression STRICT_NEQ expression

    | expression BITWISE_AND expression
    | expression BITWISE_OR expression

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
    : RETURN expression? SEMI?
    | variableDeclarationList SEMI?
    | functionDeclaration
    | ifStatement
    | whileStatement
    | doWhileStatement
    | forStatement
    | switchStatement
    | forInStatement
    | forOfStatement
    | breakStatement
    | continueStatement
    | block
    | expression SEMI?
    ;

//ifStatement
//    : IF LPAREN expression RPAREN functionBody
//      (ELSE (functionBody | ifStatement))?
//    ;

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
