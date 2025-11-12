package com.example.seguridad.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.seguridad.model.SeguridadModel;
import com.example.seguridad.routes.Routes;
import com.example.seguridad.service.SeguridadService;

@RestController
@RequestMapping(Routes.API)
@CrossOrigin(origins = "*")
public class SeguridadController {
    private static final Logger logger = LoggerFactory.getLogger(SeguridadController.class);

    @Autowired
    private final SeguridadService service;

    public SeguridadController(SeguridadService service) {
        this.service = service;
    }

    @PostMapping(Routes.LOGIN)
    public String login(@RequestBody SeguridadModel user) {
        logger.info("Intento de login con usuario: {}", user.getNombre());

        SeguridadModel usuario = service.login(user.getNombre(), user.getClave());

        if (usuario != null) {
            logger.info("Login exitoso para usuario: {}", usuario.getNombre());
            return "Acceso permitido: Bienvenido " + usuario.getNombre();
        } else {
            logger.warn("Login fallido para usuario: {}", user.getNombre());
            return " Credenciales incorrectas";
        }
    }
}
