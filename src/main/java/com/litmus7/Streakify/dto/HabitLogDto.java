package com.litmus7.Streakify.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HabitLogDto {

    private Long id;
    private LocalDate logDate;
    private Boolean completed;
}