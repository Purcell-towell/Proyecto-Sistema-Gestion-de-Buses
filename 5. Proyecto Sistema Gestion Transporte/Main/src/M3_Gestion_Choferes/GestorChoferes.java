package M3_Gestion_Choferes;

import M1_Gestion_Rutas.Ruta;

import java.util.ArrayList;
import java.util.List;

public class GestorChoferes {

    private List<Chofer> choferes;

    public GestorChoferes() {
        choferes = new ArrayList<>();
    }

    public boolean registrarChofer(Chofer chofer) {

        if (chofer == null) {
            return false;
        }
        if (existeChofer(chofer.getCedula())) {
            return false;
        }

        choferes.add(chofer);
        return true;
    }

    public Chofer buscarChofer(String cedula) {

        if (cedula == null) {
            return null;
        }

        for (Chofer chofer : choferes) {

            if (chofer.getCedula().equalsIgnoreCase(cedula)) {
                return chofer;
            }
        }

        return null;
    }

    public List<Chofer> listarChoferes() {
        return choferes;
    }

    public boolean existeChofer(String cedula) {
        return buscarChofer(cedula) != null;
    }

    /**
     * Devuelve choferes NO asignados a ninguna ruta activa.
     */
    public List<Chofer> obtenerChoferesNoAsignados(List<Ruta> todasLasRutas) {

        List<Chofer> disponibles = new ArrayList<>();

        for (Chofer chofer : choferes) {

            boolean asignado = false;

            for (Ruta ruta : todasLasRutas) {

                if (ruta.getChoferAsignado() != null
                        && ruta.getChoferAsignado().equals(chofer)) {
                    asignado = true;
                    break;
                }
            }

            if (!asignado) {
                disponibles.add(chofer);
            }
        }

        return disponibles;
    }

    public void cargarDatosIniciales() {

        Chofer chofer1 = new Chofer(
                "0923456789", "Carlos Vera", "0991111111",
                "LIC001", "A1", 10);

        Chofer chofer2 = new Chofer(
                "0934567890", "Luis Torres", "0992222222",
                "LIC002", "A2", 5);

        registrarChofer(chofer1);
        registrarChofer(chofer2);
    }
}