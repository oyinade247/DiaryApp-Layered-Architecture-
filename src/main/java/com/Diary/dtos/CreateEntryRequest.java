package com.Diary.dtos;

public record CreateEntryRequest(
        String title,
        String content
) {
}
