package model;

public class Vehiculo extends EntidadAgencia {
    private String patente;
    private int capacidadPasajeros;

    public Vehiculo(String id, String nombre, String patente, int capacidadPasajeros) {
        super(id, nombre);
        this.patente = patente;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Vehículo | Patente: " + patente + " | Capacidad: " + capacidadPasajeros + " pasajeros";
    }

    @Override
    public void mostrarResumen() {
        System.out.println("VEHÍCULO [" + getId() + "]: " + getNombre()
                + " | Patente: " + patente
                + " | Capacidad: " + capacidadPasajeros + " pax");
    }
}