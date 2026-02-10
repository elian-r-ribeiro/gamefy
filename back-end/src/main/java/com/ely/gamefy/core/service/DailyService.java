package com.ely.gamefy.core.service;

import com.ely.gamefy.core.converter.DailyConverter;
import com.ely.gamefy.core.dto.DailyCreationRequestDto;
import com.ely.gamefy.core.dto.DailyDto;
import com.ely.gamefy.core.dto.UpdateDailyRequestDto;
import com.ely.gamefy.core.entity.Daily;
import com.ely.gamefy.core.exception.DailyNotFoundException;
import com.ely.gamefy.core.repository.DailyRespository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class DailyService {

    private DailyRespository dailyRespository;

    public DailyDto newDaily(DailyCreationRequestDto data) {
        Daily daily =  dailyRespository.save(DailyConverter.fromCreationDtoToDaily(data));
        return DailyConverter.fromDailyToDto(daily);
    }

    public List<DailyDto> getAllDailies() {
        return dailyRespository
                .findAll()
                .stream()
                .map(DailyConverter::fromDailyToDto)
                .toList();
    }

    public DailyDto getDailyById(Long id) {

        return DailyConverter.fromDailyToDto(findDailyByIdOrThrowException(id));
    }

    public DailyDto updateDailyById(Long id, UpdateDailyRequestDto data) {
        Daily dailyToUpdate = findDailyByIdOrThrowException(id);
        DailyConverter.mergeChanges(data, dailyToUpdate);
        return DailyConverter.fromDailyToDto(dailyRespository.save(dailyToUpdate));
    }

    public void deleteDailyById(Long id) {
        dailyRespository.delete(findDailyByIdOrThrowException(id));
    }

    private Daily findDailyByIdOrThrowException(Long id) {
        return dailyRespository.findById(id).orElseThrow(() -> new DailyNotFoundException(id));
    }
}
