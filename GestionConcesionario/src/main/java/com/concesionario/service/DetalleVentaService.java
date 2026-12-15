package com.concesionario.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.concesionario.entity.DetalleVenta;
import com.concesionario.repository.DetalleVentaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleVentaService {

    private final DetalleVentaRepository repository;

    public DetalleVentaService(
            DetalleVentaRepository repository) {
        this.repository = repository;
    }

    public List<DetalleVenta> listar() {
        return repository.findAll();
    }

    public Optional<DetalleVenta> buscar(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public DetalleVenta guardar(DetalleVenta detalle) {
        return repository.save(detalle);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}