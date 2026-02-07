package com.salesianostriana.dam.viviendasvalidation.dto;

import com.salesianostriana.dam.viviendasvalidation.model.EstadoVivienda;
import com.salesianostriana.dam.viviendasvalidation.model.TipoVivienda;
import com.salesianostriana.dam.viviendasvalidation.model.Vivienda;

import java.time.LocalDate;

public record ViviendaResponse(
        Long id,
        String titulo,
        String ciudad,
        String provincia,
        int precio,
        int metrosCuadrados,
        int habitaciones,
        int banos,
        TipoVivienda tipo,
        EstadoVivienda estado,
        boolean disponible,
        LocalDate fechaPublicacion
) {
    public static ViviendaResponse of(Vivienda vivienda) {
        return new ViviendaResponse(
                vivienda.getId(),
                vivienda.getTitulo(),
                vivienda.getCiudad(),
                vivienda.getProvincia(),
                vivienda.getPrecio(),
                vivienda.getMetrosCuadrados(),
                vivienda.getHabitaciones(),
                vivienda.getBanos(),
                vivienda.getTipo(),
                vivienda.getEstado(),
                vivienda.isDisponible(),
                vivienda.getFechaPublicacion()
        );
    }
}