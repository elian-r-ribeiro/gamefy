package com.ely.gamefy.pl.controller;

import com.ely.gamefy.core.dto.DailyCreationRequestDto;
import com.ely.gamefy.core.dto.DailyDto;
import com.ely.gamefy.core.dto.UpdateDailyRequestDto;
import com.ely.gamefy.core.service.DailyService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dailies")
@AllArgsConstructor
public class DailyController {

    private DailyService dailyService;

    @PostMapping("/new-daily")
    private ResponseEntity<DailyDto> newDaily(@Valid @RequestBody DailyCreationRequestDto data) {
        return ResponseEntity.ok(dailyService.newDaily(data));
    }

    @GetMapping("/all-dailies")
    private ResponseEntity<List<DailyDto>> getAllDailies() {
        return ResponseEntity.ok(dailyService.getAllDailies());
    }

    @GetMapping("/daily/{id}")
    private ResponseEntity<DailyDto> getDailyById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(dailyService.getDailyById(id));
    }

    @PutMapping("/update-daily/{id}")
    private ResponseEntity<DailyDto> updateDailyById(@PathVariable("id") Long id, @RequestBody UpdateDailyRequestDto data){
        return ResponseEntity.ok(dailyService.updateDailyById(id, data));
    }

    @DeleteMapping("/delete-daily/{id}")
    private ResponseEntity<Void> deleteDailyById(@PathVariable("id") Long id) {
        dailyService.deleteDailyById(id);
        return ResponseEntity.noContent().build();
    }
}
