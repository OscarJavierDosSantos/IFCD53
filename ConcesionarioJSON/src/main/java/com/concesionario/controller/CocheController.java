package com.concesionario.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.concesionario.entity.Coche;
import com.concesionario.service.CocheService;

@RestController
@RequestMapping("/api/coches")
public class CocheController {

    private final CocheService service;

    public CocheController(CocheService service) {
        this.service = service;
    }

    // LISTAR COCHES
    @GetMapping
    public List<Coche> listar() {
        return service.listar();
    }

    // CREAR COCHE
    @PostMapping
    public ResponseEntity<Coche> crear(
            @RequestBody Coche coche) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.guardar(coche));
    }

    // ACTUALIZAR COCHE
    @PutMapping("/{id}")
    public ResponseEntity<Coche> actualizar(
            @PathVariable Long id,
            @RequestBody Coche coche) {

        return service.buscar(id)
                .map(existente -> {
                    coche.setId(id);
                    return ResponseEntity.ok(
                            service.guardar(coche));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR COCHE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        if (service.buscar(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}