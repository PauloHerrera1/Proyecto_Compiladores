/*
 *
 * Archivo: Main.java
 *
 * Objetivo:
 * Ejecutar el analizador lexico sobre un archivo fuente
 * y mostrar los tokens reconocidos.
 *
 * Entrada:
 * Archivo de texto con el codigo fuente.
 *
 * Salida:
 * Tipo de token, lexema, linea y columna en consola.
 *
 * Restricciones:
 * Unicamente realiza analisis lexico.
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java_cup.runtime.Symbol;

public class Main {

    /*
     * Objetivo: Iniciar el analisis lexico del archivo fuente.
     * Entrada: Archivo de codigo fuente.
     * Salida: Tokens reconocidos en consola.
     * Restricciones: El archivo fuente debe existir.
     */
    public static void main(String[] args) {

        // Definir la ruta del archivo fuente
        Path ruta = Path.of("programa/pruebas/prueba1.txt");

        // Abrir el archivo fuente
        try (BufferedReader archivo = Files.newBufferedReader(ruta)) {

            // Crear una instancia del analizador lexico
            Scanner scanner = new Scanner(archivo);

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

                // Obtener el siguiente token
                token = scanner.next_token();
            }

            System.out.println("Analisis lexico finalizado.");

        } catch (IOException e) {

            // Manejar errores al abrir o leer el archivo fuente
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}