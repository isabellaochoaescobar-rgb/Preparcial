package org.example;

public class HojaContenido implements ComponentePlayList{
    private String nombre;
    private int duracion;
    public HojaContenido(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }
    public int calculaDuracionTotal() {
        return duracion;
    }
    public void mostrarEstructura(String indent) {
        System.out.println(indent + "- " + nombre + " (" + duracion + "s)");
    }
}
