package app;

import service.GestorPersonal;

public class Main {
    public static void main(String[] args) {
        GestorPersonal gestor = new GestorPersonal();

        // Carga de datos desde archivo externo
        gestor.cargarDesdeArchivo("src/resources/personal.txt");

        // Recorrido y visualización completa
        System.out.println("=== REGISTRO DE COLABORADORES LLANQUIHUE TOUR ===");
        gestor.mostrarTodos();

        // Búsqueda / Filtrado por rol
        System.out.println("\n=== FILTRO: GUÍAS TURÍSTICOS ===");
        gestor.filtrarPorRol("Guia");
    }
}