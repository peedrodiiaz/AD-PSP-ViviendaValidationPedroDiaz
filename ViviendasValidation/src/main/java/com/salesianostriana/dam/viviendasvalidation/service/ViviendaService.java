package com.salesianostriana.dam.viviendasvalidation.service;

import com.salesianostriana.dam.viviendasvalidation.dto.ViviendaCreateRequest;
import com.salesianostriana.dam.viviendasvalidation.model.Vivienda;
import com.salesianostriana.dam.viviendasvalidation.repository.ViviendaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ViviendaService {

    private  final ViviendaRepository viviendaRepository;

    public Page <Vivienda>getAll (Pageable pageable){
        return viviendaRepository.findAll(pageable);
    }


    public Vivienda create (Vivienda v){
        return viviendaRepository.save(v);
    }




}



