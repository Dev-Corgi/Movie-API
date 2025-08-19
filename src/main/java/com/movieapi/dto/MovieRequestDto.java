package com.movieapi.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieRequestDto {
    
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;
    
    private List<String> genres;
    
    @Min(value = 1888, message = "Release year must be 1888 or later")
    @Max(value = 2030, message = "Release year must not exceed 2030")
    private Integer releaseYear;
    
    @Size(max = 255, message = "Director name must not exceed 255 characters")
    private String director;
    
    private List<String> cast;
    
    @DecimalMin(value = "0.0", message = "Rating must be non-negative")
    @DecimalMax(value = "10.0", message = "Rating must not exceed 10.0")
    private Double rating;
    
    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Max(value = 1000, message = "Duration must not exceed 1000 minutes")
    private Integer duration;
    
    @Size(max = 2000, message = "Synopsis must not exceed 2000 characters")
    private String synopsis;
    
    @Size(max = 500, message = "Poster URL must not exceed 500 characters")
    private String posterUrl;
}
