# Sistema de Gestión de Biblioteca

Este proyecto es la evolución de un prototipo funcional desarrollado en Java para la gestión de una biblioteca. En esta segunda fase, el sistema migra de una gestión puramente lineal a una **arquitectura basada en estructuras de datos no lineales (Árboles)**, optimizando drásticamente la eficiencia en la búsqueda, inserción y organización de la información.

## Datos del Proyecto

- **Autor:** Federico Arias Ruiz - Jeronimo Mayorca Arias
- **Institución:** Corporación Universitaria Iberoamericana
- **Asignatura:** Estructura de Datos
- **Docente:** Jose Ruiz
- **Fecha:** 15 de abril de 2026

## Arquitectura y Estructuras de Datos

El sistema utiliza un modelo híbrido que combina estructuras lineales y no lineales para garantizar el mejor rendimiento según la operación:

### 1. Estructuras No Lineales (Optimización de Búsqueda)

- **Árbol Binario de Búsqueda (BST):** El catálogo de libros se gestiona mediante un árbol organizado por **ISBN**. Esto permite pasar de una complejidad de búsqueda lineal $O(n)$ a una logarítmica $O(\log n)$, asegurando respuestas casi instantáneas sin importar el tamaño del inventario.
- **Recursividad:** Se implementan algoritmos recursivos para la navegación, inserción y búsqueda de nodos, siguiendo los estándares de la teoría de grafos y árboles.

### 2. Estructuras Lineales (Gestión de Procesos)

- **Colas (`Queue` - FIFO):** Cada nodo del árbol (cada `Libro`) posee su propia cola de reservas. Esto garantiza que la asignación de libros prestados sea justa, siguiendo estrictamente el orden de llegada.
- **Pilas (`Stack` - LIFO):** El sistema mantiene un registro de transacciones mediante una pila, permitiendo realizar auditorías de las últimas 10 acciones realizadas (préstamos, devoluciones o registros).
- **Listas Enlazadas (`LinkedList`):** Utilizadas para el registro dinámico de usuarios, permitiendo un crecimiento constante sin necesidad de redimensionar bloques de memoria.
- **Arreglos Estáticos (`Array`):** Empleados para las categorías inmutables de la biblioteca (Ciencias, Literatura, Historia, Tecnología), optimizando la velocidad de acceso por índice.

## Requisitos del Sistema

- **Lenguaje:** Java 8 o superior.
- **Entorno:** Compatible con Visual Studio Code, IntelliJ IDEA, Eclipse o NetBeans.
- **Librerías:** Utiliza exclusivamente librerías estándar de Java (`Swing`, `AWT`, `util`).

## Instrucciones de Ejecución

Para ejecutar el sistema completo con la nueva interfaz de gestión de árboles:

1. Asegúrese de tener todos los archivos en el mismo directorio raíz:
   - `Main.java`
   - `Libro.java`
   - `Usuario.java`
   - `NodoArbol.java` (Nueva clase de estructura)
   - `SistemaBiblioteca.java` (Lógica de árbol y procesos)
   - `GUIBiblioteca.java` (Interfaz gráfica actualizada)
2. Abra el archivo `Main.java`.
3. Utilice el botón **"Run"** en su IDE o ejecute los siguientes comandos en la terminal:
   ```bash
   javac *.java
   java Main
   ```

## Conclusiones del Corte 2

La migración hacia estructuras de datos no lineales representa una mejora crítica en la escalabilidad del software. Mientras que las listas lineales son útiles para registros pequeños, los **Árboles de Búsqueda** son la base de los sistemas modernos de bases de datos. Con esta implementación, el sistema no solo es funcional, sino algorítmicamente eficiente y éticamente responsable con el manejo y la rapidez de acceso a los datos de los usuarios.

## Autoría

**Federico Arias Ruiz** _Estudiante de Ingeniería de Software_ _Corporación Universitaria Iberoamericana_
