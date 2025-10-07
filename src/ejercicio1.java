import java.nio.file.*;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Introduce una ruta: ");
        String entrada = sc.nextLine();


        Path ruta = Paths.get(entrada);


        boolean exists = Files.exists(ruta);
        boolean isDirectory = Files.isDirectory(ruta);

        if (exists && isDirectory) {
            System.out.println("La ruta existe y es un directorio.");
            System.out.println("Contenido del directorio:");


            try (DirectoryStream<Path> stream = Files.newDirectoryStream(ruta)) {
                for (Path p : stream) {
                    if (Files.isDirectory(p)) {
                        System.out.println("[DIR ] " + p.getFileName());
                    } else if (Files.isRegularFile(p)) {
                        System.out.println("[FILE] " + p.getFileName());
                    } else {
                        System.out.println("[OTRO] " + p.getFileName());
                    }
                }
            } catch (IOException e) {
                System.out.println("Error al leer el directorio");
            }

        } else if (exists) {
            System.out.println("La ruta existe, pero no es un directorio.");
        } else {
            System.out.println("La ruta no existe.");
        }

        sc.close();
    }
}
