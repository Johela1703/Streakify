package com.litmus7.Streakify.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "habits",
        indexes = {
                @Index(name = "idx_user_id", columnList = "user_id")
        })

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;


    @Column(name = "target_days_per_week")
    private Integer targetDaysPerWeek;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();


    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    public void setUser(User user) {
        this.user = user;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getTargetDaysPerWeek() { return targetDaysPerWeek; }
    public LocalDateTime getCreatedAt() { return createdAt; }

}
