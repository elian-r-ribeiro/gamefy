package com.ely.gamefy.core.dto;

public record UpdateDailyRequestDto(
        String title,
        String description,
        Boolean doneToday
) {
}
