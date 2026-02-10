package com.ely.gamefy.core.dto;

public record DailyDto(
        Long id,
        String title,
        String description,
        Boolean doneToday
) {
}
