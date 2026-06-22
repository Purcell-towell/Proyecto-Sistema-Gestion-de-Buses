package M4_Gestion_Pasajeros;

/**
 * Se lanza cuando se opera con un pasajero que no esta registrado.
 */
public class PasajeroNoRegistradoException extends Exception {

    public PasajeroNoRegistradoException(String mensaje) {
        super(mensaje);
    }
}
