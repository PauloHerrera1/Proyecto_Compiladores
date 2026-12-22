/*
 * Archivo: TokenInfo.java
 *
 * Objetivo:
 * Almacenar la información de los tokens reconocidos
 * por el analizador léxico para generar los reportes.
 *
 * Entrada:
 * Tipo de token, lexema, línea y columna.
 *
 * Salida:
 * Objeto con la información del token reconocido.
 *
 * Restricciones:
 * No realiza validaciones sintácticas ni semánticas.
 */

public class TokenInfo {

    public final int tipo;
    public final String lexema;
    public final int linea;
    public final int columna;

    /*
     * Objetivo: Inicializar la información del token.
     * Entrada: Tipo, lexema, línea y columna.
     * Salida: Objeto TokenInfo inicializado.
     * Restricciones: No realiza validaciones.
     */
    public TokenInfo(int tipo, String lexema, int linea, int columna) {
        this.tipo = tipo;
        this.lexema = lexema;
        this.linea = linea;
        this.columna = columna;
    }
}