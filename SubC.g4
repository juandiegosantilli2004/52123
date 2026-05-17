grammar SubC;

// ════════════════════════════════════════════════════════════════
// REGLAS SINTÁCTICAS (Parser rules)
// Empiezan en minúscula en ANTLR4
// ════════════════════════════════════════════════════════════════

// Axioma: un programa es una o más instrucciones
programa
    : instrucciones EOF
    ;

// instrucciones es LEFT-RECURSIVE: ANTLR4 la maneja automáticamente
// instruccion               → una sola instrucción
// instrucciones instruccion → varias instrucciones (acumulación)
instrucciones
    : instruccion
    | instrucciones instruccion
    ;

// Por ahora solo existe un tipo de instrucción: el bucle do-while
instruccion
    : bucle
    ;

// Estructura do { sentencia } while ( condicion ) ;
bucle
    : DO LBRACE sentencia RBRACE WHILE LPAREN condicion RPAREN SEMICOLON
    ;

// sentencia puede ser:
//   - solo una salida (puts)
//   - una salida seguida de más sentencias
//   - un break (terminar)
// Las ETIQUETAS (#nombre) generan métodos específicos en el Visitor
sentencia
    : salida                 #soloSalida
    | salida sentencia       #salidaYSentencia
    | terminar               #soloTerminar
    ;

// puts("cadena");
salida
    : PUTS LPAREN CADENA RPAREN SEMICOLON
    ;

// break;
terminar
    : BREAK SEMICOLON
    ;

// La condición del while solo puede ser 0 o 1
condicion
    : CERO
    | UNO
    ;

// ════════════════════════════════════════════════════════════════
// REGLAS LÉXICAS (Lexer rules)
// Empiezan en MAYÚSCULA en ANTLR4
// ════════════════════════════════════════════════════════════════

// Palabras reservadas
DO        : 'do'    ;
WHILE     : 'while' ;
PUTS      : 'puts'  ;
BREAK     : 'break' ;

// Símbolos de puntuación y agrupación
LPAREN    : '('  ;
RPAREN    : ')'  ;
LBRACE    : '{'  ;
RBRACE    : '}'  ;
SEMICOLON : ';'  ;

// Condiciones válidas (literales 0 y 1 como tokens independientes)
CERO      : '0'  ;
UNO       : '1'  ;

// Cadena de texto: comienza y termina con " y tiene al menos 1 carácter válido
// El lexer captura toda la cadena como un único token (incluyendo las comillas)
CADENA    : '"' CARACTER+ '"' ;

// ── Reglas fragmentadas (no generan tokens, se usan internamente) ─────────
// Un carácter dentro de una cadena puede ser letra, dígito o símbolo
fragment CARACTER  : LETRA | DIGITO_F | SIMBOLO ;
fragment LETRA     : [a-zA-Z] ;
fragment DIGITO_F  : [0-9] ;
// Símbolos permitidos dentro de cadenas: . , ! ? : - y espacio
fragment SIMBOLO   : [ .,!?:\-] ;

// Espacios en blanco e indentación: se ignoran (skip)
WS : [ \t\r\n]+ -> skip ;
