package com.example.movimiento.controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.movimiento.model.MovimientoModel;
import com.example.movimiento.routes.Routes;
import com.example.movimiento.service.MovimientoService;
@RestController
@RequestMapping(Routes.API)
@CrossOrigin(origins = "*")
public class MovimientoController {
    private static final Logger logger = LoggerFactory.getLogger(MovimientoController.class);

    @Autowired
    private final MovimientoService service;

    public MovimientoController(MovimientoService service) {
        this.service = service;
    }


    @PutMapping(Routes.MODIFICAR)
    public MovimientoModel actualizar(@PathVariable int id, @RequestBody MovimientoModel ha) {
        logger.info("Actualizar movimiento con ID {}", id);
        // se busca primero la movimiento
        MovimientoModel existente = service.buscarxId(id);
        // verifica si existe
        if (existente == null) {
            throw new RuntimeException("movimiento con ID " + id + " no encontrado");
        }
        // se cambia los datos
        existente.setIdArticulo(ha.getIdArticulo());
        existente.setTipoMovimiento(ha.getTipoMovimiento());
        existente.setCantidad(ha.getCantidad());
        existente.setEstado(ha.isEstado());
        // mensaje de confirmacion
        logger.info("movimiento actualizadda :{}", id);
        // retorna y se guarda
        return service.guardar(existente);
    }
}
