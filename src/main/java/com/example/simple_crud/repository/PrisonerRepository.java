package com.example.simple_crud.repository;

import com.example.simple_crud.model.Prisoner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrisonerRepository extends JpaRepository<Prisoner, Long> {
}
