package org.example;

public class Cancion implements ContenidoAudio{
    private String titulo;
    private String artista;
    private String album;
    private int bpm;

    public Cancion(String titulo, String artista, String album, int bpm) {
            this.titulo   = titulo;
            this.artista  = artista;
            this.album    = album;
            this.bpm      = bpm;
        }

        public String reproducir() {
            return "Cancion: " + titulo + " | Artista: " + artista + " | Album: " + album + " | BPM: " + bpm;
        }
}

