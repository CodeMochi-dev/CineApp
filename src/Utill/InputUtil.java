package Utill;

import java.util.InputMismatchException;
import java.util.Scanner;

// Clase utilitaria para manejar entradas por consola
public class InputUtil {

    // Scanner único para todo el programa
    public static final Scanner scanner = new Scanner(System.in);

    // Método para leer un número entero de forma segura
    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer
                return valor;
            } catch (InputMismatchException e) {
                // Si el usuario escribe algo que no es número, se captura el error
                System.out.println("Error: debes ingresar un número entero.");
                scanner.nextLine(); // Limpiar la entrada incorrecta
            }
        }
    }

    // Método para leer texto
    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
}
