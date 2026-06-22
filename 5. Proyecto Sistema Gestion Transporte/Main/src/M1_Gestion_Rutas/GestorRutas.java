package M1_Gestion_Rutas;

import java.util.ArrayList;
import java.util.List;

public class GestorRutas {

    private List<Ruta> rutas;

    public GestorRutas() {
        rutas = new ArrayList<>();
    }

    public boolean registrarRuta(Ruta ruta) {

        if (ruta == null) {
            return false;
        }
        if (existeRuta(ruta.getCodigo())) {
            return false;
        }

        rutas.add(ruta);
        return true;
    }

    public Ruta buscarRuta(String codigo) {

        if (codigo == null) {
            return null;
        }

        for (Ruta ruta : rutas) {

            if (ruta.getCodigo().equalsIgnoreCase(codigo)) {
                return ruta;
            }
        }

        return null;
    }

    public List<Ruta> listarRutas() {
        return rutas;
    }

    public boolean existeRuta(String codigo) {
        return buscarRuta(codigo) != null;
    }

    public boolean modificarPrecioRuta(String codigo, double nuevoPrecio) {

        Ruta ruta = buscarRuta(codigo);

        if (ruta == null) {
            return false;
        }

        ruta.modificarPrecio(nuevoPrecio);
        return true;
    }

    public String obtenerDetalleRuta(String codigo) {

        Ruta ruta = buscarRuta(codigo);

        if (ruta == null) {
            return "Ruta no encontrada.";
        }

        return ruta.obtenerDetalle();
    }

    public void cargarDatosIniciales() {

        Ruta r1 = new Ruta("R001", "Guayaquil", "Quito", 12.50);
        r1.agregarParada("Daule");
        r1.agregarParada("Santo Domingo");

        Ruta r2 = new Ruta("R002", "Guayaquil", "Manta", 10.00);
        r2.agregarParada("Daule");
        r2.agregarParada("Portoviejo");

        registrarRuta(r1);
        registrarRuta(r2);
    }
}