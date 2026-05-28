package ejercicio1;

public class PruebaLibro {

    public static void main(String[] args) {

        Libro libro = new Libro(
            "Cien Años de Soledad",
            "Gabriel García Márquez",
            "978-84-376-0494-7"
        );

        ReporteLibro reporte = new ReporteLibro();
        PersistenciaLibro persistencia = new PersistenciaLibro();

        System.out.println("--- Sistema de Biblioteca ---");

        reporte.generarReporte(libro);
        persistencia.guardar(libro);
    }
}