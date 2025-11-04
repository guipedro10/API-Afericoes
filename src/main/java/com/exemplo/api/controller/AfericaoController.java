package com.exemplo.api.controller;

import com.exemplo.api.model.Afericao;
import com.exemplo.api.repository.AfericaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/afericoes")
public class AfericaoController {

    @Autowired
    private AfericaoRepository afericaoRepository;

    @GetMapping
    public List<Afericao> getAllAfericoes() {
        return afericaoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Afericao> getAfericaoById(@PathVariable Long id) {
        return afericaoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Afericao createAfericao(@RequestBody Afericao afericao) {
        afericao.setId(null);
        return afericaoRepository.save(afericao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Afericao> updateAfericao(@PathVariable Long id, @RequestBody Afericao detalhesAfericao) {
        return afericaoRepository.findById(id)
                .map(afericaoExistente -> {
                    afericaoExistente.setIdSensor(detalhesAfericao.getIdSensor());
                    afericaoExistente.setUnidade(detalhesAfericao.getUnidade());
                    afericaoExistente.setValor(detalhesAfericao.getValor());
                    return ResponseEntity.ok(afericaoRepository.save(afericaoExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAfericao(@PathVariable Long id) {
        return afericaoRepository.findById(id)
                .map(afericao -> {
                    afericaoRepository.delete(afericao);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}