package src.daos;

import java.io.IOException;
import java.util.ArrayList;

import src.lib.ManipuladorArchivos;
import src.modelos.Mascota;

/**
 * Esta clase traduce entre Mascota y CSV.
 * Usa ManipuladorArchivos para leer/escribir el archivo, y se encarga de
 * convertir cada linea de texto en un objeto Mascota (y viceversa).
 *
 * DAO = Data Access Object. Es un patron comun para separar la logica
 * de acceso a datos del resto del programa.
 */

public class MascotaDAO {
  private String csvFilename;

  public MascotaDAO (String csvFilename) {
    this.csvFilename = csvFilename;
  }

  public ArrayList<Mascota> cargar () throws IOException {
    // cada linea viene de la forma "1,Luna,2020-03-15,perro,marron"
    ArrayList<String> lineas = ManipuladorArchivos.leer(csvFilename);

    // leer cada linea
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
