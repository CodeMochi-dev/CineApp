package Model;

import java.util.ArrayList;
import java.util.List;

// Clase que representa una función de cine
public class Funcion {
    private Pelicula pelicula;
    private String horario;
    private int capacidadSala;
    private int asientosDisponibles;

    // Lista de entradas vendidas
    private List<Entrada> entradasVendidas;

    // Lista de asientos ocupados para no repetirlos
    private List<Integer> asientosOcupados;

    // Constructor
    public Funcion(Pelicula pelicula, String horario, int capacidadSala) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidadSala = capacidadSala;
        this.asientosDisponibles = capacidadSala;
        this.entradasVendidas = new ArrayList<>();
        this.asientosOcupados = new ArrayList<>();
    }

    // Getters
    public Pelicula getPelicula() {
        return pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getCapacidadSala() {
        return capacidadSala;
    }

    public int getAsientosDisponibles() {
        return asientosDisponibles;
    }

    public List<Entrada> getEntradasVendidas() {
        return entradasVendidas;
    }

    // Verifica si aún quedan asientos
    public boolean hayAsientosDisponibles() {
        return asientosDisponibles > 0;
    }

    // Verifica si un asiento está libre y dentro del rango válido
    public boolean asientoEstaDisponible(int numeroAsiento) {
        if (numeroAsiento < 1 || numeroAsiento > capacidadSala) {
            return false;
        }
        return !asientosOcupados.contains(numeroAsiento);
    }

    // Método para vender una entrada
    public boolean venderEntrada(Entrada entrada) {
        int asiento = entrada.getNumeroAsiento();

        // Si no hay asientos, no se vende
        if (!hayAsientosDisponibles()) {
            return false;
        }

        // Si el asiento ya está ocupado o es inválido, no se vende
        if (!asientoEstaDisponible(asiento)) {
            return false;
        }

        // Guardamos la entrada vendida
        entradasVendidas.add(entrada);

        // Marcamos el asiento como ocupado
        asientosOcupados.add(asiento);

        // Reducimos los asientos disponibles
        asientosDisponibles--;

        return true;
    }

    // Muestra información resumida de la función
    public String mostrarInformacion() {
        return pelicula.getTitulo()
                + " | Horario: " + horario
                + " | Sala: " + capacidadSala
                + " | Disponibles: " + asientosDisponibles;
    }
}