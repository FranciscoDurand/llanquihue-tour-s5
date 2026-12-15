package model;

public class GuiaTuristico extends EntidadAgencia {
    private String idioma;
    private int aniosExperiencia;

    public GuiaTuristico(String id, String nombre, String idioma, int aniosExperiencia) {
        super(id, nombre);
        this.idioma = idioma;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String obtenerDetalleEspecifico() {
        return "Guía Turístico | Idioma: " + idioma + " | Experiencia: " + aniosExperiencia + " años";
    }

    @Override
    public void mostrarResumen() {
        System.out.println("GUÍA [" + getId() + "]: " + getNombre()
                + " | Idioma: " + idioma
                + " | Años exp.: " + aniosExperiencia);
    }
}
