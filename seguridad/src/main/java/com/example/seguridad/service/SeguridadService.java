package com.example.seguridad.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.seguridad.model.SeguridadModel;
import com.example.seguridad.repository.SeguridadRepository;

@Service
public class SeguridadService {
     @Autowired
    private SeguridadRepository repository;


    public SeguridadModel login(String nombre, String clave) {
        return repository.findByNombreAndClave(nombre, clave);
    }
}
