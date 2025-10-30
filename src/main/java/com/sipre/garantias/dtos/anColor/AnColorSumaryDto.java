package com.sipre.garantias.dtos.anColor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AnColorSumaryDto {
    private Long id_color;
    private String nom_color;
    private String nomenclatura_color_intt;
}
