package com.sipre.garantias.dtos.anModelo;



import java.util.List;

import com.sipre.garantias.models.AnUniBas;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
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
