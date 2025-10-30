package com.sipre.garantias.services;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.sipre.garantias.dtos.garantia.garantiaDto;
import com.sipre.garantias.dtos.invoice.InvoiceDetailsDto;
import com.sipre.garantias.dtos.json.JsonApiResponse;
import com.sipre.garantias.mappers.InvoiceMapper;
import com.sipre.garantias.models.Invoice;
import com.sipre.garantias.repository.IInvoiceRepository;
import com.sipre.garantias.services.interfaces.IInvoiceService;
import com.sipre.garantias.util.mapTogarantiaDto;

@Service
public class InvoiceService implements IInvoiceService {

    @Autowired
    private IInvoiceRepository ir;

    @Autowired
    private InvoiceMapper imp;

    @Autowired
    private mapTogarantiaDto mg;

    @Override
    public JsonApiResponse findAll() {

         List<Invoice> invoices = (List<Invoice>) ir.findByIdDepartamentoOrigenFactura(2L);

        // Convertir a InvoiceDetailsDto primero
        List<InvoiceDetailsDto> invoiceDtos = imp.invoiceToInvoiceDto(invoices);
        
        // Mapear manualmente a garantiaDto
        List<garantiaDto> garantiaDtos = mg.mapToGarantiaDto(invoiceDtos);


        return JsonApiResponse.builder()
                .message(HttpStatus.OK.getReasonPhrase())
                .code(HttpStatus.OK.value())
                .data(garantiaDtos)
                .build();
    }

    
     
}
