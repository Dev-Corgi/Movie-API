package com.movieapi.service.impl;

import com.movieapi.dto.MovieRequestDto;
import com.movieapi.dto.MovieResponseDto;
import com.movieapi.dto.MovieSearchDto;
import com.movieapi.entity.Movie;
import com.movieapi.exception.MovieDuplicateException;
import com.movieapi.exception.MovieNotFoundException;
import com.movieapi.repository.MovieRepository;
import com.movieapi.service.MovieService;
import com.movieapi.util.MovieMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class MovieServiceImpl implements MovieService {
    
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;
    
    @Override
    public MovieResponseDto createMovie(MovieRequestDto requestDto) {
        log.debug("Creating movie with title: {}", requestDto.getTitle());
        
        // Check for duplicate title
        movieRepository.findByTitle(requestDto.getTitle())
                .ifPresent(movie -> {
                    throw new MovieDuplicateException(requestDto.getTitle());
                });
        
        Movie movie = movieMapper.toEntity(requestDto);
        Movie savedMovie = movieRepository.save(movie);
        
        log.info("Movie created successfully with id: {}", savedMovie.getId());
        return movieMapper.toResponseDto(savedMovie);
    }
    
    @Override
    @Transactional(readOnly = true)
    public MovieResponseDto getMovieById(Long id) {
        log.debug("Fetching movie with id: {}", id);
        
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(id));
        
        return movieMapper.toResponseDto(movie);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MovieResponseDto> getAllMovies(int page, int size, String sortBy, String sortDirection) {
        log.debug("Fetching all movies - page: {}, size: {}, sortBy: {}, direction: {}", 
                page, size, sortBy, sortDirection);
        
        Sort.Direction direction = sortDirection.equalsIgnoreCase("desc") 
                ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<Movie> movies = movieRepository.findAll(pageable);
        return movies.map(movieMapper::toResponseDto);
    }
    
    @Override
    public MovieResponseDto updateMovie(Long id, MovieRequestDto requestDto) {
        log.debug("Updating movie with id: {}", id);
        
        Movie existingMovie = movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(id));
        
        // Check for duplicate title (excluding current movie)
        movieRepository.findByTitle(requestDto.getTitle())
                .ifPresent(movie -> {
                    if (!movie.getId().equals(id)) {
                        throw new MovieDuplicateException(requestDto.getTitle());
                    }
                });
        
        movieMapper.updateEntity(existingMovie, requestDto);
        Movie updatedMovie = movieRepository.save(existingMovie);
        
        log.info("Movie updated successfully with id: {}", updatedMovie.getId());
        return movieMapper.toResponseDto(updatedMovie);
    }
    
    @Override
    public void deleteMovie(Long id) {
        log.debug("Deleting movie with id: {}", id);
        
        if (!movieRepository.existsById(id)) {
            throw new MovieNotFoundException(id);
        }
        
        movieRepository.deleteById(id);
        log.info("Movie deleted successfully with id: {}", id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MovieResponseDto> searchMovies(MovieSearchDto searchDto) {
        log.debug("Searching movies with criteria: {}", searchDto);
        
        Sort.Direction direction = searchDto.getSortDirection().equalsIgnoreCase("desc") 
                ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(
                searchDto.getPage(), 
                searchDto.getSize(), 
                Sort.by(direction, searchDto.getSortBy())
        );
        
        Page<Movie> movies = movieRepository.findMoviesWithFilters(
                searchDto.getTitle(),
                searchDto.getDirector(),
                searchDto.getReleaseYear(),
                searchDto.getMinRating(),
                pageable
        );
        
        return movies.map(movieMapper::toResponseDto);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByGenre(String genre) {
        log.debug("Fetching movies by genre: {}", genre);
        
        List<Movie> movies = movieRepository.findByGenre(genre);
        return movies.stream()
                .map(movieMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByDirector(String director) {
        log.debug("Fetching movies by director: {}", director);
        
        List<Movie> movies = movieRepository.findByDirector(director);
        return movies.stream()
                .map(movieMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByReleaseYear(Integer releaseYear) {
        log.debug("Fetching movies by release year: {}", releaseYear);
        
        List<Movie> movies = movieRepository.findByReleaseYear(releaseYear);
        return movies.stream()
                .map(movieMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByRatingGreaterThan(Double minRating) {
        log.debug("Fetching movies with rating >= {}", minRating);
        
        List<Movie> movies = movieRepository.findByRatingGreaterThanEqual(minRating);
        return movies.stream()
                .map(movieMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
