grammar FigureDSL;

// Parser Rules
start
    : versionDecl NEWLINE+ statements actions EOF
    ;

versionDecl
    : 'DSL' 'version' VERSION_NUMBER ';'
    ;

statements: statement*;

statement
    : droneTypeDecl NEWLINE+
    | positionDecl NEWLINE+
    | velocityDecl NEWLINE+
    | distanceDecl NEWLINE+
    | rectangleDecl NEWLINE+
    | generalShape NEWLINE+
    ;

droneTypeDecl
    : 'DroneType' IDENTIFIER ';'
    ;

positionDecl
    : 'Position' IDENTIFIER '=' vector3 ';'
    ;

velocityDecl
    : 'Velocity' IDENTIFIER '=' expr ';'
    ;

distanceDecl
    : 'Distance' IDENTIFIER '=' expr ';'
    ;

rectangleDecl
    : 'Rectangle' IDENTIFIER '(' position ',' expr ',' expr ',' IDENTIFIER ')' ';'
    ;

generalShape
    : generalShapeType IDENTIFIER '(' position ',' expr ',' IDENTIFIER ')' ';'
    ;

generalShapeType
    : 'Line'
    | 'Circle'
    | 'Circumference'
    ;

actions
    : action*
    ;

action
    : (TAB)? command NEWLINE+
    | (TAB)? block NEWLINE*
    ;

block
    : 'before' NEWLINE+ action* 'endbefore'
    | 'after' NEWLINE+ action* 'endafter'
    | 'group' NEWLINE+ (TAB action)* (TAB)? 'endgroup'
    ;

command
    : IDENTIFIER '.' 'lightsOn' '(' COLOR ')' ';'
    | IDENTIFIER '.' 'lightsOff' ';'
    | IDENTIFIER '.' 'move' '(' position ',' expr ',' expr ')' ';'
    | IDENTIFIER '.' 'movePos' '(' position ',' expr ')' ';'
    | IDENTIFIER '.' 'rotate' '(' position ',' position ',' expr ',' expr ')' ';'
    | 'pause' '(' expr ')' ';'
    ;

expr
    : expr op=('*'|'/') expr
    | expr op=('+'|'-') expr
    | '-' expr
    | NUMBER
    | IDENTIFIER
    | 'PI'
    | '(' expr ')'
    ;

position
    : vector3
    | IDENTIFIER
    ;

vector3
    : '(' expr ',' expr ',' expr ')'
    ;

// Lexer Rules
COLOR: [A-Z]+;
VERSION_NUMBER: [0-9]+ '.' [0-9]+ '.' [0-9]+;
IDENTIFIER: [a-zA-Z_][a-zA-Z_0-9]*;
NUMBER: [0-9]+ ('.' [0-9]+)?;

// NEWLINE and TAB tokens
NEWLINE: ('\r'? '\n')+;
TAB: '\t';

WS: [ ]+ -> skip;