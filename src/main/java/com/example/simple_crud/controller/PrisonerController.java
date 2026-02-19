package com.example.simple_crud.controller;

import com.example.simple_crud.service.PrisonerService;
import com.example.simple_crud.dto.PrisonerDTO;
import com.example.simple_crud.model.Prisoner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prisoners")
public class PrisonerController {

    private final PrisonerService prisonerService;

    @Autowired
    public PrisonerController(PrisonerService prisonerService) {
        this.prisonerService = prisonerService;
    }


    @PostMapping
    public ResponseEntity<Prisoner> createPrisoner(@RequestBody Prisoner prisoner) {
        Prisoner createdPrisoner = prisonerService.createPrisoner(prisoner);
        return new ResponseEntity<>(createdPrisoner, HttpStatus.CREATED);
    }


    @GetMapping
    public List<PrisonerDTO> getAllPrisoners() {
        return prisonerService.getAllPrisonersDTO();
    }


    @GetMapping("/{id}")
    public ResponseEntity<PrisonerDTO> getPrisonerById(@PathVariable Long id) {
        return prisonerService.getPrisonerDTOById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Prisoner> updatePrisoner(@PathVariable Long id, @RequestBody Prisoner prisoner) {
        try {
            Prisoner updatedPrisoner = prisonerService.updatePrisoner(id, prisoner);
            return ResponseEntity.ok(updatedPrisoner);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/prisoners/{id} - удалить
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrisoner(@PathVariable Long id) {
        try {
            prisonerService.deletePrisoner(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}