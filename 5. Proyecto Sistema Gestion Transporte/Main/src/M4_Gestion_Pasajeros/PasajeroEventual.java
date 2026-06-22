package M4_Gestion_Pasajeros;

/**
 * Pasajero eventual: no aplica descuento.
 */
public class PasajeroEventual extends Pasajero {

    private static final double DESCUENTO = 0.0;

    public PasajeroEventual(String cedula, String nombre, String telefono) {
        super(cedula, nombre, telefono);
    }

    @Override
    public String getTipoPasajero() {
        return "Eventual";
    }

    @Override
    public double getDescuento() {
        return DESCUENTO;
    }
}
