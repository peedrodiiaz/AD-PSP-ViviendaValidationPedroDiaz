package com.salesianostriana.dam.viviendasvalidation.controller;

import com.salesianostriana.dam.viviendasvalidation.dto.ViviendaCreateRequest;
import com.salesianostriana.dam.viviendasvalidation.dto.ViviendaResponse;
import com.salesianostriana.dam.viviendasvalidation.service.ViviendaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping({"/api/v1/viviendas"})
public class ViviendaController {

    private final ViviendaService viviendaService;

    @GetMapping
    public ResponseEntity <Page<ViviendaResponse>>getAll (Pageable p){
       return ResponseEntity.ok(
            viviendaService.getAll(p).map(ViviendaResponse::of)
       );
    }

    @PostMapping
    public ResponseEntity<ViviendaResponse> create (@Valid @RequestBody ViviendaCreateRequest cmd){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ViviendaResponse.of(viviendaService.create(cmd.toVivienda()))
                );
    }




}
