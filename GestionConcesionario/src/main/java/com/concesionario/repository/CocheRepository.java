package com.concesionario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.concesionario.entity.Coche;

public interface CocheRepository
        extends JpaRepository<Coche, Long> {
}