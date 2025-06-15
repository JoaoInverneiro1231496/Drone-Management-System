grammar DroneLanguage_v1;

// Parser Rules
start
    : versionDecl NEWLINE+ variableSection NEWLINE* instructionSection EOF
    ;

versionDecl
    : DRONE_NAME 'programming' 'language' 'version' VERSION_NUMBER
    ;

variableSection
    : 'Variables' NEWLINE+ variable*
    ;

variable
    : positionDecl NEWLINE+
    | vectorDecl NEWLINE+
    | linearVelocityDecl NEWLINE+
    | angularVelocityDecl NEWLINE+
    | distanceDecl NEWLINE+
    | timeDecl NEWLINE+
    | positionArrayDecl NEWLINE+
    ;

positionDecl
    : 'Position' IDENTIFIER '=' coord3D ';'
    ;

vectorDecl
    : 'Vector' IDENTIFIER '=' vectorExpr ';'
    ;

linearVelocityDecl
    : 'LinearVelocity' IDENTIFIER '=' expr ';'
    ;

angularVelocityDecl
    : 'AngularVelocity' IDENTIFIER '=' expr ';'
    ;

distanceDecl
    : 'Distance' IDENTIFIER '=' expr ';'
    ;

timeDecl
    : 'Time' IDENTIFIER '=' expr ';'
    ;

positionArrayDecl
    : 'Position' IDENTIFIER '=' '(' coord3D (',' coord3D)* ')' ';'
    ;

instructionSection
    : 'Instructions' NEWLINE+ instruction*
    ;

instruction
    : takeOffInstr NEWLINE+
    | landInstr NEWLINE+
    | moveInstr NEWLINE+
    | moveVectorInstr NEWLINE+
    | movePathInstr NEWLINE+
    | hooverInstr NEWLINE+
    | lightsOnInstr NEWLINE+
    | lightsOffInstr NEWLINE+
    | blinkInstr NEWLINE+
    ;

takeOffInstr
    : 'takeOff' '(' expr ',' expr ')' ';'
    ;

landInstr
    : 'land' '(' expr ')' ';'
    ;

moveInstr
    : 'move' '(' position ',' expr ')' ';'
    ;

moveVectorInstr
    : 'move' '(' vectorExpr ',' expr ',' expr ')' ';'
    ;

movePathInstr
    : 'movePath' '(' arrayRef ',' expr ')' ';'
    ;

hooverInstr
    : 'hoover' '(' expr ')' ';'
    ;

lightsOnInstr
    : 'lightsOn' '(' ')' ';'
    ;

lightsOffInstr
    : 'lightsOff' '(' ')' ';'
    ;

blinkInstr
    : 'blink' '(' expr ')' ';'
    ;

// Expression handling
expr
    : expr op=('*'|'/') expr
    | expr op=('+'|'-') expr
    | '-' expr
    | NUMBER
    | IDENTIFIER
    | 'PI'
    | '(' expr ')'
    ;

// Position can be a coordinate or identifier
position
    : coord3D
    | IDENTIFIER
    ;

// 3D coordinate
coord3D
    : '(' expr ',' expr ',' expr ')'
    ;

// Vector expression (can be subtraction of two coordinates)
vectorExpr
    : coord3D '-' coord3D
    | coord3D
    | IDENTIFIER
    ;

// Array reference
arrayRef
    : IDENTIFIER
    | '(' coord3D (',' coord3D)* ')'
    ;

// Lexer Rules
DRONE_NAME: [A-Z][a-zA-Z]*;
VERSION_NUMBER: [0-9]+ '.' [0-9]+;
IDENTIFIER: [a-zA-Z_][a-zA-Z_0-9]*;
NUMBER: [0-9]+ ('.' [0-9]+)?;

// Whitespace and newlines
NEWLINE: ('\r'? '\n')+;
WS: [ \t]+ -> skip;