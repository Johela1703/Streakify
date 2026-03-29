package com.litmus7.Streakify.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "habit_logs",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_habit_date",
                        columnNames = {"habit_id", "log_date"})
        },
        indexes = {
                @Index(name = "idx_habit_id", columnList = "habit_id")
        })

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HabitLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "log_date", nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Boolean completed;

    @ManyToOne
    @JoinColumn(name = "habit_id", nullable = false)
    private Habit habit;

    public Long getId() { return id; }
    public LocalDate getDate() { return date; }
    public Boolean getCompleted() { return completed; }
    public Habit getHabit() { return habit; }

    public void setDate(LocalDate date) { this.date = date; }
    public void setCompleted(Boolean completed) { this.completed = completed; }
    public void setHabit(Habit habit) { this.habit = habit; }
}