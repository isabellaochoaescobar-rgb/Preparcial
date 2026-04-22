package org.example;

public class EfectoGraves extends EfectoDecorator {
    public EfectoGraves(Reproductor r) {
        super(r);
    }
    public String reproducir(String contenido) {
        return super.reproducir(contenido) + " [+ Graves]";
    }
}
