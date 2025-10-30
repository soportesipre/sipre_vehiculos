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
@Table(name="an_uso")
public class AnUso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_uso")
    private Long id;

    @OneToMany(mappedBy = "anUso", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UnidadFisica> unidadesFisicas;


    @Column(name="nom_uso")
    private String nom_uso;

    @Column(name="des_uso")
    private String des_uso;
}
