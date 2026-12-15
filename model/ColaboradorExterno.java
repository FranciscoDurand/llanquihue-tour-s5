package model;

public class ColaboradorExterno extends EntidadAgencia {
    private String empresa;
    private String servicioPrestado;

    public ColaboradorExterno(String id, String nombre, String empresa, String servicioPrestado) {
        super(id, nombre);
        this.empresa = empresa;
        this.servicioPrestado = servicioPrestado;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getServicioPrestado() {
        return servicioPrestado;
    }

    public void setServicioPrestado(String servicioPrestado) {
        this.servicioPrestado = servicioPrestado;
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Colaborador Externo | Empresa: " + empresa + " | Servicio: " + servicioPrestado;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("COLABORADOR EXTERNO [" + getId() + "]: " + getNombre()
                + " | Empresa: " + empresa
                + " | Servicio: " + servicioPrestado);
    }
}
