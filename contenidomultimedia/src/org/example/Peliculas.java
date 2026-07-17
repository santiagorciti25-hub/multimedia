package org.example;

public class Peliculas extends ContenidoMultimedia {

    private int duracion; // en minutos
    private String director;

    public Peliculas(String titulo, String genero,
                     int duracion, String director) {

        super(titulo, genero);

        this.duracion = duracion;
        this.director = director;
    }

    @Override
    public String obtenerTipoContenido() {
        return "Película";
    }

    @Override
    public void reproducir() {
        System.out.println(
                "Reproduciendo la película: "
                        + getTitulo()
                        + " (Disfruta la función)."
        );
    }

    @Override
    public int obtenerTiempoTotal() {
        return duracion;
    }

    @Override
    public void obtenerDatosParticulares() {
        System.out.println("--- Datos Particulares de Película ---");
        System.out.println("Director: " + director);
        System.out.println("Duración: " + duracion + " minutos.");
    }
}