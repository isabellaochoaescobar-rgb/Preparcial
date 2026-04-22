package org.example;

public abstract class EfectoDecorator implements Reproductor{
    protected Reproductor reproductor;
    public EfectoDecorator(Reproductor r) {
        this.reproductor = r;
    }
    public String reproducir(String contenido) {
        return reproductor.reproducir(contenido);
    }
}
