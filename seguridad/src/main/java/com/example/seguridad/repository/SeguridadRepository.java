package com.example.seguridad.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.seguridad.model.SeguridadModel;

@Repository
public interface SeguridadRepository extends MongoRepository<SeguridadModel, String> {
    SeguridadModel findByNombreAndClave(String nombre, String clave);
}
