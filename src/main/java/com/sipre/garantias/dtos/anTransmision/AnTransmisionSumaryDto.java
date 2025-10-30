package com.sipre.garantias.dtos.anTransmision;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AnTransmisionSumaryDto {
    private Long id_transmision;
    private String nom_transmision;
    private String des_transmision;
}
