package M4_Gestion_Pasajeros;

import M0_Base.Persona;

/**
 * Clase abstracta Pasajero. Se aplica polimorfismo mediante las
 * subclases PasajeroFrecuente y PasajeroEventual, que manejan
 * descuentos diferentes al calcular el precio final del boleto.
 */

public abstract class Pasajero extends Persona {

    public Pasajero(String cedula, String nombre, String telefono) {
        super(cedula, nombre, telefono);
    }

    /**
     * Cada subclase indica su tipo ("Frecuente" / "Eventual").
     */

    public abstract String getTipoPasajero();

    /**
     * Porcentaje de descuento que aplica este tipo de pasajero (0 a 100).
     */

    public abstract double getDescuento();


    @Override
    public String obtenerInformacion() {
        return "Cedula: " + getCedula()
                + "\nNombre: " + getNombre()
                + "\nTelefono: " + getTelefono()
                + "\nTipo: " + getTipoPasajero()
                + "\nDescuento: " + getDescuento() + "%";
    }
}

