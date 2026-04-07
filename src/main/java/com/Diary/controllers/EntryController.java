package com.Diary.controllers;

import com.Diary.data.models.Entry;
import com.Diary.dtos.CreateEntryRequest;
import com.Diary.dtos.UpdateEntryRequest;
import com.Diary.services.interfaces.EntryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/entry")
public class EntryController {

    private final EntryService entryService;

    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @PostMapping("/create/entry")
    public ResponseEntity<?> createEntry(@RequestBody CreateEntryRequest createEntryRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(entryService.createEntry(createEntryRequest));


    }

    @PostMapping("/update/entry")
    public ResponseEntity<?> updateEntry(@RequestBody UpdateEntryRequest updateEntryRequest){
        return ResponseEntity.status(HttpStatus.OK).body(entryService.updateEntry(updateEntryRequest));
    }

    @DeleteMapping("/delete/entry")
    public void deleteEntry(@RequestBody Entry entry){
        entryService.deleteEntry(entry);
    }
}
