package model;

public class PaseoLacustre extends ServicioTuristico {
    private String embarcadero;

    public PaseoLacustre(String nombre, int precio, String embarcadero) {
        super(nombre, precio);
        this.embarcadero = embarcadero;
    }

    public String getEmbarcadero() {
        return embarcadero;
    }

    public void setEmbarcadero(String embarcadero) {
        this.embarcadero = embarcadero;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Paseo Lacustre: " + getNombre()
                + " | Embarcadero: " + embarcadero
                + " | Precio: $" + getPrecio());
    }
}