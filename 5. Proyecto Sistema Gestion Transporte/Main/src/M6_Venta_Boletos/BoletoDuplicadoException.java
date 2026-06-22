package M6_Venta_Boletos;

/**
 * Se lanza cuando ya existe un boleto para el mismo pasajero y ruta.
 */
public class BoletoDuplicadoException extends Exception {

    public BoletoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
