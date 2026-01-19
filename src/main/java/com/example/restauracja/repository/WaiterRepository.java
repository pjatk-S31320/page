package com.example.restauracja.repository;

import com.example.restauracja.model.Waiter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface WaiterRepository extends JpaRepository<Waiter, UUID> {
    @Query("SELECT w.id FROM Waiter w")
    Page<UUID> findAllIds(Pageable pageable);

    @Query("""
                SELECT DISTINCT w FROM Waiter w
                LEFT JOIN FETCH w.tableEntities
                WHERE w.id IN :ids
            """)
    List<Waiter> findAllWithTables(@Param("ids") List<UUID> ids);
}
