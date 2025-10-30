package com.sipre.garantias.dtos.invoice;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class InvoiceSumaryDto {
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
}
