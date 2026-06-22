import java.util.Scanner;

/**
 * Utilidades para mejorar la presentacion de la aplicacion en consola.
 * Centraliza titulos, separadores, mensajes y pausas para que el sistema
 * se vea consistente y ordenado en todos los menus.
 */
public class ConsolaUtils {

    private static final int ANCHO = 60;

    private ConsolaUtils() {
        // Clase utilitaria: no se instancia.
    }


    /**
     * Imprime un titulo con borde doble.
     *   ============================================================
     *       SISTEMA DE GESTION DE TRANSPORTE
     *   ============================================================
     */
    public static void imprimirTituloPrincipal(String titulo) {

        lineaDoble();
        centrar(titulo);
        lineaDoble();
        System.out.println();
    }


    /**
     * Imprime un titulo de submenu con borde simple.
     *   --------------------------------------------------------
     *       ADMINISTRACION DE RUTAS
     *   --------------------------------------------------------
     */
    public static void imprimirTituloSubmenu(String titulo) {

        lineaSimple();
        centrar(titulo);
        lineaSimple();
        System.out.println();
    }


    /**
     * Imprime una linea separadora doble.
     */
    public static void lineaDoble() {
        for (int i = 0; i < ANCHO; i++) {
            System.out.print("=");
        }
        System.out.println();
    }


    /**
     * Imprime una linea separadora simple.
     */
    public static void lineaSimple() {
        for (int i = 0; i < ANCHO; i++) {
            System.out.print("-");
        }
        System.out.println();
    }


    /**
     * Centra un texto dentro del ancho de consola.
     */
    public static void centrar(String texto) {

        int espacios = (ANCHO - texto.length()) / 2;

        if (espacios < 0) {
            espacios = 0;
        }

        for (int i = 0; i < espacios; i++) {
            System.out.print(" ");
        }

        System.out.println(texto);
    }


    /**
     * Imprime un mensaje de exito.
     */
    public static void exito(String mensaje) {
        System.out.println();
        System.out.println("[OK] " + mensaje);
    }


    /**
     * Imprime un mensaje de error.
     */
    public static void error(String mensaje) {
        System.out.println();
        System.out.println("[ERROR] " + mensaje);
    }


    /**
     * Imprime un mensaje informativo.
     */
    public static void info(String mensaje) {
        System.out.println();
        System.out.println("[INFO] " + mensaje);
    }


    /**
     * Pausa la ejecucion hasta que el usuario presione ENTER.
     * Sirve para que los reportes no se vuelquen de golpe.
     */
    public static void pausar(Scanner scanner) {

        System.out.println();
        System.out.print("Presione ENTER para continuar...");
        scanner.nextLine();
    }


    /**
     * Pide confirmacion al usuario. Devuelve true si responde "s".
     */
    public static boolean confirmar(Scanner scanner, String pregunta) {

        System.out.print(pregunta + " (s/n): ");

        String respuesta = scanner.nextLine().trim().toLowerCase();

        return respuesta.equals("s") || respuesta.equals("si");
    }


    /**
     * Imprime una linea en blanco.
     */
    public static void lineaEnBlanco() {
        System.out.println();
    }
}
