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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.taquiya.entity.Concierto;
import com.taquiya.entity.Lugar;
import com.taquiya.service.ConciertoService;
import com.taquiya.service.LugarService;

// Igual que LugarController, aquí solo comento lo nuevo: como cada concierto es de un lugar, hay que decirle en qué lugar se celebra.
@RestController
@RequestMapping("/concierto") // ruta: /taquiya/concierto
public class ConciertoController {

    @Autowired
    private ConciertoService conciertoService;

    // También usa LugarService para buscar el lugar que le pasamos y comprobar que existe
    @Autowired
    private LugarService lugarService;

    // 200 con la lista; si no hay ninguno, 204 (como en el ejemplo del profe)
    @GetMapping
    public ResponseEntity<List<Concierto>> getAll() {
        List<Concierto> conciertos = conciertoService.findAll();
        if (conciertos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(conciertos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        Optional<Concierto> concierto = conciertoService.findById(id);
        if (concierto.isPresent()) {
            return ResponseEntity.ok(concierto.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Error: No existe ningún concierto con ID " + id);
    }

    // @RequestParam lee lo que va detrás de la ? en la URL: /taquiya/concierto?idLugar=L1
    // El lugar va por la URL y no en el JSON porque en Concierto el lugar tiene @JsonBackReference.
    // required = false: es opcional, si no se pone vale null.
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Concierto concierto,
                                    @RequestParam(required = false) String idLugar) {
        if (concierto.getIdConcierto() == null || concierto.getIdConcierto().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: El campo idConcierto es obligatorio");
        }
        if (conciertoService.existsById(concierto.getIdConcierto())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: Ya existe un concierto con ID " + concierto.getIdConcierto());
        }
        // Si me pasan un lugar, compruebo que existe: si no, 404; si existe, se lo pongo al concierto
        if (idLugar != null) {
            Optional<Lugar> lugar = lugarService.findById(idLugar);
            if (lugar.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Error: No existe ningún lugar con ID " + idLugar);
            }
            concierto.setLugar(lugar.get());
        }
        Concierto guardado = conciertoService.save(concierto);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id,
                                    @RequestBody Concierto concierto,
                                    @RequestParam(required = false) String idLugar) {
        Optional<Concierto> existente = conciertoService.findById(id);
        if (existente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: No se puede actualizar. No existe concierto con ID " + id);
        }
        concierto.setIdConcierto(id);
        if (idLugar != null) {
            Optional<Lugar> lugar = lugarService.findById(idLugar);
            if (lugar.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Error: No existe ningún lugar con ID " + idLugar);
            }
            concierto.setLugar(lugar.get());
        } else {
            // Si no me pasan lugar, se queda el que tenía (si no, se quedaría a null)
            concierto.setLugar(existente.get().getLugar());
        }
        return ResponseEntity.ok(conciertoService.save(concierto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        if (!conciertoService.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: No se puede eliminar. No existe concierto con ID " + id);
        }
        try {
            conciertoService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            // 400 si la BD no deja borrarlo porque tiene grupos (TOCA) o tipos de entrada (FK)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: No se puede eliminar el concierto porque tiene grupos o entradas asociadas");
        }
    }
}