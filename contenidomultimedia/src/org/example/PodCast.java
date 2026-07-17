package org.example;

public class PodCast extends ContenidoMultimedia {

    private String presentador;
    private int duracion;

    public PodCast(String titulo, String genero,
                   String presentador, int duracion) {

        super(titulo, genero);

        this.presentador = presentador;
        this.duracion = duracion;
    }

    @Override
    public String obtenerTipoContenido() {
        return "Podcast";
    }

    @Override
    public void reproducir() {
        System.out.println(
                "Reproduciendo el podcast: " + getTitulo()
        );
    }

    @Override
    public int obtenerTiempoTotal() {
        return duracion;
    }

    @Override
    public void obtenerDatosParticulares() {
        System.out.println("--- Datos Particulares de Podcast ---");
        System.out.println("Presentador: " + presentador);
        System.out.println("Duración: " + duracion + " minutos.");
    }
}