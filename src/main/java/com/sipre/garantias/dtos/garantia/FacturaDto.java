package com.sipre.garantias.dtos.garantia;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class FacturaDto {

    private String  conCodigo; // consencionario donde se vendió el vehiculo
    private LocalDate pvhFechaDeCompra; //fecha de compra de la factura
    private String pvhFactura; // numero de factura
    private String edoCodigo; // estado del pais en el que se compró el vehiculo

}
