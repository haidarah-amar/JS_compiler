 grammar JavaScriptStatements;

@members {
    private boolean lineTerminatorAhead() {
        Token prev = _input.LT(-1);
        Token next = _input.LT(1);
        if (prev == null || next == null) return false;
        int endLine = prev.getLine();
        String t = prev.getText();
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) == '\n') endLine++;
        }
        return endLine < next.getLine();
    }

    private boolean closeBraceAhead() {
        return _input.LT(1).getText().equals("}");
    }

    private boolean exprStmtAllowed() {
        String t = _input.LT(1).getText();
        if (t.equals("{")  t.equals("function")  t.equals("class")) return false;
        if (t.equals("async") && _input.LT(2).getText().equals("function")) return false;
        return true;
    }
}

program
    : statement* EOF
    ;

statement
    : block
    | variableStatement
    | emptyStatement
    | labelledStatement
    | returnStatement
    | breakStatement
    | continueStatement
    | throwStatement
    | debuggerStatement
    | expressionStatement
    ;

eos
    : ';'
    | EOF
    | {lineTerminatorAhead()}?
    | {closeBraceAhead()}?
    ;

emptyStatement
    : ';'
    ;

varModifier
    : 'var'
    | 'let'
    | 'const'
    ;

variableStatement
    : ('var' | 'let') declarator (',' declarator)* eos
    | 'const' constDeclarator (',' constDeclarator)* eos
    ;

declarator
    : identifier ('=' expression)?
    | bindingPattern '=' expression
    ;

constDeclarator
    : bindingTarget '=' expression
    ;

variableDeclarationList
    : varModifier bindingTarget ('=' expression)? (',' bindingTarget ('=' expression)?)*
    ;

bindingTarget
    : identifier
    | bindingPattern
    ;

bindingPattern
    : arrayBindingPattern
    | objectBindingPattern
    ;

bindingElement
    : bindingTarget ('=' expression)?
    ;

arrayBindingPattern
    : '[' ','* (bindingElement (','+ bindingElement)* (','+ bindingRest)? ','* | bindingRest)? ']'
    ;

bindingRest
    : '...' bindingTarget
    ;

objectBindingPattern
    : '{' (bindingProperty (',' bindingProperty)* (',' objectBindingRest)? | objectBindingRest)? ','? '}'
    ;

bindingProperty
    : propertyName ':' bindingElement
    | identifier ('=' expression)?
    ;

objectBindingRest
    : '...' identifier
    ;

assignmentOperator
    : '='
    | '+='
    | '-='
    | '*='
    | '/='
    | '%='
    | '**='
    | '<<='
    | '>>='
    | '>>>='
    | '&='
    | '|='
    | '^='
    | '&&='
    | '||='
    | '??='
    ;

assignmentTarget
    : assignmentHead assignmentSuffix*
    ;

assignmentHead
    : identifier
    | 'this'
    | 'super'
    | '(' expressionSequence ')'
    ;

assignmentSuffix
    : '.' identifierName
    | '[' expressionSequence ']'
    | arguments
    ;

assignmentPattern
    : arrayAssignmentPattern
    | objectAssignmentPattern
    ;

assignmentElementTarget
    : assignmentTarget
    | assignmentPattern
    ;

assignmentElement
    : assignmentElementTarget ('=' expression)?
    ;

assignmentRest
    : '...' assignmentElementTarget
    ;

arrayAssignmentPattern
    : '[' ','* (assignmentElement (','+ assignmentElement)* (','+ assignmentRest)? ','* | assignmentRest)? ']'
    ;

objectAssignmentPattern
    : '{' (assignmentProperty (',' assignmentProperty)* (',' objectAssignmentRest)? | objectAssignmentRest)? ','? '}'
    ;

assignmentProperty
    : propertyName ':' assignmentElement
    | identifier ('=' expression)?
    ;

objectAssignmentRest
    : '...' assignmentTarget
    ;

expressionStatement
    : {exprStmtAllowed()}? expressionSequence eos
    ;

labelledStatement
    : identifier ':' statement
    ;

returnStatement
    : 'return' ({!lineTerminatorAhead()}? expressionSequence)? eos
    ;

breakStatement
    : 'break' ({!lineTerminatorAhead()}? identifier)? eos
    ;

continueStatement
    : 'continue' ({!lineTerminatorAhead()}? identifier)? eos
    ;

throwStatement
    : 'throw' {!lineTerminatorAhead()}? expressionSequence eos
    ;

debuggerStatement
    : 'debugger' eos
    ;
 identifier
    : IDENTIFIER
    | 'of'
    | 'async'
    | 'get'
    | 'set'
    | 'static'
    ;

identifierName
    : identifier
    | reservedWord
    ;

reservedWord
    : 'break' | 'case' | 'catch' | 'class' | 'const' | 'continue' | 'debugger'
    | 'default' | 'delete' | 'do' | 'else' | 'enum' | 'export' | 'extends'
    | 'finally' | 'for' | 'function' | 'if' | 'import' | 'in' | 'instanceof'
    | 'let' | 'new' | 'null' | 'return' | 'super' | 'switch' | 'this' | 'throw'
    | 'try' | 'typeof' | 'var' | 'void' | 'while' | 'with' | 'yield' | 'await'
    | BOOLEAN
    ;

propertyName
    : identifierName
    | STRING
    | numericLiteral
    | '[' expression ']'
    ;

numericLiteral
    : INTEGER
    | FLOAT
    | HEX_NUMBER
    | OCTAL_NUMBER
    | BIGINT
    ;

block
    : '{' statement* '}'
    ;

expressionSequence
    : expression (',' expression)*
    ;

expression
    : expression '.' identifierName
    | expression '[' expressionSequence ']'
    | expression arguments
    | expression ('++' | '--')
    | ('!' | '-' | '+' | 'typeof' | '++' | '--') expression
    | <assoc=right> expression '**' expression
    | expression ('*' | '/' | '%') expression
    | expression ('+' | '-') expression
    | expression ('<' | '>' | '<=' | '>=') expression
    | expression ('==' | '!=' | '===' | '!==') expression
    | expression '&&' expression
    | expression '||' expression
    | <assoc=right> expression '?' expression ':' expression
    | assignmentTarget assignmentOperator expression
    | assignmentPattern '=' expression
    | primary
    ;

primary
    : identifier
    | 'this'
    | literal
    | arrayLiteral
    | objectLiteral
    | '(' expressionSequence ')'
    ;

literal
    : numericLiteral
    | STRING
    | TEMPLATE
    | BOOLEAN
    | 'null'
    ;

arrayLiteral
    : '[' arrayElements? ']'
    ;

arrayElements
    : arrayElement? (',' arrayElement?)*
    ;

arrayElement
    : '...'? expression
    ;

objectLiteral
    : '{' (propertyAssignment (',' propertyAssignment)* ','?)? '}'
    ;

propertyAssignment
    : propertyName ':' expression
    | identifier
    | '...' expression
    ;

arguments
    : '(' (argument (',' argument)* ','?)? ')'
    ;

argument
    : '...'? expression
    ;

IDENTIFIER
    : [a-zA-Z_$] [a-zA-Z0-9_$]*
    ;

BIGINT
    : [0-9]+ 'n'
    ;

HEX_NUMBER
    : '0' [xX] [0-9a-fA-F]+
    ;

OCTAL_NUMBER
    : '0' [oO] [0-7]+
    ;

FLOAT
    : [0-9]+ '.' [0-9]+ ([eE] [+-]? [0-9]+)?
    ;

INTEGER
    : [0-9]+
    ;

STRING
    : '"' (~["\\\r\n] | '\\' .)* '"'
    | '\'' (~['\\\r\n] | '\\' .)* '\''
    ;

TEMPLATE
    : '\u0060' ~'\u0060'* '\u0060'
    ;

BOOLEAN
    : 'true'
    | 'false'
    ;

LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;

WS
    : [ \t\r\n]+ -> skip
    ;