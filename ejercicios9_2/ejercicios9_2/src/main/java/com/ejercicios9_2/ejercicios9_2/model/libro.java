package com.ejercicios9_2.ejercicios9_2.model;

public class libro {

    private Integer id;
    private String titulo;
    private String autor;
    private String isbn;
    private Integer anioPublicacion;
    private Boolean prestado;
    private String notasInternas;

    public libro(Integer id, String titulo, String autor, String isbn,
                 Integer anioPublicacion, String notasInternas) {

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }

        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El autor no puede estar vacío");
        }

        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("El ISBN no puede estar vacío");
        }

        if (anioPublicacion <= 0) {
            throw new IllegalArgumentException("El año de publicación no es válido");
        }

        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anioPublicacion = anioPublicacion;
        this.prestado = false;
        this.notasInternas = notasInternas;
    }

    public void prestar() {
        if (prestado) {
            throw new IllegalStateException("El libro ya está prestado");
        }
        prestado = true;
    }

    public void devolver() {
        if (!prestado) {
            throw new IllegalStateException("El libro no está prestado");
        }
        prestado = false;
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }

    public Boolean isPrestado() {
        return prestado;
    }

    public String getNotasInternas() {
        return notasInternas;
    }
}
