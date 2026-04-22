package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("___________________");
        ReproductorGlobal rg1 = ReproductorGlobal.getInstancia();
        ReproductorGlobal rg2 = ReproductorGlobal.getInstancia();
        System.out.println( (rg1 == rg2));
        rg1.reproducir("Neon Lights");

        System.out.println("\n___________________");
        ContenidoAudioFactory factory = new CancionFactory();
        System.out.println(factory.crearContenido("la gropie").reproducir());
        factory = new PodcastFactory();
        System.out.println(factory.crearContenido("como hacerse millonario en 2 pasos").reproducir());
        factory = new AudioLibroFactory();
        System.out.println(factory.crearContenido("sicologia oscura").reproducir());

        System.out.println("\n___________________");
        PlayList sub = new PlayList("Electronica");
        sub.agregar(new HojaContenido("Neon Lights", 210));
        sub.agregar(new HojaContenido("Ocean Drive", 185));
        PlayList principal = new PlayList("Mis Favoritas");
        principal.agregar(sub);
        principal.agregar(new HojaContenido("Tech Talks", 3600));
        principal.mostrarEstructura("");

        System.out.println("\n___________________");
        Reproductor r = new ReproductorBase();
        r = new EfectoEcualizador(r);
        r = new EfectoGraves(r);
        r = new EfectoReduccionRuido(r);
        System.out.println(r.reproducir("la gropie"));

        System.out.println("\n___________________");
        Reproductor real = new ReproductorReal();
        System.out.println(new ProxyReproductor(real, "PREMIUM").reproducir("la gropie"));
        System.out.println(new ProxyReproductor(real, "GRATUITO").reproducir("la gropie"));
    }
}

