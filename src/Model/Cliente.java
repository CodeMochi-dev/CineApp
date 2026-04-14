package Model;

import java.util.ArrayList;
import java.util.List;

// Cliente hereda de Persona
public class Cliente extends Persona {

    // Lista para guardar las entradas compradas por el cliente
    private List<Entrada> entradas;

    // Constructor
    public Cliente(String nombre) {
        // Llama al constructor de la clase padre
        super(nombre);
        this.entradas = new ArrayList<>();
    }

    // Método para agregar una entrada a la lista del cliente
    public void agregarEntrada(Entrada entrada) {
        entradas.add(entrada);
    }

    // Getter para obtener las entradas
    public List<Entrada> getEntradas() {
        return entradas;
    }

    // Sobrescribimos el método de la clase padre
    @Override
    public String mostrarInformacion() {
        return "Cliente: " + getNombre();
    }
}