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
@Table(name="pg_empresa")
public class PgEmpresa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empresa")
    private Long id_empresa;

    @OneToMany(mappedBy = "pgEmpresa", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Invoice> invoice;

    @Column(name="nombre_empresa")
    private String nombre_empresa;
    @Column(name="ciudad_empresa")
    private String ciudad_empresa;

    
}
