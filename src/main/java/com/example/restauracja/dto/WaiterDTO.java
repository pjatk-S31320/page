package com.example.restauracja.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class WaiterDTO {
    private UUID id;
    private String name;
    private List<TableEntityDTO> tableEntities;


}
