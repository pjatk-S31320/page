package com.example.restauracja.repository;

import com.example.restauracja.model.TableEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TableEntityRepository extends JpaRepository<TableEntity, UUID> {
}
