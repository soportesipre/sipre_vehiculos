package com.sipre.garantias.models;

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
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "an_clase")
public class AnClase {
    @Id
    @GeneratedValue (strategy =  GenerationType.IDENTITY)
    @Column(name = "id_clase")
    private Long id_clase;

    @OneToMany(mappedBy = "anClase", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UnidadFisica> unidadesFisicas;

    @Column(name="nom_clase")
    private String nom_clase;

    @Column(name="des_clase")
    private String des_clase;

    @Column(name="nomenclatura_clase_intt")
    private String nomenclatura_clase_intt;

}
