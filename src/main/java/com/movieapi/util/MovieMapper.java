package com.movieapi.util;

import com.movieapi.dto.MovieRequestDto;
import com.movieapi.dto.MovieResponseDto;
import com.movieapi.entity.Movie;
import org.springframework.stereotype.Component;

@Component
public class MovieMapper {
    
    public Movie toEntity(MovieRequestDto requestDto) {
        if (requestDto == null) {
            return null;
        }
        
        Movie movie = new Movie();
        movie.setTitle(requestDto.getTitle());
        movie.setGenres(requestDto.getGenres());
        movie.setReleaseYear(requestDto.getReleaseYear());
        movie.setDirector(requestDto.getDirector());
        movie.setCast(requestDto.getCast());
        movie.setRating(requestDto.getRating());
        movie.setDuration(requestDto.getDuration());
        movie.setSynopsis(requestDto.getSynopsis());
        movie.setPosterUrl(requestDto.getPosterUrl());
        
        return movie;
    }
    
    public MovieResponseDto toResponseDto(Movie movie) {
        if (movie == null) {
            return null;
        }
        
        MovieResponseDto responseDto = new MovieResponseDto();
        responseDto.setId(movie.getId());
        responseDto.setTitle(movie.getTitle());
        responseDto.setGenres(movie.getGenres());
        responseDto.setReleaseYear(movie.getReleaseYear());
        responseDto.setDirector(movie.getDirector());
        responseDto.setCast(movie.getCast());
        responseDto.setRating(movie.getRating());
        responseDto.setDuration(movie.getDuration());
        responseDto.setSynopsis(movie.getSynopsis());
        responseDto.setPosterUrl(movie.getPosterUrl());
        responseDto.setCreatedAt(movie.getCreatedAt());
        responseDto.setUpdatedAt(movie.getUpdatedAt());
        
        return responseDto;
    }
    
    public void updateEntity(Movie movie, MovieRequestDto requestDto) {
        if (movie == null || requestDto == null) {
            return;
        }
        
        movie.setTitle(requestDto.getTitle());
        movie.setGenres(requestDto.getGenres());
        movie.setReleaseYear(requestDto.getReleaseYear());
        movie.setDirector(requestDto.getDirector());
        movie.setCast(requestDto.getCast());
        movie.setRating(requestDto.getRating());
        movie.setDuration(requestDto.getDuration());
        movie.setSynopsis(requestDto.getSynopsis());
        movie.setPosterUrl(requestDto.getPosterUrl());
    }
}
