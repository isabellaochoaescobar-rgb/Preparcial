package org.example;

public class EfectoEcualizador extends EfectoDecorator{
    public EfectoEcualizador(Reproductor r) {
        super(r);
    }
    public String reproducir(String contenido) {
        return super.reproducir(contenido) + " [+ Ecualizador]";
    }
}
