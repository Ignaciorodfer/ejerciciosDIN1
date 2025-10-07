import java.nio.file.*;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio6 {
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

        long totalBytes = 0;

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(carpeta)) {
            System.out.println("Archivos en la carpeta:");
            for (Path archivo : stream) {
                if (Files.isRegularFile(archivo)) {
                    long tamano = Files.size(archivo);
                    totalBytes += tamano;
                    System.out.println(archivo.getFileName() + " → " + tamano + " bytes");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer la carpeta:");
        }

        System.out.println("Tamaño total de los archivos: " + totalBytes + " bytes");
        sc.close();
    }
}
