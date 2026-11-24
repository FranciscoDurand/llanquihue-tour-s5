package model;

public class Colaborador extends Persona {
    private String rol; // Ej: Guia, Operador, Proveedor

    public Colaborador(String nombre, String rut, Direccion direccion, String rol) {
        super(nombre, rut, direccion);
        this.rol = rol;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return super.toString() + " | Rol: " + rol;
    }
}
