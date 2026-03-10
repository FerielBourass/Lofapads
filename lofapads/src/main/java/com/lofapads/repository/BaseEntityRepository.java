package com.lofapads.repository;

import com.lofapads.entity.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BaseEntityRepository extends JpaRepository<BaseEntity, Long> {
    Optional<BaseEntity> findByEmail(String email);
    boolean existsByEmail(String email);
}
