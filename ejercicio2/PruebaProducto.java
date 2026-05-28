package ejercicio2;

public class PruebaProducto {

    public static void main(String[] args) {

        Producto producto =
                new Producto("Laptop Gamer", 3500);

        CalculadoraPrecio calculadora =
                new CalculadoraPrecio();

        GeneradorEtiqueta etiqueta =
                new GeneradorEtiqueta();

        double precioFinal =
                calculadora.calcularPrecioFinal(
                        producto,
                        0.19
                );

        System.out.println("--- Sistema de Productos ---");

        etiqueta.generarEtiqueta(producto);

        System.out.println(
            "Precio final con impuesto: $"
            + precioFinal
        );
    }
}