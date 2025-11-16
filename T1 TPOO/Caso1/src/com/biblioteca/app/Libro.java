package com.biblioteca.app;

public class Libro {
    private String titulo;
    private int año;
    private String isbn;
    private Autor autor;

    // Constructor sin ISBN (sobrecarga)
    public Libro(String titulo, Autor autor, int año) {
        if (titulo == null || titulo.isEmpty()) {
            throw new IllegalArgumentException("Error: el título del libro no puede estar vacío.");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
    }

    // Constructor con ISBN (sobrecarga)
    public Libro(String titulo, Autor autor, int año, String isbn) {
        this(titulo, autor, año);
        this.isbn = isbn;
    }

    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Año: " + año);
        if (isbn != null) {
            System.out.println("ISBN: " + isbn);
        } else {
            System.out.println("ISBN: No registrado");
        }
        if (autor != null) {
            autor.mostrarInfo();
        }
        System.out.println("-------------------------------");
    }
}