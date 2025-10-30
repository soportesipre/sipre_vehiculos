package com.sipre.garantias.dtos.anUniBas;

import com.sipre.garantias.dtos.anModelo.AnModeloSumaryDto;
import com.sipre.garantias.dtos.anTransmision.AnTransmisionSumaryDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AnUniBasSumaryDtos {
    private Long id_uni_bas;
    private String nom_uni_bas;
    private String des_uni_bas;
    private AnTransmisionSumaryDto anTransmision;
    private AnModeloSumaryDto anModelo;
}
