package com.universidad.codebook.service;

import com.universidad.codebook.modelo.Categoria;
import com.universidad.codebook.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<Categoria> obtenerTodas(){
        return categoriaRepository.findAll();
    }
}
