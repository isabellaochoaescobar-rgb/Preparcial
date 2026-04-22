package org.example;

public class EfectoReduccionRuido extends EfectoDecorator{
    public EfectoReduccionRuido(Reproductor r) {
        super(r);
    }
    public String reproducir(String contenido) {
        return super.reproducir(contenido) + " [+ Reduccion Ruido]";
    }
}
