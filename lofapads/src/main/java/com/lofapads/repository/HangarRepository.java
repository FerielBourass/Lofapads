package com.lofapads.repository;

import com.lofapads.entity.Hangar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HangarRepository extends JpaRepository<Hangar, Long> {

    List<Hangar> findByAgriculteurId(Long agriculteurId);

    @Query("SELECT h FROM Hangar h JOIN FETCH h.agriculteur WHERE h.id = :id")
    java.util.Optional<Hangar> findByIdWithAgriculteur(Long id);
}
