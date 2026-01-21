package com.example.restauracja.service;

import com.example.restauracja.dto.CreateTableDTO;
import com.example.restauracja.dto.TableEntityDTO;
import com.example.restauracja.exception.ResourceNotFoundException;
import com.example.restauracja.mapper.TableEntityMapper;
import com.example.restauracja.model.TableEntity;
import com.example.restauracja.model.Waiter;
import com.example.restauracja.repository.TableEntityRepository;
import com.example.restauracja.repository.WaiterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TableEntityService {
    private final TableEntityRepository tableEntityRepository;
    private final TableEntityMapper tableEntityMapper;
    private final WaiterRepository waiterRepository;

    public TableEntityDTO addTableEntity(CreateTableDTO createTableDTO) {
        Waiter waiter = waiterRepository.findById(createTableDTO.waiterId())
                .orElseThrow(() -> new ResourceNotFoundException("Waiter", createTableDTO.waiterId()));
        TableEntity saved = new TableEntity();
        saved.setWaiter(waiter);
        saved.setTableNumber(createTableDTO.tableNumber());

        tableEntityRepository.save(saved);
        return tableEntityMapper.mapToDTO(saved);
    }

    public List<TableEntityDTO> getAllTableEntity() {
        return tableEntityMapper.mapToDTOList(tableEntityRepository.findAll());
    }

    public TableEntityDTO updateTableEntity(TableEntityDTO tableEntityDTO, UUID id) {
        TableEntity existingTableEntity = tableEntityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Table", id));

        existingTableEntity.setTableNumber(tableEntityDTO.getTableNumber());

        TableEntity updated = tableEntityRepository.save(existingTableEntity);
        return tableEntityMapper.mapToDTO(updated);
    }

    public void deleteTableEntity(UUID id) {
        tableEntityRepository.deleteById(id);
    }
}
