package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;
import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    private List<ServicioTuristico> servicios;

    public GestorServicios() {
        this.servicios = new ArrayList<>();
        cargarServiciosIniciales();
    }

    private void cargarServiciosIniciales() {
        servicios.add(new RutaGastronomica("Ruta de la Cecina", 25000, "Cecinas artesanales y kuchen"));
        servicios.add(new PaseoLacustre("Navegación Lago Llanquihue", 18000, "Muelle Puerto Varas"));
        servicios.add(new ExcursionCultural("Circuito Frutillar Cultural", 22000, "Teatro del Lago y Museo Colonial"));
        servicios.add(new RutaGastronomica("Sabores del Sur", 30000, "Cocina tradicional sureña"));
        servicios.add(new PaseoLacustre("Travesía Ensenada", 20000, "Embarcadero Llanquihue"));
    }

    public List<ServicioTuristico> getServicios() {
        return servicios;
    }

    public void mostrarServicios() {
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }
    }
}