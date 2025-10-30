package com.sipre.garantias.mappers;
import java.util.List;

import org.mapstruct.Mapper;

import com.sipre.garantias.dtos.invoice.InvoiceDetailsDto;
import com.sipre.garantias.models.Invoice;

@Mapper(componentModel = "spring")
public interface InvoiceMapper {
    
    InvoiceDetailsDto invoiceToInvoiceDto(Invoice Invoice);
    List<InvoiceDetailsDto> invoiceToInvoiceDto(List<Invoice> Invoice);
}
