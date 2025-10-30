package com.sipre.garantias.controllers;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sipre.garantias.models.InvoiceDetail;
import com.sipre.garantias.services.IInvoiceDetailService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/v1/sipre/vehiculos/invoice-details")
public class InvoiceDetailController {

    @Autowired
    private IInvoiceDetailService ids;

    @GetMapping()
    public List<InvoiceDetail> findAll() {
        return ids.findAll();
    }
    
}
