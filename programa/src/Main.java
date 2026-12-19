/*
 *
 * Archivo: Main.java
 *
 * Objetivo:
 * Ejecutar el analizador lexico sobre un archivo fuente
 * y mostrar los tokens reconocidos y generar los reportes
 * de tokens y errores lexicos encontrados.
 *
 * Entrada:
 * Archivo de texto con el codigo fuente.
 *
 * Salida:
 * Tipo de token, lexema, linea y columna en consola y sus
 * respectivos reportes en archivos de texto.
 *
 * Restricciones:
 * Unicamente realiza analisis lexico.
 * El archivo fuente debe existir y estar en la ruta especificada.
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java_cup.runtime.Symbol;

public class Main {

    /*
     * Objetivo: Iniciar el analisis lexico del archivo fuente y
     *  generar los reportes de tokens y errores lexicos encontrados.
     * Entrada: Archivo de codigo fuente.
     * Salida: Tokens reconocidos en consola y en los reportes.
     * Restricciones: El archivo fuente debe existir.
     */
    public static void main(String[] args) {

        // Definir la ruta del archivo fuente
        Path ruta = Path.of("programa/pruebas/prueba1.txt");

        // Definir las rutas de los reportes
        Path carpetaReportes = Path.of("programa/reportes");
        Path rutaTokens = carpetaReportes.resolve("tokens.txt");
        Path rutaErrores = carpetaReportes.resolve("errores.txt");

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

                // Recorrer los tokens hasta el final del archivo
                while (token.sym != sym.EOF) {

                    // Mostrar la informacion del token reconocido
                    System.out.println(
                        "Tipo: " + sym.terminalNames[token.sym] +
                        " | Lexema: " + token.value +
                        " | Linea: " + (token.left + 1) +
                        " | Columna: " + (token.right + 1)
                    );

                    // Escribir el token en el reporte
                    Reporte.escribirToken(archivoTokens, token);

                    // Obtener el siguiente token
                    token = scanner.next_token();
                }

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

            // Manejar errores de lectura y escritura de archivos
            System.out.println("Error al procesar el archivo: " + e.getMessage());
        }
    }
}