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
@Table(name="an_ano")
public class AnAno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_ano")
    private Long id_ano;
    
    @OneToMany(mappedBy = "anAno", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UnidadFisica> unidadesFisicas;

    @Column(name = "nom_ano")
    private String nom_ano;
    @Column(name = "des_ano")
    private String des_ano;
    
}
