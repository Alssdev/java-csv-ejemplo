import java.io.IOException;
import java.util.ArrayList;

public class MascotaDAO {
  private String csvFilename;

  public MascotaDAO (String csvFilename) {
    this.csvFilename = csvFilename;
  }

  public ArrayList<Mascota> cargar () throws IOException {
    // cada linea viene de la forma "1,Luna,2020-03-15,perro,marron"
    ArrayList<String> lineas = ManipuladorArchivos.leer(csvFilename);

    // leear cada linea
    ArrayList<Mascota> mascotas = new ArrayList<Mascota>();
    for (String linea : lineas) {
      mascotas.add(Mascota.fromCSV(linea));
    }

    return mascotas;
  }

  public void guardar (ArrayList<Mascota> mascotas) throws IOException {
    // mascotas -> lineas csv
    ArrayList<String> lineas = new ArrayList<String>();
    for (Mascota mascota : mascotas) {
      lineas.add(mascota.toCSV());
    }

    ManipuladorArchivos.escribir(csvFilename, lineas);
  }
}
