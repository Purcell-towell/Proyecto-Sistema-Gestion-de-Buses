package M2_Gestion_Buses;

/**
 * Se lanza cuando se intenta operar sobre una ruta que no tiene bus asignado.
 */
public class RutaSinBusException extends Exception {

    public RutaSinBusException(String mensaje) {
        super(mensaje);
    }
}
