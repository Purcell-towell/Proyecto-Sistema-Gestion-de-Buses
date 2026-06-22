package M3_Gestion_Choferes;

import M0_Base.Persona;

import java.util.Objects;

/**
 * Hereda de Persona. Representa un chofer de la cooperativa.
 *
 * Formato de salida pedido en la consigna:
 *   Carlos Vera (licencia A1, 10 anos de experiencia).
 */
public class Chofer extends Persona {

    private String numeroLicencia;
    private String tipoLicencia;
    private int aniosExperiencia;

    public Chofer(String cedula,
                  String nombre,
                  String telefono,
                  String numeroLicencia,
                  String tipoLicencia,
                  int aniosExperiencia) {

        super(cedula, nombre, telefono);

        if (numeroLicencia == null || numeroLicencia.isBlank()) {
            throw new IllegalArgumentException("El numero de licencia no puede estar vacio.");
        }
        if (tipoLicencia == null || tipoLicencia.isBlank()) {
            throw new IllegalArgumentException("El tipo de licencia no puede estar vacio.");
        }
        if (aniosExperiencia < 0) {
            throw new IllegalArgumentException("Los anos de experiencia no pueden ser negativos.");
        }

        this.numeroLicencia = numeroLicencia;
        this.tipoLicencia = tipoLicencia;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getNumeroLicencia() {
        return numeroLicencia;
    }

    public String getTipoLicencia() {
        return tipoLicencia;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }


    @Override
    public String obtenerInformacion() {
        return getNombre() + " (licencia " + tipoLicencia + ", "
                + aniosExperiencia + " anos de experiencia).";
    }


    @Override
    public String toString() {
        return obtenerInformacion();
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Chofer)) {
            return false;
        }

        Chofer chofer = (Chofer) obj;

        return Objects.equals(getCedula(), chofer.getCedula());
    }


    @Override
    public int hashCode() {
        return Objects.hash(getCedula());
    }
}
