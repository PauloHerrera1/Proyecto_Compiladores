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
 * Reportes de tokens y errores lexicos encontrados en el archivo fuente.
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
     * Objetivo: Iniciar el analisis lexico del archivo fuente y
     *  generar los reportes de tokens y errores lexicos encontrados.
     * Entrada: Archivo de codigo fuente.
     * Salida: Reportes de tokens y errores lexicos.
     * Restricciones: El archivo fuente debe existir.
     */
    public static void main(String[] args) {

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

                // Recorrer los tokens hasta el final del archivo
                while (token.sym != sym.EOF) {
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