package M2_Gestion_Buses;

import M1_Gestion_Rutas.Ruta;

import java.util.ArrayList;
import java.util.List;

public class GestorBuses {

    private List<Bus> buses;

    public GestorBuses() {
        buses = new ArrayList<>();
    }

    public boolean registrarBus(Bus bus) {

        if (bus == null) {
            return false;
        }
        if (existeBus(bus.getPlaca())) {
            return false;
        }

        buses.add(bus);
        return true;
    }

    public Bus buscarBus(String placa) {

        if (placa == null) {
            return null;
        }

        for (Bus bus : buses) {

            if (bus.getPlaca().equalsIgnoreCase(placa)) {
                return bus;
            }
        }

        return null;
    }

    public List<Bus> listarBuses() {
        return buses;
    }

    public boolean existeBus(String placa) {
        return buscarBus(placa) != null;
    }

    public List<Bus> obtenerBusesDisponibles() {

        List<Bus> disponibles = new ArrayList<>();

        for (Bus bus : buses) {
            if (!bus.estaLleno()) {
                disponibles.add(bus);
            }
        }

        return disponibles;
    }

    /**
     * Devuelve los buses que NO estan asignados a ninguna ruta activa.
     */
    public List<Bus> obtenerBusesNoAsignados(List<Ruta> todasLasRutas) {

        List<Bus> disponibles = new ArrayList<>();

        for (Bus bus : buses) {

            boolean asignado = false;

            for (Ruta ruta : todasLasRutas) {

                if (ruta.getBusAsignado() != null
                        && ruta.getBusAsignado().equals(bus)) {
                    asignado = true;
                    break;
                }
            }

            if (!asignado) {
                disponibles.add(bus);
            }
        }

        return disponibles;
    }

    public void cargarDatosIniciales() {

        Bus bus1 = new Bus("GZA-1234", 40);
        Bus bus2 = new Bus("MBX-5678", 30);

        registrarBus(bus1);
        registrarBus(bus2);
    }
}