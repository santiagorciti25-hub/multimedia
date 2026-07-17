package org.example;

public class Serie extends ContenidoMultimedia {

    private int numEpisodios;
    private int duracionPromedioEpisodio;

    public Serie(String titulo, String genero,
                 int numEpisodios,
                 int duracionPromedioEpisodio) {

        super(titulo, genero);

        this.numEpisodios = numEpisodios;
        this.duracionPromedioEpisodio = duracionPromedioEpisodio;
    }

    @Override
    public String obtenerTipoContenido() {
        return "Serie";
    }

    // Método exclusivo de Serie

    public int numeroDeEpisodios() {
        return numEpisodios;
    }

    @Override
    public void reproducir() {
        System.out.println(
                "Reproduciendo el primer episodio disponible de la serie: "
                        + getTitulo()
        );
    }

    @Override
    public int obtenerTiempoTotal() {
        return numEpisodios * duracionPromedioEpisodio;
    }

    @Override
    public void obtenerDatosParticulares() {
        System.out.println("--- Datos Particulares de Serie ---");
        System.out.println("Número de episodios: " + numEpisodios);
        System.out.println(
                "Duración promedio por episodio: "
                        + duracionPromedioEpisodio
                        + " min."
        );
    }
}