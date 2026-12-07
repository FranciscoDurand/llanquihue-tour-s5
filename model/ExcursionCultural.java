package model;

public class ExcursionCultural extends ServicioTuristico {
    private String sitioHistorico;

    public ExcursionCultural(String nombre, int precio, String sitioHistorico) {
        super(nombre, precio);
        this.sitioHistorico = sitioHistorico;
    }

    public String getSitioHistorico() {
        return sitioHistorico;
    }

    public void setSitioHistorico(String sitioHistorico) {
        this.sitioHistorico = sitioHistorico;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Excursión Cultural: " + getNombre()
                + " | Sitio histórico: " + sitioHistorico
                + " | Precio: $" + getPrecio());
    }
}