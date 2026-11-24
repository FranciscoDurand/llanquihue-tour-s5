package service;

import model.Colaborador;
import model.Direccion;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestorPersonal {
    private ArrayList<Colaborador> listaColaboradores;

    public GestorPersonal() {
        this.listaColaboradores = new ArrayList<>();
    }

    public void cargarDesdeArchivo(String rutaArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                try {
                    String[] datos = linea.split(";");
                    if (datos.length < 5) {
                        throw new IllegalArgumentException("Línea incompleta: " + linea);
                    }

                    String nombre = datos[0].trim();
                    String rut = datos[1].trim();
                    String calle = datos[2].trim();
                    String comuna = datos[3].trim();
                    String rol = datos[4].trim();

                    Direccion dir = new Direccion(calle, comuna);
                    Colaborador colab = new Colaborador(nombre, rut, dir, rol);
                    listaColaboradores.add(colab);

                } catch (Exception e) {
                    System.out.println("Error al procesar registro: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public void mostrarTodos() {
        for (Colaborador c : listaColaboradores) {
            System.out.println(c.toString());
        }
    }

    public void filtrarPorRol(String rolBuscado) {
        boolean encontrado = false;
        for (Colaborador c : listaColaboradores) {
            if (c.getRol().equalsIgnoreCase(rolBuscado)) {
                System.out.println(c.toString());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron registros para el rol: " + rolBuscado);
        }
    }
}