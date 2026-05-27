package com.bloom.backend.controller;

import com.bloom.backend.model.CheckList;
import com.bloom.backend.model.CheckListItem;
import com.bloom.backend.repository.CheckListRepository;
import com.bloom.backend.repository.CheckListItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/lists")
@CrossOrigin(origins = "http://localhost:3000")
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
    public ResponseEntity<List<CheckList>> getListsByDate(@RequestParam String date) {
        List<CheckList> lists = checkListRepository.findByDate(date);
        return ResponseEntity.ok(lists);
    }
    
    /**
     * POST /api/lists
     * Creates a new checklist
     */
    @PostMapping
    public ResponseEntity<CheckList> createList(@RequestBody CheckList checkList) {
        if (checkList.getDate() == null || checkList.getDate().isEmpty() ||
            checkList.getName() == null || checkList.getName().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        
        CheckList savedCheckList = checkListRepository.save(checkList);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCheckList);
    }
    
    /**
     * DELETE /api/lists/{id}
     * Deletes a checklist and all its items
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteList(@PathVariable Long id) {
        Optional<CheckList> checkList = checkListRepository.findById(id);
        
        if (!checkList.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("CheckList not found with id: " + id);
        }
        
        checkListRepository.deleteById(id);
        return ResponseEntity.ok("CheckList deleted successfully");
    }
    
    /**
     * POST /api/lists/{id}/items
     * Adds an item to a checklist
     */
    @PostMapping("/{id}/items")
    public ResponseEntity<?> addItemToList(@PathVariable Long id, @RequestBody CheckListItem item) {
        Optional<CheckList> checkList = checkListRepository.findById(id);
        
        if (!checkList.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("CheckList not found with id: " + id);
        }
        
        if (item.getContent() == null || item.getContent().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Item content cannot be empty");
        }
        
        CheckList list = checkList.get();
        item.setCheckList(list);
        CheckListItem savedItem = checkListItemRepository.save(item);
        list.addItem(savedItem);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }
    
    /**
     * PUT /api/lists/items/{id}
     * Toggles the checkbox status of an item
     */
    @PutMapping("/items/{id}")
    public ResponseEntity<?> toggleItemCheckbox(@PathVariable Long id) {
        Optional<CheckListItem> item = checkListItemRepository.findById(id);
        
        if (!item.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("CheckListItem not found with id: " + id);
        }
        
        CheckListItem checkListItem = item.get();
        checkListItem.setChecked(!checkListItem.isChecked());
        CheckListItem updatedItem = checkListItemRepository.save(checkListItem);
        
        return ResponseEntity.ok(updatedItem);
    }
    
    /**
     * DELETE /api/lists/items/{id}
     * Deletes an item from a checklist
     */
    @DeleteMapping("/items/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable Long id) {
        Optional<CheckListItem> item = checkListItemRepository.findById(id);
        
        if (!item.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("CheckListItem not found with id: " + id);
        }
        
        checkListItemRepository.deleteById(id);
        return ResponseEntity.ok("CheckListItem deleted successfully");
    }
}
