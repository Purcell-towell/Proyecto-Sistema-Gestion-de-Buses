package M6_Venta_Boletos;

import M0_Base.Pagable;
import M1_Gestion_Rutas.Ruta;
import M4_Gestion_Pasajeros.Pasajero;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Representa un boleto vendido. Implementa Pagable para aplicar
 * descuentos segun el tipo de pasajero (polimorfismo).
 */
public class Boleto implements Pagable {

    private String numeroBoleto;
    private Pasajero pasajero;
    private Ruta ruta;
    private LocalDate fechaCompra;

    public Boleto(String numeroBoleto, Pasajero pasajero, Ruta ruta) {

        if (numeroBoleto == null || numeroBoleto.isBlank()) {
            throw new IllegalArgumentException("El numero de boleto no puede estar vacio.");
        }
        if (pasajero == null) {
            throw new IllegalArgumentException("El pasajero no puede ser nulo.");
        }
        if (ruta == null) {
            throw new IllegalArgumentException("La ruta no puede ser nula.");
        }

        this.numeroBoleto = numeroBoleto;
        this.pasajero = pasajero;
        this.ruta = ruta;
        this.fechaCompra = LocalDate.now();
    }

    public String getNumeroBoleto() {
        return numeroBoleto;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public Ruta getRuta() {
        return ruta;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }


    @Override
    public double getPrecioBase() {
        return ruta.getPrecioBase();
    }


    @Override
    public double calcularPrecioFinal() {

        double base = getPrecioBase();
        double descuento = obtenerPorcentajeDescuento();

        return base - (base * descuento / 100.0);
    }


    @Override
    public double obtenerPorcentajeDescuento() {
        return pasajero.getDescuento();
    }


    public String obtenerInformacion() {
        return toString();
    }


    @Override
    public String toString() {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return "Boleto{" +
                "numero='" + numeroBoleto + '\'' +
                ", pasajero=" + pasajero.getNombre() +
                ", ruta=" + ruta.getCodigo() +
                ", fecha=" + fechaCompra.format(fmt) +
                ", precioBase=$" + String.format("%.2f", getPrecioBase()) +
                ", descuento=" + obtenerPorcentajeDescuento() + "%" +
                ", precioFinal=$" + String.format("%.2f", calcularPrecioFinal()) +
                '}';
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Boleto)) {
            return false;
        }

        Boleto boleto = (Boleto) obj;

        return Objects.equals(numeroBoleto, boleto.numeroBoleto);
    }


    @Override
    public int hashCode() {
        return Objects.hash(numeroBoleto);
    }
}
