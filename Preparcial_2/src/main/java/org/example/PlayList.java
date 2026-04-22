package org.example;

import java.util.ArrayList;
import java.util.List;

public class PlayList implements ComponentePlayList{
    private String nombre;
    private List<ComponentePlayList> items = new ArrayList<>();
    public PlayList(String nombre) { this.nombre = nombre; }

    public void agregar(ComponentePlayList item)  {
        items.add(item);
    }
    public void eliminar(ComponentePlayList item) {
        items.remove(item);
    }


    @Override
    public int calculaDuracionTotal() {
        int total = 0;
        for (ComponentePlayList item : items) total += item.calculaDuracionTotal();
        return total;
    }

    public void mostrarEstructura(String indent) {
        System.out.println(indent + "[" + nombre + "] Total: " + calculaDuracionTotal() + "s");
        for (ComponentePlayList item : items) item.mostrarEstructura(indent + "   ");
    }
}
