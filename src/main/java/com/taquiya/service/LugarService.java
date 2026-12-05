/**
 * Esta carpeta es el intermedario entre Controller y Repository.
 * El controller le pide al Service y el Service se lo pide a Repository. Es como lo usado en el MVC.
 */
package com.taquiya.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taquiya.entity.Lugar;
import com.taquiya.repository.LugarRepository;

@Service//Le dice a Spring que cree un obgeto. 
public class LugarService {

    @Autowired//Spring me da el repository ya creado, sin hacer new.
    //Cada metodo llama al repositorio y devuelve lo que este le da.  
    private LugarRepository lugarRepository;

    public List<Lugar> findAll() {
        return lugarRepository.findAll();
    }

    public Optional<Lugar> findById(String id) {
        return lugarRepository.findById(id);
    }

    public Lugar save(Lugar lugar) {
        return lugarRepository.save(lugar);
    }

    public boolean existsById(String id) {
        return lugarRepository.existsById(id);
    }

    public void deleteById(String id) {
        lugarRepository.deleteById(id);
    }
}
