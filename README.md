# Analizador — Sublanguaje do-while de C

**Sintaxis y Semántica de Lenguajes de Programación — UTN FRM**  
**Tema asignado:** 39568_10

---

## Descripción

Este proyecto implementa un analizador para un sublanguaje reducido de C que incluye:
- Bucles `do { ... } while (0 ó 1);`
- Función de salida `puts("cadena");`
- Sentencia `break;`

El analizador realiza cuatro tareas:
1. **Análisis léxico y sintáctico** con reporte de errores (línea y columna)
2. **Tabla de lexemas y tokens** reconocidos
3. **Árbol de análisis sintáctico** en formato texto
4. **Interpretación**: traduce el código al equivalente en JavaScript y lo ejecuta

Construido con **ANTLR4** y **Node.js**.

---

## Requisitos previos

| Herramienta | Versión mínima | Verificación |
|-------------|---------------|--------------|
| Java (JRE)  | 1.8           | `java -version` |
| Node.js     | 16            | `node -v` |
| npm         | 8             | `npm -v` |

---

## Instalación

```bash
# 1. Clonar el repositorio
git clone https://github.com/TU_USUARIO/TU_LEGAJO.git
cd TU_LEGAJO

# 2. Instalar dependencias Node
npm install
```

### Generar el Lexer y Parser con ANTLR4

Antes de ejecutar por primera vez, necesitás generar los archivos de la carpeta `generated/`.

**Opción A — VS Code (recomendado):**
1. Abrí el proyecto en VS Code: `code .`
2. Instalá la extensión **ANTLR4 grammar syntax support**
3. Copiá el archivo `antlr-4.13.2-complete.jar` a la raíz del proyecto
4. La configuración ya está en `.vscode/settings.json`
5. Abrí `SubC.g4` y guardalo (Ctrl+S) → ANTLR genera automáticamente los archivos en `generated/`

**Opción B — Línea de comandos:**
```bash
java -jar antlr-4.13.2-complete.jar -Dlanguage=JavaScript -visitor -listener -o generated SubC.g4
```

---

## Uso

```bash
# Ejecutar con input.txt (archivo de entrada por defecto)
npm start

# Ejecutar con un archivo específico
node index.js input_correcto_1.txt
node index.js input_incorrecto_2.txt

# Atajos para los ejemplos incluidos
npm run test:ok1     # entrada correcta 1
npm run test:ok2     # entrada correcta 2
npm run test:err1    # entrada incorrecta 1
npm run test:err2    # entrada incorrecta 2
```

---

## Ejemplos de entrada

### ✅ Entrada correcta (`input_correcto_1.txt`)
```c
do {
    puts("Hola Mundo");
} while (0);
```

**Salida esperada:**
```
✅  Entrada CORRECTA — sin errores léxicos ni sintácticos.
Árbol: (programa (instrucciones (instruccion (bucle do { ...
Código JS: do { console.log("Hola Mundo"); } while (0);
Resultado: ▶ Hola Mundo
```

### ✅ Entrada correcta (`input_correcto_2.txt`)
```c
do {
    puts("Primera linea");
    puts("Segunda linea");
    break;
} while (1);
do {
    puts("Otro bucle");
} while (0);
```

### ❌ Entrada incorrecta (`input_incorrecto_1.txt`)
```c
do {
    puts("Falta el punto y coma")   ← falta ;
} while (0);
```
**Error reportado:** `Línea 3, Columna 0: mismatched input '}' expecting ';'`

### ❌ Entrada incorrecta (`input_incorrecto_2.txt`)
```c
do {
    puts("Condicion invalida");
} while (2);   ← 2 no es una condición válida
```
**Error reportado:** Error léxico — token no reconocido en `2`

---

## Gramática en ANTLR4 (`SubC.g4`)

La gramática corresponde al Tema 39568_10. Describe las reglas léxicas y sintácticas
del sublanguaje. Las reglas de parser van en minúscula y las del lexer en MAYÚSCULA.

---

## Estructura del proyecto

```
├── SubC.g4                  Gramática ANTLR4
├── CustomVisitor.js         Semántica e interpretación (escrito manualmente)
├── index.js                 Programa principal
├── package.json
├── antlr-4.13.2-complete.jar  (descargar del campus)
├── generated/               Archivos autogenerados por ANTLR (no editar)
│   ├── SubCLexer.js
│   ├── SubCParser.js
│   ├── SubCListener.js
│   └── SubCVisitor.js
├── input.txt                Entrada activa
├── input_correcto_1.txt
├── input_correcto_2.txt
├── input_incorrecto_1.txt
├── input_incorrecto_2.txt
└── .vscode/
    └── settings.json        Configuración del plugin ANTLR4
```
