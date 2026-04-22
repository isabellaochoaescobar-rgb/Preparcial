package org.example;

public class PodcastFactory extends  ContenidoAudioFactory{
    public ContenidoAudio crearContenido(String titulo) {
        return new Podcast(titulo, "TechCast", 2, 5);
    }
}
