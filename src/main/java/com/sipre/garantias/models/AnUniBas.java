package com.sipre.garantias.models;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name="an_uni_bas")
public class AnUniBas {
    
    @Id
    @GeneratedValue (strategy =  GenerationType.IDENTITY)
    @Column(name = "id_uni_bas")
    private Long id_uni_bas;

    @OneToMany(mappedBy = "anUniBas", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UnidadFisica> unidadesFisicas;

    @ManyToOne
    @JoinColumn(name = "trs_uni_bas")
    private AnTransmision anTransmision;
    
    @ManyToOne
    @JoinColumn(name = "mod_uni_bas")
    private AnModelo anModelo;

    @Column(name="nom_uni_bas")
    private String nom_uni_bas;

    @Column(name="des_uni_bas")
    private String des_uni_bas;
}
