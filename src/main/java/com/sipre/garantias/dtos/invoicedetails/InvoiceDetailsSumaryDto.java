package com.sipre.garantias.dtos.invoicedetails;

import com.sipre.garantias.dtos.unidadFisica.UnidadFisicaSumaryDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class InvoiceDetailsSumaryDto {
    private Long id_factura_detalle_vehiculo;
    private UnidadFisicaSumaryDto unidadFisica;
    private Double precio_unitario;
    private Double costo_compra;
    private Double precio_compra;
}
