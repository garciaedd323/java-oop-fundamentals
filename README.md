# Java OOP Fundamentals

My Java learning projects: from basic console exercises to small object-oriented models with inheritance, abstract classes and interfaces.

[![Build](https://github.com/garciaedd323/java-oop-fundamentals/actions/workflows/build.yml/badge.svg)](https://github.com/garciaedd323/java-oop-fundamentals/actions/workflows/build.yml)

## Object-oriented projects

| Package | Domain | OOP concepts |
|---|---|---|
| `com.almacen` | Store with products, sellers, customers and sales | Multi-level inheritance, composition and aggregation, encapsulation. Designed first as a [UML class diagram](#uml-class-diagram) |
| `com.catalogo` | Product catalog (books, comics, electronics) | Interfaces (`IProducto`, `ILibro`, `IElectronico`), abstract class implementing an interface |
| `com.zoologico` | Zoo of mammals (lions, tigers, wolves, dogs…) | Abstract class hierarchy (`Mamifero` → `Felino` / `Canino`), polymorphism, method overriding |
| `com.compania` | Company with employees, managers and customers | Inheritance chain (`Persona` → `Empleado` → `Gerente`) |
| `com.verduleria` | Grocery store (fruit, dairy, cleaning products) | Inheritance and specialized attributes per product type |
| `OrdenCompra` | Purchase orders with customer and products | Object relationships, arrays of objects, `static` counter for order IDs |
| `com.tienda` | Shop app with a product model | Packages (`app` / `modelo`), separation of model and program |
| `Animal`, `Gato`, `Perro` | First approach to inheritance | Abstract class, overriding |

## Console exercises

Small programs in `src/` that practice the basics: variables and primitive types, conditionals, loops, arrays and matrices, strings and user input with `Scanner`.

Examples: `EstadisticoNumeros` (statistics of a list of numbers), `BuscarMatrizNumero` (search in a matrix), `HistogramaImprimir` (text histogram), `OcurrenciasDelNumero` (most frequent number), `NotaAlumnosPromedio` (grade average), `TiendaDeBarrio` (shop with parallel arrays), `HacerUnaSIlla` and `ImprimirUnaX` (drawing shapes with loops).

## UML class diagram

The `com.almacen` model, designed before coding (source: [`clases.puml`](clases.puml)):

```mermaid
classDiagram
    Persona <|-- Vendedor
    Persona <|-- Cliente
    Producto <|-- Alimenticio
    Alimenticio <|-- Perecedero
    Alimenticio <|-- NoPerecedero
    Producto <|-- Limpieza
    Almacen "1" o-- "*" Producto : sells
    Almacen "1" o-- "2" Vendedor : employs
    Vendedor "1" -- "*" Venta : makes
    Cliente "1" -- "*" Venta : buys
    Venta "1" *-- "1..*" DetalleVenta : contains
    DetalleVenta "*" -- "1" Producto : refers to

    class Persona {
        -String nombre
        -String apellido
    }
    class Vendedor {
        -int vendedorId
        -String tipoVendedor
        +cantidadVenta()
    }
    class Cliente {
        -int clienteId
        -double carteraDisponible
    }
    class Producto {
        -int productoId
        -String nombre
        -int inventario
        -double precio
        +precioInventario()
    }
    class Venta {
        -Date fecha
        -double total
        +calcularTotal()
    }
    class DetalleVenta {
        -int cantidad
        -double subtotal
    }
```

## How to run

Requires Java 17 or later. Open the folder in IntelliJ IDEA and run any class with a `main` method, or use the command line:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.almacen.Main
```

Most console exercises ask for input with `Scanner`, so run them in a terminal.

## Next steps

- Add JUnit 5 tests for the business logic (`precioInventario()`, `calcularTotal()`).
- Move to a Maven or Gradle project structure.
- Use these skills for API test automation with Rest Assured.
