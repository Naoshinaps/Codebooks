package com.universidad.codebook.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "categoria")

public class Categoria {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio")
    @Size (max = 100, message = "La descripción no puede superar 100")
    @Column(nullable = false, length = 100)
    private String nombre;

    @Size (max = 255, message = "La descripción no puede superar 255")
    @Column( length = 255)
    private String descripcion;

}
