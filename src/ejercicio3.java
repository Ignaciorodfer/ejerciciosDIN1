import java.nio.file.*;
import java.io.IOException;

public class ejercicio3 {
    public static void main(String[] args) {
        // Definimos rutas
        Path carpetaPruebas = Paths.get("pruebas");
        Path carpetaRespaldo = Paths.get("respaldo");

        try {
            // Crear carpeta respaldo si no existe
            if (!Files.exists(carpetaRespaldo)) {
                Files.createDirectory(carpetaRespaldo);
                System.out.println("Carpeta 'respaldo' creada.");
            }

            // Recorrer archivos de la carpeta pruebas
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(carpetaPruebas)) {
                for (Path fichero : stream) {
                    Path destino = carpetaRespaldo.resolve(fichero.getFileName());

                    if (Files.exists(destino)) {
                        System.out.println("Ignorado (ya existe): " + fichero.getFileName());
                    } else {
                        Files.copy(fichero, destino);
                        System.out.println("Copiado: " + fichero.getFileName());
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error en el backup: " + e.getMessage());
        }
    }
}
