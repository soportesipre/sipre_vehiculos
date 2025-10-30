package com.sipre.garantias.repository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.sipre.garantias.models.Client;

@Repository
public interface IClientRespository  extends CrudRepository<Client, Long>{

}
