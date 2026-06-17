package com.aluracursos.literalura.principal;

import com.aluracursos.literalura.model.Autor;
import com.aluracursos.literalura.model.Idioma;
import com.aluracursos.literalura.model.Libro;
import com.aluracursos.literalura.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Scanner;

@Component
public class Principal {
    @Autowired
    private LibroService libroService;

    private Scanner sc = new Scanner(System.in);

    public void muestraMenu() {
        int opcion = -1;
        String menu = """
                ╔══════════════════════════════╗
                ║         LiterAlura           ║
                ╠══════════════════════════════╣
                ║ 1 - Buscar libro por título  ║
                ║ 2 - Listar libros            ║
                ║ 3 - Listar autores           ║
                ║ 4 - Autores vivos en un año  ║
                ║ 5 - Libros por idioma        ║
                ║ 0 - Salir                    ║
                ╚══════════════════════════════╝
                """;

        while (opcion != 0) {
            System.out.println(menu);
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> buscarLibroPorTitulo();
                case 2 -> listarLibros();
                case 3 -> listarAutores();
                case 4 -> listarAutoresVivosEnAno();
                case 5 -> listarLibrosPorIdioma();
                case 0 -> System.out.println("👋 ¡Hasta luego!");
                default -> System.out.println("⚠️ Opción inválida. Intentá de nuevo.");
            }
        }
    }

    private void buscarLibroPorTitulo() {
        System.out.println("Ingresá el título del libro: ");
        String titulo = sc.nextLine();
        libroService.buscarYGuardarLibro(titulo);
    }

    private void listarLibros() {
        List<Libro> libros = libroService.listarLibros();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados todavía.");
        } else {
            System.out.println("\n📚 Libros registrados:");
            libros.forEach(System.out::println);
        }
    }

    private void listarAutores() {
        List<Autor> autores = libroService.listarAutores();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados todavía.");
        } else {
            System.out.println("\n✍️ Autores registrados:");
            autores.forEach(System.out::println);
        }
    }

    private void listarAutoresVivosEnAno() {
        System.out.println("Ingresá el año: ");
        Integer ano = sc.nextInt();
        sc.nextLine();
        List<Autor> autores = libroService.listarAutoresVivosEnAno(ano);
        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores vivos en el año " + ano + ".");
        } else {
            System.out.println("\n🧑‍💼 Autores vivos en " + ano + ":");
            autores.forEach(System.out::println);
        }
    }

    private void listarLibrosPorIdioma() {
        System.out.println("Ingresá el idioma (ejemplos: español, inglés, en, es, fr): ");
        String texto = sc.nextLine();
        try {
            Idioma idioma = Idioma.fromUsuario(texto);
            List<Libro> libros = libroService.listarLibrosPorIdioma(idioma);
            if (libros.isEmpty()) {
                System.out.println("No hay libros registrados en ese idioma.");
            } else {
                System.out.println("\n🌍 Libros en " + texto + ":");
                libros.forEach(System.out::println);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Idioma no reconocido. Intentá con: español, inglés, francés, etc.");
        }
    }
}