import java.util.*;

public class GrafoBiblioteca {
    // Lista de adyacencia: Cada nodo ID (String) tiene una lista de aristas hacia otros nodos
    private Map<String, List<Arista>> listaAdyacencia;

    public GrafoBiblioteca() {
        this.listaAdyacencia = new HashMap<>();
    }

    public static class Arista {
        private String destinoId;
        private int peso; // Puede representar número de préstamos o nivel de afinidad

        public Arista(String destinoId, int peso) {
            this.destinoId = destinoId;
            this.peso = peso;
        }

        public String getDestinoId() { return destinoId; }
        public int getPeso() { return peso; }
        public void incrementarPeso() { this.peso++; }
    }

    // Agregar un nodo (Usuario o Libro) al grafo
    public void agregarNodo(String id) {
        listaAdyacencia.putIfAbsent(id, new ArrayList<>());
    }

    // Conectar dos nodos (ej. Usuario realiza préstamo de un Libro)
    public void agregarArista(String origenId, String destinoId, int peso) {
        agregarNodo(origenId);
        agregarNodo(destinoId);
        
        // Verificar si la arista ya existe para incrementar peso, o crear una nueva
        List<Arista> aristas = listaAdyacencia.get(origenId);
        for (Arista a : aristas) {
            if (a.getDestinoId().equals(destinoId)) {
                a.incrementarPeso();
                return;
            }
        }
        aristas.add(new Arista(destinoId, peso));
    }

    // Eliminar conexión (ej. Devolución de libro)
    public void eliminarArista(String origenId, String destinoId) {
        if (listaAdyacencia.containsKey(origenId)) {
            listaAdyacencia.get(origenId).removeIf(arista -> arista.getDestinoId().equals(destinoId));
        }
    }

    // Obtener recomendaciones basadas en nodos adyacentes
    public List<String> obtenerAdyacentes(String id) {
        List<String> adyacentes = new ArrayList<>();
        if (listaAdyacencia.containsKey(id)) {
            for (Arista a : listaAdyacencia.get(id)) {
                adyacentes.add(a.getDestinoId());
            }
        }
        return adyacentes;
    }
}