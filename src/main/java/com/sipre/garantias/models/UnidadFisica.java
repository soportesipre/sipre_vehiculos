package com.sipre.garantias.models;

import java.time.LocalDate;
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
@Table(name = "an_unidad_fisica")
public class UnidadFisica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    @Column(name = "id_unidad_fisica")
    private Long id_unidad_fisica;

    @OneToMany(mappedBy = "unidadFisica", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceDetail> invoiceDetals; 

    @ManyToOne
    @JoinColumn(name = "ano")
    private AnAno anAno;

    @ManyToOne
    @JoinColumn(name = "id_uso")
    private AnUso anUso;
    
    @ManyToOne
    @JoinColumn(name = "id_clase")
    private AnClase anClase;

    @ManyToOne
    @JoinColumn(name = "id_color_externo1")
    private AnColor anColor;

    @ManyToOne
    @JoinColumn(name = "id_uni_bas")
    private AnUniBas anUniBas;

    @Column(name ="serial_motor")
    private String serial_motor;
    @Column(name = "placa")
    private String placa;
    @Column(name="fecha_fabricacion")
    private LocalDate fecha_fabricacion;
    @Column(name="serial_chasis")
    private String serial_chasis;
    @Column(name="kilometraje")
    private String kilometraje;
    @Column(name="estado_compra")
    private String estado_compra;
    @Column(name = "estado_venta")
    private String estado_venta;
}
