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
@Table(name="an_transmision")
public class AnTransmision {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_transmision")
    private Long id_transmision;

    @OneToMany(mappedBy = "anTransmision", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnUniBas> unidadesBasicas;

    @Column(name="nom_transmision")
    private String nom_transmision;
    @Column(name="des_transmision")
    private String des_transmision;
}
