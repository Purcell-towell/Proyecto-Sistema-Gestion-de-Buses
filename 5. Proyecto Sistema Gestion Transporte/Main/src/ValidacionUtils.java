/**
 * Utilidades de validacion de formato para los datos que ingresa el usuario.
 *
 * Centraliza las reglas en un solo lugar (una unica fuente de verdad) para que
 * tanto la lectura por consola (EntradaUtils) como los constructores del
 * dominio (Persona, Chofer) validen exactamente igual. Asi un objeto nunca
 * puede existir en un estado invalido, sin importar como se haya creado.
 */
public final class ValidacionUtils {

    /** Cedula ecuatoriana: 10 digitos numericos. */
    public static final String PATRON_CEDULA = "\\d{10}";

    /** Celular ecuatoriano: 10 digitos numericos. */
    public static final String PATRON_TELEFONO = "\\d{10}";

    /** Nombre: solo letras (incluye tildes y enie), espacios, punto, apostrofe y guion. Minimo 2. */
    public static final String PATRON_NOMBRE = "[\\p{L} .'\\-]{2,}";

    /** Tipo de licencia: una letra A-G y, opcionalmente, un digito (ej: A1, B, C1). */
    public static final String PATRON_TIPO_LICENCIA = "[A-G][0-9]?";

    /** Numero de licencia: alfanumerico (y guion), minimo 4 caracteres. */
    public static final String PATRON_NUM_LICENCIA = "[A-Za-z0-9\\-]{4,}";

    private ValidacionUtils() {
        // Clase utilitaria: no se instancia.
    }

    public static boolean esCedula(String valor) {
        return valor != null && valor.trim().matches(PATRON_CEDULA);
    }

    public static boolean esNombre(String valor) {
        return valor != null && valor.trim().matches(PATRON_NOMBRE);
    }

    public static boolean esTelefono(String valor) {
        return valor != null && valor.trim().matches(PATRON_TELEFONO);
    }

    public static boolean esTipoLicencia(String valor) {
        return valor != null && valor.trim().toUpperCase().matches(PATRON_TIPO_LICENCIA);
    }

    public static boolean esNumeroLicencia(String valor) {
        return valor != null && valor.trim().matches(PATRON_NUM_LICENCIA);
    }
}
