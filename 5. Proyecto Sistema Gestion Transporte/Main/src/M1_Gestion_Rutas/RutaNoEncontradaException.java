package M1_Gestion_Rutas;

/**
 * Se lanza cuando se busca una ruta que no existe en el sistema.
 */
public class RutaNoEncontradaException extends Exception {

    public RutaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
