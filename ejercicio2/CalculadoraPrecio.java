package ejercicio2;

public class CalculadoraPrecio {
    public double calcularPrecioFinal(Producto producto, double impuesto) {
        return producto.getPrecioBase() + (producto.getPrecioBase() * impuesto);
    }
}