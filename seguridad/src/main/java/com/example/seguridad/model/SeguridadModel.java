package com.example.seguridad.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection  = "seguridad")
public class SeguridadModel {
    @Id
    private String id;
    private String nombre;
    private String clave;
}
