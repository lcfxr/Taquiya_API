package com.taquiya.service;

import com.taquiya.entity.TipoEntrada;
import com.taquiya.repository.TipoEntradaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipoEntradaService {

    @Autowired
    private TipoEntradaRepository tipoEntradaRepository;

    public List<TipoEntrada> findAll() {
        return tipoEntradaRepository.findAll();
    }

    public Optional<TipoEntrada> findById(String id) {
        return tipoEntradaRepository.findById(id);
    }

    public TipoEntrada save(TipoEntrada tipoEntrada) {
        return tipoEntradaRepository.save(tipoEntrada);
    }

    public boolean existsById(String id) {
        return tipoEntradaRepository.existsById(id);
    }

    public void deleteById(String id) {
        tipoEntradaRepository.deleteById(id);
    }
}
