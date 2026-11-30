package com.fabrizio.gestionenfermedades.infrastructure.adapter.out.persistence.repository;

import com.fabrizio.gestionenfermedades.infrastructure.adapter.out.persistence.entity.EnfermedadJpaEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface EnfermedadJpaRepository
        extends JpaRepository<EnfermedadJpaEntity, Long> {

    List<EnfermedadJpaEntity> findByNivelGravedadIgnoreCase(
            String nivelGravedad
    );

    @Modifying(
            clearAutomatically = true,
            flushAutomatically = true
    )
    @Transactional
    @Query("delete from EnfermedadJpaEntity e where e.id = :id")
    int eliminarDirectoPorId(@Param("id") Long id);
}