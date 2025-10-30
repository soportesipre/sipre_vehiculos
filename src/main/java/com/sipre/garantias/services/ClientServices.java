package com.sipre.garantias.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sipre.garantias.models.Client;
import com.sipre.garantias.repository.IClientRespository;
import com.sipre.garantias.services.interfaces.IClientServices;

@Service
public class ClientServices implements IClientServices {
    
    @Autowired
    private IClientRespository cr;


    @Override
    public List<Client> findAll() {
        
        return (List<Client>) cr.findAll();
    }


}
