package com.litmus7.Streakify.controller;

import com.litmus7.Streakify.dto.StreakResponse;
import com.litmus7.Streakify.service.StreakService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/streaks")
public class StreakController {

    @Autowired
    private StreakService streakService;

    @GetMapping("/{habitId}")
    public StreakResponse getStreak(@PathVariable Long habitId) {
        return streakService.calculateStreak(habitId);
    }
}