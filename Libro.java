import java.util.LinkedList;
import java.util.Queue;

public class Libro {
    private String isbn;
    private String titulo;
    private boolean disponible;
    private String categoria;
    private Queue<Usuario> colaReservas;

    public Libro(String isbn, String titulo, String categoria) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.categoria = categoria;
        this.disponible = true;
        this.colaReservas = new LinkedList<>(); 
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public String getCategoria() { return categoria; }
    public Queue<Usuario> getColaReservas() { return colaReservas; }
}