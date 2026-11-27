package com.ejercicios9_2.ejercicios9_2.dto;

public class libroDto {

        private Integer id;
        private String titulo;
        private String autor;
        private String isbn;
        private Integer anioPublicacion;
        private Boolean prestado;

        public libroDto(Integer id, String titulo, String autor,
                        String isbn, Integer anioPublicacion, Boolean prestado) {
            this.id = id;
            this.titulo = titulo;
            this.autor = autor;
            this.isbn = isbn;
            this.anioPublicacion = anioPublicacion;
            this.prestado = prestado;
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
}
