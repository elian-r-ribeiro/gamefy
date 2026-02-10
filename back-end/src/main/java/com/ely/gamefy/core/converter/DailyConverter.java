package com.ely.gamefy.core.converter;

import com.ely.gamefy.core.dto.DailyCreationRequestDto;
import com.ely.gamefy.core.dto.DailyDto;
import com.ely.gamefy.core.dto.UpdateDailyRequestDto;
import com.ely.gamefy.core.entity.Daily;

public class DailyConverter {

    public static Daily fromCreationDtoToDaily(DailyCreationRequestDto data) {
        return new Daily(
                null,
                data.title(),
                data.description(),
                data.doneToday()
        );
    }

    public static DailyDto fromDailyToDto(Daily data) {
        return new DailyDto(
                data.getId(),
                data.getTitle(),
                data.getDescription(),
                data.getDoneToday()
        );
    }

    public static void mergeChanges(UpdateDailyRequestDto updatedData, Daily dailyToUpdate) {
        if(updatedData.doneToday() != null) dailyToUpdate.setDoneToday(updatedData.doneToday());
        if(updatedData.title() != null) dailyToUpdate.setTitle(updatedData.title());
        if(updatedData.description() != null) dailyToUpdate.setDescription(updatedData.description());
    }
}
