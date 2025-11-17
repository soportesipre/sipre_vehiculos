package com.sipre.garantias.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import org.springframework.stereotype.Component;
import com.sipre.garantias.dtos.garantia.garantiaDto;
import com.sipre.garantias.dtos.garantia.vehiculoDto;
import com.sipre.garantias.dtos.invoice.InvoiceDetailsDto;
import com.sipre.garantias.dtos.invoicedetails.InvoiceDetailsSumaryDto;

@Component
public class mapTogarantiaDto {

    public List<garantiaDto> mapToGarantiaDto(List<InvoiceDetailsDto> invoiceDtos) {
        List<garantiaDto> result = new ArrayList<>();
        
        if (invoiceDtos == null || invoiceDtos.isEmpty()) {
            return result;
        }
        
        for (InvoiceDetailsDto invoiceDto : invoiceDtos) {
            if (invoiceDto.getInvoiceDetails() != null) {
                for (InvoiceDetailsSumaryDto detail : invoiceDto.getInvoiceDetails()) {
                    garantiaDto garantia = buildGarantiaDto(invoiceDto, detail);
                    if (garantia != null) {
                        result.add(garantia);
                    }
                }
            }
        }
        
        return result;
    }

    

    public garantiaDto buildGarantiaDto(InvoiceDetailsDto invoiceDto, InvoiceDetailsSumaryDto detail) {
        if (detail == null || detail.getUnidadFisica() == null) {
            return null;
        }
        
        return garantiaDto.builder()
                // DATOS DEL VEHICULO (desde detail.unidadFisica)
                .vehCodigo(detail.getUnidadFisica().getSerial_chasis())
                .modCodigo(getSafeValue(() -> detail.getUnidadFisica().getAnUniBas().getAnModelo().getNom_modelo()))
                .colCodigo(getSafeValue(() -> detail.getUnidadFisica().getAnColor().getNom_color()))
                .vehSerialMotor(detail.getUnidadFisica().getSerial_motor())
                .vehCertificadoOrigen(null)
                .vehPlaca(detail.getUnidadFisica().getPlaca())
                .edoCodigo(getSafeValue(() -> invoiceDto.getClient().getEstado()))
                .vehAno(getSafeValue(() -> detail.getUnidadFisica().getAnAno().getNom_ano()))
                .ttrCodigo(getSafeValue(() -> detail.getUnidadFisica().getAnUniBas().getAnTransmision().getNom_transmision()))
                .tuvCodigo(getSafeValue(() -> detail.getUnidadFisica().getAnUso().getNom_uso()))
                .tvhCodigo(getSafeValue(() -> detail.getUnidadFisica().getAnClase().getNom_clase()))
                .pvhKMRegistro(detail.getUnidadFisica().getKilometraje())
                
                // DATOS DEL PROPIETARIO (desde invoiceDto.client)
                .proCodigo(getSafeValue(() -> invoiceDto.getClient().getId()))
                .proTipo(getSafeValue(() -> invoiceDto.getClient().getTipo()))
                .proSituacion(getSafeValue(() -> invoiceDto.getClient().getStatus()))
                .proStatus(1)
                .proFechaAfiliacion(getSafeValue(() -> invoiceDto.getClient().getFcreacion()))
                .proFuenteContacto(null)
                .proUltModificacion(null)
                .usuNombre(null)
                .proTipoDocumento(getSafeValue(() -> invoiceDto.getClient().getLci()))
                .proDocumento(getSafeValue(() -> invoiceDto.getClient().getCi()))
                .proNombres(getSafeValue(() -> invoiceDto.getClient().getNombre()))
                .proApellido1(getSafeValue(() -> invoiceDto.getClient().getApellido()))
                .proApellido2(getSafeValue(() -> invoiceDto.getClient().getNomApe()))
                .proSexo(getSafeValue(() -> invoiceDto.getClient().getSexo()))
                .proSaludo(null)
                .proTelefono1(getSafeValue(() -> invoiceDto.getClient().getTelf()))
                .proTelefono2(getSafeValue(() -> invoiceDto.getClient().getOtrotelf()))
                .proTelefono3(null)
                .proTelefono4(null)
                .proTel3Extension(null)
                .proEnvio(null)
                .proEstado(getSafeValue(() -> invoiceDto.getClient().getEstado()))
                .proCiudad(getSafeValue(() -> invoiceDto.getClient().getCiudad()))
                .proUrbanizacion(getSafeValue(() -> invoiceDto.getClient().getUrbanizacion()))
                .proAvenida(getSafeValue(() -> invoiceDto.getClient().getCalle()))
                .proEdificio(getSafeValue(() -> invoiceDto.getClient().getCasa()))
                .proPiso(null)
                .proApartamento(null)
                .proCodigoPostal(null)
                .proNacionalidad(getSafeValue(() -> invoiceDto.getClient().getNacionalidad()))
                .proNacimiento(null)
                .proProfesion(null)
                .proOcupacion(getSafeValue(() -> invoiceDto.getClient().getOcupacion()))
                .proEstadoCivil(getSafeValue(() -> invoiceDto.getClient().getEstado_civil()))
                .proEmailPersonal(getSafeValue(() -> invoiceDto.getClient().getCorreo()))
                .proEmpresa(getSafeValue(() -> invoiceDto.getClient().getCompania()))
                .proCargo(getSafeValue(() -> invoiceDto.getClient().getCargo()))
                .proDepartamento(null)
                .proEmailTrabajo(null)
                .proObservaciones(null)
                
                // DATOS DE LA FACTURA
                .conCodigo(getSafeValue(() -> invoiceDto.getPgEmpresa().getNombre_empresa()))
                .pvhFechaDeCompra(invoiceDto.getFechaRegistroFactura())
                .pvhFactura(invoiceDto.getNumeroFactura())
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
