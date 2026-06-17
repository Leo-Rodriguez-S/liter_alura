package com.aluracursos.literalura.service;

import com.aluracursos.literalura.model.*;
import com.aluracursos.literalura.repository.AutorRepository;
import com.aluracursos.literalura.repository.LibroRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    ConsumoApi consumoApi = new ConsumoApi();
    ConvierteDatos convierteDatos = new ConvierteDatos();
    private final String URL_BASE = "https://gutendex.com/books/?search=";

    @Transactional
    public void buscarYGuardarLibro(String titulo) {
        // PASO 1 — Verificar si el libro ya existe en la base de datos
        Optional<Libro> libroExistente = libroRepository.findByTituloContainsIgnoreCase(titulo);
        if (libroExistente.isPresent()) {
            System.out.println("⚠️ El libro '" + libroExistente.get().getTitulo() +
                    "' ya está registrado en la base de datos.");
            return;
        }

        // PASO 2 — Construir la URL y consultar Gutendex
        String url = URL_BASE + titulo.replace(" ", "%20");
        String json = consumoApi.obtenerDatos(url);

        // PASO 3 — Verificar que la respuesta no esté vacía ANTES de deserializar
        if (json == null || json.isBlank()) {
            System.out.println("❌ No se recibió respuesta de Gutendex. Verificá tu conexión a internet.");
            return;
        }

        // PASO 4 — Deserializar la respuesta completa de Gutendex
        DatosRespuestaGutendex respuesta = convierteDatos.obtenerDatos(json, DatosRespuestaGutendex.class);

        // PASO 5 — Verificar si Gutendex encontró algo
        if (respuesta.resultados() == null || respuesta.resultados().isEmpty()) {
            System.out.println("❌ Libro no encontrado en Gutendex.");
            return;
        }

        //PASO 6 - Tomar el primer resultado
        DatosLibro datosLibro = respuesta.resultados().get(0);

        //PASO 7 - Gestionar autores sin duplicar
        List<Autor> autoresGestionados = datosLibro.autores().stream()
                .map(datosAutor -> {
                    Optional<Autor> autorExistente = autorRepository.findByNombre(datosAutor.nombre());
                    if (autorExistente.isPresent()) {
                        return autorExistente.get();
                    } else {
                        Autor nuevoAutor = new Autor(datosAutor);
                        return autorRepository.save(nuevoAutor);
                    }
                })
                .collect(Collectors.toList());

        //PASO 8 - Crear el libro y asignarle los autores
        Libro libro = new Libro(datosLibro);
        libro.setAutores(autoresGestionados);

        //Paso 9 - Guardar el libro en la base de datos
        libroRepository.save(libro);
        System.out.println("✅ Libro guardado:");
        System.out.println(libro);
    }

        public List<Libro> listarLibros(){
            return libroRepository.findAll();
        }

        public List<Autor> listarAutores(){
            return autorRepository.findAll();
        }

        public List<Autor> listarAutoresVivosEnAno(Integer ano){
            return autorRepository.findAutoresVivosEnAno(ano);
        }

        public List<Libro> listarLibrosPorIdioma(Idioma idioma){
            return libroRepository.findByIdioma(idioma);
        }
}
