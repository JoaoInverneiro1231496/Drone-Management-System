grammar FigureDSL;

// Parser Rules
start
    : versionDecl statements actions EOF
    ;

versionDecl
    : 'DSL' 'version' VERSION_NUMBER ';'
    ;

statements
    : statement*
    ;

statement
    : droneTypeDecl
    | positionDecl
    | velocityDecl
    | distanceDecl
    | rectangleDecl
    | generalShape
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
    : command
    | block
    ;

block
    : 'before' action* 'endbefore'
    | 'after' action* 'endafter'
    | 'group' action* 'endgroup'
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
WS: [ \t\r\n]+ -> skip;
