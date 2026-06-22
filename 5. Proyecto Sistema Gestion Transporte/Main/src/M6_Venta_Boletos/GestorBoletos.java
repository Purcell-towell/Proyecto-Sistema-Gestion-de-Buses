package M6_Venta_Boletos;

import M1_Gestion_Rutas.GestorRutas;
import M1_Gestion_Rutas.Ruta;
import M1_Gestion_Rutas.RutaNoEncontradaException;
import M2_Gestion_Buses.Bus;
import M2_Gestion_Buses.CapacidadExcedidaException;
import M2_Gestion_Buses.RutaSinBusException;
import M4_Gestion_Pasajeros.GestorPasajeros;
import M4_Gestion_Pasajeros.Pasajero;
import M4_Gestion_Pasajeros.PasajeroNoRegistradoException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la venta y anulacion de boletos, lanzando excepciones
 * personalizadas cuando corresponde.
 */
public class GestorBoletos {

    private List<Boleto> boletos;
    private GestorPasajeros gestorPasajeros;
    private GestorRutas gestorRutas;

    public GestorBoletos(GestorPasajeros gestorPasajeros,
                         GestorRutas gestorRutas) {

        this.gestorPasajeros = gestorPasajeros;
        this.gestorRutas = gestorRutas;
        this.boletos = new ArrayList<>();
    }


    /**
     * Vende un boleto validando: pasajero existe, ruta existe y tiene bus,
     * no hay duplicado para mismo pasajero+ruta, y hay asientos disponibles.
     */
    public Boleto venderBoleto(String numeroBoleto,
                               String cedulaPasajero,
                               String codigoRuta)
            throws PasajeroNoRegistradoException,
            RutaNoEncontradaException,
            RutaSinBusException,
                   BoletoDuplicadoException,
            CapacidadExcedidaException {

        if (numeroBoleto == null || numeroBoleto.isBlank()) {
            throw new IllegalArgumentException("Numero de boleto invalido.");
        }

        if (existeBoleto(numeroBoleto)) {
            throw new BoletoDuplicadoException(
                    "Ya existe el boleto " + numeroBoleto);
        }

        Pasajero pasajero = gestorPasajeros.buscarPasajero(cedulaPasajero);
        if (pasajero == null) {
            throw new PasajeroNoRegistradoException(
                    "No existe pasajero con cedula: " + cedulaPasajero);
        }

        Ruta ruta = gestorRutas.buscarRuta(codigoRuta);
        if (ruta == null) {
            throw new RutaNoEncontradaException(
                    "No existe ruta con codigo: " + codigoRuta);
        }

        if (!ruta.tieneBusAsignado()) {
            throw new RutaSinBusException(
                    "La ruta " + codigoRuta + " no tiene bus asignado.");
        }

        if (existeBoletoPasajeroRuta(pasajero, ruta)) {
            throw new BoletoDuplicadoException(
                    "Ya existe un boleto para el pasajero "
                            + pasajero.getNombre() + " en la ruta " + codigoRuta);
        }

        Bus bus = ruta.getBusAsignado();
        bus.reservarAsiento();

        Boleto boleto = new Boleto(numeroBoleto, pasajero, ruta);
        boletos.add(boleto);

        return boleto;
    }


    /**
     * Anula un boleto existente y libera el asiento ocupado.
     */
    public boolean anularBoleto(String numeroBoleto) {

        Boleto boleto = buscarBoleto(numeroBoleto);

        if (boleto == null) {
            return false;
        }

        Ruta ruta = boleto.getRuta();

        if (ruta.tieneBusAsignado()) {
            ruta.getBusAsignado().liberarAsiento();
        }

        boletos.remove(boleto);
        return true;
    }


    public Boleto buscarBoleto(String numeroBoleto) {

        if (numeroBoleto == null) {
            return null;
        }

        for (Boleto boleto : boletos) {

            if (boleto.getNumeroBoleto().equalsIgnoreCase(numeroBoleto)) {
                return boleto;
            }
        }

        return null;
    }


    public boolean existeBoleto(String numeroBoleto) {
        return buscarBoleto(numeroBoleto) != null;
    }


    public boolean existeBoletoPasajeroRuta(Pasajero pasajero, Ruta ruta) {

        for (Boleto boleto : boletos) {

            if (boleto.getPasajero().equals(pasajero)
                    && boleto.getRuta().equals(ruta)) {
                return true;
            }
        }

        return false;
    }


    public List<Boleto> listarBoletos() {
        return new ArrayList<>(boletos);
    }


    public List<Boleto> listarBoletosPorRuta(String codigoRuta) {

        List<Boleto> resultado = new ArrayList<>();

        for (Boleto boleto : boletos) {

            if (boleto.getRuta().getCodigo().equalsIgnoreCase(codigoRuta)) {
                resultado.add(boleto);
            }
        }

        return resultado;
    }

    /**
     * Devuelve los pasajeros (sin repetir) que tienen al menos un boleto
     * comprado para la ruta indicada. La unicidad se basa en equals (cedula).
     */
    public List<Pasajero> obtenerPasajerosDeRuta(String codigoRuta) {

        List<Pasajero> resultado = new ArrayList<>();

        for (Boleto boleto : boletos) {

            if (boleto.getRuta().getCodigo().equalsIgnoreCase(codigoRuta)) {

                Pasajero pasajero = boleto.getPasajero();

                if (!resultado.contains(pasajero)) {
                    resultado.add(pasajero);
                }
            }
        }

        return resultado;
    }


    public List<Boleto> listarBoletosPorFecha(LocalDate fecha) {

        List<Boleto> resultado = new ArrayList<>();

        for (Boleto boleto : boletos) {

            if (boleto.getFechaCompra().equals(fecha)) {
                resultado.add(boleto);
            }
        }

        return resultado;
    }


    public double calcularIngresosPorRuta(String codigoRuta) {

        double total = 0;

        for (Boleto boleto : listarBoletosPorRuta(codigoRuta)) {
            total += boleto.calcularPrecioFinal();
        }

        return total;
    }


    public double calcularIngresosPorFecha(LocalDate fecha) {

        double total = 0;

        for (Boleto boleto : listarBoletosPorFecha(fecha)) {
            total += boleto.calcularPrecioFinal();
        }

        return total;
    }


    public String obtenerInformacionBoleto(String numeroBoleto) {

        Boleto boleto = buscarBoleto(numeroBoleto);

        if (boleto == null) {
            return "Boleto no encontrado.";
        }

        return boleto.obtenerInformacion();
    }


    public void cargarDatosIniciales() {

        try {

            venderBoleto("B001", "0911111111", "R001");
            venderBoleto("B002", "0922222222", "R002");

        } catch (PasajeroNoRegistradoException
                 | RutaNoEncontradaException
                 | RutaSinBusException
                 | BoletoDuplicadoException
                 | CapacidadExcedidaException e) {

            System.out.println("Aviso: no se pudieron cargar todos los boletos: "
                    + e.getMessage());
        }
    }
}
