package com.cine.cinemanager.dto;

import lombok.Data;

@Data
public class MoviesRespondeDto {
    private String title;
    private String genre;
    private Integer durationMinutes;
}
