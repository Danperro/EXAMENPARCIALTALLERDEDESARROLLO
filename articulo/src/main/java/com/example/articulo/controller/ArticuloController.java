package com.example.articulo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.articulo.model.ArticuloModel;
import com.example.articulo.routes.Routes;
import com.example.articulo.service.ArticuloService;

@RestController
@RequestMapping(Routes.API)
@CrossOrigin(origins = "*")
public class ArticuloController {

    private static final Logger logger = LoggerFactory.getLogger(ArticuloController.class);

    @Autowired
    private final ArticuloService service;

    public ArticuloController(ArticuloService service) {
        this.service = service;
    }

    @PostMapping(Routes.AGREGAR)
    public ArticuloModel guardar(@RequestBody ArticuloModel huesped) {
        logger.info("Guardar nueva articulo: {}", huesped.getIdarticulo());
        return service.guardar(huesped);
    }

}
