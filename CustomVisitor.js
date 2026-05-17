// CustomVisitor.js
// ─────────────────────────────────────────────────────────────────────────────
// Este archivo hereda del Visitor que ANTLR genera automáticamente (SubCVisitor.js).
// NO modificamos SubCVisitor.js directamente porque se regenera cada vez que
// cambia la gramática; en cambio, extendemos su clase aquí.
//
// Función: recorrer el árbol de análisis sintáctico y, nodo por nodo,
// construir el código JavaScript equivalente y luego ejecutarlo.
// ─────────────────────────────────────────────────────────────────────────────

import SubCVisitor from './generated/SubCVisitor.js';

export default class CustomVisitor extends SubCVisitor {

    constructor() {
        super();
        this.codigoJS = '';   // aquí acumulamos el código JS generado
        this.nivel    = 0;    // nivel de indentación actual
    }

    // Devuelve la cadena de espacios para indentar correctamente
    indent() {
        return '    '.repeat(this.nivel);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitPrograma
    // Regla: programa : instrucciones EOF
    // Es el punto de entrada del visitor. Visita todas las instrucciones
    // y luego imprime y ejecuta el código JS generado.
    // ──────────────────────────────────────────────────────────────────────────
    visitPrograma(ctx) {
        // Visita todas las instrucciones del programa
        this.visitInstrucciones(ctx.instrucciones());

        // ── Muestra el código JS generado ────────────────────────────────────
        console.log('\n┌─ Código JavaScript generado ' + '─'.repeat(31) + '┐');
        this.codigoJS.trimEnd().split('\n').forEach(linea => {
            console.log('│  ' + linea);
        });
        console.log('└' + '─'.repeat(60) + '┘');

        // ── Ejecuta el código JS generado ────────────────────────────────────
        console.log('\n┌─ Resultado de la ejecución ' + '─'.repeat(32) + '┐');
        try {
            // new Function crea una función anónima con el código JS y la ejecuta
            // Usamos una versión de console.log que le agrega prefijo para que
            // se vea claramente la salida del programa interpretado
            const salidas = [];
            const consoleMock = {
                log: (...args) => {
                    const texto = args.join(' ');
                    salidas.push(texto);
                    console.log('│  ▶ ' + texto);
                }
            };

            // Reemplazamos console.log en el scope de ejecución
            const fn = new Function('console', this.codigoJS);
            fn(consoleMock);

            if (salidas.length === 0) {
                console.log('│  (el programa no produjo salida)');
            }
        } catch (e) {
            console.error('│  ✗ Error de ejecución:', e.message);
        }
        console.log('└' + '─'.repeat(60) + '┘');
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitInstrucciones
    // Regla: instrucciones : instruccion | instrucciones instruccion
    //
    // Como la regla tiene dos alternativas SIN etiqueta, ambas llegan acá.
    // Distinguimos los casos chequeando si existe el hijo instrucciones():
    //   - Si ctx.instrucciones() existe → variasInstrucciones (recursivo)
    //   - Si no existe                  → unaInstruccion (caso base)
    // ──────────────────────────────────────────────────────────────────────────
    visitInstrucciones(ctx) {
        if (ctx.instrucciones()) {
            // Caso recursivo: primero visitar las instrucciones anteriores
            this.visitInstrucciones(ctx.instrucciones());
        }
        // En ambos casos, visitar la instrucción de este nivel
        this.visitInstruccion(ctx.instruccion());
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitInstruccion
    // Regla: instruccion : bucle
    // Por ahora solo existe el bucle do-while. Lo delegamos directamente.
    // ──────────────────────────────────────────────────────────────────────────
    visitInstruccion(ctx) {
        this.visitBucle(ctx.bucle());
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitBucle
    // Regla: bucle : DO LBRACE sentencia RBRACE WHILE LPAREN condicion RPAREN SEMICOLON
    //
    // Traducción a JS:
    //   do {
    //       <sentencia traducida>
    //   } while (<condicion>);
    // ──────────────────────────────────────────────────────────────────────────
    visitBucle(ctx) {
        // Obtenemos el texto de la condición (será "0" o "1")
        const condicion = ctx.condicion().getText();

        this.codigoJS += `${this.indent()}do {\n`;
        this.nivel++;
        // this.visit() despacha al método correcto según la etiqueta de sentencia
        this.visit(ctx.sentencia());
        this.nivel--;
        this.codigoJS += `${this.indent()}} while (${condicion});\n\n`;
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitSoloSalida
    // Regla etiquetada: sentencia : salida  #soloSalida
    // Una sentencia que es solo una instrucción puts.
    // ──────────────────────────────────────────────────────────────────────────
    visitSoloSalida(ctx) {
        this.visitSalida(ctx.salida());
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitSalidaYSentencia
    // Regla etiquetada: sentencia : salida sentencia  #salidaYSentencia
    // Una instrucción puts seguida de más sentencias (recursivo).
    // ──────────────────────────────────────────────────────────────────────────
    visitSalidaYSentencia(ctx) {
        this.visitSalida(ctx.salida());
        // this.visit() despacha a la etiqueta correcta de la siguiente sentencia
        this.visit(ctx.sentencia());
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitSoloTerminar
    // Regla etiquetada: sentencia : terminar  #soloTerminar
    // Una sentencia que es solo un break.
    // ──────────────────────────────────────────────────────────────────────────
    visitSoloTerminar(ctx) {
        this.visitTerminar(ctx.terminar());
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitSalida
    // Regla: salida : PUTS LPAREN CADENA RPAREN SEMICOLON
    //
    // Traducción: puts("texto") → console.log("texto")
    // El token CADENA ya incluye las comillas dobles, por eso usamos
    // directamente su texto como argumento de console.log.
    // ──────────────────────────────────────────────────────────────────────────
    visitSalida(ctx) {
        const cadena = ctx.CADENA().getText(); // ej: "Hola Mundo"
        this.codigoJS += `${this.indent()}console.log(${cadena});\n`;
    }

    // ──────────────────────────────────────────────────────────────────────────
    // visitTerminar
    // Regla: terminar : BREAK SEMICOLON
    //
    // Traducción directa: break; → break;  (idéntico en JS)
    // ──────────────────────────────────────────────────────────────────────────
    visitTerminar(ctx) {
        this.codigoJS += `${this.indent()}break;\n`;
    }
}
