package com.sipre.garantias.dtos.garantia;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PropietarioDto {

    private Long proCodigo; //esta por definirse 
    private String proTipo; // tipo de propietario (juridico, natural)
    private String proSituacion; //estatus del propietario 1 activo, 2 inactivo 
    private Integer proStatus; // por defecto siempre en 1
    private LocalDate proFechaAfiliacion; // fecha creación del usuario
    private String proFuenteContacto; //siempre en  null
    private String proUltModificacion;//siempre en null
    private String usuNombre; //siempre en null
    private String proTipoDocumento; // el lci del sistema sipre (j,v,e)
    private String  proDocumento; // documento de identificación nacioanl cedula
    private String proNombres; // nombre del propietario del vehiculo
    private String proApellido1; // apellido del propietario del vehiculo
    private String proApellido2; // nombre y apellido concatenado
    private String proSexo; // sexo del propietario
    private String proSaludo; // siempre en null
    private String proTelefono1; // telefono del propietario -- telf
    private String proTelefono2; // telefono del propietario -- otrotelf
    private String proTelefono3; // siempre en null
    private String proTelefono4; // siempre en null
    private String proTel3Extension; // siempre en null
    private String proEnvio; // siempre en null
    private String proEstado;//  el estado donde vive el propietario  
    private String proCiudad; // ciudad donde vive el propietario
    private String proUrbanizacion; // urbanización donde vivel el propietario
    private String proAvenida; //avenida donde vive el propietario
    private String proEdificio; // edificio donde vive el propietario en nuestra bd es casa
    private String proPiso; //siempre en null
    private String proApartamento; //siempre en null
    private String proCodigoPostal; //siempre en null
    private String proNacionalidad; // nacionalidad del propietario
    private String proNacimiento; //siempre en null
    private String proProfesion; // siempre en null
    private String proOcupacion; //ocupacion del propietario  
    private String proEstadoCivil; // estado civil del propietario
    private String proEmailPersonal; // correo del propietario
    private String proEmpresa; // empresa donde labora el propietario 
    private String proCargo; //cargo laboral del propietario
    private String proDepartamento; // siempre null
    private String proEmailTrabajo; //siempre null
    private String proObservaciones; // siempre null
    private String marCodigo; // marca de la ultima compra que ha hecho el cliente
}
