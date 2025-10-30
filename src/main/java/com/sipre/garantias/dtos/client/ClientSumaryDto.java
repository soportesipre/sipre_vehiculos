package com.sipre.garantias.dtos.client;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ClientSumaryDto {

    private Long id;
    private String tipo;
    private String nombre;  
    private String apellido;
    private String lci;
    private String ci;
    private String contribuyente;
    private String direccion;
    private String telf;
    private String status;
    private LocalDate fcreacion;
    private String sexo;
    private String otrotelf;
    private String estado;
    private String ciudad;
    private String urbanizacion;
    private String calle;
    private String casa;
    private String nacionalidad;
    private String ocupacion;
    private String estado_civil;
    private String correo;
    private String compania;
    private String cargo;


    


    public String getNomApe() {
        if (nombre == null && apellido == null) {
            return null;
        }
        return (nombre != null ? nombre : "") + " " + (apellido != null ? apellido : "");
    }
}
