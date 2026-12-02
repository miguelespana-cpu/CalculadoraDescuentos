# Diagrama de clases UML

## Proyecto Calculadora de Descuentos

```mermaid
classDiagram

    class Producto {
        <<abstract>>
        #String nombre
        #double precio
        +Producto(String nombre, double precio)
        +getNombre() String
        +getPrecio() double
        +obtenerTipo()* String
    }

    class Bebida {
        +Bebida(String nombre, double precio)
        +obtenerTipo() String
    }

    class Comida {
        +Comida(String nombre, double precio)
        +obtenerTipo() String
    }

    class ReglaDescuento {
        <<interface>>
        +calcularDescuento(double total) double
    }

    class DescuentoService {
        -ReglaDescuento regla
        +DescuentoService(ReglaDescuento regla)
        +obtenerDescuento(double total) double
        +calcularTotalFinal(double total) double
    }

    class ConexionBD {
        -String URL
        +conectar() Connection
    }

    class BaseDatosService {
        +probarConexion() String
        +guardarDescuento(double, double, double) void
    }

    class VentanaPrincipal {
        -JTextField campoMonto
        -JTextArea areaResultado
        -JButton botonCalcular
        -DescuentoService descuentoService
        -BaseDatosService baseDatosService
        +VentanaPrincipal()
        -calcularDescuento() void
    }

    class Main {
        +main(String[] args) void
    }

    Producto <|-- Bebida
    Producto <|-- Comida
    ReglaDescuento <|.. DescuentoService : utiliza
    DescuentoService --> ReglaDescuento
    VentanaPrincipal --> DescuentoService
    VentanaPrincipal --> BaseDatosService
    BaseDatosService --> ConexionBD
    Main --> VentanaPrincipal
```
