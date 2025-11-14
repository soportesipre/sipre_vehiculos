package com.sipre.garantias.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.sipre.garantias.models.UnidadFisica;

@Repository
public interface IUnidadFisicaRepository extends CrudRepository<UnidadFisica,Long> {

}
