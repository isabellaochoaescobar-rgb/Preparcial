package org.example;

public class Podcast implements ContenidoAudio{
    private String titulo;
    private String autor;
    private int temporada;
    private int episodio;

    public Podcast(String titulo, String autor, int temporada, int episodio) {
        this.titulo    = titulo;
        this.autor     = autor;
        this.temporada = temporada;
        this.episodio  = episodio;
    }

    public String reproducir() {
        return "Podcast: " + titulo + " | Autor: " + autor + " | T" + temporada + "E" + episodio;
    }
}
