
package service;

public class DescuentoService {

    private final ReglaDescuento regla;

    public DescuentoService(ReglaDescuento regla) {
        this.regla = regla;
    }

    public double obtenerDescuento(double total) {
        return regla.calcularDescuento(total);
    }

    public double calcularTotalFinal(double total) {
        return total - obtenerDescuento(total);
    }
}
