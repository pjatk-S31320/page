package com.example.restauracja.service;

import com.example.restauracja.dto.WaiterDTO;
import com.example.restauracja.exception.ResourceNotFoundException;
import com.example.restauracja.mapper.WaiterMapper;
import com.example.restauracja.model.Waiter;
import com.example.restauracja.repository.WaiterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WaiterService {
    private final WaiterRepository waiterRepository;
    private final WaiterMapper waiterMapper;

    public WaiterDTO addWaiter(WaiterDTO waiterDTO) {
        Waiter waiter = waiterMapper.mapToWaiter(waiterDTO);
        waiterRepository.save(waiter);
        return waiterMapper.mapToWaiterDTO(waiter);
    }

    public Page<WaiterDTO> getWaiterAndTable(Pageable pageable) {
        Page<UUID> uuidPage = waiterRepository.findAllIds(pageable);
        if (uuidPage.isEmpty()) {
            return Page.empty(pageable);

        }
        List<Waiter> waiters = waiterRepository.findAllWithTables(uuidPage.getContent());
        List<WaiterDTO> waiterDTO = waiterMapper.mapToWaiterDTO(waiters);
        return new PageImpl<>(waiterDTO, pageable, uuidPage.getTotalElements());
    }


    public WaiterDTO updateWaiter(WaiterDTO waiterDTO, UUID id) {
        Waiter existing = waiterRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Waiter", id));
        Waiter waiter = waiterMapper.mapToWaiter(waiterDTO);
        existing.setName(waiter.getName());
        waiterRepository.save(existing);
        return waiterMapper.mapToWaiterDTO(waiter);

    }

    public void deleteWaiter(UUID id) {
        waiterRepository.deleteById(id);
    }


}