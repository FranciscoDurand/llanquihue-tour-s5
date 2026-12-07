package ui;

import data.GestorServicios;
import model.ServicioTuristico;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        List<ServicioTuristico> lista = gestor.getServicios();

        System.out.println("=== SERVICIOS TURÍSTICOS LLANQUIHUE TOUR ===");
        for (ServicioTuristico s : lista) {
            s.mostrarInformacion();
        }
    }
}