package com.lofapads.repository;

import com.lofapads.entity.Mesure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MesureRepository extends JpaRepository<Mesure, Long> {

    List<Mesure> findByHangarIdOrderByTimestampDesc(Long hangarId);

    List<Mesure> findByHangarIdAndTimestampBetweenOrderByTimestampDesc(
            Long hangarId, LocalDateTime debut, LocalDateTime fin);

    // Dernière mesure d'un hangar
    Mesure findFirstByHangarIdOrderByTimestampDesc(Long hangarId);

    // Mesures en alerte par hangar
    List<Mesure> findByHangarIdAndAlerteDeclencheeTrue(Long hangarId);

    // Statistiques THI moyen sur les dernières 24h
    @Query("SELECT AVG(m.thi) FROM Mesure m WHERE m.hangar.id = :hangarId AND m.timestamp >= :depuis")
    Double findAvgThiDepuis(Long hangarId, LocalDateTime depuis);
}
