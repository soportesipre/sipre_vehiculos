package com.sipre.garantias.mappers;

import java.util.List;

import org.mapstruct.Mapper;

import com.sipre.garantias.dtos.unidadFisica.UnidadFisicaSumaryDto;
import com.sipre.garantias.models.UnidadFisica;

@Mapper(componentModel = "spring")
public interface UnidadFisicaMapper {

    UnidadFisicaSumaryDto toUnidadFisicaSumaryDto(UnidadFisica unidadFisica);
    List<UnidadFisicaSumaryDto> toUnidadFisicaSumaryDto(List<UnidadFisica> unidadFisica);
}
