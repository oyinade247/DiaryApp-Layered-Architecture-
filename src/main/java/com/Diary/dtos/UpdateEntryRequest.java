package com.Diary.dtos;

public record UpdateEntryRequest (
        String title,
        String content,
        String entryId
){
}
