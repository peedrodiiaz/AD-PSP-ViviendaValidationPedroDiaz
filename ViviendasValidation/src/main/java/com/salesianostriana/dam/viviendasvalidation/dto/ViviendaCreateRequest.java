package com.salesianostriana.dam.viviendasvalidation.dto;

import com.salesianostriana.dam.viviendasvalidation.model.EstadoVivienda;
import com.salesianostriana.dam.viviendasvalidation.model.TipoVivienda;
import com.salesianostriana.dam.viviendasvalidation.model.Vivienda;
import com.salesianostriana.dam.viviendasvalidation.validation.MetrosOutOfRange;
import com.salesianostriana.dam.viviendasvalidation.validation.PriceOutOfRange;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ViviendaCreateRequest(
        @NotBlank (message = "{viviendacreaterequest.titulo.notBlank}")
        @Size(max = 120)
        String titulo,

        @Size(max = 2000)
        String descripcion,

        @NotBlank @Size(max = 80)
        String ciudad,

        @NotBlank @Size(max = 80)
        String provincia,

        @NotNull @Min(0)
        @PriceOutOfRange
        int precio,


        @NotNull @Min(1)
        @MetrosOutOfRange
        int metrosCuadrados,

        @NotNull @Min(0)
        int habitaciones,

        @NotNull @Min(0)
        int banos,

        @NotNull
        TipoVivienda tipo,

        @NotNull
        EstadoVivienda estado,

        @NotNull
        boolean ascensor,

        @NotNull
        boolean terraza,

        @NotNull
        boolean garaje,

        @NotNull
        boolean disponible
) {

    public Vivienda toVivienda() {
        return new Vivienda(
                null,
                titulo,
                descripcion,
                ciudad,
                provincia,
                precio,
                metrosCuadrados,
                habitaciones,
                banos,
                tipo,
                estado,
                ascensor,
                terraza,
                garaje,
                disponible,
                LocalDate.now()
        );
    }


}
