package M5_Gestion_Viajes;

import M1_Gestion_Rutas.GestorRutas;
import M1_Gestion_Rutas.Ruta;
import M1_Gestion_Rutas.RutaNoEncontradaException;
import M2_Gestion_Buses.Bus;
import M2_Gestion_Buses.GestorBuses;
import M3_Gestion_Choferes.Chofer;
import M3_Gestion_Choferes.ChoferYaAsignadoException;
import M3_Gestion_Choferes.GestorChoferes;

import java.util.List;

/**
 * Gestiona la asignacion de buses y choferes a rutas, validando
 * las reglas de negocio:
 *  - Un bus solo puede estar asignado a una ruta activa a la vez.
 *  - Un chofer solo puede estar asignado a una unica ruta durante un turno.
 */
public class GestorAsignaciones {

    private GestorRutas gestorRutas;
    private GestorBuses gestorBuses;
    private GestorChoferes gestorChoferes;

    public GestorAsignaciones(GestorRutas gestorRutas,
                              GestorBuses gestorBuses,
                              GestorChoferes gestorChoferes) {

        this.gestorRutas = gestorRutas;
        this.gestorBuses = gestorBuses;
        this.gestorChoferes = gestorChoferes;
    }


    /**
     * Asigna un bus a una ruta. Valida que el bus no este ya en otra ruta.
     */
    public void asignarBusARuta(String codigoRuta, String placaBus)
            throws RutaNoEncontradaException {

        Ruta ruta = gestorRutas.buscarRuta(codigoRuta);
        if (ruta == null) {
            throw new RutaNoEncontradaException(
                    "Ruta no encontrada: " + codigoRuta);
        }

        Bus bus = gestorBuses.buscarBus(placaBus);
        if (bus == null) {
            throw new IllegalArgumentException("Bus no encontrado: " + placaBus);
        }

        if (busYaAsignado(bus, codigoRuta)) {
            throw new IllegalStateException(
                    "El bus " + placaBus + " ya esta asignado a otra ruta.");
        }

        ruta.asignarBus(bus);
    }


    /**
     * Asigna un chofer a una ruta. Valida que el chofer no este ya en otra ruta.
     */
    public void asignarChoferARuta(String codigoRuta, String cedulaChofer)
            throws RutaNoEncontradaException, ChoferYaAsignadoException {

        Ruta ruta = gestorRutas.buscarRuta(codigoRuta);
        if (ruta == null) {
            throw new RutaNoEncontradaException(
                    "Ruta no encontrada: " + codigoRuta);
        }

        Chofer chofer = gestorChoferes.buscarChofer(cedulaChofer);
        if (chofer == null) {
            throw new IllegalArgumentException(
                    "Chofer no encontrado: " + cedulaChofer);
        }

        if (choferYaAsignado(chofer, codigoRuta)) {
            throw new ChoferYaAsignadoException(
                    "El chofer con cedula " + cedulaChofer
                            + " ya tiene una ruta asignada.");
        }

        ruta.asignarChofer(chofer);
    }


    /**
     * Asigna ambos recursos (bus y chofer) a una ruta.
     */
    public void asignarRecursos(String codigoRuta,
                                String placaBus,
                                String cedulaChofer)
            throws RutaNoEncontradaException, ChoferYaAsignadoException {

        asignarBusARuta(codigoRuta, placaBus);
        asignarChoferARuta(codigoRuta, cedulaChofer);
    }


    public String obtenerAsignacionRuta(String codigoRuta) {

        Ruta ruta = gestorRutas.buscarRuta(codigoRuta);

        if (ruta == null) {
            return "Ruta no encontrada.";
        }

        return ruta.obtenerDetalle();
    }


    public boolean quitarBusDeRuta(String codigoRuta) {

        Ruta ruta = gestorRutas.buscarRuta(codigoRuta);

        if (ruta == null) {
            return false;
        }

        ruta.asignarBus(null);
        return true;
    }


    public boolean quitarChoferDeRuta(String codigoRuta) {

        Ruta ruta = gestorRutas.buscarRuta(codigoRuta);

        if (ruta == null) {
            return false;
        }

        ruta.asignarChofer(null);
        return true;
    }


    private boolean busYaAsignado(Bus bus, String codigoRuta) {

        List<Ruta> todas = gestorRutas.listarRutas();

        for (Ruta r : todas) {

            if (r.getCodigo().equalsIgnoreCase(codigoRuta)) {
                continue;
            }

            if (r.getBusAsignado() != null && r.getBusAsignado().equals(bus)) {
                return true;
            }
        }

        return false;
    }


    private boolean choferYaAsignado(Chofer chofer, String codigoRuta) {

        List<Ruta> todas = gestorRutas.listarRutas();

        for (Ruta r : todas) {

            if (r.getCodigo().equalsIgnoreCase(codigoRuta)) {
                continue;
            }

            if (r.getChoferAsignado() != null && r.getChoferAsignado().equals(chofer)) {
                return true;
            }
        }

        return false;
    }
}
