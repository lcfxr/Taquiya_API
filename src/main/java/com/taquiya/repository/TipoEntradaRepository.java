package com.taquiya.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.taquiya.entity.TipoEntrada;

@Repository
public interface TipoEntradaRepository extends JpaRepository<TipoEntrada, String> {
}