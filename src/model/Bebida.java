
package model;

public class Bebida extends Producto {

    public Bebida(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public String obtenerTipo() {
        return "Bebida";
    }
}
