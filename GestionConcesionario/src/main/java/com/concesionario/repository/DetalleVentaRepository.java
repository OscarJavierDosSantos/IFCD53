package com.concesionario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.concesionario.entity.DetalleVenta;

public interface DetalleVentaRepository
        extends JpaRepository<DetalleVenta, Long> {
}