package M5_Gestion_Viajes;

import M1_Gestion_Rutas.GestorRutas;
import M2_Gestion_Buses.GestorBuses;
import M3_Gestion_Choferes.GestorChoferes;
import M4_Gestion_Pasajeros.GestorPasajeros;
import M6_Venta_Boletos.GestorBoletos;
import M7_Consultas_Reportes.GestorInicializacion;
import M7_Consultas_Reportes.GestorReportes;

/**
 * Clase centralizadora de la cooperativa. Concentra todos los gestores
 * y expone los datos de prueba iniciales. Es equivalente a una fachada
 * simple (la consigna no permite patrones formales).
 */
public class Cooperativa {

    private GestorRutas gestorRutas;
    private GestorBuses gestorBuses;
    private GestorChoferes gestorChoferes;
    private GestorPasajeros gestorPasajeros;
    private GestorBoletos gestorBoletos;
    private GestorAsignaciones gestorAsignaciones;
    private GestorReportes gestorReportes;
    private GestorInicializacion gestorInicializacion;

    public Cooperativa() {

        gestorRutas = new GestorRutas();
        gestorBuses = new GestorBuses();
        gestorChoferes = new GestorChoferes();
        gestorPasajeros = new GestorPasajeros();

        gestorBoletos = new GestorBoletos(gestorPasajeros, gestorRutas);
        gestorAsignaciones = new GestorAsignaciones(
                gestorRutas, gestorBuses, gestorChoferes);
        gestorReportes = new GestorReportes(
                gestorRutas, gestorBuses, gestorChoferes,
                gestorPasajeros, gestorBoletos);
        gestorInicializacion = new GestorInicializacion(
                gestorRutas, gestorBuses, gestorChoferes,
                gestorPasajeros, gestorBoletos, gestorAsignaciones);
    }

    public void cargarDatosIniciales() {
        gestorInicializacion.cargarDatosIniciales();
    }

    public GestorRutas getGestorRutas() {
        return gestorRutas;
    }

    public GestorBuses getGestorBuses() {
        return gestorBuses;
    }

    public GestorChoferes getGestorChoferes() {
        return gestorChoferes;
    }

    public GestorPasajeros getGestorPasajeros() {
        return gestorPasajeros;
    }

    public GestorBoletos getGestorBoletos() {
        return gestorBoletos;
    }

    public GestorAsignaciones getGestorAsignaciones() {
        return gestorAsignaciones;
    }

    public GestorReportes getGestorReportes() {
        return gestorReportes;
    }
}
