package ejercicio1;

public class ReporteLibro {
    public void generarReporte(Libro libro) {
        System.out.println("Reporte del Libro: " + libro.getTitulo() + " por " + libro.getAutor());
    }
}