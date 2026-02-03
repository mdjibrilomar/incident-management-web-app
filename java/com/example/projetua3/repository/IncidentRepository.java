package com.example.projetua3.repository;

import com.example.projetua3.model.Incident;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    Page<Incident> findAllByOrderByDateCreationDesc(Pageable pageable);
}
