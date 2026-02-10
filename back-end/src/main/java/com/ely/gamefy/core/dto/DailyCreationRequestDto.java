package com.ely.gamefy.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DailyCreationRequestDto(
        @NotNull
        String title,
        @NotNull
        String description,
        @NotNull
        Boolean doneToday
) {}
