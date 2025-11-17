package com.sipre.garantias.services;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.sipre.garantias.dtos.garantia.vehiculoDto;
import com.sipre.garantias.dtos.json.JsonApiResponse;
import com.sipre.garantias.dtos.unidadFisica.UnidadFisicaSumaryDto;
import com.sipre.garantias.mappers.UnidadFisicaMapper;
import com.sipre.garantias.models.UnidadFisica;
import com.sipre.garantias.repository.IUnidadFisicaRepository;
import com.sipre.garantias.services.interfaces.IUnidadFisica;
import com.sipre.garantias.util.mapToVehiculoGarantiaDto;

@Service
public class UnidadFisicaService implements IUnidadFisica {

    @Autowired
    private IUnidadFisicaRepository unidadFisicaRepository;

    @Autowired
    private UnidadFisicaMapper unidadFisicaMapper;

    @Autowired
     private mapToVehiculoGarantiaDto mapToVehiculoGarantiaDto;
    @Override
    public JsonApiResponse findAll() {
      
        List<UnidadFisica> unidadesFisicas= (List<UnidadFisica>) unidadFisicaRepository.findByEstadoCompraAndEstadoVenta("REGISTRADO","DISPONIBLE");

        //convertir modelos a dtos
        List<UnidadFisicaSumaryDto> unidadFisicaSumaryDtos = unidadFisicaMapper.toUnidadFisicaSumaryDto(unidadesFisicas);

        //convertir modelos dtos a garantiaDto
        List<vehiculoDto> vehiculoDtos= mapToVehiculoGarantiaDto.mapToGarantiaDto(unidadFisicaSumaryDtos);

         return JsonApiResponse.builder()
                .message(HttpStatus.OK.getReasonPhrase())
                .code(HttpStatus.OK.value())
                .data(vehiculoDtos)
                .build();
    }

}
