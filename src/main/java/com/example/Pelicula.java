package com.example;

public class Pelicula {
    private final String ID;
    private final String titulo;
    private final String director;
    private final String anio;
    private final String genero;

    public Pelicula(String ID, String titulo, String director, String anio, String genero) {
        this.ID = ID;
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.genero = genero;
    }

    public String getID() {
        return ID;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDirector() {
        return director;
    }

    public String getAnio() {
        return anio;
    }

    public String getGenero() {
        return genero;
    }

    @Override
    public String toString() {
        return ID + " | " + titulo + " | " + director + " | " + anio + " | " + genero;
    }
}   