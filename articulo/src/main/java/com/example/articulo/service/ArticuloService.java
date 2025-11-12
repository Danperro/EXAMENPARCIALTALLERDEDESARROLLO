package com.example.articulo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.articulo.model.ArticuloModel;
import com.example.articulo.repository.ArticuloRepository;

@Service
public class ArticuloService {
 
    
      @Autowired
    private ArticuloRepository repository;

    
    @SuppressWarnings("null")
    public ArticuloModel guardar(ArticuloModel arti) {
        return repository.save(arti);
    }

}
