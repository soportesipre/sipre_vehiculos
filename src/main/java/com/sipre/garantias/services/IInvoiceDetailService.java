package com.sipre.garantias.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sipre.garantias.models.InvoiceDetail;
import com.sipre.garantias.repository.IInvoiceDetailRepository;
import com.sipre.garantias.services.interfaces.IInvoiceDetailServices;

@Service
public class IInvoiceDetailService implements IInvoiceDetailServices{

    @Autowired
    private IInvoiceDetailRepository idr;

    @Override
    public List<InvoiceDetail> findAll() {
       return (List<InvoiceDetail>) idr.findAll();
    }

}
