package com.sipre.garantias.dtos.anAno;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AnAnoSumaryDto {
    private Long id_ano;
    private String nom_ano;
}
