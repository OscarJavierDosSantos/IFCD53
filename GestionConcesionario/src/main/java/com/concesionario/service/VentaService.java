package com.concesionario.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.concesionario.entity.Venta;
import com.concesionario.repository.VentaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VentaService {

    private final VentaRepository repository;

    public VentaService(VentaRepository repository) {
        this.repository = repository;
    }

    public List<Venta> listar() {
        return repository.findAll();
    }

    public Optional<Venta> buscar(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Venta guardar(Venta venta) {
        return repository.save(venta);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}