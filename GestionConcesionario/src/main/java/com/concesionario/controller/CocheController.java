package com.concesionario.controller;

import org.springframework.web.bind.annotation.*;

import com.concesionario.entity.Coche;
import com.concesionario.service.CocheService;

import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/coches")
public class CocheController {

    private final CocheService service;

    public CocheController(CocheService service) {
        this.service = service;
    }

    @GetMapping
    public List<Coche> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coche> buscar(@PathVariable Long id) {
        return service.buscar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Coche crear(@RequestBody Coche coche) {
        return service.guardar(coche);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coche> actualizar(
            @PathVariable Long id,
            @RequestBody Coche coche) {

        if (service.buscar(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        coche.setIdCoche(id);
        return ResponseEntity.ok(service.guardar(coche));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (service.buscar(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}