package com.litmus7.Streakify.controller;

import com.litmus7.Streakify.entity.HabitLog;
import com.litmus7.Streakify.service.HabitLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/habits")

public class HabitLogController {

    @Autowired
    private HabitLogService logService;

    @PostMapping("/{habitId}/logs")
    public HabitLog createLog(@PathVariable Long habitId,
                              @RequestBody HabitLog log) {
        return logService.createLog(habitId, log);
    }

    @PutMapping("/{habitId}/logs/{date}")
    public HabitLog updateLog(@PathVariable Long habitId,
                              @PathVariable String date,
                              @RequestBody HabitLog log) {

        log.setDate(java.time.LocalDate.parse(date));
        return logService.updateLog(habitId, log);
    }

    @GetMapping("/{habitId}/logs")
    public List<HabitLog> getLogs(@PathVariable Long habitId) {
        return logService.getLogsByHabit(habitId);
    }
}