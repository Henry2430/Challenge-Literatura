package app;

import app.api.GutendexApi;
import app.db.Database;
import app.service.BibliotecaService;
import com.google.gson.JsonObject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database.init();
        BibliotecaService service = new BibliotecaService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Biblioteca ===");
            System.out.println("1. Buscar libro por título");
            System.out.println("2. Listar libros registrados");
            System.out.println("3. Listar autores registrados");
            System.out.println("4. Listar autores vivos en un año");
            System.out.println("5. Listar libros por idioma");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            int op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> {
                    System.out.print("Ingrese título: ");
                    String titulo = sc.nextLine();
                    JsonObject libro = GutendexApi.buscarLibro(titulo);
                    if (libro == null) {
                        System.out.println("Libro no encontrado en la API.");
                    } else {
                        System.out.println("Encontrado: " + libro.get("title").getAsString());
                        service.guardarLibro(libro);
                    }
                }
                case 2 -> service.listarLibros();
                case 3 -> service.listarAutores();
                case 4 -> {
                    System.out.print("Ingrese año: ");
                    int year = sc.nextInt();
                    service.listarAutoresVivosEn(year);
                }
                case 5 -> {
                    System.out.print("Ingrese idioma (es, en, fr, pt): ");
                    String idioma = sc.nextLine();
                    service.listarLibrosPorIdioma(idioma);
                }
                case 0 -> {
                    System.out.println("Saliendo...");
                    return;
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }
}


