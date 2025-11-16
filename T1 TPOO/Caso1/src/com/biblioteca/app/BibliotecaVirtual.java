package com.biblioteca.app;

public class BibliotecaVirtual {
    public static void main(String[] args) {
        // Crear autores
        Autor autor1 = new Autor("Gabriel García Márquez", "Colombiana");
        Autor autor2 = new Autor("Miguel de Cervantes", "Española");

        // Registrar libros (uno sin ISBN y otro con ISBN)
        Libro libro1 = new Libro("Cien Años de Soledad", autor1, 1967);
        Libro libro2 = new Libro("El Quijote", autor2, 1605, "978-84-376-0494-7");

        // Mostrar información
        libro1.mostrarInfo();
        libro2.mostrarInfo();

        // Ejemplo de manejo de error (título vacío)
        try {
            var libroInvalido = new Libro("", autor1, 2020);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}