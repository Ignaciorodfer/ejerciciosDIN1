import java.nio.file.*;
import java.io.IOException;

public class ejercicio5 {
    public static void main(String[] args) {
        Path carpetaEntrada = Paths.get("entrada");
        Path carpetaTextos = Paths.get("textos");
        Path carpetaImagenes = Paths.get("imagenes");

        try {
            // Crear carpetas de destino si no existen
            Files.createDirectories(carpetaTextos);
            Files.createDirectories(carpetaImagenes);

            // Recorrer archivos de la carpeta entrada
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(carpetaEntrada)) {
                for (Path archivo : stream) {
                    if (Files.isRegularFile(archivo)) {
                        String nombre = archivo.getFileName().toString();
                        Path destino = null;

                        if (nombre.endsWith(".txt")) {
                            destino = carpetaTextos.resolve(archivo.getFileName());
                        } else if (nombre.endsWith(".jpg")) {
                            destino = carpetaImagenes.resolve(archivo.getFileName());
                        }

                        if (destino != null) {
                            Files.move(archivo, destino, StandardCopyOption.REPLACE_EXISTING);
                            System.out.println("Movido: " + archivo.getFileName() + " → " + destino);
                        } else {
                            System.out.println("Ignorado: " + archivo.getFileName());
                        }
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error al organizar archivos");
        }
    }
}

