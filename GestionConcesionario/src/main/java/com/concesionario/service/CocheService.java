package com.concesionario.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.concesionario.entity.Coche;
import com.concesionario.repository.CocheRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CocheService {

    private final CocheRepository repository;

    public CocheService(CocheRepository repository) {
        this.repository = repository;
    }

    public List<Coche> listar() {
        return repository.findAll();
    }

    public Optional<Coche> buscar(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Coche guardar(Coche coche) {
        return repository.save(coche);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}