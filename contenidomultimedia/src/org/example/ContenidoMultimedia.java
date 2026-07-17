package org.example;

public abstract class ContenidoMultimedia {

    private String titulo;
    private String genero;

    public ContenidoMultimedia(String titulo, String genero) {
        this.titulo = titulo;
        this.genero = genero;
    }

    // Getters

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    // Método normal porque la clase hija solo devolverá el nombre
    // del tipo de contenido.

    public abstract String obtenerTipoContenido();

    // Método normal porque todos los contenidos tienen estos datos.

    public void obtenerDatosGenerales() {
        System.out.println("--- Datos Generales ---");
        System.out.println("Título: " + titulo);
        System.out.println("Género: " + genero);
        System.out.println("Tipo: " + obtenerTipoContenido());
    }

    // Métodos abstractos

    public abstract void reproducir();

    public abstract int obtenerTiempoTotal();

    public abstract void obtenerDatosParticulares();

}