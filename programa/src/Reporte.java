import java.io.PrintWriter;
import java.util.List;
import java_cup.runtime.Symbol;

/*  
 * Archivo: Reporte.java
 *
 * Objetivo:
 * Ayudar con la generación de reportes de tokens y errores léxicos 
 *  encontrados.
 *
 * Entrada:
 * Objetos Symbol con la información de los tokens reconocidos,
 *  una lista de errores léxicos y los objetos PrintWriter
 *  correspondientes a los archivos de salida.
 *
 * Salida:
 * Reporte de tokens en formato tabular con la cantidad total
 *  de tokens y lexemas reconocidos, y reporte de errores léxicos
 *  con la cantidad de errores encontrados.
 *
 * Restricciones:
 * Esta clase depende de la clase Symbol de java_cup.runtime y de la
 * clase sym para poder acceder a la información de los tokens.
 */

public class Reporte {
    
    /*
     * Objetivo: Escribir el encabezado del reporte de tokens.
     * Entrada: Objeto PrintWriter para escribir en el archivo de salida.
     * Salida: Encabezado del reporte de tokens.
     * Restricciones: El objeto PrintWriter debe estar abierto y listo para escribir.
     */
    public static void escribirEncabezado(PrintWriter archivo){
        archivo.printf("%-25s %-25s %-10s %-10s%n",
                "TIPO", "LEXEMA", "LINEA", "COLUMNA");
    }

    /*
     * Objetivo: Escribir la información de un token reconocido en el reporte de tokens.
     * Entrada: Objeto PrintWriter correspondiente al archivo de salida y
     *  objeto Symbol con la información del token.
     * Salida: Se escribe la información del token en el archivo de salida.
     * Restricciones: El objeto PrintWriter debe estar abierto y listo para escribir.
     */
    public static void escribirToken(PrintWriter archivo, Symbol token){
        String tipo = sym.terminalNames[token.sym];

        archivo.printf("%-25s %-25s %-10d %-10d%n",
                    tipo,
                    token.value,
                    token.left + 1,
                    token.right + 1);
    }

    /*
    * Objetivo: Registrar la cantidad total de lexemas y tokens reconocidos.
    * Entrada: Objeto PrintWriter correspondiente al archivo de salida y 
    *  cantidad de tokens y comentarios.
    * Salida: Se escribe la cantidad total de lexemas y tokens en el reporte
    *  de tokens.
    * Restricciones: El objeto PrintWriter debe estar abierto y listo 
    *  para escribir.
    */
    public static void escribirTotal(PrintWriter archivo, int cantidadTokens, int cantidadComentarios) {
        archivo.println("Total de tokens reconocidos: " + cantidadTokens);
        archivo.println("Total de lexemas reconocidos: " + (cantidadTokens + cantidadComentarios));
    }

    /*
     * Objetivo: Escribir los errores léxicos encontrados en el reporte.
     * Entrada: Objeto PrintWriter correspondiente al archivo de salida y
     *  lista de errores léxicos encontrados.
     * Salida: Errores léxicos escritos en el archivo de salida.
     * Restricciones: El objeto PrintWriter debe estar abierto y listo para escribir.
     */
    public static void escribirErrores(PrintWriter archivo, List<String> errores){
        if (errores.isEmpty()) {
            archivo.println("No se encontraron errores lexicos.");
        } else {
            for (String error : errores) {
                archivo.println(error);
            }
            archivo.printf("Se encontraron %d errores lexicos.%n", errores.size());
        }
    }

}
