package com.sipre.garantias.dtos.anModelo;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AnModeloSumaryDto {

    private long id_modelo;
    private String nom_modelo;

}
