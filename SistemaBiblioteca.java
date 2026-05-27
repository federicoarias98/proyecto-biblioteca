import java.util.LinkedList;
import java.util.Stack;

public class SistemaBiblioteca {
    private NodoArbol raizCatalogo;
    private LinkedList<Usuario> usuarios;
    private Stack<String> historial;
    private String[] categoriasFijas;
    private GrafoBiblioteca grafoInteracciones;

    public SistemaBiblioteca() {
        this.raizCatalogo = null;
        this.usuarios = new LinkedList<>();
        this.historial = new Stack<>();
        this.categoriasFijas = new String[]{"Ciencias", "Literatura", "Historia", "Tecnología"};
        this.grafoInteracciones = new GrafoBiblioteca();
    }

    public String[] getCategorias() {
        return categoriasFijas;
    }

    public GrafoBiblioteca getGrafo() {
        return grafoInteracciones;
    }

    // MÉTODOS DEL ÁRBOL (BST)
    public String registrarLibro(String isbn, String titulo, String categoria) {
        Libro nuevo = new Libro(isbn, titulo, categoria);
        raizCatalogo = insertarRecursivo(raizCatalogo, nuevo);
        grafoInteracciones.agregarNodo(isbn);
        historial.push("Registro en Árbol (BST): " + titulo);
        return "✅ Libro '" + titulo + "' registrado en el Árbol de Búsqueda.";
    }

    private NodoArbol insertarRecursivo(NodoArbol actual, Libro libro) {
        if (actual == null) {
            return new NodoArbol(libro);
        }
        if (libro.getIsbn().compareTo(actual.libro.getIsbn()) < 0) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, libro);
        } else if (libro.getIsbn().compareTo(actual.libro.getIsbn()) > 0) {
            actual.derecho = insertarRecursivo(actual.derecho, libro);
        }
        return actual;
    }

    private Libro buscarLibroEnArbol(NodoArbol actual, String isbn) {
        if (actual == null || actual.libro.getIsbn().equals(isbn)) {
            return (actual != null) ? actual.libro : null;
        }
        if (isbn.compareTo(actual.libro.getIsbn()) < 0) {
            return buscarLibroEnArbol(actual.izquierdo, isbn);
        }
        return buscarLibroEnArbol(actual.derecho, isbn);
    }

    // MÉTODOS DE NEGOCIO
    public String registrarUsuario(String id, String nombre) {
        usuarios.add(new Usuario(id, nombre));
        grafoInteracciones.agregarNodo(id);
        historial.push("Registro Usuario: " + nombre);
        return "✅ Usuario '" + nombre + "' registrado con éxito.";
    }

    public String prestarLibro(String isbn, String idUsuario) {
        Libro libro = buscarLibroEnArbol(raizCatalogo, isbn);
        Usuario usuario = buscarUsuario(idUsuario);

        if (libro == null) return "❌ Error: Libro no encontrado en el Árbol.";
        if (usuario == null) return "❌ Error: Usuario no encontrado.";

        if (libro.isDisponible()) {
            libro.setDisponible(false);
            grafoInteracciones.agregarArista(idUsuario, isbn, 1);
            historial.push("Préstamo [Grafo]: '" + libro.getTitulo() + "' a " + usuario.getNombre());
            return "✅ Préstamo exitoso. Entregar a " + usuario.getNombre();
        } else {
            libro.getColaReservas().add(usuario);
            historial.push("Reserva (Cola): " + usuario.getNombre() + " espera '" + libro.getTitulo() + "'");
            return "⏳ Libro ocupado. " + usuario.getNombre() + " añadido a la cola de espera.";
        }
    }

    public String devolverLibro(String idUsuario, String isbn) {
        Libro libro = buscarLibroEnArbol(raizCatalogo, isbn);
        if (libro == null) return "❌ Error: Libro no encontrado.";

        grafoInteracciones.eliminarArista(idUsuario, isbn);
        historial.push("Devolución [Grafo]: '" + libro.getTitulo() + "' por usuario " + idUsuario);
        String mensaje = "✅ Libro '" + libro.getTitulo() + "' devuelto.\n";

        if (!libro.getColaReservas().isEmpty()) {
            Usuario siguiente = libro.getColaReservas().poll();
            grafoInteracciones.agregarArista(siguiente.getId(), isbn, 1);
            historial.push("Asignación por Reserva [Grafo]: '" + libro.getTitulo() + "' a " + siguiente.getNombre());
            libro.setDisponible(false);
            mensaje += "🔔 ¡Atención! Asignado automáticamente de la cola a: " + siguiente.getNombre();
        } else {
            libro.setDisponible(true);
        }
        return mensaje;
    }

    public String obtenerHistorial() {
        if (historial.isEmpty()) return "No hay transacciones recientes.";
        StringBuilder sb = new StringBuilder();
        int mostrados = 0;
        for (int i = historial.size() - 1; i >= 0 && mostrados < 10; i--) {
            sb.append("- ").append(historial.get(i)).append("\n");
            mostrados++;
        }
        return sb.toString();
    }

    private Usuario buscarUsuario(String id) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id)) return u;
        }
        return null;
    }
}
