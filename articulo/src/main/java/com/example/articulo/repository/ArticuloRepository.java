package com.example.articulo.repository;

import org.springframework.stereotype.Repository;
import com.example.articulo.model.ArticuloModel;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ArticuloRepository extends JpaRepository<ArticuloModel, Integer> {

}
