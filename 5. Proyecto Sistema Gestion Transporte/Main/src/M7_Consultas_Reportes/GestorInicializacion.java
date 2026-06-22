package M7_Consultas_Reportes;

import M1_Gestion_Rutas.GestorRutas;
import M1_Gestion_Rutas.RutaNoEncontradaException;
import M2_Gestion_Buses.GestorBuses;
import M3_Gestion_Choferes.ChoferYaAsignadoException;
import M3_Gestion_Choferes.GestorChoferes;
import M4_Gestion_Pasajeros.GestorPasajeros;
import M5_Gestion_Viajes.GestorAsignaciones;
import M6_Venta_Boletos.GestorBoletos;

public class GestorInicializacion {

    private GestorRutas gestorRutas;
    private GestorBuses gestorBuses;
    private GestorChoferes gestorChoferes;
    private GestorPasajeros gestorPasajeros;
    private GestorBoletos gestorBoletos;
    private GestorAsignaciones gestorAsignaciones;

    public GestorInicializacion(GestorRutas gestorRutas,
                                GestorBuses gestorBuses,
                                GestorChoferes gestorChoferes,
                                GestorPasajeros gestorPasajeros,
                                GestorBoletos gestorBoletos,
                                GestorAsignaciones gestorAsignaciones) {

        this.gestorRutas = gestorRutas;
        this.gestorBuses = gestorBuses;
        this.gestorChoferes = gestorChoferes;
        this.gestorPasajeros = gestorPasajeros;
        this.gestorBoletos = gestorBoletos;
        this.gestorAsignaciones = gestorAsignaciones;
    }

    public void cargarDatosIniciales() {
        cargarRutasIniciales();
        cargarBusesIniciales();
        cargarChoferesIniciales();
        cargarPasajerosIniciales();
        cargarAsignacionesIniciales();   // <-- este paso faltaba
        cargarBoletosIniciales();
    }

    public void cargarRutasIniciales() {
        gestorRutas.cargarDatosIniciales();
    }

    public void cargarBusesIniciales() {
        gestorBuses.cargarDatosIniciales();
    }

    public void cargarChoferesIniciales() {
        gestorChoferes.cargarDatosIniciales();
    }

    public void cargarPasajerosIniciales() {
        gestorPasajeros.cargarDatosIniciales();
    }

    public void cargarAsignacionesIniciales() {

        try {
            gestorAsignaciones.asignarRecursos("R001", "GZA-1234", "0923456789");
            gestorAsignaciones.asignarRecursos("R002", "MBX-5678", "0934567890");
        } catch (RutaNoEncontradaException | ChoferYaAsignadoException e) {
            System.out.println("Aviso: no se pudieron asignar los recursos iniciales: "
                    + e.getMessage());
        }
    }

    public void cargarBoletosIniciales() {
        gestorBoletos.cargarDatosIniciales();
    }
}
