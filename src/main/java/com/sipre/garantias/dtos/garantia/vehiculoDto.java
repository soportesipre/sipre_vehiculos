package com.sipre.garantias.dtos.garantia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class vehiculoDto {

    private String vehCodigo; // vin o codigo del vehiculo (serial del chasis)
    private String modCodigo; // modelo del vehiculo
    private String colCodigo; // color del vehiculo
    private String vehSerialMotor; // serial del motor del vehiculo
    private String vehCertificadoOrigen;// null no se guarda en la bd de sipre
    private String vehPlaca;    //placa del vehiculo
    private String edoCodigo; // estado del pais en el que se compró el vehiculo
    private String vehAno; // año de fabricación
    private String ttrCodigo; // tipo de  transmision del vehiculo
    private String tuvCodigo; //tipo del vehiculo (en el sistema de sipre es uso del vehiculo , particular, comercial)
    private String tvhCodigo; //tipo de uso del vehiculo (en el sistema de sipre es el tipo de vehiculo, moto, vehiculo) 
    private String pvhKMRegistro; // kilometraje del vehiculo
}
