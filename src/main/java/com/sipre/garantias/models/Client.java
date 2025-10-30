package com.sipre.garantias.models;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "cj_cc_cliente")
public class Client {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Invoice> invoice;
    @Column(name =  "tipo")
    private String tipo;
    @Column(name =  "nombre")
    private String nombre;  
    @Column(name =  "apellido")
    private String apellido;
    @Column(name="lci")
    private String lci;
    @Column(name="ci")
    private String ci;
    @Column(name="contribuyente")
    private String contribuyente;
    @Column(name="direccion")
    private String direccion;
    @Column(name = "telf")
    private String telf;
    @Column(name="status")
    private String status;
    @Column(name="fcreacion")
    private LocalDate fcreacion;
    @Column(name="sexo")
    private String sexo;
    @Column(name = "otrotelf")
    private String otrotelf;
    @Column(name ="estado")
    private String estado;
    @Column(name="ciudad")
    private String ciudad;
    @Column(name = "urbanizacion")
    private String urbanizacion;
    @Column(name="calle")
    private String calle;
    @Column(name="casa")
    private String casa;
    @Column(name = "nacionalidad")
    private String nacionalidad;
    @Column(name = "ocupacion")
    private String ocupacion;
    @Column(name="estado_civil")
    private String estado_civil;
    @Column(name = "correo")
    private String correo;
    @Column(name="cargo")
    private String cargo;
    @Column(name = "compania")
    private String compania;
    
    
}
