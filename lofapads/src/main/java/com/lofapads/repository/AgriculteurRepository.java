package com.lofapads.repository;

import com.lofapads.entity.Agriculteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AgriculteurRepository extends JpaRepository<Agriculteur, Long> {
    Optional<Agriculteur> findByEmail(String email);
}
