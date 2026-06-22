package M0_Base;

import M2_Gestion_Buses.CapacidadExcedidaException;

/**
 * Interface que aplica polimorfismo al control de asientos.
 * Implementada por Bus (y potencialmente por cualquier objeto reservable).
 */
public interface Reservable {

    /**
     * Intenta reservar un asiento. Lanza CapacidadExcedidaException
     * si no hay asientos disponibles.
     */
    boolean reservarAsiento() throws CapacidadExcedidaException;

    /**
     * Libera un asiento previamente reservado.
     */
    boolean liberarAsiento();

    /**
     * Devuelve la cantidad de asientos disponibles.
     */
    int obtenerAsientosDisponibles();

    /**
     * Indica si el objeto reservable esta lleno.
     */
    boolean estaLleno();
}
