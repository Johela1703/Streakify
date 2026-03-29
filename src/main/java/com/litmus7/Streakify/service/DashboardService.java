package com.litmus7.Streakify.service;

import com.litmus7.Streakify.dto.*;
import com.litmus7.Streakify.entity.*;
import com.litmus7.Streakify.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class DashboardService {

    @Autowired
    private HabitRepository habitRepository;

    @Autowired
    private HabitLogRepository logRepository;

    @Autowired
    private StreakService streakService;

    public DashboardResponse getDashboard(Long userId) {

        List<Habit> habits = habitRepository.findByUserId(userId);

        int totalHabits = habits.size();
        int activeHabits = habits.size();


        int completedToday = 0;
        LocalDate today = LocalDate.now();

        for (Habit habit : habits) {
            Optional<HabitLog> log =
                    logRepository.findByHabitIdAndDate(habit.getId(), today);

            if (log.isPresent() && log.get().getCompleted()) {
                completedToday++;
            }
        }


        List<StreakResponse> streakList = new ArrayList<>();

        for (Habit habit : habits) {
            StreakResponse streak = streakService.calculateStreak(habit.getId());
            streakList.add(streak);
        }

        int consistencyScore = (totalHabits == 0) ? 0 :
                (completedToday * 100) / totalHabits;

        DashboardResponse response = new DashboardResponse();
        response.setTotalHabits(totalHabits);
        response.setActiveHabits(activeHabits);
        response.setCompletedToday(completedToday);
        response.setCurrentStreaks(streakList);
        response.setConsistencyScore(consistencyScore);

        return response;
    }
}