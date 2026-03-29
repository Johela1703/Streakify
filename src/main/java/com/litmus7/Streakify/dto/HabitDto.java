package com.litmus7.Streakify.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class HabitDto {
    private Long id;
    private String title;
    private Integer frequency;
}
