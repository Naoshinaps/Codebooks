package com.universidad.codebook.repository;


import com.universidad.codebook.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface LibroRepository extends JpaRepository<Libro, Long> {
}
