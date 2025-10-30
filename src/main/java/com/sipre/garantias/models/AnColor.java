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
@Table(name="an_color")
public class AnColor {

    @Id
    @GeneratedValue (strategy =  GenerationType.IDENTITY)
    @Column(name = "id_color")
    private Long id_color;

    @OneToMany(mappedBy = "anColor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UnidadFisica> unidadesFisicas;

    @Column(name = "nom_color")
    private String nom_color;

    @Column(name="nomenclatura_color_intt")
    private String nomenclatura_color_intt;

}
