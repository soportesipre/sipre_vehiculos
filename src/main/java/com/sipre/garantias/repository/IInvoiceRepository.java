package com.sipre.garantias.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.sipre.garantias.models.Invoice;

@Repository
public interface IInvoiceRepository extends CrudRepository<Invoice, Long>{
    //bucar por todo idDepartamentoOrigenFactura 2
    Iterable<Invoice> findByIdDepartamentoOrigenFactura(Long idDepartamento);  
}
