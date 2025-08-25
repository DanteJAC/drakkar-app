package com.drakkar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private Double precio;
    private String imagenUrl;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    public enum Categoria {
        HAMBURGUESA, PAPAS, BEBIDA, COMBO
    }
}
