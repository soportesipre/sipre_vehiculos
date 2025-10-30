package com.sipre.garantias.dtos.invoice;
import java.time.LocalDate;
import java.util.List;

import com.sipre.garantias.dtos.client.ClientSumaryDto;
import com.sipre.garantias.dtos.invoicedetails.InvoiceDetailsSumaryDto;
import com.sipre.garantias.dtos.pgEmpresa.PgEmpresaSumaryDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class InvoiceDetailsDto {
    private Long idFactura;
    private String numeroFactura;
    private String numeroControl;
    private LocalDate fechaRegistroFactura;
    private Long idDepartamentoOrigenFactura;
    private Double montoTotalFactura;
    private Double subtotalFactura;
    private Double calculoIvaFactura;
    private Double saldoFactura;
    private String observacionFactura;
    private PgEmpresaSumaryDto pgEmpresa;
    private ClientSumaryDto client;
    private List<InvoiceDetailsSumaryDto> invoiceDetails;

}
