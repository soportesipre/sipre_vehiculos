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
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "an_modelo")
public class AnModelo {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private long id_modelo;

    @OneToMany(mappedBy = "anModelo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnUniBas> unidadesBasicas;

    @Column(name = "nom_modelo")
    private String nom_modelo;


   
}
