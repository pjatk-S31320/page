package com.example.restauracja.mapper;

import com.example.restauracja.dto.WaiterDTO;
import com.example.restauracja.model.Waiter;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = TableEntityMapper.class)
public interface WaiterMapper {

    WaiterDTO mapToWaiterDTO(Waiter waiter);

    Waiter mapToWaiter(WaiterDTO waiterDTO);

    List<WaiterDTO> mapToWaiterDTO(List<Waiter> waiters);
}

