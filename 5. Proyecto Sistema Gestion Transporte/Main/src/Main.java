import M1_Gestion_Rutas.Ruta;
import M1_Gestion_Rutas.RutaNoEncontradaException;
import M2_Gestion_Buses.Bus;
import M2_Gestion_Buses.CapacidadExcedidaException;
import M2_Gestion_Buses.RutaSinBusException;
import M3_Gestion_Choferes.Chofer;
import M3_Gestion_Choferes.ChoferYaAsignadoException;
import M4_Gestion_Pasajeros.Pasajero;
import M4_Gestion_Pasajeros.PasajeroEventual;
import M4_Gestion_Pasajeros.PasajeroFrecuente;
import M4_Gestion_Pasajeros.PasajeroNoRegistradoException;
import M5_Gestion_Viajes.Cooperativa;
import M6_Venta_Boletos.Boleto;
import M6_Venta_Boletos.BoletoDuplicadoException;

import java.util.List;
import java.util.Scanner;

/**
 * Proyecto 8 - Sistema de Gestion de Transporte Publico.
 * CCPG1052 - Programacion Orientada a Objetos.
 *
 * Toda la interaccion del usuario ocurre en este main, donde se manejan
 * las excepciones personalizadas con try/catch.
 */
public class Main {

    private final Cooperativa cooperativa;
    private final Scanner scanner;

    public Main() {
        this.cooperativa = new Cooperativa();
        this.scanner = new Scanner(System.in);
    }


    public static void main(String[] args) {

        Main app = new Main();
        app.iniciar();
    }


    public void iniciar() {

        int opcion;

        do {

            mostrarMenuPrincipal();
            opcion = EntradaUtils.leerEntero(scanner, "  > Seleccione una opcion: ");

            try {

                switch (opcion) {

                    case 1:
                        registrarChofer();
                        break;

                    case 2:
                        registrarPasajero();
                        break;

                    case 3:
                        registrarBus();
                        break;

                    case 4:
                        crearRutaConParadas();
                        break;

                    case 5:
                        asignarChoferYBusARuta();
                        break;

                    case 6:
                        listarRutasConDetalle();
                        break;

                    case 7:
                        registrarVentaDeBoleto();
                        break;

                    case 8:
                        mostrarBoletosPorRuta();
                        break;

                    case 9:
                        consultarIngresosPorDia();
                        break;

                    case 10:
                        reporteRutasMasUsadas();
                        break;

                    case 11:
                        listarBusesYChoferesDisponibles();
                        break;

                    case 12:
                        menuCatalogo();
                        break;

                    case 13:
                        if (ConsolaUtils.confirmar(scanner,
                                "\n  Esta seguro que desea salir del sistema?")) {
                            ConsolaUtils.info("Saliendo del sistema. Hasta luego!");
                            return;
                        }
                        break;

                    case 99:
                        cargarDatosDePrueba();
                        break;

                    default:
                        ConsolaUtils.error("Opcion invalida.");
                }

            } catch (CapacidadExcedidaException
                     | RutaSinBusException
                     | ChoferYaAsignadoException
                     | RutaNoEncontradaException
                     | PasajeroNoRegistradoException
                     | BoletoDuplicadoException e) {

                ConsolaUtils.error("Excepcion controlada: " + e.getMessage());

            } catch (IllegalArgumentException | IllegalStateException e) {

                ConsolaUtils.error("Error: " + e.getMessage());

            } catch (Exception e) {

                ConsolaUtils.error("Error inesperado: " + e.getMessage());
            }

        } while (opcion != 13);

        scanner.close();
    }


    /*============================================================
        MENU
      ============================================================*/

    private void mostrarMenuPrincipal() {

        ConsolaUtils.lineaEnBlanco();
        ConsolaUtils.imprimirTituloPrincipal("SISTEMA DE GESTION DE TRANSPORTE PUBLICO");
        System.out.println("  [1]  Registrar chofer");
        System.out.println("  [2]  Registrar pasajero");
        System.out.println("  [3]  Registrar bus");
        System.out.println("  [4]  Crear ruta con paradas intermedias");
        System.out.println("  [5]  Asignar chofer y bus a ruta");
        System.out.println("  [6]  Listar rutas (con bus, chofer y pasajeros)");
        System.out.println("  [7]  Registrar venta de boleto");
        System.out.println("  [8]  Mostrar boletos vendidos por ruta");
        System.out.println("  [9]  Consultar ingresos totales por dia");
        System.out.println("  [10] Reporte: rutas mas usadas");
        System.out.println("  [11] Listar buses y choferes disponibles");
        System.out.println("  [12] Catalogo completo (choferes, buses, pasajeros)");
        System.out.println("  [13] Salir");
        System.out.println();
        System.out.println("  (opcion oculta: 99 = cargar datos de prueba)");
        System.out.println();
    }


    /*============================================================
        OPCIONES DEL MENU
      ============================================================*/

    private void cargarDatosDePrueba() {

        cooperativa.cargarDatosIniciales();
        ConsolaUtils.exito("Datos de prueba cargados: 2 rutas, 2 buses, "
                + "2 choferes, 2 pasajeros, 2 boletos.");

        ConsolaUtils.pausar(scanner);
    }


    private void registrarChofer() {

        System.out.println();
        System.out.println("  --- Registrar chofer ---");

        String cedula = EntradaUtils.leerCedula(scanner, "  Cedula: ");
        String nombre = EntradaUtils.leerNombre(scanner, "  Nombre: ");
        String telefono = EntradaUtils.leerTelefono(scanner, "  Telefono: ");
        String licencia = EntradaUtils.leerNumeroLicencia(scanner, "  Numero de licencia: ");
        String tipo = EntradaUtils.leerTipoLicencia(scanner, "  Tipo de licencia (ej: A1, A2, B, C1): ");
        int experiencia = EntradaUtils.leerEntero(scanner, "  Anios de experiencia: ", 0);

        Chofer chofer = new Chofer(cedula, nombre, telefono,
                licencia, tipo, experiencia);

        boolean registrado = cooperativa.getGestorChoferes().registrarChofer(chofer);

        if (registrado) {
            ConsolaUtils.exito("Chofer registrado: " + chofer.obtenerInformacion());
        } else {
            ConsolaUtils.error("No fue posible registrar (cedula duplicada?).");
        }
    }


    private void registrarPasajero() {

        System.out.println();
        System.out.println("  --- Registrar pasajero ---");

        String cedula = EntradaUtils.leerCedula(scanner, "  Cedula: ");
        String nombre = EntradaUtils.leerNombre(scanner, "  Nombre: ");
        String telefono = EntradaUtils.leerTelefono(scanner, "  Telefono: ");

        int tipo = EntradaUtils.leerEntero(scanner,
                "  Tipo (1 = Frecuente, 2 = Eventual): ", 1);

        Pasajero pasajero;

        if (tipo == 1) {
            pasajero = new PasajeroFrecuente(cedula, nombre, telefono);
        } else {
            pasajero = new PasajeroEventual(cedula, nombre, telefono);
        }

        boolean registrado = cooperativa.getGestorPasajeros().registrarPasajero(pasajero);

        if (registrado) {
            ConsolaUtils.exito("Pasajero registrado como "
                    + pasajero.getTipoPasajero() + ": " + nombre);
        } else {
            ConsolaUtils.error("No fue posible registrar (cedula duplicada?).");
        }
    }


    private void registrarBus() {

        System.out.println();
        System.out.println("  --- Registrar bus ---");

        String placa = EntradaUtils.leerTexto(scanner, "  Placa: ");
        int capacidad = EntradaUtils.leerEntero(scanner, "  Capacidad maxima: ", 1);

        Bus bus = new Bus(placa, capacidad);

        boolean registrado = cooperativa.getGestorBuses().registrarBus(bus);

        if (registrado) {
            ConsolaUtils.exito("Bus " + placa + " registrado (capacidad " + capacidad + ").");
        } else {
            ConsolaUtils.error("No fue posible registrar (placa duplicada?).");
        }
    }


    private void crearRutaConParadas() {

        System.out.println();
        System.out.println("  --- Crear ruta con paradas ---");

        String codigo = EntradaUtils.leerTexto(scanner, "  Codigo: ");
        String origen = EntradaUtils.leerTexto(scanner, "  Origen: ");
        String destino = EntradaUtils.leerTexto(scanner, "  Destino: ");
        double precio = EntradaUtils.leerDouble(scanner, "  Precio base: $", 0);

        Ruta ruta = new Ruta(codigo, origen, destino, precio);

        int cantidad = EntradaUtils.leerEntero(scanner, "  Cantidad de paradas intermedias: ", 0);

        for (int i = 0; i < cantidad; i++) {

            String parada = EntradaUtils.leerTexto(scanner, "  Parada " + (i + 1) + ": ");
            ruta.agregarParada(parada);
        }

        boolean registrada = cooperativa.getGestorRutas().registrarRuta(ruta);

        if (registrada) {
            ConsolaUtils.exito("Ruta " + codigo + " creada correctamente.");
        } else {
            ConsolaUtils.error("No fue posible crear la ruta (codigo duplicado?).");
        }
    }


    private void asignarChoferYBusARuta() throws
            RutaNoEncontradaException, ChoferYaAsignadoException {

        System.out.println();
        System.out.println("  --- Asignar chofer y bus a ruta ---");

        String codigo = EntradaUtils.leerTexto(scanner, "  Codigo de ruta: ");
        String placa = EntradaUtils.leerTexto(scanner, "  Placa del bus: ");
        String cedula = EntradaUtils.leerTexto(scanner, "  Cedula del chofer: ");

        cooperativa.getGestorAsignaciones().asignarRecursos(codigo, placa, cedula);

        ConsolaUtils.exito("Bus y chofer asignados correctamente a la ruta " + codigo + ".");
    }


    private void listarRutasConDetalle() {

        System.out.println();
        System.out.println("  --- Rutas registradas (bus, chofer y pasajeros) ---");
        System.out.println();

        System.out.print(cooperativa.getGestorReportes().reporteRutasConPasajeros());

        ConsolaUtils.pausar(scanner);
    }


    private void menuCatalogo() {

        int opcion;

        do {

            System.out.println();
            ConsolaUtils.imprimirTituloSubmenu("CATALOGO COMPLETO DE REGISTROS");
            System.out.println("  [1] Listar todos los choferes");
            System.out.println("  [2] Listar todos los buses");
            System.out.println("  [3] Listar todos los pasajeros");
            System.out.println("  [4] Mostrar todo");
            System.out.println("  [0] Volver al menu principal");
            System.out.println();

            opcion = EntradaUtils.leerEntero(scanner, "  > Seleccione una opcion: ");

            switch (opcion) {

                case 1:
                    listarTodosLosChoferes();
                    ConsolaUtils.pausar(scanner);
                    break;

                case 2:
                    listarTodosLosBuses();
                    ConsolaUtils.pausar(scanner);
                    break;

                case 3:
                    listarTodosLosPasajeros();
                    ConsolaUtils.pausar(scanner);
                    break;

                case 4:
                    listarTodosLosChoferes();
                    listarTodosLosBuses();
                    listarTodosLosPasajeros();
                    ConsolaUtils.pausar(scanner);
                    break;

                case 0:
                    break;

                default:
                    ConsolaUtils.error("Opcion invalida.");
            }

        } while (opcion != 0);
    }


    private void listarTodosLosChoferes() {

        System.out.println();
        System.out.println("  --- Todos los choferes registrados ---");

        List<Chofer> choferes = cooperativa.getGestorChoferes().listarChoferes();

        if (choferes.isEmpty()) {
            ConsolaUtils.info("No hay choferes registrados.");
            return;
        }

        System.out.println("  Total: " + choferes.size());
        for (Chofer chofer : choferes) {
            System.out.println("    > " + chofer);
        }
    }


    private void listarTodosLosBuses() {

        System.out.println();
        System.out.println("  --- Todos los buses registrados ---");

        List<Bus> buses = cooperativa.getGestorBuses().listarBuses();

        if (buses.isEmpty()) {
            ConsolaUtils.info("No hay buses registrados.");
            return;
        }

        System.out.println("  Total: " + buses.size());
        for (Bus bus : buses) {
            System.out.println("    > " + bus);
        }
    }


    private void listarTodosLosPasajeros() {

        System.out.println();
        System.out.println("  --- Todos los pasajeros registrados ---");

        List<Pasajero> pasajeros = cooperativa.getGestorPasajeros().listarPasajeros();

        if (pasajeros.isEmpty()) {
            ConsolaUtils.info("No hay pasajeros registrados.");
            return;
        }

        System.out.println("  Total: " + pasajeros.size());
        for (Pasajero pasajero : pasajeros) {
            System.out.println("    > " + pasajero.getNombre()
                    + " - CI: " + pasajero.getCedula()
                    + " (" + pasajero.getTipoPasajero() + ")"
                    + " - Tel: " + pasajero.getTelefono());
        }
    }


    private void registrarVentaDeBoleto() throws
            PasajeroNoRegistradoException,
            RutaNoEncontradaException,
            RutaSinBusException,
            BoletoDuplicadoException,
            CapacidadExcedidaException {

        System.out.println();
        System.out.println("  --- Venta de boleto ---");

        String numero = EntradaUtils.leerTexto(scanner, "  Numero de boleto: ");
        String cedula = EntradaUtils.leerTexto(scanner, "  Cedula del pasajero: ");
        String codigo = EntradaUtils.leerTexto(scanner, "  Codigo de ruta: ");

        Boleto boleto = cooperativa.getGestorBoletos()
                .venderBoleto(numero, cedula, codigo);

        Bus bus = boleto.getRuta().getBusAsignado();

        ConsolaUtils.exito("Boleto " + boleto.getNumeroBoleto() + " vendido.");
        System.out.println("    Pasajero: " + boleto.getPasajero().getNombre()
                + " (" + boleto.getPasajero().getTipoPasajero() + ")");
        System.out.println("    Ruta:     " + boleto.getRuta().getCodigo());
        System.out.println("    Precio base:    $" + String.format("%.2f", boleto.getPrecioBase()));
        System.out.println("    Descuento:      " + boleto.obtenerPorcentajeDescuento() + "%");
        System.out.println("    Precio final:   $" + String.format("%.2f", boleto.calcularPrecioFinal()));
        System.out.println("    Bus " + bus.getPlaca() + ": "
                + bus.getAsientosOcupados() + "/" + bus.getCapacidadMaxima() + " ocupados.");
    }


    private void mostrarBoletosPorRuta() {

        System.out.println();
        System.out.println("  --- Boletos vendidos por ruta ---");

        String codigo = EntradaUtils.leerTexto(scanner, "  Codigo de ruta: ");

        List<Boleto> boletos = cooperativa.getGestorBoletos().listarBoletosPorRuta(codigo);

        if (boletos.isEmpty()) {
            ConsolaUtils.info("No hay boletos vendidos para la ruta " + codigo + ".");
            return;
        }

        for (Boleto boleto : boletos) {
            System.out.println("    > " + boleto);
        }

        ConsolaUtils.pausar(scanner);
    }


    private void consultarIngresosPorDia() {

        System.out.println();
        System.out.println("  --- Ingresos totales ---");

        String opcion = EntradaUtils.leerTexto(scanner,
                "  Consultar por (1) dia especifico o (2) todos: ");

        if (opcion.equals("1")) {

            String fechaStr = EntradaUtils.leerTexto(scanner,
                    "  Fecha (YYYY-MM-DD): ");

            try {

                java.time.LocalDate fecha = java.time.LocalDate.parse(fechaStr);
                double total = cooperativa.getGestorBoletos().calcularIngresosPorFecha(fecha);

                System.out.println();
                System.out.printf("  Ingresos del dia %s: $%.2f%n", fecha, total);

            } catch (java.time.format.DateTimeParseException e) {

                ConsolaUtils.error("Formato de fecha invalido. Use YYYY-MM-DD.");
            }

        } else {

            System.out.println();
            System.out.println(cooperativa.getGestorReportes().reporteIngresosPorDia());
        }

        ConsolaUtils.pausar(scanner);
    }


    private void reporteRutasMasUsadas() {

        System.out.println();
        System.out.println(cooperativa.getGestorReportes().reporteRutasMasUsadas());
        ConsolaUtils.pausar(scanner);
    }


    private void listarBusesYChoferesDisponibles() {

        System.out.println();
        System.out.println("  --- Buses y choferes disponibles (no asignados) ---");
        System.out.println();

        List<Ruta> rutas = cooperativa.getGestorRutas().listarRutas();

        List<Bus> busesLibres = cooperativa.getGestorBuses()
                .obtenerBusesNoAsignados(rutas);

        List<Chofer> choferesLibres = cooperativa.getGestorChoferes()
                .obtenerChoferesNoAsignados(rutas);

        System.out.println("  Buses sin asignar:");
        if (busesLibres.isEmpty()) {
            System.out.println("    (ninguno)");
        } else {
            for (Bus bus : busesLibres) {
                System.out.println("    > " + bus);
            }
        }

        System.out.println();
        System.out.println("  Choferes sin asignar:");
        if (choferesLibres.isEmpty()) {
            System.out.println("    (ninguno)");
        } else {
            for (Chofer chofer : choferesLibres) {
                System.out.println("    > " + chofer);
            }
        }

        ConsolaUtils.pausar(scanner);
    }
}
