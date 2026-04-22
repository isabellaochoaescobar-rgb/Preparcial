package org.example;

public class ProxyReproductor implements Reproductor{
    private Reproductor reproductorReal;
    private String tipoUsuario;
    public ProxyReproductor(Reproductor r, String tipoUsuario) {
        this.reproductorReal = r; this.tipoUsuario = tipoUsuario;
    }
    public String reproducir(String contenido) {
        if (tipoUsuario.equals("GRATUITO"))
            return "PUBLICIDAD ... " + reproductorReal.reproducir(contenido) + " ... PUBLICIDAD";
        return reproductorReal.reproducir(contenido);
    }
}

