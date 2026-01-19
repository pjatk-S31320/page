package com.example.restauracja.service;

import com.example.restauracja.dto.WaiterDTO;
import com.example.restauracja.mapper.WaiterMapper;
import com.example.restauracja.model.Waiter;
import com.example.restauracja.repository.WaiterRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class WaiterService {
    private final WaiterRepository waiterRepository;
    private final WaiterMapper waiterMapper;

    public Waiter addWaiter(WaiterDTO waiterDTO) {
        Waiter waiter = waiterMapper.mapToWaiterDTO(waiterDTO);
        return waiterRepository.save(waiter);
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


    public Waiter updateWaiter(WaiterDTO waiterDTO, UUID id) {
        Waiter waiter = waiterMapper.mapToWaiterDTO(waiterDTO);
        Waiter existing = waiterRepository.findById(id).orElseThrow();
        existing.setName(waiter.getName());
        return waiterRepository.save(existing);

    }

    public void deleteWaiter(UUID id) {
        waiterRepository.deleteById(id);
    }


}