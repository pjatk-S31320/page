package com.example.restauracja.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "table_entity")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TableEntity {
    @Id
    @GeneratedValue
    private UUID id;

    private String tableNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    private Waiter waiter;
}
