package M1_Gestion_Rutas;

import M2_Gestion_Buses.Bus;
import M3_Gestion_Choferes.Chofer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa una ruta con paradas intermedias, precio base, y referencias
 * al bus y chofer asignados (pueden ser null si aun no fueron asignados).
 */
public class Ruta {

    private String codigo;
    private String origen;
    private String destino;
    private List<String> paradasIntermedias;
    private double precioBase;
    private Bus busAsignado;
    private Chofer choferAsignado;

    public Ruta(String codigo, String origen, String destino, double precioBase) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo de ruta no puede estar vacio.");
        }
        if (origen == null || origen.isBlank()) {
            throw new IllegalArgumentException("El origen no puede estar vacio.");
        }
        if (destino == null || destino.isBlank()) {
            throw new IllegalArgumentException("El destino no puede estar vacio.");
        }
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo.");
        }

        this.codigo = codigo;
        this.origen = origen;
        this.destino = destino;
        this.precioBase = precioBase;
        this.paradasIntermedias = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public List<String> getParadasIntermedias() {
        return paradasIntermedias;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public Bus getBusAsignado() {
        return busAsignado;
    }

    public Chofer getChoferAsignado() {
        return choferAsignado;
    }

    public void modificarPrecio(double nuevoPrecio) {

        if (nuevoPrecio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }

        this.precioBase = nuevoPrecio;
    }

    public void asignarBus(Bus bus) {
        this.busAsignado = bus;
    }

    public void asignarChofer(Chofer chofer) {
        this.choferAsignado = chofer;
    }

    public void agregarParada(String parada) {

        if (parada != null && !parada.isBlank()) {
            paradasIntermedias.add(parada);
        }
    }

    public void eliminarParada(String parada) {
        paradasIntermedias.remove(parada);
    }

    public boolean tieneBusAsignado() {
        return busAsignado != null;
    }

    public boolean tieneChoferAsignado() {
        return choferAsignado != null;
    }

    public String obtenerDetalle() {

        String bus = tieneBusAsignado() ? busAsignado.toString() : "Sin asignar";
        String chofer = tieneChoferAsignado() ? choferAsignado.toString() : "Sin asignar";

        return "Ruta: " + codigo +
                "\nOrigen: " + origen +
                "\nDestino: " + destino +
                "\nParadas: " + paradasIntermedias +
                "\nPrecio base: $" + precioBase +
                "\nBus: " + bus +
                "\nChofer: " + chofer;
    }


    @Override
    public String toString() {
        return codigo + " - " + origen + " -> " + destino;
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Ruta)) {
            return false;
        }

        Ruta ruta = (Ruta) obj;

        return Objects.equals(codigo, ruta.codigo);
    }


    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}