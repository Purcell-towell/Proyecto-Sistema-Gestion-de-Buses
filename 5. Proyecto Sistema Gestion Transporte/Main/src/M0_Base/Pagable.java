package M0_Base;

public interface Pagable {

    /**
     * Devuelve el precio base antes de aplicar descuentos.
     */
    double getPrecioBase();

    /**
     * Calcula el precio final considerando descuentos por tipo de pasajero.
     */
    double calcularPrecioFinal();

    /**
     * Devuelve el porcentaje de descuento aplicado (0 a 100).
     */
    double obtenerPorcentajeDescuento();
}
