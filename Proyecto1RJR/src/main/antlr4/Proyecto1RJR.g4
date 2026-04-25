grammar Proyecto1RJR;

@header { package compiladores.antlr; }

/*
PARSER
*/

prog
    : (importStmt | funcDecl | statement)* EOF
    ;

/*
IMPORTACIÓN
*/

importStmt
    : TRAE_UTENSILIOS (STRING | importName) COMMA
    ;

importName
    : ID (DOT ID)*
    ;

/*
FUNCIONES
*/

funcDecl
    : RECETA_MAESTRA returnType ID LPAREN paramList? RPAREN block
    ;

returnType
    : SIN_PLATO
    | type
    ;

paramList
    : params
    ;

params
    : param (COMMA param)*
    ;

param
    : type ID
    ;

/*
BLOQUES / SENTENCIAS
*/

block
    : LBRACE statement* RBRACE
    ;

statement
    : varDecl
    | assignStmt
    | ifStmt
    | whileStmt
    | forStmt
    | ioStmt
    | returnStmt
    | breakStmt
    | continueStmt
    | callStmt
    | block
    ;

/*
DECLARACIONES
*/

varDecl
    : RESERVA type ID ASSIGN expression COMMA
    ;

assignStmt
    : MARINAR ID ASSIGN expression COMMA
    ;

type
    : CUCHARADA
    | CHORRITO
    | RECETARIO
    | FUEGO
    ;

value
    : INT
    | FLOAT
    | STRING
    | boolValue
    ;

boolValue
    : ENCENDIDO
    | APAGADO
    ;

/*
CONTROL
*/

ifStmt
    : PRUEBA_SAZON LPAREN condition RPAREN block (PLAN_B block)?
    ;

whileStmt
    : A_FUEGO_LENTO LPAREN condition RPAREN block
    ;

forStmt
    : RITUAL_DE_COCINA LPAREN forInit? SEMI condition? SEMI forUpdate? RPAREN block
    ;

forInit
    : forVarDecl
    | assignExpr
    ;

forVarDecl
    : RESERVA type ID ASSIGN expression
    ;

forUpdate
    : assignExpr
    ;

assignExpr
    : ID ASSIGN expression
    ;

breakStmt
    : APAGA_FUEGO SEMI
    ;

continueStmt
    : SIGUE_REMOVIENDO SEMI
    ;

returnStmt
    : SIRVE_YA expression? SEMI
    ;

/*
ENTRADA / SALIDA
*/

ioStmt
    : PREGUNTA_AL_CLIENTE LPAREN ID RPAREN COMMA
    | SACA_AL_MOSTRADOR LPAREN printable RPAREN COMMA
    ;

printable
    : expression
    ;

/*
LLAMADAS
*/

callStmt
    : PREPARAR ID LPAREN argList? RPAREN COMMA
    ;

argList
    : argument (COMMA argument)*
    ;

argument
    : expression
    ;

/*
EXPRESIONES
*/

condition
    : logicExpr
    ;

logicExpr
    : comparison (Y_TAMBIEN comparison)*
    ;

comparison
    : expression ((SE_PASA
                 | SE_QUEDA
                 | SABE_IGUAL
                 | NO_SABE_IGUAL
                 | NO_LE_FALTA
                 | NO_SE_PASA) expression)?
    ;

expression
    : term ((JUNTAR | RETIRAR) term)*
    ;

term
    : factor ((BATIR | REPARTIR) factor)*
    ;

factor
    : NI_DE_BROMA factor
    | value
    | ID
    | LPAREN condition RPAREN
    | MOLDE condition MOLDE
    | PREPARAR ID LPAREN argList? RPAREN
    ;

/*
LEXER
*/

CUCHARADA        : 'CUCHARADA';
CHORRITO         : 'CHORRITO';
RECETARIO        : 'RECETARIO';
FUEGO            : 'FUEGO';

ENCENDIDO        : 'ENCENDIDO';
APAGADO          : 'APAGADO';

RESERVA          : 'RESERVA';
MARINAR          : 'MARINAR';

JUNTAR           : 'JUNTAR';
RETIRAR          : 'RETIRAR';
BATIR            : 'BATIR';
REPARTIR         : 'REPARTIR';
MOLDE            : 'MOLDE';

SE_PASA          : 'SE_PASA';
SE_QUEDA         : 'SE_QUEDA';
SABE_IGUAL       : 'SABE_IGUAL';
NO_SABE_IGUAL    : 'NO_SABE_IGUAL';
NO_LE_FALTA      : 'NO_LE_FALTA';
NO_SE_PASA       : 'NO_SE_PASA';

Y_TAMBIEN        : 'Y_TAMBIEN';
NI_DE_BROMA      : 'NI_DE_BROMA';

PRUEBA_SAZON     : 'PRUEBA_SAZON';
PLAN_B           : 'PLAN_B';
A_FUEGO_LENTO    : 'A_FUEGO_LENTO';
RITUAL_DE_COCINA : 'RITUAL_DE_COCINA';
APAGA_FUEGO      : 'APAGA_FUEGO';
SIGUE_REMOVIENDO : 'SIGUE_REMOVIENDO';
SIRVE_YA         : 'SIRVE_YA';

RECETA_MAESTRA   : 'RECETA_MAESTRA';
SIN_PLATO        : 'SIN_PLATO';
INGREDIENTES     : 'INGREDIENTES';
PREPARAR         : 'PREPARAR';

PREGUNTA_AL_CLIENTE : 'PREGUNTA_AL_CLIENTE';
SACA_AL_MOSTRADOR   : 'SACA_AL_MOSTRADOR';

TRAE_UTENSILIOS  : 'TRAE_UTENSILIOS';

ASSIGN  : '=';
SEMI    : ';';
COMMA   : ',';
DOT     : '.';
LPAREN  : '(';
RPAREN  : ')';
LBRACE  : '{';
RBRACE  : '}';

ID     : [a-zA-Z] [a-zA-Z0-9_]* ;
FLOAT  : [0-9]+ '.' [0-9]+ ;
INT    : '0' | [1-9] [0-9]* ;
STRING : '"' ( ~["\\] | '\\' . )* '"' ;

LINE_COMMENT  : '//' ~[\r\n]* -> skip ;
BLOCK_COMMENT : '/*' .*? '*/' -> skip ;

WS : [ \t\r\n]+ -> skip ;