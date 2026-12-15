package ui;

import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;

public class Main {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        boolean continuar = true;

        while (continuar) {
            String[] opciones = {
                "Registrar Guía Turístico",
                "Registrar Vehículo",
                "Registrar Colaborador Externo",
                "Ver Resumen y Salir"
            };

            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Llanquihue Tour - Gestión Operativa (Semana 8)\nSeleccione una acción:",
                    "LlanquihueTourApp",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (seleccion == 0) {
                registrarGuia(gestor);
            } else if (seleccion == 1) {
                registrarVehiculo(gestor);
            } else if (seleccion == 2) {
                registrarColaborador(gestor);
            } else {
                continuar = false;
            }
        }

        String resumenFinal = gestor.generarResumenDiferenciado();
        JOptionPane.showMessageDialog(
                null,
                resumenFinal,
                "Resumen de Entidades Registradas",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private static void registrarGuia(GestorEntidades gestor) {
        String id = JOptionPane.showInputDialog(null, "Ingrese ID del guía (ej. G-02):");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        String nombre = JOptionPane.showInputDialog(null, "Ingrese nombre del guía:");
        if (nombre == null || nombre.trim().isEmpty()) {
            return;
        }
        String idioma = JOptionPane.showInputDialog(null, "Ingrese idioma(s):");
        if (idioma == null || idioma.trim().isEmpty()) {
            return;
        }
        String expTexto = JOptionPane.showInputDialog(null, "Ingrese años de experiencia:");
        if (expTexto == null || expTexto.trim().isEmpty()) {
            return;
        }

        try {
            int exp = Integer.parseInt(expTexto.trim());
            gestor.agregarEntidad(new GuiaTuristico(id.trim(), nombre.trim(), idioma.trim(), exp));
            JOptionPane.showMessageDialog(null, "Guía registrado correctamente.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Años de experiencia inválidos. Debe ingresar un número.");
        }
    }

    private static void registrarVehiculo(GestorEntidades gestor) {
        String id = JOptionPane.showInputDialog(null, "Ingrese ID del vehículo (ej. V-02):");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        String nombre = JOptionPane.showInputDialog(null, "Ingrese modelo o descripción del vehículo:");
        if (nombre == null || nombre.trim().isEmpty()) {
            return;
        }
        String patente = JOptionPane.showInputDialog(null, "Ingrese patente:");
        if (patente == null || patente.trim().isEmpty()) {
            return;
        }
        String capTexto = JOptionPane.showInputDialog(null, "Ingrese capacidad de pasajeros:");
        if (capTexto == null || capTexto.trim().isEmpty()) {
            return;
        }

        try {
            int capacidad = Integer.parseInt(capTexto.trim());
            gestor.agregarEntidad(new Vehiculo(id.trim(), nombre.trim(), patente.trim(), capacidad));
            JOptionPane.showMessageDialog(null, "Vehículo registrado correctamente.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Capacidad inválida. Debe ingresar un número.");
        }
    }

    private static void registrarColaborador(GestorEntidades gestor) {
        String id = JOptionPane.showInputDialog(null, "Ingrese ID del colaborador (ej. C-02):");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        String nombre = JOptionPane.showInputDialog(null, "Ingrese nombre del contacto:");
        if (nombre == null || nombre.trim().isEmpty()) {
            return;
        }
        String empresa = JOptionPane.showInputDialog(null, "Ingrese nombre de la empresa:");
        if (empresa == null || empresa.trim().isEmpty()) {
            return;
        }
        String servicio = JOptionPane.showInputDialog(null, "Ingrese servicio prestado:");
        if (servicio == null || servicio.trim().isEmpty()) {
            return;
        }

        gestor.agregarEntidad(new ColaboradorExterno(id.trim(), nombre.trim(), empresa.trim(), servicio.trim()));
        JOptionPane.showMessageDialog(null, "Colaborador externo registrado correctamente.");
    }
}