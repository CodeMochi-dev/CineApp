package App;

import Service.CineService;

// Clase principal del programa
public class Main {
    public static void main(String[] args) {
        // Creamos el servicio principal del sistema
        CineService cineService = new CineService();

        // Iniciamos la aplicación
        cineService.iniciar();
    }
}