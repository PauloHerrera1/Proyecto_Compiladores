/*
 * Archivo: Lexer.flex
 *
 * Objetivo:
 * Definir las reglas léxicas del lenguaje descrito en el Anexo I
 * mediante las herramientas de JFlex, permitiendo reconocer tokens,
 * errores léxicos y su recuperación mediante el modo pánico.
 *
 * Entrada:
 * Archivo de código fuente escrito en el lenguaje especificado y
 * recibido mediante un objeto Reader.
 *
 * Salida:
 * Generación de la clase Scanner.java, encargada de retornar
 * objetos Symbol y almacenar la información de los tokens
 * reconocidos mediante objetos TokenInfo.
 * Además, reporta los errores léxicos encontrados.
 *
 * Restricciones:
 * Esta versión se limita al análisis léxico, entonces no hace
 * validaciones sintácticas o semánticas. Ante un error léxico
 * realiza una recuperación en modo pánico.
 */

import java_cup.runtime.*;
import java.util.List;
import java.util.ArrayList;

%%

/* ------ Configuración del analizador léxico ------ */

%class Scanner //Nombre de la clase generada.
%unicode       //Permite reconocer caracteres Unicode.
%cup           //Habilita la integración con Java CUP.
%line          //Habilita el contador de líneas.
%column        //Habilita el contador de columnas.

%{
  // Lista para guardar los errores
  private final List<String> errores = new ArrayList<>();

  // Lista para guardar los tokens reconocidos
  private final List<TokenInfo> tokens = new ArrayList<>();

  /*
  * Objetivo: Crear un símbolo sin valor semántico.
  * Entrada: Identificador del tipo de token.
  * Salida: Objeto Symbol correspondiente al token reconocido.
  * Restricciones: Ninguna.
  */
  private Symbol symbol(int type) {
      return symbol(type, null);
  }

  /*
  * Objetivo: Crear un símbolo con valor semántico y almacenar
  *   la información del token para generar los reportes.
  * Entrada: Identificador del tipo de token y valor semántico.
  * Salida: Objeto Symbol y registro del token en la lista.
  * Restricciones: Debe existir una coincidencia léxica.
  */
  private Symbol symbol(int type, Object value) {

      // Guardar la información del token
      TokenInfo info = new TokenInfo(
          type, yytext(), yyline + 1, yycolumn + 1
      );

      // Agregar el token a la lista
      tokens.add(info);

      // Retornar el símbolo para CUP
      return new Symbol(type, yyline, yycolumn, value);
  }

  /*
  * Objetivo: Obtener los tokens reconocidos por el scanner.
  * Entrada: No aplica.
  * Salida: Lista de objetos TokenInfo.
  * Restricciones: Ninguna.
  */
  public List<TokenInfo> getTokens() {
      return tokens;
  }

  /*
  * Objetivo: Reportar un error léxico encontrado durante
  *   el análisis del código fuente.
  * Entrada: No aplica, utiliza la información de la coincidencia
  *   actual del scanner.
  * Salida: Se almacena el error en la lista de errores como un string.
  * Restricciones: Ninguna.
  */
  private void reportarError() {
      String error = "Error léxico: " + yytext()
                      + " en línea " + (yyline + 1)
                      + ", columna " + (yycolumn + 1);

      errores.add(error);
  }

  /*
  * Objetivo: Devolver la lista con los errores encontrados
  *   para así crear el reporte de errores.
  * Entrada: No aplica, utiliza la lista declarada en este bloque.
  * Salida: La lista de errores.
  * Restricciones: Ninguna.
  */
  public List<String> getErrores() {
      return errores;
  }

  // Contador de comentarios
  private int cantidadComentarios = 0;

  /*
  * Objetivo: Obtener la cantidad de comentarios reconocidos.
  * Entrada: No aplica.
  * Salida: Cantidad total de comentarios reconocidos.
  * Restricciones: Ninguna.
  */
  public int getCantidadComentarios() {
      return cantidadComentarios;
  }
%}

/* ------ Caracteres de separación ------ */

// Diferentes formatos de salto de línea.
LineaTerminada = \r|\n|\r\n

// Caracteres distintos de un salto de línea.
CaracterEntrada = [^\r\n]

// Espacios que no generan tokens.
EspacioBlanco = {LineaTerminada} | [ \t]

/* ------ Comentarios ------ */

// Agrupa los dos tipos de comentarios.
Comment = {ComentarioLinea} | {ComentarioMultilinea}

// Comentarios de línea, incluido al final del archivo.
ComentarioLinea = \| {CaracterEntrada}* {LineaTerminada}?

// Comentarios multilinea delimitados por ¡ y !.
ComentarioMultilinea = "¡" {ContenidoComentario} "!"

// Permite cualquier carácter excepto el delimitador de cierre.
ContenidoComentario = [^!]*

/* ------ Identificadores y literales ------ */

Identificador = [a-zA-Z_][a-zA-Z0-9_]*
Entero = 0|[1-9][0-9]*
Float = (0|[1-9][0-9]*)\.([0-9]*[1-9]|0)
Cadena = \"[^\"\r\n]*\"
Caracter = \'[^\'\r\n]\'
Bool = "true"|"false"

/* Estado léxico para la recuperación de errores del modo pánico. */
%xstate Panico

%%

/*
* Reglas de reconocimiento de tokens en el estado inicial.
* Se relaciona un patrón léxico con un terminal definido
*   en la clase sym.
*/
<YYINITIAL> {

/* ------ Palabras reservadas ------ */

"glob"       { return symbol(sym.GLOB); }
"loc"        { return symbol(sym.LOC); }
"gift"       { return symbol(sym.GIFT); }
"navidad"    { return symbol(sym.NAVIDAD); }
"coal"       { return symbol(sym.COAL); }

/* ------ Tipos de datos ------ */

"int"        { return symbol(sym.TIPO_ENTERO); }
"float"      { return symbol(sym.TIPO_FLOTANTE); }
"boolean"    { return symbol(sym.TIPO_BOOLEANO); }
"char"       { return symbol(sym.TIPO_CARACTER); }
"string"     { return symbol(sym.TIPO_CADENA); }

/* ------ Estructuras de control ------ */

"if"         { return symbol(sym.IF); }
"elif"       { return symbol(sym.ELIF); }
"else"       { return symbol(sym.ELSE); }
"loop"       { return symbol(sym.LOOP); }
"exit"       { return symbol(sym.EXIT); }
"when"       { return symbol(sym.WHEN); }
"end"        { return symbol(sym.END); }
"switch"     { return symbol(sym.SWITCH); }
"return"     { return symbol(sym.RETURN); }
"break"      { return symbol(sym.BREAK); }

/* ------ Entrada y salida ------ */

"show"       { return symbol(sym.SHOW); }
"get"        { return symbol(sym.GET); }

/* ------ Operadores aritméticos ------ */

"++"         { return symbol(sym.INCREMENTO); }
"--"         { return symbol(sym.DECREMENTO); }
"+"          { return symbol(sym.SUMA); }
"-"          { return symbol(sym.RESTA); }
"*"          { return symbol(sym.MULTIPLICACION); }
"//"         { return symbol(sym.DIVISION_ENTERA); }
"/"          { return symbol(sym.DIVISION); }
"mod"        { return symbol(sym.MODULO); }
"pot"        { return symbol(sym.POTENCIA); }

/* ------ Operadores relacionales ------ */

"<"          { return symbol(sym.MENOR); }
">"          { return symbol(sym.MAYOR); }
"="          { return symbol(sym.IGUAL); }
"<="         { return symbol(sym.MENOR_IGUAL); }
">="         { return symbol(sym.MAYOR_IGUAL); }
"!="         { return symbol(sym.DIFERENTE); }

/* ------ Operadores lógicos ------ */

"λ"          { return symbol(sym.AND); }
"θ"          { return symbol(sym.OR); }
"Σ"          { return symbol(sym.NOT); }

/* ------ Delimitadores ------ */

"¿"          { return symbol(sym.BLOQUE_ABRE); }
"?"          { return symbol(sym.BLOQUE_CIERRA); }
"є"          { return symbol(sym.PARENTESIS_ABRE); }
"э"          { return symbol(sym.PARENTESIS_CIERRA); }
"ʃ"          { return symbol(sym.INDICE_ABRE); }
"ʅ"          { return symbol(sym.INDICE_CIERRA); }
"»"          { return symbol(sym.FIN_SENTENCIA); }
","          { return symbol(sym.COMA); }

/* ------ Asignación ------ */

"Ͱ"          { return symbol(sym.ASIGNACION); }

/* ------ Literales ------ */

{Entero}     { return symbol(sym.LITERAL_ENTERO); }
{Float}      { return symbol(sym.LITERAL_FLOTANTE); }
{Caracter}   { return symbol(sym.LITERAL_CARACTER); }
{Cadena}     { return symbol(sym.LITERAL_CADENA); }
{Bool}       { return symbol(sym.LITERAL_BOOLEANO); }

/* ------ Identificadores ------ */

{Identificador} { return symbol(sym.IDENTIFICADOR); }

/* ------ Comentarios ------ */

{Comment}       { cantidadComentarios++; }

/* ------ Espacios en blanco ------ */

{EspacioBlanco} { /* Ignorar espacios en blanco */ }

}

/* ------ Manejo de errores ------ */

/*
* Detecta caracteres que no coinciden con ninguna regla léxica,
* reporta el error y activa el estado de recuperación.
*/
<YYINITIAL> [^] {
    reportarError();
    yybegin(Panico);
}

/*
* Descarta los caracteres restantes de la línea afectada.
* Al reconocer un salto de línea, restablece el estado
* inicial para continuar el análisis léxico.
*/
<Panico>{
    {CaracterEntrada}+ { /* Ignorar caracteres */ }
    {LineaTerminada}   { yybegin(YYINITIAL); }
}