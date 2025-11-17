package com.sipre.garantias.util;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import org.springframework.stereotype.Component;

import com.sipre.garantias.dtos.garantia.vehiculoDto;
import com.sipre.garantias.dtos.unidadFisica.UnidadFisicaSumaryDto;

@Component
public class mapToVehiculoGarantiaDto {

     public List<vehiculoDto> mapToGarantiaDto(List<UnidadFisicaSumaryDto> unidadFisicaSumaryDtos) {
        List<vehiculoDto> result = new ArrayList<>();
        
        if (unidadFisicaSumaryDtos == null || unidadFisicaSumaryDtos.isEmpty()) {
            return result;
        }
        
        for (UnidadFisicaSumaryDto unidadFisicaSumaryDto : unidadFisicaSumaryDtos) {
                    vehiculoDto  vehiDto = buildVehiculoDto(unidadFisicaSumaryDto);
                    if (vehiDto != null) {
                        result.add(vehiDto);
                    }
        }
        
        return result;
    }


    public vehiculoDto buildVehiculoDto(UnidadFisicaSumaryDto unidadFisicaSumaryDto){

        return vehiculoDto.builder()
                .vehCodigo(unidadFisicaSumaryDto.getSerial_chasis())
                .modCodigo(getSafeValue(() -> unidadFisicaSumaryDto.getAnUniBas().getAnModelo().getNom_modelo()))
                .colCodigo(getSafeValue(() -> unidadFisicaSumaryDto.getAnColor().getNom_color()))
                .vehSerialMotor(unidadFisicaSumaryDto.getSerial_motor())
                .vehCertificadoOrigen(null)
                .vehPlaca(unidadFisicaSumaryDto.getPlaca())
                .vehAno(getSafeValue(() -> unidadFisicaSumaryDto.getAnAno().getNom_ano()))
                .ttrCodigo(getSafeValue(() -> unidadFisicaSumaryDto.getAnUniBas().getAnTransmision().getNom_transmision()))
                .tuvCodigo(getSafeValue(() -> unidadFisicaSumaryDto.getAnUso().getNom_uso()))
                .tvhCodigo(getSafeValue(() -> unidadFisicaSumaryDto.getAnClase().getNom_clase()))
                .pvhKMRegistro(unidadFisicaSumaryDto.getKilometraje())
                .build();
    }

    private <T> T getSafeValue(Supplier<T> supplier) {
        try {
            return supplier.get();
        } catch (NullPointerException e) {
            return null;
        }
    }
}
