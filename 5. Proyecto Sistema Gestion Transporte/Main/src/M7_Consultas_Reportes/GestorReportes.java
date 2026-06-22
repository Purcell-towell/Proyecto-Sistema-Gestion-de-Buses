package M7_Consultas_Reportes;

import M1_Gestion_Rutas.GestorRutas;
import M1_Gestion_Rutas.Ruta;
import M2_Gestion_Buses.Bus;
import M2_Gestion_Buses.GestorBuses;
import M3_Gestion_Choferes.GestorChoferes;
import M4_Gestion_Pasajeros.GestorPasajeros;
import M4_Gestion_Pasajeros.Pasajero;
import M6_Venta_Boletos.Boleto;
import M6_Venta_Boletos.GestorBoletos;

import java.time.LocalDate;
import java.util.*;

/**
 * Implementa los 5 reportes requeridos por la consigna:
 *  1. Total de boletos vendidos por ruta.
 *  2. Ingresos totales por dia.
 *  3. Rutas mas usadas.
 *  4. Choferes y buses asignados a cada ruta.
 *  5. Capacidad y ocupacion actual de cada bus.
 */
public class GestorReportes {

    private GestorRutas gestorRutas;
    private GestorBuses gestorBuses;
    private GestorChoferes gestorChoferes;
    private GestorPasajeros gestorPasajeros;
    private GestorBoletos gestorBoletos;

    public GestorReportes(GestorRutas gestorRutas,
                          GestorBuses gestorBuses,
                          GestorChoferes gestorChoferes,
                          GestorPasajeros gestorPasajeros,
                          GestorBoletos gestorBoletos) {

        this.gestorRutas = gestorRutas;
        this.gestorBuses = gestorBuses;
        this.gestorChoferes = gestorChoferes;
        this.gestorPasajeros = gestorPasajeros;
        this.gestorBoletos = gestorBoletos;
    }


    /**
     * Reporte 1: Total de boletos vendidos por ruta.
     */
    public String reporteBoletosPorRuta() {

        StringBuilder sb = new StringBuilder();
        sb.append("============================================================\n");
        sb.append("  REPORTE: TOTAL DE BOLETOS VENDIDOS POR RUTA\n");
        sb.append("============================================================\n\n");

        List<Ruta> rutas = gestorRutas.listarRutas();

        if (rutas.isEmpty()) {
            sb.append("No hay rutas registradas.\n");
            return sb.toString();
        }

        for (Ruta ruta : rutas) {

            List<Boleto> boletosRuta = gestorBoletos.listarBoletosPorRuta(ruta.getCodigo());

            sb.append(String.format("  Ruta %-6s (%s -> %s): %d boleto(s)%n",
                    ruta.getCodigo(),
                    ruta.getOrigen(),
                    ruta.getDestino(),
                    boletosRuta.size()));
        }

        return sb.toString();
    }


    /**
     * Reporte 2: Ingresos totales por dia (y total general).
     */
    public String reporteIngresosPorDia() {

        StringBuilder sb = new StringBuilder();
        sb.append("============================================================\n");
        sb.append("  REPORTE: INGRESOS TOTALES POR DIA\n");
        sb.append("============================================================\n\n");

        List<Boleto> boletos = gestorBoletos.listarBoletos();

        if (boletos.isEmpty()) {
            sb.append("No hay boletos vendidos.\n");
            return sb.toString();
        }

        Map<LocalDate, Double> ingresosPorDia = new TreeMap<>();

        for (Boleto boleto : boletos) {

            LocalDate fecha = boleto.getFechaCompra();
            double precioFinal = boleto.calcularPrecioFinal();

            ingresosPorDia.merge(fecha, precioFinal, Double::sum);
        }

        double totalGeneral = 0;

        for (Map.Entry<LocalDate, Double> entry : ingresosPorDia.entrySet()) {

            sb.append(String.format("  %s: $%.2f%n", entry.getKey(), entry.getValue()));
            totalGeneral += entry.getValue();
        }

        sb.append(String.format("%n  TOTAL GENERAL: $%.2f%n", totalGeneral));

        return sb.toString();
    }


    /**
     * Reporte 4: Choferes y buses asignados a cada ruta.
     */
    /**
     * Listado de cada ruta con su detalle (bus y chofer asignados) y, ademas,
     * los pasajeros asociados (los que compraron boleto para esa ruta).
     */
    public String reporteRutasConPasajeros() {

        List<Ruta> rutas = gestorRutas.listarRutas();

        if (rutas.isEmpty()) {
            return "No hay rutas registradas.\n";
        }

        StringBuilder sb = new StringBuilder();

        for (Ruta ruta : rutas) {

            sb.append("  ------------------------------------------------------------\n");
            sb.append("  ").append(ruta.obtenerDetalle().replace("\n", "\n  ")).append("\n");

            List<Pasajero> pasajeros = gestorBoletos.obtenerPasajerosDeRuta(ruta.getCodigo());

            sb.append("  Pasajeros asociados (").append(pasajeros.size()).append("):");

            if (pasajeros.isEmpty()) {
                sb.append("\n    (ninguno)");
            } else {
                for (Pasajero pasajero : pasajeros) {
                    sb.append("\n    - ")
                            .append(pasajero.getNombre())
                            .append(" (").append(pasajero.getTipoPasajero()).append(")")
                            .append(" - CI: ").append(pasajero.getCedula());
                }
            }

            sb.append("\n");
        }

        return sb.toString();
    }

    public String reporteRutasMasUsadas() {

        StringBuilder sb = new StringBuilder();
        sb.append("============================================================\n");
        sb.append("  REPORTE: RUTAS MAS USADAS\n");
        sb.append("============================================================\n\n");

        List<Ruta> rutas = gestorRutas.listarRutas();

        if (rutas.isEmpty()) {
            sb.append("No hay rutas registradas.\n");
            return sb.toString();
        }

        List<Ruta> ordenadas = new ArrayList<>(rutas);
        ordenadas.sort(Comparator.comparingInt(
                (Ruta r) -> gestorBoletos.listarBoletosPorRuta(r.getCodigo()).size())
                .reversed());

        int posicion = 1;

        for (Ruta ruta : ordenadas) {

            int cantidad = gestorBoletos.listarBoletosPorRuta(ruta.getCodigo()).size();

            sb.append(String.format("  %d. Ruta %s (%s -> %s): %d boleto(s)%n",
                    posicion++,
                    ruta.getCodigo(),
                    ruta.getOrigen(),
                    ruta.getDestino(),
                    cantidad));
        }

        return sb.toString();
    }


    /**
     * Reporte 4: Choferes y buses asignados a cada ruta.
     */
    public String reporteAsignaciones() {

        StringBuilder sb = new StringBuilder();
        sb.append("============================================================\n");
        sb.append("  REPORTE: CHOFERES Y BUSES ASIGNADOS POR RUTA\n");
        sb.append("============================================================\n\n");

        List<Ruta> rutas = gestorRutas.listarRutas();

        if (rutas.isEmpty()) {
            sb.append("No hay rutas registradas.\n");
            return sb.toString();
        }

        for (Ruta ruta : rutas) {

            sb.append("  Ruta: ").append(ruta.getCodigo())
                    .append(" (").append(ruta.getOrigen())
                    .append(" -> ").append(ruta.getDestino()).append(")\n");

            sb.append("    Bus:    ")
                    .append(ruta.tieneBusAsignado()
                            ? ruta.getBusAsignado().getPlaca()
                            : "Sin asignar")
                    .append("\n");

            sb.append("    Chofer: ")
                    .append(ruta.tieneChoferAsignado()
                            ? ruta.getChoferAsignado().obtenerInformacion()
                            : "Sin asignar")
                    .append("\n\n");
        }

        return sb.toString();
    }


    /**
     * Reporte 5: Capacidad y ocupacion actual de cada bus.
     */
    public String reporteOcupacionBuses() {

        StringBuilder sb = new StringBuilder();
        sb.append("============================================================\n");
        sb.append("  REPORTE: CAPACIDAD Y OCUPACION DE BUSES\n");
        sb.append("============================================================\n\n");

        List<Bus> buses = gestorBuses.listarBuses();

        if (buses.isEmpty()) {
            sb.append("No hay buses registrados.\n");
            return sb.toString();
        }

        sb.append(String.format("  %-12s %-12s %-12s %-12s %-10s%n",
                "PLACA", "CAPACIDAD", "OCUPADOS", "DISPONIBLES", "OCUPACION"));
        sb.append("  ------------------------------------------------------------\n");

        for (Bus bus : buses) {

            sb.append(String.format("  %-12s %-12d %-12d %-12d %-9.1f%%%n",
                    bus.getPlaca(),
                    bus.getCapacidadMaxima(),
                    bus.getAsientosOcupados(),
                    bus.obtenerAsientosDisponibles(),
                    bus.obtenerPorcentajeOcupacion()));
        }

        return sb.toString();
    }


    /**
     * Reporte general: concatena los 5 reportes.
     */
    public String reporteGeneral() {

        StringBuilder sb = new StringBuilder();

        sb.append(reporteBoletosPorRuta()).append("\n");
        sb.append(reporteIngresosPorDia()).append("\n");
        sb.append(reporteRutasMasUsadas()).append("\n");
        sb.append(reporteAsignaciones()).append("\n");
        sb.append(reporteOcupacionBuses());

        return sb.toString();
    }
}
