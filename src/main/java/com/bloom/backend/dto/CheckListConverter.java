package com.bloom.backend.dto;

import com.bloom.backend.model.CheckList;
import com.bloom.backend.model.CheckListItem;
import java.util.stream.Collectors;

public class CheckListConverter {

    public static CheckListDTO toDTO(CheckList checkList) {
        if (checkList == null) {
            return new CheckListDTO();
        }

        java.util.List<CheckListDTO.CheckListItemDTO> itemDTOs = checkList.getItems().stream()
            .map(item -> new CheckListDTO.CheckListItemDTO(
                item.getId(),
                item.getContent(),
                item.isChecked()
            ))
            .collect(Collectors.toList());

        return new CheckListDTO(
            checkList.getId(),
            checkList.getDate(),
            checkList.getName(),
            itemDTOs
        );
    }

    public static CheckList toEntity(CheckListDTO dto) {
        if (dto == null) {
            return new CheckList();
        }

        CheckList checkList = new CheckList();
        checkList.setId(dto.getId());
        checkList.setDate(dto.getDate());
        checkList.setName(dto.getName());

        if (dto.getItems() != null) {
            java.util.List<CheckListItem> items = dto.getItems().stream()
                .map(itemDTO -> {
                    CheckListItem item = new CheckListItem();
                    item.setId(itemDTO.getId());
                    item.setContent(itemDTO.getContent());
                    item.setChecked(itemDTO.isChecked());
                    item.setCheckList(checkList);
                    return item;
                })
                .collect(Collectors.toList());
            checkList.setItems(items);
        }

        return checkList;
    }
}
