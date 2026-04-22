package org.example;

public class CancionFactory  extends  ContenidoAudioFactory{
    public ContenidoAudio crearContenido(String titulo) {
        return new Cancion(titulo, "DJ Wave", "Neon Album", 128);
    }
}

