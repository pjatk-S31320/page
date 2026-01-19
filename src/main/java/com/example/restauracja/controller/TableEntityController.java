package com.example.restauracja.controller;

import com.example.restauracja.dto.TableEntityDTO;
import com.example.restauracja.service.TableEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/entity")
public class TableEntityController {
    private final TableEntityService tableEntityService;

    @GetMapping
    public List<TableEntityDTO> getAllTable() {
        return tableEntityService.getAllTableEntity();

    }

    @PostMapping
    public TableEntityDTO addTable(@RequestParam UUID waiterId,
                                   @RequestBody TableEntityDTO tableEntityDTO) {
        return tableEntityService.addTableEntity(tableEntityDTO, waiterId);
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
