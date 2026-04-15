public class NodoArbol {
    Libro libro;
    NodoArbol izquierdo, derecho;

    public NodoArbol(Libro libro) {
        this.libro = libro;
        this.izquierdo = this.derecho = null;
    }
}