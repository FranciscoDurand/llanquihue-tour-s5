package data;

import java.util.ArrayList;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

public class GestorEntidades {
    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        entidades.add(new GuiaTuristico("G-01", "Camila Rojas", "Español / Inglés", 6));
        entidades.add(new Vehiculo("V-01", "Minibús Sprinter", "LL-KH-42", 16));
        entidades.add(new ColaboradorExterno("C-01", "Rodrigo Pérez", "Sabores del Lago", "Catering rutas gastronómicas"));
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    public ArrayList<Registrable> getEntidades() {
        return entidades;
    }

    public String generarResumenDiferenciado() {
        StringBuilder sb = new StringBuilder();
        int totalGuias = 0;
        int totalVehiculos = 0;
        int totalColaboradores = 0;

        for (Registrable item : entidades) {
            item.mostrarResumen();

            if (item instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) item;
                totalGuias++;
                sb.append("• [Guía] ").append(guia.getNombre())
                  .append(" | Idioma: ").append(guia.getIdioma())
                  .append(" | Exp: ").append(guia.getAniosExperiencia()).append(" años\n");
            } else if (item instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) item;
                totalVehiculos++;
                sb.append("• [Vehículo] ").append(vehiculo.getNombre())
                  .append(" | Patente: ").append(vehiculo.getPatente())
                  .append(" | Cap: ").append(vehiculo.getCapacidadPasajeros()).append(" pax\n");
            } else if (item instanceof ColaboradorExterno) {
                ColaboradorExterno colab = (ColaboradorExterno) item;
                totalColaboradores++;
                sb.append("• [Colaborador] ").append(colab.getNombre())
                  .append(" | Empresa: ").append(colab.getEmpresa())
                  .append(" | Servicio: ").append(colab.getServicioPrestado()).append("\n");
            } else {
                sb.append("• [Entidad]\n");
            }
        }

        sb.append("\nResumen por tipo -> Guías: ").append(totalGuias)
          .append(" | Vehículos: ").append(totalVehiculos)
          .append(" | Colaboradores: ").append(totalColaboradores);

        return sb.toString();
    }
}