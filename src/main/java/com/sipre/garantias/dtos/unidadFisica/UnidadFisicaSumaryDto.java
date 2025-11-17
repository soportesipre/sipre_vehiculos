package com.sipre.garantias.dtos.unidadFisica;

import java.time.LocalDate;

import com.sipre.garantias.dtos.anAno.AnAnoSumaryDto;
import com.sipre.garantias.dtos.anClase.AnClaseSumaryDto;
import com.sipre.garantias.dtos.anColor.AnColorSumaryDto;
import com.sipre.garantias.dtos.anUniBas.AnUniBasSumaryDtos;
import com.sipre.garantias.dtos.anUso.AnUsoSumaryDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class UnidadFisicaSumaryDto {
    private Long id_unidad_fisica;
    private String serial_motor;
    private String serial_chasis;
    private String placa;
    private String kilometraje;
    private String estado_compra;
    private String estado_venta;
    private LocalDate fecha_fabricacion;
    private AnAnoSumaryDto anAno;
    private AnUsoSumaryDto anUso;
    private AnClaseSumaryDto anClase;
    private AnColorSumaryDto anColor;
    private AnUniBasSumaryDtos anUniBas;
}
