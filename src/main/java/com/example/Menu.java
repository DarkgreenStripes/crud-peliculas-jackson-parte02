package com.example;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private final String ruta_xml;
    private final Scanner scanner = new Scanner(System.in);
    public Menu(String ruta_xml) {
        this.ruta_xml = ruta_xml;
    }
    public void cargarMenu() {
        try (scanner) {
            CatalogoPeliculas gestor = new CatalogoPeliculas(ruta_xml);
            
            int select;
            
            do {
                System.out.println("""
                                    ===== CATALOGO DE PELICULAS =====
                                    1. Mostrar todas las peliculas
                                    2. Buscar una pelicula por ID
                                    3. Anadir una pelicula
                                    4. Modificar una pelicula por ID
                                    5. Eliminar una pelicula por ID
                                    0. Salir
                                    ===================================""");
                System.out.print("Selecciona una opcion: ");
                
                select = Integer.parseInt(scanner.nextLine());
                
                switch (select) {
                    case 1 -> {
                        List<Pelicula> lista = gestor.obtenerTodas();
                        if (lista.isEmpty()) {
                            System.out.println("No hay peliculas registradas.");
                        } else {
                            System.out.println("\n--- CATALOGO COMPLETO ---");
                            for (Pelicula p : lista) {
                                System.out.println(p);
                            }
                        }
                        scanner.nextLine();
                    }
                    
                    case 2 -> {
                        System.out.print("Introduce el ID a buscar: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        Pelicula p = gestor.buscarPorId(id);
                        if (p != null) {
                            System.out.println("\nPelicula encontrada:");
                            System.out.println(p);
                        } else {
                            System.out.println("No se encontro ninguna pelicula con ID: " + id);
                        }
                        scanner.nextLine();
                    }
                    
                    case 3 -> {
                        System.out.println("\n--- ANADIR PELICULA ---");
                        System.out.print("Titulo: ");
                        String titulo = scanner.nextLine().trim();
                        System.out.print("Director: ");
                        String director = scanner.nextLine().trim();
                        System.out.print("Anio: ");
                        int anio = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Genero: ");
                        String genero = scanner.nextLine().trim();
                        gestor.agregarPelicula(titulo, director, anio, genero);
                        scanner.nextLine();
                    }
                    
                    case 4 -> {
                        System.out.println("\n--- MODIFICAR PELICULA ---");
                        System.out.print("ID de la pelicula a modificar: ");
                        int idMod = Integer.parseInt(scanner.nextLine());
                        Pelicula actual = gestor.buscarPorId(idMod);
                        if (actual == null) {
                            System.out.println("El ID " + idMod + " no existe. Operacion cancelada.");
                        } else {
                            System.out.println("Datos actuales: " + actual);
                            System.out.print("Nuevo Titulo: ");
                            String nuevoTitulo = scanner.nextLine().trim();
                            System.out.print("Nuevo Director: ");
                            String nuevoDirector = scanner.nextLine().trim();
                            System.out.print("Nuevo Anio: ");
                            int nuevoAnio = Integer.parseInt(scanner.nextLine().trim());
                            System.out.print("Nuevo Genero: ");
                            String nuevoGenero = scanner.nextLine().trim();
                            
                            if (gestor.modificarPelicula(idMod, nuevoTitulo, nuevoDirector, nuevoAnio, nuevoGenero)) {
                                System.out.println("Registro actualizado correctamente.");
                            } else {
                                System.out.println("Error al guardar las modificaciones.");
                            }
                        }
                        scanner.nextLine();
                    }
                    
                    case 5 -> {
                        System.out.println("\n--- ELIMINAR PELICULA ---");
                        System.out.print("ID de la pelicula a eliminar: ");
                        int idEliminar = Integer.parseInt(scanner.nextLine());
                        Pelicula aEliminar = gestor.buscarPorId(idEliminar);
                        if (aEliminar == null) {
                            System.out.println("El ID " + idEliminar + " no existe.");
                        } else {
                            System.out.println("Registro a eliminar: " + aEliminar);
                            System.out.print("Confirmar borrado fisico en XML? (S/N): ");
                            String conf = scanner.nextLine().trim();
                            if (conf.equalsIgnoreCase("S")) {
                                if (gestor.eliminarPelicula(idEliminar)) {
                                    System.out.println("Pelicula eliminada del fichero.");
                                } else {
                                    System.out.println("No se pudo eliminar el registro.");
                                }
                            } else {
                                System.out.println("Cancelado por el usuario.");
                            }
                        }
                        scanner.nextLine();
                    }
                    
                    case 0 -> System.out.println("Saliendo de la aplicacion...");
                    
                    default -> System.out.println("Opcion no valida.");
                }
                
            } while (select != 0);
        }
    }
}
