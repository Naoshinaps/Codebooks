package com.universidad.codebook.config;

import com.universidad.codebook.modelo.Categoria;
import com.universidad.codebook.repository.CategoriaRepository;
import com.universidad.codebook.repository.LibroRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor

public class DataInitializer implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final LibroRepository libroRepository;

    @Override
    public void run(String... args){

        if (categoriaRepository.count() > 0) {
            log.info(">>> DataInitializer: la BD ya tiene datos, se omite la carga inicial. ");
        }

        log.info(">>> DataInitializer: " + "BD vacía detectada, insertando datos de prueba...");

        Categoria prog = categoriaRepository.save(new Categoria(null, "programacion", "libro de lenguajes y frameworks"));
        Categoria bd = categoriaRepository.save(new Categoria(null, "Base de datos", "SQL, NoSQL y diseño de datos"));

        libroRepository.save(new Libro(null, "Clean code", "978-012")
    }




}
