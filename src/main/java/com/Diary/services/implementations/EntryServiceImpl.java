package com.Diary.services.implementations;

import com.Diary.data.models.Entry;
import com.Diary.data.repositories.EntryRepository;
import com.Diary.dtos.CreateEntryRequest;
import com.Diary.dtos.UpdateEntryRequest;
import com.Diary.services.interfaces.EntryService;
import org.springframework.stereotype.Service;

@Service
public class EntryServiceImpl implements EntryService {

    private final EntryRepository entryRepository;

    public EntryServiceImpl(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }


    @Override
    public Entry createEntry(CreateEntryRequest createEntryRequest) {
        if(entryRepository.existsByTitle(createEntryRequest.title()))throw new RuntimeException("Entry already exist");
        Entry entry = new Entry();
        entry.setContent(createEntryRequest.content());
        entry.setTitle(createEntryRequest.title());
        return entryRepository.save(entry);
    }

    @Override
    public Entry updateEntry(UpdateEntryRequest updateEntryRequest) {
        if(!entryRepository.existsByTitle(updateEntryRequest.title()))throw new RuntimeException("Entry does not exist");
        Entry foundEntry = entryRepository.findById(updateEntryRequest.entryId()).orElseThrow(()-> new RuntimeException("Entry not found"));
        entryRepository.delete(foundEntry);
        Entry entry = new Entry();
        entry.setTitle(updateEntryRequest.title());
        entry.setContent(updateEntryRequest.content());
        return entryRepository.save(entry);

    }

    @Override
    public void deleteEntry(Entry entry) {
        if(!entryRepository.existsByTitle(entry.getId()))throw new RuntimeException("Entry does not exist");
        entryRepository.delete(entry);


    }
}
