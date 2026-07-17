import org.example.*;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<ContenidoMultimedia> inventario = new ArrayList<>();

        inventario.add(
                new Peliculas(
                        "Inception",
                        "Sci-Fi",
                        148,
                        "Christopher Nolan"
                )
        );

        inventario.add(
                new Serie(
                        "Breaking Bad",
                        "Drama",
                        62,
                        47
                )
        );

        inventario.add(
                new PodCast(
                        "Tecnología Hoy",
                        "Tecnología",
                        "Juan Pérez",
                        60
                )
        );

        System.out.println("=== PRUEBA DE MÉTODOS ===\n");

        for (ContenidoMultimedia contenido : inventario) {

            System.out.println(
                    "Tipo: " + contenido.obtenerTipoContenido()
            );

            contenido.obtenerDatosGenerales();

            contenido.obtenerDatosParticulares();

            System.out.println(
                    "Tiempo total de reproducción: "
                            + contenido.obtenerTiempoTotal()
                            + " minutos."
            );

            if (contenido instanceof Serie) {

                Serie miSerie = (Serie) contenido;

                System.out.println(
                        "-> [Exclusivo Serie] Número de episodios: "
                                + miSerie.numeroDeEpisodios()
                );
            }

            contenido.reproducir();

            System.out.println("---------------------------------\n");
        }
    }
}