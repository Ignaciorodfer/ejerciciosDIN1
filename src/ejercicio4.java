import java.nio.file.*;
import java.io.IOException;

public class ejercicio4 {
    public static void main(String[] args) {

        Path rutaBase = Paths.get(System.getProperty("user.dir"), "proyecto");


        Path src = rutaBase.resolve("src");
        Path docs = rutaBase.resolve("docs");
        Path resources = rutaBase.resolve("resources");

        try {

            crearCarpeta(rutaBase);


            crearCarpeta(src);
            crearCarpeta(docs);
            crearCarpeta(resources);

        } catch (IOException e) {
            System.out.println("Error al crear la estructurade carpetas: " );
        }
    }

    //
    private static void crearCarpeta(Path carpeta) throws IOException {
        if (Files.exists(carpeta)) {
            System.out.println("Ya existía: " + carpeta);
        } else {
            Files.createDirectories(carpeta);
            System.out.println("Creada: " + carpeta);
        }
    }
}
