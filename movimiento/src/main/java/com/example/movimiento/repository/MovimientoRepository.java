package com.example.movimiento.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.movimiento.model.MovimientoModel;

@Repository
public interface MovimientoRepository extends JpaRepository<MovimientoModel,Integer>{

    
} 
