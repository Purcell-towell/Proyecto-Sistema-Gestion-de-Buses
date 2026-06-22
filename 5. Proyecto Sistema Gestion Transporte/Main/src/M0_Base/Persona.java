package M0_Base;
import java.util.Objects;

/**
 * Clase abstracta base para Chofer y Pasajero.
 * Aplica el principio de herencia pedido en la consigna.
 */
public abstract class Persona {

    private String cedula;
    private String nombre;
    private String telefono;

    public Persona(String cedula, String nombre, String telefono) {

        if (cedula == null || cedula.isBlank()) {
            throw new IllegalArgumentException("La cedula no puede estar vacia.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }

        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Cada subclase muestra su informacion detallada.
     */
    public abstract String obtenerInformacion();


    @Override
    public String toString() {
        return nombre + " - " + cedula;
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Persona)) {
            return false;
        }

        Persona persona = (Persona) obj;

        return Objects.equals(cedula, persona.cedula);
    }


    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }
}