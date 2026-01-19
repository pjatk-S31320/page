package com.example.restauracja.mapper;

import com.example.restauracja.dto.TableEntityDTO;
import com.example.restauracja.model.TableEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TableEntityMapper {
    TableEntityDTO mapToDTO(TableEntity tableEntity);

    TableEntity mapToEntity(TableEntityDTO tableEntityDTO);

    List<TableEntityDTO> mapToDTOList(List<TableEntity> tableEntityDTOList);
}
