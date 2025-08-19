package com.movieapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieSearchDto {
    
    private String title;
    private String genre;
    private String director;
    private Integer releaseYear;
    private Double minRating;
    private Integer page = 0;
    private Integer size = 10;
    private String sortBy = "title";
    private String sortDirection = "asc";
}
