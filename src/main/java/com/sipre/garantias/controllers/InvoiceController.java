package com.sipre.garantias.controllers;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sipre.garantias.dtos.json.JsonApiResponse;
import com.sipre.garantias.services.interfaces.IInvoiceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/v1/sipre/vehiculos/invoices")
public class InvoiceController {
    
    @Autowired
    private IInvoiceService is;

    @GetMapping()
    public ResponseEntity<JsonApiResponse> findall() {
        return ResponseEntity.ok().body(is.findAll());
    }
    
}
