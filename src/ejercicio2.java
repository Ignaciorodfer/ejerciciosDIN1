import java.nio.file.*;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Introduce la ruta del fichero a eliminar: ");
        String entrada = sc.nextLine();
        Path fichero = Paths.get(entrada);


        if (Files.exists(fichero) && Files.isRegularFile(fichero)) {
            System.out.print("¿Estás seguro de que quieres eliminarlo? (si/no): ");
            String confirmacion = sc.nextLine();

            if (confirmacion.equalsIgnoreCase("si")) {
                try {
                    Files.delete(fichero);
                    System.out.println("Fichero eliminado con éxito.");
                } catch (IOException e) {
                    System.out.println("Error al eliminar el fichero");
                }
            } else {
                System.out.println("Operación cancelada por el usuario.");
            }
        } else {
            System.out.println("El fichero no existe o no es un fichero válido.");
        }

        sc.close();
    }
}
