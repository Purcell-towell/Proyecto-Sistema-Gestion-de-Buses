package M2_Gestion_Buses;

/**
 * Se lanza cuando se intenta vender un boleto y el bus ya esta lleno.
 */
public class CapacidadExcedidaException extends Exception {

    public CapacidadExcedidaException(String mensaje) {
        super(mensaje);
    }
}
