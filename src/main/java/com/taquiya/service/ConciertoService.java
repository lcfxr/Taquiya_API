package com.taquiya.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taquiya.entity.Concierto;
import com.taquiya.repository.ConciertoRepository;

@Service
public class ConciertoService {

    @Autowired
    private ConciertoRepository conciertoRepository;

    public List<Concierto> findAll() {
        return conciertoRepository.findAll();
    }

    public Optional<Concierto> findById(String id) {
        return conciertoRepository.findById(id);
    }

    public Concierto save(Concierto concierto) {
        return conciertoRepository.save(concierto);
    }

    public boolean existsById(String id) {
        return conciertoRepository.existsById(id);
    }

    public void deleteById(String id) {
        conciertoRepository.deleteById(id);
    }
}
