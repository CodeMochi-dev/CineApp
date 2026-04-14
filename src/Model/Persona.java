package Model;

// Clase base o clase padre
public class Persona {
    // Atributo privado para aplicar encapsulación
    private String nombre;

    // Constructor
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    // Getter para obtener el nombre
    public String getNombre() {
        return nombre;
    }

    // Método que puede ser reutilizado o sobrescrito por clases hijas
    public String mostrarInformacion() {
        return "Nombre: " + nombre;
    }
}