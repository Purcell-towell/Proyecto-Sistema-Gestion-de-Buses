package M4_Gestion_Pasajeros;

/**
 * Pasajero frecuente: aplica 10% de descuento en el precio del boleto.
 */
public class PasajeroFrecuente extends Pasajero {

    private static final double DESCUENTO = 10.0;

    public PasajeroFrecuente(String cedula, String nombre, String telefono) {
        super(cedula, nombre, telefono);
    }

    @Override
    public String getTipoPasajero() {
        return "Frecuente";
    }

    @Override
    public double getDescuento() {
        return DESCUENTO;
    }
}
