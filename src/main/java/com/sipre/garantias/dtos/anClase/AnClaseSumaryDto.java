package com.sipre.garantias.dtos.anClase;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AnClaseSumaryDto {
    private Long id_clase;
    private String nom_clase;
    private String des_clase;
    private String nomenclatura_clase_intt;
}
