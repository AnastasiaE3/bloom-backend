package com.bloom.backend.controller;

import com.bloom.backend.dto.CheckListConverter;
import com.bloom.backend.dto.CheckListDTO;
import com.bloom.backend.dto.CheckListItemRequestDTO;
import com.bloom.backend.model.CheckList;
import com.bloom.backend.model.CheckListItem;
import com.bloom.backend.repository.CheckListRepository;
import com.bloom.backend.repository.CheckListItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lists")
@CrossOrigin(origins = "${CORS_ALLOWED_ORIGINS:http://localhost:3000}")
public class CheckListController {
    
    @Autowired
    private CheckListRepository checkListRepository;
    
    @Autowired
    private CheckListItemRepository checkListItemRepository;
    
    /**
     * GET /api/lists?date=2026-05-27
     * Retrieves all lists with their items for a specific date
     */
    @GetMapping
    @ResponseBody
    public ResponseEntity<List<CheckListDTO>> getListsByDate(@RequestParam(required = false) String date) {
        if (date == null || date.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        List<CheckList> lists = checkListRepository.findByDate(date);
        List<CheckListDTO> dtos = lists.stream()
            .map(CheckListConverter::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    /**
     * POST /api/lists
     * Creates a new checklist
     */
    @PostMapping
    @ResponseBody
    public ResponseEntity<CheckListDTO> createList(@RequestBody CheckListDTO checkListDTO) {
        if (checkListDTO == null || checkListDTO.getDate() == null || checkListDTO.getDate().isEmpty() ||
            checkListDTO.getName() == null || checkListDTO.getName().isEmpty()) {
            return ResponseEntity.ok(new CheckListDTO());
        }
        
        CheckList checkList = CheckListConverter.toEntity(checkListDTO);
        CheckList savedCheckList = checkListRepository.save(checkList);
        CheckListDTO resultDTO = CheckListConverter.toDTO(savedCheckList);
        return ResponseEntity.ok(resultDTO);
    }
    
    /**
     * DELETE /api/lists/{id}
     * Deletes a checklist and all its items
     */
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteList(@PathVariable Long id) {
        Optional<CheckList> checkList = checkListRepository.findById(id);
        if (checkList.isPresent()) {
            checkListRepository.deleteById(id);
        }
        return ResponseEntity.ok(Collections.emptyMap());
    }
    
    /**
     * POST /api/lists/{id}/items
     * Adds an item to a checklist
     */
    @PostMapping("/{id}/items")
    @ResponseBody
    public ResponseEntity<CheckListDTO.CheckListItemDTO> addItemToList(@PathVariable Long id, 
                                                                         @RequestBody CheckListItemRequestDTO itemRequest) {
        Optional<CheckList> checkList = checkListRepository.findById(id);
        if (!checkList.isPresent()) {
            return ResponseEntity.ok(new CheckListDTO.CheckListItemDTO());
        }
        if (itemRequest == null || itemRequest.getText() == null || itemRequest.getText().isEmpty()) {
            return ResponseEntity.ok(new CheckListDTO.CheckListItemDTO());
        }
        
        CheckList list = checkList.get();
        CheckListItem item = new CheckListItem();
        item.setContent(itemRequest.getText());
        item.setChecked(false);
        item.setCheckList(list);
        CheckListItem savedItem = checkListItemRepository.save(item);
        list.addItem(savedItem);
        
        CheckListDTO.CheckListItemDTO resultDTO = new CheckListDTO.CheckListItemDTO(
            savedItem.getId(),
            savedItem.getContent(),
            savedItem.isChecked()
        );
        return ResponseEntity.ok(resultDTO);
    }
    
    /**
     * PUT /api/lists/items/{id}
     * Toggles the checkbox status of an item or updates checked status
     */
    @PutMapping("/items/{id}")
    @ResponseBody
    public ResponseEntity<CheckListDTO.CheckListItemDTO> updateItemCheckbox(@PathVariable Long id, 
                                                                             @RequestBody CheckListItemRequestDTO itemRequest) {
        Optional<CheckListItem> item = checkListItemRepository.findById(id);
        if (!item.isPresent()) {
            return ResponseEntity.ok(new CheckListDTO.CheckListItemDTO());
        }
        CheckListItem checkListItem = item.get();
        
        // If checked status is provided, use it; otherwise toggle
        if (itemRequest != null && itemRequest.getChecked() != null) {
            checkListItem.setChecked(itemRequest.getChecked());
        } else {
            checkListItem.setChecked(!checkListItem.isChecked());
        }
        
        CheckListItem updatedItem = checkListItemRepository.save(checkListItem);
        
        CheckListDTO.CheckListItemDTO resultDTO = new CheckListDTO.CheckListItemDTO(
            updatedItem.getId(),
            updatedItem.getContent(),
            updatedItem.isChecked()
        );
        return ResponseEntity.ok(resultDTO);
    }
    
    /**
     * DELETE /api/lists/items/{id}
     * Deletes an item from a checklist
     */
    @DeleteMapping("/items/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteItem(@PathVariable Long id) {
        Optional<CheckListItem> item = checkListItemRepository.findById(id);
        if (item.isPresent()) {
            checkListItemRepository.deleteById(id);
        }
        return ResponseEntity.ok(Collections.emptyMap());
    }
}
