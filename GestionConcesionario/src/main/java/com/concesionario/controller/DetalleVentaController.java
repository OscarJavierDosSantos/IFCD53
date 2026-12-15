package com.concesionario.controller;
import org.springframework.web.bind.annotation.*;

import com.concesionario.entity.DetalleVenta;
import com.concesionario.service.DetalleVentaService;

import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/detalles-ventas")
public class DetalleVentaController {

    private final DetalleVentaService service;

    public DetalleVentaController(DetalleVentaService service) {
        this.service = service;
    }

    @GetMapping
    public List<DetalleVenta> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleVenta> buscar(
            @PathVariable Long id) {
        return service.buscar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DetalleVenta crear(
            @RequestBody DetalleVenta detalle) {
        return service.guardar(detalle);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleVenta> actualizar(
            @PathVariable Long id,
            @RequestBody DetalleVenta detalle) {

        if (service.buscar(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        detalle.setIdDetalle(id);
        return ResponseEntity.ok(service.guardar(detalle));
    }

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