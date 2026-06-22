package M2_Gestion_Buses;

import M0_Base.Reservable;

import java.util.Objects;

/**
 * Implementa la interface Reservable, controlando la ocupacion
 * de asientos del bus. Lanza CapacidadExcedidaException cuando
 * se intenta reservar un asiento y no hay disponibles.
 */
public class Bus implements Reservable {

    private String placa;
    private int capacidadMaxima;
    private int asientosOcupados;

    public Bus(String placa, int capacidadMaxima) {

        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("La placa no puede estar vacia.");
        }
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad maxima debe ser mayor a cero.");
        }

        this.placa = placa;
        this.capacidadMaxima = capacidadMaxima;
        this.asientosOcupados = 0;
    }

    public String getPlaca() {
        return placa;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getAsientosOcupados() {
        return asientosOcupados;
    }


    @Override
    public boolean reservarAsiento() throws CapacidadExcedidaException {

        if (estaLleno()) {
            throw new CapacidadExcedidaException(
                    "El bus con placa " + placa + " esta lleno. "
                            + "Capacidad: " + capacidadMaxima);
        }

        asientosOcupados++;
        return true;
    }


    @Override
    public boolean liberarAsiento() {

        if (asientosOcupados == 0) {
            return false;
        }

        asientosOcupados--;
        return true;
    }


    @Override
    public int obtenerAsientosDisponibles() {
        return capacidadMaxima - asientosOcupados;
    }


    @Override
    public boolean estaLleno() {
        return asientosOcupados >= capacidadMaxima;
    }


    public double obtenerPorcentajeOcupacion() {

        if (capacidadMaxima == 0) {
            return 0;
        }

        return ((double) asientosOcupados / capacidadMaxima) * 100;
    }


    @Override
    public String toString() {
        return "Bus{" +
                "placa='" + placa + '\'' +
                ", capacidad=" + capacidadMaxima +
                ", ocupados=" + asientosOcupados +
                ", disponibles=" + obtenerAsientosDisponibles() +
                ", ocupacion=" + String.format("%.1f", obtenerPorcentajeOcupacion()) + "%" +
                '}';
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Bus)) {
            return false;
        }

        Bus bus = (Bus) obj;

        return Objects.equals(placa, bus.placa);
    }


    @Override
    public int hashCode() {
        return Objects.hash(placa);
    }
}
