import java.time.LocalDate;

public class Main {
  public static void main(String[] args) {
    Mascota mascota = new Mascota(1, "Molly", LocalDate.of(2016, 05, 01), "Perro", "Blanco");

    String csv = mascota.toCSV();

    Mascota molly = Mascota.fromCSV(csv);
    System.out.println(molly.toCSV());
  }
}