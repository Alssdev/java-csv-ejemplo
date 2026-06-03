import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

// Referencia https://www.datacamp.com/es/doc/java/read-files

/**
 * Que es `throws IOException`?
 * 
 * Significa que el metodo no maneja la exception IOException. Sin esto, habria que usar try/catch aqui.
 * Es mejor usar try/catch en un nivel mas alto del programa.
 */

public class ManipuladorArchivos {
  public static List<String> leer (String filename) throws IOException {
    List<String> lineas = Files.readAllLines(Paths.get(filename));
    return lineas;
  }

  public static void escribir (String filename, String contenido) throws IOException {
    Files.writeString(Paths.get(filename), contenido);
  }
}
