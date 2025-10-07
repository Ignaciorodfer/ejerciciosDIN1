import java.nio.file.*;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Introduce la ruta de la carpeta: ");
        String entrada = sc.nextLine();
        Path carpeta = Paths.get(entrada);


        if (!Files.exists(carpeta) || !Files.isDirectory(carpeta)) {
            System.out.println("La ruta no existe o no es un directorio.");
            sc.close();
            return;
        }


        try (DirectoryStream<Path> stream = Files.newDirectoryStream(carpeta, "*.java")) {
            System.out.println("Ficheros .java en la carpeta:");
            boolean encontrados = false;
            for (Path archivo : stream) {
                if (Files.isRegularFile(archivo)) {
                    long tamano = Files.size(archivo);
                    System.out.println(archivo.getFileName() + " → " + tamano + " bytes");
                    encontrados = true;
                }
            }
            if (!encontrados) {
                System.out.println("No se encontraron archivos .java en la carpeta.");
            }
        } catch (IOException e) {
            System.out.println("Error al leer la carpeta") ;
        }

        sc.close();
    }
}
