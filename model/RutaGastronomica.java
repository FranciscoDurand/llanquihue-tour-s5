package model;

public class RutaGastronomica extends ServicioTuristico {
    private String especialidadCulinaria;

    public RutaGastronomica(String nombre, int precio, String especialidadCulinaria) {
        super(nombre, precio);
        this.especialidadCulinaria = especialidadCulinaria;
    }

    public String getEspecialidadCulinaria() {
        return especialidadCulinaria;
    }

    public void setEspecialidadCulinaria(String especialidadCulinaria) {
        this.especialidadCulinaria = especialidadCulinaria;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Ruta Gastronómica: " + getNombre()
                + " | Especialidad: " + especialidadCulinaria
                + " | Precio: $" + getPrecio());
    }
}