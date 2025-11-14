package com.sipre.garantias.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sipre.garantias.dtos.json.JsonApiResponse;
import com.sipre.garantias.services.interfaces.IUnidadFisica;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/v1/sipre/vehiculos")
public class UnidadFisicaController {

    @Autowired
    private IUnidadFisica unidadFisicaService;

    @GetMapping()
    public ResponseEntity<JsonApiResponse> findAll() {
        return ResponseEntity.ok().body(unidadFisicaService.findAll());
    }
    
}
