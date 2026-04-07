package com.Diary.data.repositories;

import com.Diary.data.models.Entry;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntryRepository  extends MongoRepository<Entry, String> {
    boolean existsByTitle(String title);
}
