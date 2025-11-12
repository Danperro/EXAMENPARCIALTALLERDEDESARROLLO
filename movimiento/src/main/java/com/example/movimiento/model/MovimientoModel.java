package com.example.movimiento.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "movimiento")
@Data
public class MovimientoModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private int idMovimiento;
    
    private int idArticulo;

    private String tipoMovimiento;

    private int cantidad;

    private boolean estado;
}
