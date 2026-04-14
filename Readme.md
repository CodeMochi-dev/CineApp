# Proyecto `CineApp` – Sistema de Cine por Consola

Este proyecto es una aplicación de consola que permite gestionar un pequeño cine, donde puedes:
- crear clientes
- registrar películas y funciones
- comprar entradas
- ver las entradas compradas por cliente
- ver un reporte de ventas

El sistema está desarrollado en **Java** siguiendo **POO**:
- clases y objetos
- encapsulación
- herencia
- polimorfismo
- colecciones (`List`)
- menus por consola
- manejo de errores con `try/catch` usando `Scanner`
- organización por paquetes

---

## 📁 Estructura del proyecto

```text
src/
├── app/
│   └── Main.java
├── model/
│   ├── Persona.java
│   ├── Cliente.java
│   ├── Pelicula.java
│   ├── Funcion.java
│   ├── Entrada.java
│   └── TipoEntrada.java
├── service/
│   └── CineService.java
└── util/
    └── InputUtil.java
```

Cada paquete tiene una responsabilidad específica:
- `app`: punto de entrada del programa.
- `model`: clases de dominio (clientes, entradas, funciones, etc).
- `service`: lógica principal del sistema.
- `util`: utilidades de entrada/salida por consola.

---

## 🧩 Arquitectura y diseño

El sistema modela un cine donde:
- un **cliente** compra **entradas** para una **función**.
- cada entrada tiene **tipo** (NORMAL, ESTUDIANTE, ADULTO_MAYOR) y **precio**.
- la **función** controla:
  - la película
  - horario
  - capacidad
  - asientos disponibles
  - asientos ocupados

Toda la lógica de interacción con el usuario vive en `CineService`, mientras que `Main` solo inicia el programa.

---

## 📚 Archivos principales

### 🟠 `app/Main.java`

Punto de entrada del programa. Solo crea una instancia de `CineService` y llama a `iniciar()` para mostrar el menú.

```java
public class Main {
    public static void main(String[] args) {
        CineService cineService = new CineService();
        cineService.iniciar();
    }
}
```

### 🟠 `model/Persona.java`

Clase base de personas del sistema. Representa una persona genérica con nombre.

```java
public class Persona {
    private String nombre;
}
```

- Usa **encapsulación**: atributo `private` y getter.
- Sirve de **clase padre** para `Cliente`.

### 🟠 `model/Cliente.java`

Representa un cliente del cine, que compra entradas.

```java
public class Cliente extends Persona {

    private List<Entrada> entradas;

    public Cliente(String nombre) {
        super(nombre);
        this.entradas = new ArrayList<>();
    }

    public void agregarEntrada(Entrada entrada) {
        entradas.add(entrada);
    }

    @Override
    public String mostrarInformacion() {
        return "Cliente: " + getNombre();
    }
}
```

- **Herencia**: `Cliente extends Persona`.
- Guarda las entradas en una `List<Entrada>`.
- Usa `@Override` para personalizar el texto de información.

### 🟠 `model/Pelicula.java`

Modela una película de cine.

```java
public class Pelicula {
    private String titulo;
    private int duracion;

    public String mostrarInformacion() {
        return "Película: " + titulo + " | Duración: " + duracion + " min";
    }
}
```

### 🟠 `model/Funcion.java`

Representa una función de cine (una película en un horario con asientos).

```java
public class Funcion {
    private Pelicula pelicula;
    private String horario;
    private int capacidadSala;
    private int asientosDisponibles;
    private List<Entrada> entradasVendidas;
    private List<Integer> asientosOcupados;
}
```

La función:
- valida si hay **asientos disponibles**.
- valida si un **asiento está libre**.
- guarda las entradas vendidas.

### 🟠 `model/Entrada.java`

Representa una compra concreta de entrada.

```java
public class Entrada {
    private Cliente cliente;
    private Funcion funcion;
    private int numeroAsiento;
    private TipoEntrada tipoEntrada;
    private double precio;
}
```

Cada entrada guarda:
- quién la compró (`Cliente`)
- para qué función (`Funcion`)
- el asiento
- el tipo (NORMAL, ESTUDIANTE, ADULTO_MAYOR)
- el precio calculado

### 🟠 `model/TipoEntrada.java`

`enum` que define los tipos de entrada posibles.

```java
public enum TipoEntrada {
    NORMAL,
    ESTUDIANTE,
    ADULTO_MAYOR
}
```

Permite elegir el tipo de entrada de forma segura, sin usar cadenas directamente.

### 🟠 `util/InputUtil.java`

Clase de utilidad para leer datos desde la consola, usando `Scanner` y `try/catch`.

```java
public class InputUtil {

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                ...
            } catch (InputMismatchException e) {
                // maneja error de entrada
            }
        }
    }

    public static String leerTexto(String mensaje) {
        ...
    }
}
```

- Validación propia de `Scanner` para evitar que el programa se rompa.
- Manejo de excepciones con `try/catch`.

### 🟠 `service/CineService.java`

Clase principal que implementa:
- menú por consola
- lógica de compra
- reporte de ventas
- gestión de listas

#### Funciones principales

- `iniciar()`:
  - menú con `do-while` y `switch`.
  - opciones:
    - 1) Crear cliente
    - 2) Ver cartelera
    - 3) Comprar entrada
    - 4) Ver entradas del cliente
    - 5) Ver reporte de ventas
    - 0) Salir

- `crearCliente()`:
  - pide nombre
  - crea cliente
  - lo agrega a la lista

- `verCartelera()`:
  - recorre `List<Funcion>` y muestra información de cada función

- `comprarEntrada()`:
  1. elige cliente
  2. elige función
  3. valida asientos disponibles
  4. elige tipo de entrada (Normal, Estudiante, Adulto Mayor)
  5. calcula precio según tipo
  6. crea `Entrada`
  7. guarda la entrada en la función y en el cliente

- `verEntradasDelCliente()`:
  - muestra entradas compradas por un cliente específico

- `mostrarReporteVentas()`:
  - recorre todas las entradas vendidas
  - calcula:
    - total de entradas
    - cantidad por tipo
    - total recaudado

- `cargarFuncionesIniciales()`:
  - inicializa algunas funciones para probar el sistema.

---

## ⚙️ Funcionalidades principales

- ✅ Crear clientes
- ✅ Registrar películas y funciones
- ✅ Comprar entradas con validación de asientos
- ✅ No vender asientos repetidos ni cuando ya no hay espacio
- ✅ Tipo de entrada: `NORMAL`, `ESTUDIANTE`, `ADULTO_MAYOR`
- ✅ Precio calculado según tipo de entrada
- ✅ Reporte de ventas (total entradas, por tipo y total recaudado)
- ✅ Validación de errores de entrada del usuario (`try/catch`)

---

## 💡 Skills evaluadas

- POO: clases, objetos, encapsulación, herencia, polimorfismo
- Colecciones: `List` para clientes, funciones y entradas
- Estructura por paquetes
- Menús por consola con `Scanner`
- Bucles y condicionales (`do-while`, `for`, `if`, `switch`)
- Manejo de errores con `try/catch`
- Presentación de información clara en consola

---

## ▶️ Cómo ejecutar

1. Asegúrate de tener `src` correctamente configurado como raíz de fuentes (`Source Root`) en IntelliJ.
2. Copia los archivos a sus paquetes correspondientes:
   - `app/`
   - `model/`
   - `service/`
   - `util/`
3. Abre `Main.java` y ejecuta el método `main()`.
4. Sigue el menú por consola paso a paso.

---

## 📝 Notas para el evaluador

El sistema sigue principios de diseño simple:
- separación de responsabilidades por paquetes
- lógica de negocio concentrada en `CineService`
- uso de `enum` para tipos de entrada
- reporte de ventas basado en recorrido de listas
- código autoexplicativo con comentarios y nombres de métodos claros.