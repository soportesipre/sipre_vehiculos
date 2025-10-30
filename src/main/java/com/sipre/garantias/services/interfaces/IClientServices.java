package com.sipre.garantias.services.interfaces;

import java.util.List;

import com.sipre.garantias.models.Client;

public interface IClientServices {
    List<Client> findAll();
}
