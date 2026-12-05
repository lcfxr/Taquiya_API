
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
import com.taquiya.entity.TipoEntrada;
import com.taquiya.service.ConciertoService;
import com.taquiya.service.TipoEntradaService;

@RestController
@RequestMapping("/tipo_entrada")
public class TipoEntradaController {

    @Autowired
    private TipoEntradaService tipoEntradaService;

    @Autowired
    private ConciertoService conciertoService;


    @GetMapping
    public ResponseEntity<List<TipoEntrada>> getAll() {
        return ResponseEntity.ok(tipoEntradaService.findAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        Optional<TipoEntrada> tipo = tipoEntradaService.findById(id);
        if (tipo.isPresent()) {
            return ResponseEntity.ok(tipo.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Error: No existe ningún tipo de entrada con ID " + id);
    }


    @PostMapping
    public ResponseEntity<?> create(@RequestBody TipoEntrada tipoEntrada,
                                    @RequestParam(required = false) String idConcierto) {
        if (tipoEntrada.getIdTipo() == null || tipoEntrada.getIdTipo().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: El campo idTipo es obligatorio");
        }
        if (tipoEntradaService.existsById(tipoEntrada.getIdTipo())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: Ya existe un tipo de entrada con ID " + tipoEntrada.getIdTipo());
        }
        if (idConcierto != null) {
            Optional<Concierto> concierto = conciertoService.findById(idConcierto);
            if (concierto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Error: No existe ningún concierto con ID " + idConcierto);
            }
            tipoEntrada.setConcierto(concierto.get());
        }
        TipoEntrada guardado = tipoEntradaService.save(tipoEntrada);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id,
                                    @RequestBody TipoEntrada tipoEntrada,
                                    @RequestParam(required = false) String idConcierto) {
        Optional<TipoEntrada> existente = tipoEntradaService.findById(id);
        if (existente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: No se puede actualizar. No existe tipo de entrada con ID " + id);
        }
        tipoEntrada.setIdTipo(id);
        if (idConcierto != null) {
            Optional<Concierto> concierto = conciertoService.findById(idConcierto);
            if (concierto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Error: No existe ningún concierto con ID " + idConcierto);
            }
            tipoEntrada.setConcierto(concierto.get());
        } else {
            tipoEntrada.setConcierto(existente.get().getConcierto());
        }
        return ResponseEntity.ok(tipoEntradaService.save(tipoEntrada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        if (!tipoEntradaService.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: No se puede eliminar. No existe tipo de entrada con ID " + id);
        }
        try {
            tipoEntradaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: No se puede eliminar el tipo de entrada porque ya tiene entradas compradas o en favoritos");
        }
    }
}
