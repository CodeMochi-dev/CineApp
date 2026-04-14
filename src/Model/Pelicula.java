package Model;

// Clase que representa una película
public class Pelicula {
    private String titulo;
    private int duracion; // duración en minutos

    // Constructor
    public Pelicula(String titulo, int duracion) {
        this.titulo = titulo;
        this.duracion = duracion;
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    // Método para mostrar información de la película
    public String mostrarInformacion() {
        return "Película: " + titulo + " | Duración: " + duracion + " minutos";
    }
}