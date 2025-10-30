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
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "cj_cc_encabezadofactura")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idFactura")
    private Long idFactura;
    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceDetail> invoiceDetails;

    @ManyToOne
    @JoinColumn(name = "idCliente")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "id_empresa")
    private PgEmpresa pgEmpresa;

    
    @Column(name = "numeroFactura")
    private String numeroFactura;
    @Column(name ="numeroControl")
    private String numeroControl;
    @Column(name= "fechaRegistroFactura")
    private LocalDate fechaRegistroFactura;
    @Column(name="idDepartamentoOrigenFactura")
    private Long idDepartamentoOrigenFactura;
    @Column(name="montoTotalFactura")
    private Double montoTotalFactura;
    @Column(name="subtotalFactura")
    private Double subtotalFactura;
    @Column(name="calculoIvaFactura")
    private Double calculoIvaFactura;
    @Column(name="saldoFactura")
    private Double saldoFactura;
    @Column(name="observacionFactura")
    private String observacionFactura;
    

}
