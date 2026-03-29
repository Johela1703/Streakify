package com.litmus7.Streakify.service;

import com.litmus7.Streakify.entity.Habit;
import com.litmus7.Streakify.entity.User;
import com.litmus7.Streakify.repository.HabitRepository;
import com.litmus7.Streakify.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitService {

    @Autowired
    private HabitRepository habitRepository;

    @Autowired
    private UserRepository userRepository;

    public Habit createHabit(Long userId, Habit habit) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        habit.setUser(user);

        return habitRepository.save(habit);
    }

    public List<Habit> getUserHabits(Long userId) {
        return habitRepository.findByUserId(userId);
    }

    public void deleteHabit(Long habitId) {
        habitRepository.deleteById(habitId);
    }
}