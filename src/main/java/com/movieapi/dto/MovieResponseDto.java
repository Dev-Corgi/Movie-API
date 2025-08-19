package com.movieapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieResponseDto {
    
    private Long id;
    private String title;
    private List<String> genres;
    private Integer releaseYear;
    private String director;
    private List<String> cast;
    private Double rating;
    private Integer duration;
    private String synopsis;
    private String posterUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
