package com.litmus7.Streakify.repository;

import com.litmus7.Streakify.entity.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDate;


public interface HabitLogRepository extends JpaRepository<HabitLog, Long> {

    List<HabitLog> findByHabitIdOrderByDateAsc(Long habitId);
    List<HabitLog> findByHabitId(Long habitId);

    Optional<HabitLog> findByHabitIdAndDate(Long habitId, LocalDate date);
}