/*
 *
 * Archivo: Main.java
 *
 * Objetivo:
 * Coordinar la generación del analizador léxico, el procesamiento
 * de un archivo fuente y la generación de los reportes de tokens
 * y errores léxicos encontrados.
 *
 * Entrada:
 * Archivo de codigo fuente.
 *
 * Salida:
 * Archivos Java generados mediante JFlex y Java CUP,
 * reporte de tokens y errores léxicos.
 *
 * Restricciones:
 * Unicamente realiza analisis lexico.
 * El archivo fuente debe existir y estar en la carpeta pruebas.
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java_cup.runtime.Symbol;

public class Main {
    /*
    * Objetivo: Procesar el archivo fuente seleccionado por el usuario
    *   y generar los reportes correspondientes al análisis léxico.
    * Entrada: Nombre del archivo fuente ingresado por el usuario.
    * Salida: Reporte de tokens y reporte de errores léxicos.
    * Restricciones: El archivo fuente debe existir en la carpeta
    *   pruebas y el analizador léxico debe estar compilado.
    */
    public static void analizador() {
        // Solicitar el nombre del archivo fuente
        java.util.Scanner entrada = new java.util.Scanner(System.in);
        System.out.print("Ingrese el nombre del archivo fuente: ");
        String nombreArchivo = entrada.nextLine();

        // Definir la ruta del archivo fuente
        Path ruta = Path.of("programa/pruebas").resolve(nombreArchivo);

        // Verificar que el archivo exista
        if (!Files.isRegularFile(ruta)) {
            System.err.println("No se encontro el archivo fuente.");
            return;
        }

        // Obtener el nombre del archivo sin su extension
        int posicionExtension = nombreArchivo.lastIndexOf('.');
        String nombreBase = nombreArchivo;
        if (posicionExtension > 0) {
            nombreBase = nombreArchivo.substring(0, posicionExtension);
        }

        // Definir las rutas de los reportes
        Path carpetaReportes = Path.of("programa/reportes");
        Path rutaTokens = carpetaReportes.resolve(nombreBase + "_tokens.txt");
        Path rutaErrores = carpetaReportes.resolve(nombreBase + "_errores.txt");

        // Procesar el archivo fuente y generar los reportes
        try {
            // Crear la carpeta de reportes si no existe
            Files.createDirectories(carpetaReportes);

            // Abrir el archivo fuente y los archivos de salida
            try (
                BufferedReader archivo = Files.newBufferedReader(ruta);
                PrintWriter archivoTokens = new PrintWriter(Files.newBufferedWriter(rutaTokens));
                PrintWriter archivoErrores = new PrintWriter(Files.newBufferedWriter(rutaErrores))
            ) {
                // Crear una instancia del analizador lexico
                Scanner scanner = new Scanner(archivo);

                // Escribir el encabezado del reporte
                Reporte.escribirEncabezado(archivoTokens);

                // Obtener el primer token
                Symbol token = scanner.next_token();

                // Contador de tokens reconocidos
                int cantidadTokens = 0;

                // Recorrer los tokens hasta el final del archivo
                while (token.sym != sym.EOF) {
                    // Escribir el token en el reporte
                    Reporte.escribirToken(archivoTokens, token);

                    // Incrementar la cantidad de tokens reconocidos
                    cantidadTokens++;

                    // Obtener el siguiente token
                    token = scanner.next_token();
                }
                // Escribir el resumen de tokens y lexemas reconocidos
                Reporte.escribirTotal(archivoTokens, cantidadTokens, scanner.getCantidadComentarios());

                // Escribir los errores encontrados
                Reporte.escribirErrores(archivoErrores, scanner.getErrores());

                // Verificar que los reportes se escribieron correctamente
                if (archivoTokens.checkError() || archivoErrores.checkError()) {
                    throw new IOException("Error al escribir los reportes.");
                }
                System.out.println("Analisis lexico finalizado.");
                System.out.println("Reportes generados con exito.");
            }
        } catch (IOException e) {
            // Por si hay rrores de lectura y escritura de archivos
            System.out.println("Error al procesar el archivo: " + e.getMessage());
        }
    }

    /* Objetivo: Ejecutar un comando del sistema.
     * Entrada: Cadenasque representan el comando.
     * Salida: Resultados y mensajes del proceso en la terminal.
     * Restricciones: Los argumentos deben ser válidos y el comando debe existir.
     */
    public static void ejecutarComando(String... comando){
        ProcessBuilder proceso = new ProcessBuilder(comando);
        try {
            proceso.inheritIO().start().waitFor();
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al ejecutar el comando: " + e.getMessage());
        }
    }

     /* Objetivo: Generar el parser y sym a partir del archivo Parser.cup.
      * Entrada: Archivo de gramática Parser.cup.
      * Salida: Archivos parser.java y sym.java en la carpeta src.
      * Restricciones: El archivo de gramática debe existir y ser válido.
      */
    public static void generarParser(){
        ejecutarComando("java", "-cp", "programa/lib/*",
                        "java_cup.Main",
                        "-destdir", "programa/src",
                        "programa/src/Parser.cup");
    }

    /* Objetivo: Generar el scanner a partir del archivo de especificación Lexer.flex.
     * Entrada: Archivo de especificación Lexer.flex.
     * Salida: Archivo Scanner.java en la carpeta src.
     * Restricciones: El archivo de especificación debe existir y ser válido.
     */
    public static void generarScanner(){
        ejecutarComando("java", "-cp", "programa/lib/*",
                        "jflex.Main",
                        "-d", "programa/src",
                        "programa/src/Lexer.flex");
    }

    /* Objetivo: Eliminar los archivos fuente generados previamente
     *   mediante JFlex y Java CUP.
     * Entrada: Rutas predefinidas de los archivos generados.
     * Salida: Eliminación de los archivos generados anteriormente.
     * Restricciones: Solo se eliminan los archivos ubicados
     *   en las rutas especificadas.
     */
    public static void limpiarArchivos(){
        try {
            Files.deleteIfExists(Path.of("programa/src/Scanner.java"));
            Files.deleteIfExists(Path.of("programa/src/parser.java"));
            Files.deleteIfExists(Path.of("programa/src/sym.java"));
            Files.deleteIfExists(Path.of("programa/src/Scanner.java~"));
        } catch (IOException e) {
            System.err.println("Error al limpiar archivos: " + e.getMessage());
        }
    }

    /*
    * Objetivo: Coordinar la limpieza, generación, compilación
    *   y ejecución del analizador léxico.
    * Entrada: Argumentos de ejecución del programa.
    * Salida: Archivos generados mediante JFlex y Java CUP,
    *   reportes de tokens y errores léxicos.
    * Restricciones: Las especificaciones léxicas deben ser válidas
    *   y el ambiente de desarrollo debe estar configurado.
    */
    public static void main(String[] args) {
        /*
        limpiarArchivos();
        generarParser();
        generarScanner();
        */
        analizador();
    }
}