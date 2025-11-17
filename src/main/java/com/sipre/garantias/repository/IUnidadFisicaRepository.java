package com.sipre.garantias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sipre.garantias.models.UnidadFisica;

@Repository
public interface IUnidadFisicaRepository extends CrudRepository<UnidadFisica,Long> {
    
    @Query("SELECT u FROM UnidadFisica u WHERE u.estado_compra = :estado_compra AND u.estado_venta = :estado_venta")
    List<UnidadFisica> findByEstadoCompraAndEstadoVenta(@Param("estado_compra") String estado_compra,@Param("estado_venta") String estado_venta);
}
