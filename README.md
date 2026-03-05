# Sistema de Gestión de Biblioteca

Este proyecto es un prototipo funcional desarrollado en Java para la gestión de una biblioteca, implementando de manera práctica conceptos avanzados de estructuras de datos lineales.

## Datos del Proyecto

- **Autor:** Federico Arias Ruiz
- **Institución:** Corporación Universitaria Iberoamericana
- **Asignatura:** Estructura de Datos
- **Docente:** Jose Ruiz

## Arquitectura y Estructuras de Datos

El proyecto ha sido modularizado siguiendo los principios de Programación Orientada a Objetos y hace uso de las siguientes estructuras para optimizar el rendimiento:

1. **Listas Enlazadas (`LinkedList`):** Utilizadas para gestionar dinámicamente el catálogo de libros y el registro de usuarios, permitiendo inserciones en tiempo $O(1)$.
2. **Colas (`Queue` - FIFO):** Implementadas individualmente por cada libro para gestionar las reservas y listas de espera de manera justa (el primero en reservar es el primero en recibir).
3. **Pilas (`Stack` - LIFO):** Usadas para el módulo de auditoría y transacciones, permitiendo rastrear las últimas acciones realizadas (préstamos y devoluciones).
4. **Arreglos Estáticos (`Array`):** Empleados para mapear las categorías estáticas de la biblioteca, optimizando el uso de memoria para datos inmutables.

## Requisitos

- Java Development Kit (JDK) versión 8 o superior.
- IDE compatible (Visual Studio Code, IntelliJ IDEA o Eclipse).

## Ejecutar tu proyecto

Para ver todo funcionando:

1. Abre el archivo `Main.java`.
2. Arriba de `public static void main`, deberías ver un pequeño botón en VSC que dice **"Run"** o **"Debug"**. Haz clic en **Run**.
3. (Alternativa) Ve a la pestaña de "Terminal" arriba, selecciona "New Terminal" y escribe `javac *.java` seguido de `java Main`.

## Autoria

Federico Arias Ruiz
