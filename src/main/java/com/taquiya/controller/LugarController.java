/**
 * El controller es la puerta de la API: recibe la petición de Postman, se la pasa al service y devuelve la respuesta con su código (200, 404…).
 */
package com.taquiya.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taquiya.entity.Lugar;
import com.taquiya.service.LugarService;

@RestController //Es un controlador REST: devuelve datos en JSON (no páginas web)
@RequestMapping("/lugar")
public class LugarController {

    @Autowired //Spring le da el service (el controller usa el service, nunca el repository)
    private LugarService lugarService;

    /**
     * Ahora implementamos los metodos para Postman con el GetMapping, PostMapping, PutMapping....
     *
     */
    @GetMapping
    public ResponseEntity<List<Lugar>> getAll() {//Todos los metodos devuelven un ResponseEntity: una respuesta en la que nosotros elegimos el código.
        List<Lugar> lugares = lugarService.findAll();
        // 200 con la lista; si no hay ninguno, 204 
        if (lugares.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(lugares);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) { //Coge el id de la URL 
        Optional<Lugar> lugar = lugarService.findById(id);
        if (lugar.isPresent()) {
            return ResponseEntity.ok(lugar.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Error: No existe ningún lugar con ID " + id);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Lugar lugar) { //RequestBody: Convierte el JSON que mandas en Postman en un objeto Lugar.
        if (lugar.getIdLugar() == null || lugar.getIdLugar().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: El campo idLugar es obligatorio");
        }
        if (lugarService.existsById(lugar.getIdLugar())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: Ya existe un lugar con ID " + lugar.getIdLugar());
        }
        Lugar guardado = lugarService.save(lugar);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody Lugar lugar) {
        if (!lugarService.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: No se puede actualizar. No existe lugar con ID " + id);
        }
        lugar.setIdLugar(id);
        return ResponseEntity.ok(lugarService.save(lugar));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        if (!lugarService.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)//no existe es el lugar con ese id.
                    .body("Error: No se puede eliminar. No existe lugar con ID " + id);
        }
        try {
            lugarService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)//significa petición mal hecha
                    .body("Error: No se puede eliminar el lugar porque tiene conciertos asociados");
        }
    }
}