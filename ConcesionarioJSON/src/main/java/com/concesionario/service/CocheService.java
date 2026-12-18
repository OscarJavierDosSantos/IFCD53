package com.concesionario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.concesionario.entity.Coche;
import com.concesionario.repository.CocheRepository;

@Service
public class CocheService {

    private final CocheRepository repository;

    public CocheService(CocheRepository repository) {
        this.repository = repository;
    }

    public List<Coche> listar() {
        return repository.findAll();
    }

    public Coche guardar(Coche coche) {
        return repository.save(coche);
    }

    public Optional<Coche> buscar(Long id) {
        return repository.findById(id);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}