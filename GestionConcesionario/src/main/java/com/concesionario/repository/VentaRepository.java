package com.concesionario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.concesionario.entity.Venta;

public interface VentaRepository
        extends JpaRepository<Venta, Long> {
}
