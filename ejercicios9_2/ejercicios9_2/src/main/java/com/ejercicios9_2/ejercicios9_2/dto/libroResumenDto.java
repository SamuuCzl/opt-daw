package com.ejercicios9_2.ejercicios9_2.dto;

public class libroResumenDto {
    private Integer id;
    private String titulo;

    public libroResumenDto(Integer id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }
}
