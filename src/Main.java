package src;

import java.io.IOException;
import java.util.ArrayList;

import src.daos.MascotaDAO;
import src.modelos.Mascota;

public class Main {
  public static void main(String[] args) {
    try {
      simulacion();
    } catch (IOException e) {
      System.out.println("Error :/");
    }
  }

  public static void simulacion () throws IOException {
    MascotaDAO mascotaDAO = new MascotaDAO("mascotas.csv");

    // 1. leer mascotas del archivo .csv
    ArrayList<Mascota> mascotas = mascotaDAO.cargar();

    // 2. modificar (elimina a la ultima mascota)
    mascotas.removeLast();

    // 3. guardar archivo .csv
    mascotaDAO.guardar(mascotas);
  }
}