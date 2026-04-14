package Model;

// Clase que representa una entrada de cine
public class Entrada {
    private Cliente cliente;
    private Funcion funcion;
    private int numeroAsiento;
    private TipoEntrada tipoEntrada;
    private double precio;

    // Constructor
    public Entrada(Cliente cliente, Funcion funcion, int numeroAsiento, TipoEntrada tipoEntrada, double precio) {
        this.cliente = cliente;
        this.funcion = funcion;
        this.numeroAsiento = numeroAsiento;
        this.tipoEntrada = tipoEntrada;
        this.precio = precio;
    }

    // Getters
    public Cliente getCliente() {
        return cliente;
    }

    public Funcion getFuncion() {
        return funcion;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    public TipoEntrada getTipoEntrada() {
        return tipoEntrada;
    }

    public double getPrecio() {
        return precio;
    }

    // Método para mostrar el resumen de la entrada
    public String mostrarResumen() {
        return "Entrada -> Cliente: " + cliente.getNombre()
                + " | Película: " + funcion.getPelicula().getTitulo()
                + " | Horario: " + funcion.getHorario()
                + " | Asiento: " + numeroAsiento
                + " | Tipo: " + tipoEntrada
                + " | Precio: $" + precio;
    }
}