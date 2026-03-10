package com.lofapads.repository;

import com.lofapads.entity.Threshold;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ThresholdRepository extends JpaRepository<Threshold, Long> {

    List<Threshold> findByAgriculteurId(Long agriculteurId);

    Optional<Threshold> findByAgriculteurIdAndParametre(Long agriculteurId, Threshold.TypeParametre parametre);
}
