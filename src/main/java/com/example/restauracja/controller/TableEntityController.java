package com.example.restauracja.controller;

import com.example.restauracja.dto.CreateTableDTO;
import com.example.restauracja.dto.TableEntityDTO;
import com.example.restauracja.service.TableEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/table")
public class TableEntityController {
    private final TableEntityService tableEntityService;

    @GetMapping
    public List<TableEntityDTO> getAllTable() {
        return tableEntityService.getAllTableEntity();

    }

    @PostMapping
    public TableEntityDTO addTables(@RequestBody CreateTableDTO createTableDTO) {
        return tableEntityService.addTableEntity(createTableDTO);
    }

    @PutMapping("/{id}")
    public TableEntityDTO updateTable(@PathVariable UUID id,
                                      @RequestBody TableEntityDTO tableEntityDTO) {
        return tableEntityService.updateTableEntity(tableEntityDTO, id);
    }

    @DeleteMapping("/{id}")
    public void deleteTable(@PathVariable UUID id) {
        tableEntityService.deleteTableEntity(id);
    }
}
