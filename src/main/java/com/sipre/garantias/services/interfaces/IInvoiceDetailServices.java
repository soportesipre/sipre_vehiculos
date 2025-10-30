package com.sipre.garantias.services.interfaces;

import java.util.List;

import com.sipre.garantias.models.InvoiceDetail;

public interface IInvoiceDetailServices {
    List<InvoiceDetail> findAll();
}
