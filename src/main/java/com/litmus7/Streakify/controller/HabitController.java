package com.litmus7.Streakify.controller;

import com.litmus7.Streakify.entity.Habit;
import com.litmus7.Streakify.service.HabitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/habits")

public class HabitController {

    @Autowired
    private HabitService habitService;

    @PostMapping("/{userId}")
    public Habit createHabit(@PathVariable Long userId,
                             @RequestBody Habit habit) {
        return habitService.createHabit(userId, habit);
    }

    @GetMapping("/user/{userId}")
    public List<Habit> getHabits(@PathVariable Long userId) {
        return habitService.getUserHabits(userId);
    }

    @DeleteMapping("/{habitId}")
    public String deleteHabit(@PathVariable Long habitId) {
        habitService.deleteHabit(habitId);
        return "Habit deleted successfully";
    }
}