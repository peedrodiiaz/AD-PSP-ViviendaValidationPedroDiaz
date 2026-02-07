package com.salesianostriana.dam.viviendasvalidation.repository;

import com.salesianostriana.dam.viviendasvalidation.model.Vivienda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ViviendaRepository extends JpaRepository<Vivienda,Long>, JpaSpecificationExecutor<Vivienda> {
}
