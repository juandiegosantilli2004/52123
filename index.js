import antlr4 from 'antlr4';
import SubCLexer from './generated/SubCLexer.js';
import SubCParser from './generated/SubCParser.js';
import CustomVisitor from './CustomVisitor.js';
import fs from 'fs';
import readline from 'readline';

const { CharStreams, CommonTokenStream } = antlr4;

// Nombres de tokens según la gramática SubC.g4
const TOKEN_NAMES = [
    null, 'DO', 'WHILE', 'PUTS', 'BREAK',
    'LPAREN', 'RPAREN', 'LBRACE', 'RBRACE',
    'SEMICOLON', 'CERO', 'UNO', 'CADENA', 'WS'
];

function crearErrorListener(listaErrores) {
    return {
        syntaxError(recognizer, offendingSymbol, line, column, msg) {
            listaErrores.push({ line, column, msg });
        },
        reportAmbiguity() {},
        reportAttemptingFullContext() {},
        reportContextSensitivity() {}
    };
}

async function leerDesdeTeclado() {
    const rl = readline.createInterface({ input: process.stdin, output: process.stdout });
    return new Promise(resolve => {
        let lineas = [];
        rl.on('line', linea => {
            if (linea === '' && lineas.length > 0) { rl.close(); return; }
            lineas.push(linea);
        });
        rl.on('close', () => resolve(lineas.join('\n')));
    });
}

function imprimirTablaTokens(tokens) {
    const W = { linea: 6, col: 6, token: 20, lexema: 22 };
    const top    = `┌${'─'.repeat(W.linea)}┬${'─'.repeat(W.col)}┬${'─'.repeat(W.token)}┬${'─'.repeat(W.lexema)}┐`;
    const sep    = `├${'─'.repeat(W.linea)}┼${'─'.repeat(W.col)}┼${'─'.repeat(W.token)}┼${'─'.repeat(W.lexema)}┤`;
    const bottom = `└${'─'.repeat(W.linea)}┴${'─'.repeat(W.col)}┴${'─'.repeat(W.token)}┴${'─'.repeat(W.lexema)}┘`;

    console.log('\n' + top);
    console.log(`│ ${'TABLA DE LEXEMAS Y TOKENS'.padEnd(W.linea + W.col + W.token + W.lexema + 3)}│`);
    console.log(sep);
    console.log(`│ ${'Línea'.padEnd(W.linea-1)}│ ${'Col'.padEnd(W.col-1)}│ ${'Token'.padEnd(W.token-1)}│ ${'Lexema'.padEnd(W.lexema-1)}│`);
    console.log(sep);

    for (const token of tokens) {
        if (token.type === -1) continue;
        const nombre = (TOKEN_NAMES[token.type] || 'TOKEN_' + token.type).padEnd(W.token-1);
        const lexema = token.text.padEnd(W.lexema-1);
        const linea  = String(token.line).padEnd(W.linea-1);
        const col    = String(token.column).padEnd(W.col-1);
        console.log(`│ ${linea}│ ${col}│ ${nombre}│ ${lexema}│`);
    }
    console.log(bottom);
}

async function main() {
    let input;
    const archivo = process.argv[2] || 'input.txt';
    try {
        input = fs.readFileSync(archivo, 'utf8');
        console.log(`\n📄 Procesando: ${archivo}`);
    } catch {
        console.log('\n⚠️  No se encontró el archivo de entrada.');
        input = await leerDesdeTeclado();
    }

    console.log('\n' + '═'.repeat(62));
    console.log('║  ANALIZADOR — Sublanguaje do-while de C');
    console.log('═'.repeat(62));

    const is1 = CharStreams.fromString(input);
    const lexer1 = new SubCLexer(is1);
    lexer1.removeErrorListeners();
    const ts1 = new CommonTokenStream(lexer1);
    ts1.fill();
    imprimirTablaTokens(ts1.tokens);

    const erroresLex = [];
    const erroresPar = [];
    const is2 = CharStreams.fromString(input);
    const lexer2 = new SubCLexer(is2);
    lexer2.removeErrorListeners();
    lexer2.addErrorListener(crearErrorListener(erroresLex));
    const ts2 = new CommonTokenStream(lexer2);
    const parser = new SubCParser(ts2);
    parser.removeErrorListeners();
    parser.addErrorListener(crearErrorListener(erroresPar));
    const tree = parser.programa();
    const todosErrores = [...erroresLex, ...erroresPar];

    console.log('\n' + '═'.repeat(62));
    console.log('  ANÁLISIS LÉXICO Y SINTÁCTICO');
    console.log('═'.repeat(62));

    if (todosErrores.length > 0) {
        console.log('\n❌  La entrada contiene errores:\n');
        todosErrores.forEach(e => {
            console.log(`   ► Línea ${e.line}, Columna ${e.column}:`);
            console.log(`     ${e.msg}\n`);
        });
        process.exit(1);
    }

    console.log('\n✅  Entrada CORRECTA — sin errores.\n');

    console.log('═'.repeat(62));
    console.log('  ÁRBOL DE ANÁLISIS SINTÁCTICO');
    console.log('═'.repeat(62));
    console.log('\n' + tree.toStringTree(parser.ruleNames) + '\n');

    console.log('═'.repeat(62));
    console.log('  INTERPRETACIÓN');
    console.log('═'.repeat(62));
    const visitor = new CustomVisitor();
    visitor.visit(tree);

    console.log('\n' + '═'.repeat(62));
}

main().catch(err => {
    console.error('\n✗ Error inesperado:', err.message);
    process.exit(1);
});