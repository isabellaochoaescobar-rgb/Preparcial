package org.example;

public class AudioLibro implements ContenidoAudio{
    private String titulo;
    private String autor;
    private int capitulos;
    private String narrador;

    public AudioLibro(String titulo, String autor, int capitulos, String narrador) {
        this.titulo    = titulo;
        this.autor     = autor;
        this.capitulos = capitulos;
        this.narrador  = narrador;
    }

    public String reproducir() {
        return "Audiolibro: " + titulo + " | Autor: " + autor + " | Capitulos: " + capitulos + " | Narrador: " + narrador;
    }
}
