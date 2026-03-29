package com.litmus7.Streakify.service;


import com.litmus7.Streakify.entity.Habit;
import com.litmus7.Streakify.entity.HabitLog;
import com.litmus7.Streakify.exception.CustomException;
import com.litmus7.Streakify.repository.HabitRepository;
import com.litmus7.Streakify.repository.HabitLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;

@Service
public class HabitLogService {

    @Autowired
    private HabitLogRepository logRepository;

    @Autowired
    private HabitRepository habitRepository;

    public HabitLog createLog(Long habitId, HabitLog log) {


        if (log.getDate().isAfter(LocalDate.now())) {
            throw new CustomException("Cannot log future date");
        }
        if (log.getDate() == null) {
            throw new CustomException("Date is required");
        }
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new CustomException("Habit not found"));

        logRepository.findByHabitIdAndDate(habitId, log.getDate())
                .ifPresent(l -> {
                    throw new CustomException("Already logged for this date");
                });

        log.setHabit(habit);

        return logRepository.save(log);
    }
    public List<HabitLog> getLogsByHabit(Long habitId) {


        habitRepository.findById(habitId)
                .orElseThrow(() -> new CustomException("Habit not found"));

        return logRepository.findByHabitId(habitId);
    }
    public HabitLog updateLog(Long habitId, HabitLog log) {

        HabitLog existing = logRepository.findByHabitIdAndDate(habitId, log.getDate())
                .orElseThrow(() -> new CustomException("Log not found"));

        existing.setCompleted(log.getCompleted());

        return logRepository.save(existing);
    }
}