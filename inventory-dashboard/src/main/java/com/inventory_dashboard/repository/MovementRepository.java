package com.inventory_dashboard.repository;
import java.util.List;
import com.inventory_dashboard.entity.Movement;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovementRepository
        extends JpaRepository<Movement, String> {
    List<Movement> findByMovementType(
            String movementType
    );

    @Query("""
    SELECT m FROM Movement m
    WHERE (:movementType IS NULL
    OR m.movementType = :movementType)

    AND (:fromDate IS NULL
    OR m.timestamp >= :fromDate)

    AND (:toDate IS NULL
    OR m.timestamp <= :toDate)
""")
    Page<Movement> findFiltered(

            @Param("movementType")
            String movementType,

            @Param("fromDate")
            String fromDate,

            @Param("toDate")
            String toDate,

            Pageable pageable
    );}