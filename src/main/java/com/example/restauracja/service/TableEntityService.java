package com.example.restauracja.service;

import com.example.restauracja.dto.TableEntityDTO;
import com.example.restauracja.mapper.TableEntityMapper;
import com.example.restauracja.model.TableEntity;
import com.example.restauracja.model.Waiter;
import com.example.restauracja.repository.TableEntityRepository;
import com.example.restauracja.repository.WaiterRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TableEntityService {
    private final TableEntityRepository tableEntityRepository;
    private final TableEntityMapper tableEntityMapper;
    private final WaiterRepository waiterRepository;

    public TableEntityDTO addTableEntity(TableEntityDTO tableEntityDTO, UUID waiterId) {
        TableEntity tableEntity = tableEntityMapper.mapToEntity(tableEntityDTO);
        Waiter waiter = waiterRepository.findById(waiterId)
                .orElseThrow(() -> new RuntimeException("Waiter not found: " + waiterId));
        tableEntity.setWaiter(waiter);

        TableEntity saved = tableEntityRepository.save(tableEntity);
        return tableEntityMapper.mapToDTO(saved);
    }

    public List<TableEntityDTO> getAllTableEntity() {
        return tableEntityMapper.mapToDTOList(tableEntityRepository.findAll());
    }

    public TableEntityDTO updateTableEntity(TableEntityDTO tableEntityDTO, UUID id) {
        TableEntity existingTableEntity = tableEntityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Table not found: " + id));

        existingTableEntity.setTableNumber(tableEntityDTO.getTableNumber());

        TableEntity updated = tableEntityRepository.save(existingTableEntity);
        return tableEntityMapper.mapToDTO(updated);
    }

    public void deleteTableEntity(UUID id) {
        tableEntityRepository.deleteById(id);
    }
}
