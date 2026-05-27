# Sistema Avanzado de Gestión de Biblioteca

Proyecto académico desarrollado en Java para la asignatura de **Estructura de Datos** de la Corporación Universitaria Iberoamericana. El sistema ha evolucionado a lo largo de tres cortes, integrando progresivamente estructuras lineales, un Árbol Binario de Búsqueda y, en su etapa final, un **Grafo de Interacciones** para modelar relaciones complejas entre usuarios y libros.

## Datos del Proyecto

| Campo | Detalle |
|---|---|
| **Autores** | Federico Arias Ruiz — Jerónimo Mayorca Arias |
| **Institución** | Corporación Universitaria Iberoamericana |
| **Asignatura** | Estructura de Datos |
| **Docente** | José Ruiz |
| **Fecha** | 27 de mayo de 2026 |

---

## Arquitectura de Estructuras de Datos

El sistema emplea un modelo híbrido que combina estructuras lineales y no lineales según la naturaleza de cada operación:

### Corte 3 — Grafos de Interacción *(etapa actual)*

- **Grafo Dirigido y Ponderado (`GrafoBiblioteca`):** Modela las relaciones activas entre usuarios y libros. Cada préstamo crea una **arista dirigida** del nodo Usuario al nodo Libro, con un peso que representa la intensidad de la interacción (número de préstamos). La devolución elimina la arista.
- **Lista de Adyacencia (`HashMap<String, List<Arista>>`):** Implementación elegida sobre la matriz de adyacencia por eficiencia en grafos dispersos — complejidad espacial $O(V + E)$ frente a $O(V^2)$.
- **Motor de recomendaciones:** Consultando los nodos adyacentes de un usuario se obtienen los libros con los que tiene interacción activa.

### Corte 2 — Árbol Binario de Búsqueda

- **BST (`NodoArbol`):** El catálogo se organiza por ISBN. Reduce la búsqueda de $O(n)$ a $O(\log n)$.
- **Recursividad:** Inserción y búsqueda implementadas de forma recursiva.

### Corte 1 — Estructuras Lineales

| Estructura | Uso | Complejidad clave |
|---|---|---|
| `Queue` / `LinkedList` (FIFO) | Cola de reservas por libro | Encolar/Desencolar: $O(1)$ |
| `Stack` (LIFO) | Historial de auditoría (últimas 10) | Push/Peek: $O(1)$ |
| `LinkedList` | Registro dinámico de usuarios | Inserción: $O(1)$ |
| `String[]` | Categorías inmutables | Acceso por índice: $O(1)$ |

---

## Archivos del Proyecto

```
proyecto-biblioteca/
├── Main.java               # Punto de entrada (SwingUtilities.invokeLater)
├── GUIBiblioteca.java      # Interfaz gráfica (javax.swing)
├── SistemaBiblioteca.java  # Controlador de lógica de negocio
├── GrafoBiblioteca.java    # Grafo dirigido y ponderado (Corte 3)
├── NodoArbol.java          # Nodo del árbol BST (Corte 2)
├── Libro.java              # Entidad libro con cola de reservas
└── Usuario.java            # Entidad usuario
```

---

## Requisitos del Sistema

- **Java:** JDK 17 o superior (probado con Eclipse Adoptium JDK 21).
- **Librerías:** Exclusivamente estándar de Java (`javax.swing`, `java.awt`, `java.util`).
- **IDE compatible:** VS Code, IntelliJ IDEA, Eclipse, NetBeans.

---

## Instrucciones de Ejecución

### Opción 1 — Desde un IDE
Abre el proyecto, selecciona `Main.java` y pulsa **Run**.

### Opción 2 — Desde la terminal (Windows PowerShell)

```powershell
# Compilar todos los archivos
javac -encoding UTF-8 *.java

# Ejecutar
java Main
```

> **Nota para Windows:** Si el comando `java` del sistema apunta a una instalación antigua o dañada, usa la ruta completa de la JDK instalada:
>
> ```powershell
> $jdk = "C:\Program Files\Eclipse Adoptium\jdk-21.0.7.6-hotspot\bin"
> & "$jdk\javac.exe" -encoding UTF-8 *.java
> & "$jdk\java.exe" Main
> ```

---

## Funcionalidades de la Interfaz

| Botón | Acción |
|---|---|
| 🌳 Insertar en Árbol | Registra un libro en el BST y lo agrega como nodo al grafo |
| 👤 Registrar Usuario | Da de alta un usuario y lo agrega como nodo al grafo |
| 🤝 Prestar (BST + Grafo) | Busca el libro en $O(\log n)$ y crea la arista en el grafo |
| ↩️ Devolver Libro | Libera el libro y elimina la arista del grafo |
| 🕸️ Ver Red de Interacciones | Consulta los nodos adyacentes de un usuario (préstamos activos) |
| 📋 Ver Auditoría (Pila) | Muestra las últimas 10 transacciones desde la pila LIFO |

---

## Conclusiones

1. **Cognitiva:** La incorporación de grafos transforma el sistema de un almacén estático a un ecosistema relacional y predictivo. La combinación BST + Grafo demuestra que la arquitectura debe responder a la naturaleza del problema de negocio.

2. **Procedimental:** Las listas de adyacencia son la opción óptima para grafos dispersos, mitigando el consumo de memoria frente a matrices cuadráticas.

3. **Actitudinal:** La gestión de relaciones entre usuarios y hábitos de lectura impone un compromiso de privacidad: el grafo se limita estrictamente a fines logísticos y de optimización del servicio.

---

## Repositorio

[https://github.com/FedeAriasDev/proyecto-biblioteca](https://github.com/FedeAriasDev/proyecto-biblioteca)
