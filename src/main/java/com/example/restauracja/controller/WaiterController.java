package com.example.restauracja.controller;

import com.example.restauracja.dto.WaiterDTO;
import com.example.restauracja.service.WaiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/waiter")
public class WaiterController {
    private final WaiterService waiterService;

    @PostMapping
    public void addWaiter(@RequestBody WaiterDTO waiterDTO) {
        waiterService.addWaiter(waiterDTO);
    }

    @GetMapping("/page")
    public Page<WaiterDTO> getWaiters(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return waiterService.getWaiterAndTable(pageable);
    }

    @PutMapping("/{id}")
    public void updateWaiter(@PathVariable UUID id, @RequestBody WaiterDTO waiterDTO) {
        waiterService.updateWaiter(waiterDTO, id);
    }

    @DeleteMapping("/{id}")
    public void deleteWaiter(@PathVariable UUID id) {
        waiterService.deleteWaiter(id);
    }
}
