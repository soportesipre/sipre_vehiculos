package com.sipre.garantias.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.sipre.garantias.models.Client;
import com.sipre.garantias.services.interfaces.IClientServices;

import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("api/v1/sipre/vehiculos/clients")
public class ClientController {

    @Autowired
    private IClientServices cs;

    @GetMapping()
    public List<Client> findAll() {
        return cs.findAll();
    }
    
}
