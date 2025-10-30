package com.sipre.garantias.models;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "cj_cc_factura_detalle_vehiculo")
public class InvoiceDetail {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id_factura_detalle_vehiculo")
        private Long id_factura_detalle_vehiculo;
        @ManyToOne
        @JoinColumn(name = "id_Factura")
        private Invoice invoice;
        @ManyToOne
        @JoinColumn(name="id_unidad_fisica")
        private UnidadFisica unidadFisica;
        @Column(name = "precio_unitario")
        private Double precio_unitario;
        @Column(name = "costo_compra")
        private Double costo_compra;
        @Column(name="precio_compra")
        private Double precio_compra;
        
}
