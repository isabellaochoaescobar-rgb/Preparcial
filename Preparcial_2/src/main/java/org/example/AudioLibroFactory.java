package org.example;

public class AudioLibroFactory extends ContenidoAudioFactory{
    public ContenidoAudio crearContenido(String titulo) {
        return new AudioLibro(titulo, "Paulo Coelho", 25, "Carlos Perez");
    }
}
