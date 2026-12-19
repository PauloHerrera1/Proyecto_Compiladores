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
 * Un archivo de texto con el reporte de tokens y otro archivo con el 
 *  reporte de errores léxicos encontrados.
 *
 * Restricciones:
 * Esta clase depende de la clase Symbol de java_cup.runtime para poder
 *  acceder a los atributos de los tokens generados por el analizador léxico.
 */

public class Reporte {
    
    /*
     * Objetivo: Escribir el encabezado del reporte de tokens.
     * Entrada: Objeto PrintWriter para escribir en el archivo de salida.
     * Salida: Encabezado del reporte de tokens en el archivo de salida.
     * Restricciones: El objeto PrintWriter debe estar abierto y listo para escribir.
     */
    public static void escribirEncabezado(PrintWriter archivo) {
        archivo.printf("%-25s %-25s %-10s %-10s%n",
                "TIPO", "LEXEMA", "LINEA", "COLUMNA");
    }

    /*
     * Objetivo: Escribir la información de un token en el reporte.
     * Entrada: Objeto PrintWriter para escribir en el archivo de salida y
     *  objeto Symbol con la información del token.
     * Salida: Información del token en el archivo de salida.
     * Restricciones: El objeto PrintWriter debe estar abierto y listo para escribir.
     */
    public static void escribirToken(PrintWriter archivo, Symbol token) {
        String tipo = sym.terminalNames[token.sym];

        archivo.printf("%-25s %-25s %-10d %-10d%n",
                    tipo,
                    token.value,
                    token.left + 1,
                    token.right + 1);
    }

    /*
     * Objetivo: Escribir los errores léxicos encontrados en el reporte.
     * Entrada: Objeto PrintWriter para escribir en el archivo de salida y
     *  lista de errores léxicos encontrados.
     * Salida: Errores léxicos en el archivo de salida.
     * Restricciones: El objeto PrintWriter debe estar abierto y listo para escribir.
     */
    public static void escribirErrores(PrintWriter archivo, List<String> errores) {
        if (errores.isEmpty()) {
            archivo.println("No se encontraron errores lexicos.");
        } else {
            for (String error : errores) {
                archivo.println(error);
            }
        }
    }

}
