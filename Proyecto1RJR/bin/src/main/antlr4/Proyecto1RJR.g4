grammar Proyecto1RJR;

@header {
package compiladores.antlr;
}

// ======================
// REGLAS DEL PARSER
// ======================
prog  : expr EOF ;
expr  : term ((PLUS | MINUS) term)* ;
term  : factor ((MUL | DIV) factor)* ;
factor: INT
      | ID
      | LPAREN expr RPAREN
      ;

// ======================
// REGLAS DEL LEXER
// ======================
PLUS   : '+' ;
MINUS  : '-' ;
MUL    : '*' ;
DIV    : '/' ;
LPAREN : '(' ;
RPAREN : ')' ;

INT : [0-9]+ ;
ID  : [a-zA-Z] [a-zA-Z0-9_]* ;

WS : [ \t\r\n]+ -> skip ;
