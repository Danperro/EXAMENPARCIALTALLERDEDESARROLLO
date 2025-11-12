package com.example.movimiento.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.movimiento.model.MovimientoModel;
import com.example.movimiento.repository.MovimientoRepository;

@Service
public class MovimientoService {
    @Autowired
    private MovimientoRepository repository;

    @SuppressWarnings("null")
    public MovimientoModel guardar(MovimientoModel movi) {
        return repository.save(movi);
    }

    public MovimientoModel buscarxId(int id) {
        return repository.findById(id).orElse(null);
    }
}
