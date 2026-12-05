package com.taquiya.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.taquiya.entity.Concierto;

@Repository
public interface ConciertoRepository extends JpaRepository<Concierto, String> {
}