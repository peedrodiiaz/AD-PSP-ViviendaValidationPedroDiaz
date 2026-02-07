package com.salesianostriana.dam.viviendasvalidation.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.*;

@Entity
@Table(name = "vivienda")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter@Setter
public class Vivienda {

    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String titulo;

    @Column(length = 2000)
    private String descripcion;

    @Column(nullable = false, length = 80)
    private String ciudad;

    @Column(nullable = false, length = 80)
    private String provincia;

    @Column(nullable = false)
    private int precio;

    @Column(nullable = false, name = "metros_cuadrados")
    private int metrosCuadrados;

    @Column(nullable = false)
    private int habitaciones;

    @Column(nullable = false)
    private int  banos;

    @Enumerated(EnumType.STRING)
    private TipoVivienda tipo;

    @Enumerated(EnumType.STRING)
    private EstadoVivienda estado;

    @Column(nullable = false)
    private boolean ascensor;

    @Column(nullable = false)
    private boolean terraza;

    @Column(nullable = false)
    private boolean garaje;

    @Column(nullable = false)
    private boolean disponible;

    @Column(nullable = false, name = "fecha_publicacion")
    private LocalDate fechaPublicacion;

}