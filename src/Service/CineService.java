package Service;

import Model.Cliente;
import Model.Entrada;
import Model.Funcion;
import Model.Pelicula;
import Model.Persona;
import Model.TipoEntrada;
import Utill.InputUtil;

import java.util.ArrayList;
import java.util.List;

// Clase que contiene la lógica principal del sistema
public class CineService {

    // Lista de clientes
    // Usamos el tipo Persona para demostrar polimorfismo
    private List<Persona> clientes;

    // Lista de funciones disponibles en el cine
    private List<Funcion> funciones;

    // Precios por tipo de entrada
    private static final double PRECIO_NORMAL = 8000;
    private static final double PRECIO_ESTUDIANTE = 5000;
    private static final double PRECIO_ADULTO_MAYOR = 4000;

    // Constructor
    public CineService() {
        clientes = new ArrayList<>();
        funciones = new ArrayList<>();
        cargarFuncionesIniciales();
    }

    // Método principal que inicia el menú
    public void iniciar() {
        int opcion;

        do {
            mostrarMenu();
            opcion = InputUtil.leerEntero("Selecciona una opción: ");

            switch (opcion) {
                case 1:
                    crearCliente();
                    break;
                case 2:
                    verCartelera();
                    break;
                case 3:
                    comprarEntrada();
                    break;
                case 4:
                    verEntradasDelCliente();
                    break;
                case 5:
                    mostrarReporteVentas();
                    break;
                case 0:
                    System.out.println("Gracias por usar CineApp.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    // Muestra el menú principal
    private void mostrarMenu() {
        System.out.println("\n===== CINE APP =====");
        System.out.println("1) Crear cliente");
        System.out.println("2) Ver cartelera");
        System.out.println("3) Comprar entrada");
        System.out.println("4) Ver entradas del cliente");
        System.out.println("5) Ver reporte de ventas");
        System.out.println("0) Salir");
    }

    // Crea un cliente nuevo
    private void crearCliente() {
        String nombre = InputUtil.leerTexto("Ingrese el nombre del cliente: ");
        Cliente cliente = new Cliente(nombre);
        clientes.add(cliente);
        System.out.println("Cliente creado correctamente.");
    }

    // Muestra todas las funciones
    private void verCartelera() {
        if (funciones.isEmpty()) {
            System.out.println("No hay funciones registradas.");
            return;
        }

        System.out.println("\n===== CARTELERA =====");
        for (int i = 0; i < funciones.size(); i++) {
            System.out.println((i + 1) + ") " + funciones.get(i).mostrarInformacion());
        }
    }

    // Compra una entrada para un cliente
    private void comprarEntrada() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados. Primero debes crear uno.");
            return;
        }

        if (funciones.isEmpty()) {
            System.out.println("No hay funciones disponibles.");
            return;
        }

        // Mostrar clientes
        System.out.println("\n===== CLIENTES =====");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ") " + clientes.get(i).mostrarInformacion());
        }

        int indiceCliente = InputUtil.leerEntero("Selecciona un cliente: ") - 1;

        if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
            System.out.println("Cliente inválido.");
            return;
        }

        // Como la lista es de Persona, hacemos cast a Cliente
        Cliente cliente = (Cliente) clientes.get(indiceCliente);

        // Mostrar funciones
        verCartelera();
        int indiceFuncion = InputUtil.leerEntero("Selecciona una función: ") - 1;

        if (indiceFuncion < 0 || indiceFuncion >= funciones.size()) {
            System.out.println("Función inválida.");
            return;
        }

        Funcion funcion = funciones.get(indiceFuncion);

        // Verificamos si aún hay asientos
        if (!funcion.hayAsientosDisponibles()) {
            System.out.println("No hay asientos disponibles en esta función.");
            return;
        }

        int asiento = InputUtil.leerEntero("Ingrese número de asiento: ");

        // Verificamos si el asiento está libre
        if (!funcion.asientoEstaDisponible(asiento)) {
            System.out.println("Asiento inválido o ya ocupado.");
            return;
        }

        // Elegir tipo de entrada
        System.out.println("\n===== TIPO DE ENTRADA =====");
        System.out.println("1) Normal");
        System.out.println("2) Estudiante");
        System.out.println("3) Adulto Mayor");

        int opcionTipo = InputUtil.leerEntero("Selecciona el tipo de entrada: ");

        TipoEntrada tipoEntrada;
        double precio;

        switch (opcionTipo) {
            case 1:
                tipoEntrada = TipoEntrada.NORMAL;
                precio = PRECIO_NORMAL;
                break;
            case 2:
                tipoEntrada = TipoEntrada.ESTUDIANTE;
                precio = PRECIO_ESTUDIANTE;
                break;
            case 3:
                tipoEntrada = TipoEntrada.ADULTO_MAYOR;
                precio = PRECIO_ADULTO_MAYOR;
                break;
            default:
                System.out.println("Tipo de entrada inválido.");
                return;
        }

        // Crear la entrada con tipo y precio
        Entrada entrada = new Entrada(cliente, funcion, asiento, tipoEntrada, precio);

        // Intentar venderla
        boolean ventaRealizada = funcion.venderEntrada(entrada);

        if (ventaRealizada) {
            // Guardar también en el cliente
            cliente.agregarEntrada(entrada);
            System.out.println("Entrada comprada con éxito.");
            System.out.println(entrada.mostrarResumen());
        } else {
            System.out.println("No se pudo completar la venta.");
        }
    }

    // Muestra las entradas compradas por un cliente
    private void verEntradasDelCliente() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        // Mostrar clientes
        System.out.println("\n===== CLIENTES =====");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ") " + clientes.get(i).mostrarInformacion());
        }

        int indiceCliente = InputUtil.leerEntero("Selecciona un cliente: ") - 1;

        if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
            System.out.println("Cliente inválido.");
            return;
        }

        Cliente cliente = (Cliente) clientes.get(indiceCliente);

        if (cliente.getEntradas().isEmpty()) {
            System.out.println("Este cliente no tiene entradas compradas.");
            return;
        }

        System.out.println("\n===== ENTRADAS DE " + cliente.getNombre().toUpperCase() + " =====");
        for (Entrada entrada : cliente.getEntradas()) {
            System.out.println(entrada.mostrarResumen());
        }
    }

    // Reporte de ventas
    private void mostrarReporteVentas() {
        int totalEntradasVendidas = 0;
        int totalNormales = 0;
        int totalEstudiantes = 0;
        int totalAdultoMayor = 0;
        double totalRecaudado = 0;

        for (Funcion funcion : funciones) {
            for (Entrada entrada : funcion.getEntradasVendidas()) {
                totalEntradasVendidas++;
                totalRecaudado += entrada.getPrecio();

                if (entrada.getTipoEntrada() == TipoEntrada.NORMAL) {
                    totalNormales++;
                } else if (entrada.getTipoEntrada() == TipoEntrada.ESTUDIANTE) {
                    totalEstudiantes++;
                } else if (entrada.getTipoEntrada() == TipoEntrada.ADULTO_MAYOR) {
                    totalAdultoMayor++;
                }
            }
        }

        System.out.println("\n===== REPORTE DE VENTAS =====");
        System.out.println("Total entradas vendidas: " + totalEntradasVendidas);
        System.out.println("Entradas normales: " + totalNormales);
        System.out.println("Entradas estudiante: " + totalEstudiantes);
        System.out.println("Entradas adulto mayor: " + totalAdultoMayor);
        System.out.println("Total recaudado: $" + totalRecaudado);
    }

    // Carga algunas funciones iniciales para probar el sistema
    private void cargarFuncionesIniciales() {
        Pelicula pelicula1 = new Pelicula("Interstellar", 169);
        Pelicula pelicula2 = new Pelicula("Avatar 2", 192);
        Pelicula pelicula3 = new Pelicula("Spider-Man No Way Home", 148);

        funciones.add(new Funcion(pelicula1, "18:00", 5));
        funciones.add(new Funcion(pelicula2, "20:00", 4));
        funciones.add(new Funcion(pelicula3, "22:00", 6));
    }
}