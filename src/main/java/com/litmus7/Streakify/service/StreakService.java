package com.litmus7.Streakify.service;

import com.litmus7.Streakify.dto.StreakResponse;
import com.litmus7.Streakify.entity.HabitLog;
import com.litmus7.Streakify.repository.HabitLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StreakService {

    private final HabitLogRepository logRepository;


    public StreakService(HabitLogRepository logRepository) {
        this.logRepository = logRepository;
    }

    public StreakResponse calculateStreak(Long habitId) {

        List<HabitLog> logs = logRepository.findByHabitIdOrderByDateAsc(habitId);

        int currentStreak = 0;
        int longestStreak = 0;
        int tempStreak = 0;

        LocalDate prevDate = null;


        for (HabitLog log : logs) {

            if (!Boolean.TRUE.equals(log.getCompleted())) continue;

            if (prevDate == null) {
                tempStreak = 1;
            } else if (log.getDate().equals(prevDate.plusDays(1))) {
                tempStreak++;
            } else {
                tempStreak = 1; // reset
            }

            longestStreak = Math.max(longestStreak, tempStreak);
            prevDate = log.getDate();
        }


        currentStreak = 0;
        prevDate = null;

        for (int i = logs.size() - 1; i >= 0; i--) {
            HabitLog log = logs.get(i);

            if (!Boolean.TRUE.equals(log.getCompleted())) break;

            if (prevDate == null) {
                currentStreak = 1;
            } else if (prevDate.minusDays(1).equals(log.getDate())) {
                currentStreak++;
            } else {
                break;
            }

            prevDate = log.getDate();
        }

        if (!logs.isEmpty()) {
            HabitLog lastLog = logs.get(logs.size() - 1);

            if (!lastLog.getDate().equals(LocalDate.now())) {
                currentStreak = 0;
            }
        }

        return new StreakResponse(currentStreak, longestStreak);
    }
}