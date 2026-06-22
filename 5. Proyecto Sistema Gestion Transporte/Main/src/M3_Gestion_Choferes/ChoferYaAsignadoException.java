package M3_Gestion_Choferes;

/**
 * Se lanza cuando se intenta asignar un chofer que ya tiene ruta asignada.
 */
public class ChoferYaAsignadoException extends Exception {

    public ChoferYaAsignadoException(String mensaje) {
        super(mensaje);
    }
}
