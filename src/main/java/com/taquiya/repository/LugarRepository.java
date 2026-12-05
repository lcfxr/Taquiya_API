package com.taquiya.repository;

/**
 * Creamos al acrpeta Repository. Estas clase son las que hablan con el MySQL. Son interfaces casi vacias, porque es Spring quien escribe el codigo. 
 * Se podria decir que es el DAO de Spring Boot.
 */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.taquiya.entity.Lugar;


@Repository//Le dice a Spring que esta es la clase que accede a los datos
public interface LugarRepository extends JpaRepository<Lugar, String> {
}
/**
 * Vemos que es una interfaz, yo no escribo el codigo, lo hace Spring. 
 * Vemos que extends hereda todos los metodos para trabajar con la bbdd.
 * Los metodos que heredamos son los de findAll(), save(objeto)... y todos lo usaremos despues con el Postman.
 */