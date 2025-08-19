package com.movieapi.service;

import com.movieapi.dto.MovieRequestDto;
import com.movieapi.dto.MovieResponseDto;
import com.movieapi.dto.MovieSearchDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface MovieService {
    
    MovieResponseDto createMovie(MovieRequestDto requestDto);
    
    MovieResponseDto getMovieById(Long id);
    
    Page<MovieResponseDto> getAllMovies(int page, int size, String sortBy, String sortDirection);
    
    MovieResponseDto updateMovie(Long id, MovieRequestDto requestDto);
    
    void deleteMovie(Long id);
    
    Page<MovieResponseDto> searchMovies(MovieSearchDto searchDto);
    
    List<MovieResponseDto> getMoviesByGenre(String genre);
    
    List<MovieResponseDto> getMoviesByDirector(String director);
    
    List<MovieResponseDto> getMoviesByReleaseYear(Integer releaseYear);
    
    List<MovieResponseDto> getMoviesByRatingGreaterThan(Double minRating);
}
