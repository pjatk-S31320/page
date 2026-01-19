package com.example.restauracja.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class TableEntityDTO {
    private UUID id;
    private String tableNumber;

}
