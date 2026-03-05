import java.util.LinkedList;
import java.util.Stack;

public class SistemaBiblioteca {
    private LinkedList<Libro> catalogo;       
    private LinkedList<Usuario> usuarios;     
    private Stack<String> historial;          
    private String[] categoriasFijas;         

    public SistemaBiblioteca() {
        catalogo = new LinkedList<>();
        usuarios = new LinkedList<>();
        historial = new Stack<>();
        categoriasFijas = new String[]{"Ciencias", "Literatura", "Historia", "Tecnología"};
    }

    public String[] getCategorias() {
        return categoriasFijas;
    }

    public String registrarLibro(String isbn, String titulo, String categoria) {
        Libro nuevo = new Libro(isbn, titulo, categoria);
        catalogo.add(nuevo);
        historial.push("Registro Libro: " + titulo);
        return "✅ Libro '" + titulo + "' registrado en " + categoria + ".";
    }

    public String registrarUsuario(String id, String nombre) {
        usuarios.add(new Usuario(id, nombre));
        historial.push("Registro Usuario: " + nombre);
        return "✅ Usuario '" + nombre + "' registrado con éxito.";
    }

    public String prestarLibro(String isbn, String idUsuario) {
        Libro libro = buscarLibro(isbn);
        Usuario usuario = buscarUsuario(idUsuario);

        if (libro == null) return "❌ Error: Libro no encontrado.";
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
        Libro libro = buscarLibro(isbn);
        if (libro == null) return "❌ Error: Libro no encontrado.";

        historial.push("Devolución: '" + libro.getTitulo() + "'");
        String mensaje = "✅ Libro '" + libro.getTitulo() + "' devuelto a la biblioteca.\n";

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
        // Mostramos las últimas 10 acciones (LIFO)
        for (int i = historial.size() - 1; i >= 0 && mostrados < 10; i--) {
            sb.append("- ").append(historial.get(i)).append("\n");
            mostrados++;
        }
        return sb.toString();
    }

    private Libro buscarLibro(String isbn) {
        for (Libro l : catalogo) {
            if (l.getIsbn().equals(isbn)) return l;
        }
        return null;
    }

    private Usuario buscarUsuario(String id) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id)) return u;
        }
        return null;
    }
}