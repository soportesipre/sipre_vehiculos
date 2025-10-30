package com.sipre.garantias.dtos.pgEmpresa;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PgEmpresaSumaryDto {
     private Long id_empresa;
    private String nombre_empresa;
    private String ciudad_empresa;
}
