package com.example.simple_crud.service;

import com.example.simple_crud.dto.PrisonerDTO;
import com.example.simple_crud.model.Prisoner;
import com.example.simple_crud.repository.PrisonerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PrisonerService {

    private final PrisonerRepository prisonerRepository;


    @Autowired
    public PrisonerService(PrisonerRepository prisonerRepository) {
        this.prisonerRepository = prisonerRepository;
    }


    @Transactional
    public Prisoner createPrisoner(Prisoner prisoner) {
        return prisonerRepository.save(prisoner);
    }


    public List<Prisoner> getAllPrisoners() {
        return prisonerRepository.findAll();
    }


    public Optional<Prisoner> getPrisonerById(Long id) {
        return prisonerRepository.findById(id);
    }


    @Transactional
    public Prisoner updatePrisoner(Long id, Prisoner prisonerDetails) {
        Prisoner prisoner = prisonerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Заключенный не найден с id: " + id));


        prisoner.setName(prisonerDetails.getName());
        prisoner.setAge(prisonerDetails.getAge());
        prisoner.setDescription(prisonerDetails.getDescription());

        return prisonerRepository.save(prisoner);
    }


    @Transactional
    public void deletePrisoner(Long id) {
        if (!prisonerRepository.existsById(id)) {
            throw new RuntimeException("Заключенный не найден с id: " + id);
        }
        prisonerRepository.deleteById(id);
    }


    private PrisonerDTO convertToDTO(Prisoner prisoner) {
        PrisonerDTO dto = new PrisonerDTO();
        dto.setId(prisoner.getId());
        dto.setName(prisoner.getName());
        dto.setAge(prisoner.getAge());
        dto.setDescription(prisoner.getDescription());

        return dto;
    }


    public List<PrisonerDTO> getAllPrisonersDTO() {
        return prisonerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }


    public Optional<PrisonerDTO> getPrisonerDTOById(Long id) {
        return prisonerRepository.findById(id)
                .map(this::convertToDTO);
    }
}