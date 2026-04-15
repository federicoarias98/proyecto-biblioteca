import java.util.LinkedList;
import java.util.Stack;

public class SistemaBiblioteca {
    // CAMBIO CORTE 2: El catálogo ahora es un Árbol (NodoArbol) en lugar de LinkedList
    private NodoArbol raizCatalogo; 
    private LinkedList<Usuario> usuarios; 
    private Stack<String> historial; 
    private String[] categoriasFijas; 

    public SistemaBiblioteca() {
        this.raizCatalogo = null;
        this.usuarios = new LinkedList<>();
        this.historial = new Stack<>();
        this.categoriasFijas = new String[]{"Ciencias", "Literatura", "Historia", "Tecnología"};
    }

    public String[] getCategorias() {
        return categoriasFijas;
    }

    // MÉTODOS DEL ÁRBORE (BST)
    public String registrarLibro(String isbn, String titulo, String categoria) {
        Libro nuevo = new Libro(isbn, titulo, categoria);
        raizCatalogo = insertarRecursivo(raizCatalogo, nuevo);
        historial.push("Registro en Árbol (BST): " + titulo);
        return "✅ Libro '" + titulo + "' registrado en el Árbol de Búsqueda.";
    }

    private NodoArbol insertarRecursivo(NodoArbol actual, Libro libro) {
        if (actual == null) {
            return new NodoArbol(libro);
        }
        // Comparación por ISBN para decidir rama izquierda o derecha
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
        historial.push("Registro Usuario: " + nombre);
        return "✅ Usuario '" + nombre + "' registrado con éxito.";
    }

    public String prestarLibro(String isbn, String idUsuario) {
        Libro libro = buscarLibroEnArbol(raizCatalogo, isbn); // Búsqueda O(log n)
        Usuario usuario = buscarUsuario(idUsuario);

        if (libro == null) return "❌ Error: Libro no encontrado en el Árbol.";
        if (usuario == null) return "❌ Error: Usuario no encontrado.";

        if (libro.isDisponible()) {
            libro.setDisponible(false);
            historial.push("Préstamo: '" + libro.getTitulo() + "' a " + usuario.getNombre());
            return "✅ Préstamo exitoso. Entregar a " + usuario.getNombre();
        } else {
            libro.getColaReservas().add(usuario);
            historial.push("Reserva (Cola): " + usuario.getNombre() + " espera '" + libro.getTitulo() + "'");
            return "⏳ Libro ocupado. " + usuario.getNombre() + " añadido a la cola de espera.";
        }
    }

    public String devolverLibro(String isbn) {
        Libro libro = buscarLibroEnArbol(raizCatalogo, isbn);
        if (libro == null) return "❌ Error: Libro no encontrado.";

        historial.push("Devolución: '" + libro.getTitulo() + "'");
        String mensaje = "✅ Libro '" + libro.getTitulo() + "' devuelto.\n";

        if (!libro.getColaReservas().isEmpty()) {
            Usuario siguiente = libro.getColaReservas().poll();
            historial.push("Asignación por Reserva: '" + libro.getTitulo() + "' a " + siguiente.getNombre());
            libro.setDisponible(false);
            mensaje += "🔔 ¡Atención! Asignado automáticamente de la cola a: " + siguiente.getNombre();
        } else {
            libro.setDisponible(true);
        }
        return mensaje;
    }

    public String obtenerHistorial() {
        if(historial.isEmpty()) return "No hay transacciones recientes.";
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