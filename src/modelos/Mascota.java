package src.modelos;

import java.time.LocalDate;

public class Mascota {
  int id;
  String nombre;
  LocalDate fechaNacimiento;
  String especie;
  String color;

  public Mascota (int id, String nombre, LocalDate fechaNacimiento, String especie, String color) {
    this.id = id;
    this.nombre = nombre;
    this.fechaNacimiento = fechaNacimiento;
    this.especie = especie;
    this.color = color;
  }

  // Esto se llama "Factory method".
  public static Mascota fromCSV (String csv) {
    String[] array = csv.split(",");

    // extraer los datos del array
    int id = Integer.parseInt(array[0]);
    String nombre = array[1];
    LocalDate fechaNacimiento = LocalDate.parse(array[2]);
    String especie = array[3];
    String color = array[4];

    return new Mascota(id, nombre, fechaNacimiento, especie, color);
  }

  /**
   * Los campos `id, `nombre`, ..., NO PUEDE incluir: ',' '\n' '\t' '\r'.
   * De ser necesarios, hay que cambiar esta implementacion.
   */
  public String toCSV () {
    String[] data = {
      String.valueOf(id),
      nombre,
      fechaNacimiento.toString(),
      especie,
      color
    };

    return String.join(",", data);
  }
}
