package M4_Gestion_Pasajeros;

import java.util.ArrayList;
import java.util.List;

public class GestorPasajeros {

    private List<Pasajero> pasajeros;

    public GestorPasajeros() {
        pasajeros = new ArrayList<>();
    }

    public boolean registrarPasajero(Pasajero pasajero) {

        if (pasajero == null) {
            return false;
        }
        if (existePasajero(pasajero.getCedula())) {
            return false;
        }

        pasajeros.add(pasajero);
        return true;
    }

    public Pasajero buscarPasajero(String cedula) {

        if (cedula == null) {
            return null;
        }

        for (Pasajero pasajero : pasajeros) {

            if (pasajero.getCedula().equalsIgnoreCase(cedula)) {
                return pasajero;
            }
        }

        return null;
    }

    public List<Pasajero> listarPasajeros() {
        return new ArrayList<>(pasajeros);
    }

    public boolean existePasajero(String cedula) {
        return buscarPasajero(cedula) != null;
    }

    public void cargarDatosIniciales() {

        PasajeroFrecuente ana = new PasajeroFrecuente(
                "0911111111", "Ana Lopez", "0981111111");

        PasajeroEventual mario = new PasajeroEventual(
                "0922222222", "Mario Garcia", "0982222222");

        registrarPasajero(ana);
        registrarPasajero(mario);
    }
}
