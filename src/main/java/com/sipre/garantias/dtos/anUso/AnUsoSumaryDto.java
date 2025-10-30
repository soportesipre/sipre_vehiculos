package com.sipre.garantias.dtos.anUso;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AnUsoSumaryDto {
    private Long id;
    private String nom_uso;
    private String des_uso;
}
