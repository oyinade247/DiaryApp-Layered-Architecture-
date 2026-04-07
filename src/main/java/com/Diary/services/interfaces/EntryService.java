package com.Diary.services.interfaces;

import com.Diary.data.models.Entry;
import com.Diary.dtos.CreateEntryRequest;
import com.Diary.dtos.UpdateEntryRequest;

public interface EntryService {
    Entry createEntry(CreateEntryRequest createEntryRequest);
    Entry updateEntry(UpdateEntryRequest updateEntryRequest);
    void deleteEntry(Entry entry);

}
