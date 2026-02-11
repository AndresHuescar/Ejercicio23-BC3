import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopiarArchivo {

    public static void main(String[] args) {

        // Guardo el nombre del archivo origen
        String archivoOrigen = "origen.txt";

        // Guardo el nombre del archivo destino
        String archivoDestino = "destino.txt";

        // Intento crear y escribir el archivo de origen
        // Uso try-with-resources para que se cierre automáticamente
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoOrigen))) {

            // Escribo varias líneas de ejemplo en el archivo origen
            writer.write("Primera línea del archivo");
            writer.newLine();
            writer.write("Segunda línea del archivo");
            writer.newLine();
            writer.write("Tercera línea del archivo");

        } catch (IOException e) {

            // Si ocurre un error al crear el archivo, lo muestro por pantalla
            System.out.println("Error al crear el archivo origen: " + e.getMessage());
        }

        // Abro el archivo origen para leerlo
        // Y abro el archivo destino para escribir en él
        try (
                BufferedReader reader = new BufferedReader(new FileReader(archivoOrigen));
                BufferedWriter writer = new BufferedWriter(new FileWriter(archivoDestino))
        ) {

            String linea;

            // Leo el archivo línea por línea hasta que no haya más contenido
            while ((linea = reader.readLine()) != null) {

                // Escribo cada línea leída en el archivo destino
                writer.write(linea);
                writer.newLine();
            }

            // Muestro un mensaje indicando que la copia se ha realizado correctamente
            System.out.println("Archivo copiado correctamente.");

        } catch (IOException e) {

            // Si ocurre un error durante la copia, lo muestro por pantalla
            System.out.println("Error al copiar el archivo: " + e.getMessage());
        }
    }
}
