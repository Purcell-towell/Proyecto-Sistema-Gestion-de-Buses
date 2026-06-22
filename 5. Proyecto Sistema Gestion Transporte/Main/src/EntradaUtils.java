import java.util.Scanner;
import java.util.function.Predicate;

/**
 * Utilidades para lectura robusta de datos desde consola.
 * Evita que el sistema se rompa si el usuario ingresa letras
 * donde se espera un numero, o valores fuera de rango.
 */
public class EntradaUtils {

    private EntradaUtils() {
        // Clase utilitaria: no se instancia.
    }

    /**
     * Lee un entero mostrando el mensaje indicado.
     * Si el usuario ingresa algo no numerico, vuelve a pedirlo
     * sin lanzar excepciones ni cerrar el programa.
     */
    public static int leerEntero(Scanner scanner, String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String linea = scanner.nextLine().trim();

            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingrese un numero entero.");
            }
        }
    }

    /**
     * Lee un entero validando que sea >= minimo.
     */
    public static int leerEntero(Scanner scanner, String mensaje, int minimo) {

        while (true) {

            int valor = leerEntero(scanner, mensaje);

            if (valor >= minimo) {
                return valor;
            }

            System.out.println("El valor debe ser mayor o igual a " + minimo + ".");
        }
    }

    /**
     * Lee un decimal (double) mostrando el mensaje indicado.
     */
    public static double leerDouble(Scanner scanner, String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String linea = scanner.nextLine().trim();

            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingrese un numero valido.");
            }
        }
    }

    /**
     * Lee un decimal validando que sea >= minimo.
     */
    public static double leerDouble(Scanner scanner, String mensaje, double minimo) {

        while (true) {

            double valor = leerDouble(scanner, mensaje);

            if (valor >= minimo) {
                return valor;
            }

            System.out.println("El valor debe ser mayor o igual a " + minimo + ".");
        }
    }

    /**
     * Lee una linea de texto no vacia.
     */
    public static String leerTexto(Scanner scanner, String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String linea = scanner.nextLine().trim();

            if (!linea.isEmpty()) {
                return linea;
            }

            System.out.println("El texto no puede estar vacio.");
        }
    }


    /* ============================================================
       Lectores con validacion de formato: vuelven a preguntar si
       el dato no cumple el patron, sin lanzar ni cerrar el programa.
       ============================================================ */

    public static String leerPatron(Scanner scanner, String mensaje,
                                    Predicate<String> validador,
                                    String mensajeError) {

        while (true) {

            System.out.print(mensaje);

            String linea = scanner.nextLine().trim();

            if (validador.test(linea)) {
                return linea;
            }

            System.out.println(mensajeError);
        }
    }

    public static String leerCedula(Scanner scanner, String mensaje) {
        return leerPatron(scanner, mensaje, ValidacionUtils::esCedula,
                "Cedula invalida. Ingrese 10 digitos numericos.");
    }

    public static String leerNombre(Scanner scanner, String mensaje) {
        return leerPatron(scanner, mensaje, ValidacionUtils::esNombre,
                "Nombre invalido. Solo letras, minimo 2 caracteres.");
    }

    public static String leerTelefono(Scanner scanner, String mensaje) {
        return leerPatron(scanner, mensaje, ValidacionUtils::esTelefono,
                "Telefono invalido. Ingrese 10 digitos numericos.");
    }

    public static String leerTipoLicencia(Scanner scanner, String mensaje) {
        return leerPatron(scanner, mensaje, ValidacionUtils::esTipoLicencia,
                "Tipo invalido. Letra A-G y opcional un digito (ej: A1, B, C1).")
                .toUpperCase();
    }

    public static String leerNumeroLicencia(Scanner scanner, String mensaje) {
        return leerPatron(scanner, mensaje, ValidacionUtils::esNumeroLicencia,
                "Numero de licencia invalido. Alfanumerico, minimo 4 caracteres.");
    }
}
