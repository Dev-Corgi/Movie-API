package com.movieapi.controller;

import com.movieapi.dto.ApiResponse;
import com.movieapi.dto.MovieRequestDto;
import com.movieapi.dto.MovieResponseDto;
import com.movieapi.dto.MovieSearchDto;
import com.movieapi.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/movies")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Movie API", description = "RESTful API for movie information management")
public class MovieController {
    
    private final MovieService movieService;
    
    @PostMapping
    @Operation(summary = "Create a new movie", description = "Creates a new movie with the provided information")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Movie created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Movie with title already exists")
    })
    public ResponseEntity<ApiResponse<MovieResponseDto>> createMovie(
            @Valid @RequestBody MovieRequestDto requestDto) {
        log.info("Creating new movie with title: {}", requestDto.getTitle());
        
        MovieResponseDto movie = movieService.createMovie(requestDto);
        ApiResponse<MovieResponseDto> response = ApiResponse.success(
                movie, 
                "Movie created successfully"
        );
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get movie by ID", description = "Retrieves a movie by its unique identifier")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Movie found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Movie not found")
    })
    public ResponseEntity<ApiResponse<MovieResponseDto>> getMovieById(
            @Parameter(description = "Movie ID") @PathVariable Long id) {
        log.info("Fetching movie with id: {}", id);
        
        MovieResponseDto movie = movieService.getMovieById(id);
        ApiResponse<MovieResponseDto> response = ApiResponse.success(
                movie, 
                "Movie retrieved successfully"
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    @Operation(summary = "Get all movies", description = "Retrieves all movies with pagination and sorting")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Movies retrieved successfully")
    })
    public ResponseEntity<ApiResponse<List<MovieResponseDto>>> getAllMovies(
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "title") String sortBy,
            @Parameter(description = "Sort direction (asc/desc)") @RequestParam(defaultValue = "asc") String sortDirection) {
        log.info("Fetching movies - page: {}, size: {}, sortBy: {}, direction: {}", 
                page, size, sortBy, sortDirection);
        
        Page<MovieResponseDto> moviesPage = movieService.getAllMovies(page, size, sortBy, sortDirection);
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("totalElements", moviesPage.getTotalElements());
        metadata.put("totalPages", moviesPage.getTotalPages());
        metadata.put("currentPage", moviesPage.getNumber());
        metadata.put("pageSize", moviesPage.getSize());
        metadata.put("hasNext", moviesPage.hasNext());
        metadata.put("hasPrevious", moviesPage.hasPrevious());
        
        ApiResponse<List<MovieResponseDto>> response = ApiResponse.success(
                moviesPage.getContent(),
                "Movies retrieved successfully",
                metadata
        );
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update movie", description = "Updates an existing movie with new information")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Movie updated successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Movie not found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Movie with title already exists")
    })
    public ResponseEntity<ApiResponse<MovieResponseDto>> updateMovie(
            @Parameter(description = "Movie ID") @PathVariable Long id,
            @Valid @RequestBody MovieRequestDto requestDto) {
        log.info("Updating movie with id: {}", id);
        
        MovieResponseDto movie = movieService.updateMovie(id, requestDto);
        ApiResponse<MovieResponseDto> response = ApiResponse.success(
                movie, 
                "Movie updated successfully"
        );
        
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete movie", description = "Deletes a movie by its unique identifier")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Movie deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Movie not found")
    })
    public ResponseEntity<ApiResponse<Object>> deleteMovie(
            @Parameter(description = "Movie ID") @PathVariable Long id) {
        log.info("Deleting movie with id: {}", id);
        
        movieService.deleteMovie(id);
        ApiResponse<Object> response = ApiResponse.success(
                null, 
                "Movie deleted successfully"
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/search")
    @Operation(summary = "Search movies", description = "Search movies with various filters and pagination")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed successfully")
    })
    public ResponseEntity<ApiResponse<List<MovieResponseDto>>> searchMovies(
            @Parameter(description = "Movie title (partial match)") @RequestParam(required = false) String title,
            @Parameter(description = "Movie genre") @RequestParam(required = false) String genre,
            @Parameter(description = "Movie director") @RequestParam(required = false) String director,
            @Parameter(description = "Release year") @RequestParam(required = false) Integer releaseYear,
            @Parameter(description = "Minimum rating") @RequestParam(required = false) Double minRating,
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "title") String sortBy,
            @Parameter(description = "Sort direction (asc/desc)") @RequestParam(defaultValue = "asc") String sortDirection) {
        
        log.info("Searching movies with filters - title: {}, genre: {}, director: {}, year: {}, minRating: {}", 
                title, genre, director, releaseYear, minRating);
        
        MovieSearchDto searchDto = new MovieSearchDto();
        searchDto.setTitle(title);
        searchDto.setGenre(genre);
        searchDto.setDirector(director);
        searchDto.setReleaseYear(releaseYear);
        searchDto.setMinRating(minRating);
        searchDto.setPage(page);
        searchDto.setSize(size);
        searchDto.setSortBy(sortBy);
        searchDto.setSortDirection(sortDirection);
        
        Page<MovieResponseDto> moviesPage = movieService.searchMovies(searchDto);
        
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("totalElements", moviesPage.getTotalElements());
        metadata.put("totalPages", moviesPage.getTotalPages());
        metadata.put("currentPage", moviesPage.getNumber());
        metadata.put("pageSize", moviesPage.getSize());
        metadata.put("hasNext", moviesPage.hasNext());
        metadata.put("hasPrevious", moviesPage.hasPrevious());
        metadata.put("searchCriteria", searchDto);
        
        ApiResponse<List<MovieResponseDto>> response = ApiResponse.success(
                moviesPage.getContent(),
                "Search completed successfully",
                metadata
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/genre/{genre}")
    @Operation(summary = "Get movies by genre", description = "Retrieves all movies of a specific genre")
    public ResponseEntity<ApiResponse<List<MovieResponseDto>>> getMoviesByGenre(
            @Parameter(description = "Movie genre") @PathVariable String genre) {
        log.info("Fetching movies by genre: {}", genre);
        
        List<MovieResponseDto> movies = movieService.getMoviesByGenre(genre);
        ApiResponse<List<MovieResponseDto>> response = ApiResponse.success(
                movies, 
                "Movies retrieved successfully"
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/director/{director}")
    @Operation(summary = "Get movies by director", description = "Retrieves all movies by a specific director")
    public ResponseEntity<ApiResponse<List<MovieResponseDto>>> getMoviesByDirector(
            @Parameter(description = "Director name") @PathVariable String director) {
        log.info("Fetching movies by director: {}", director);
        
        List<MovieResponseDto> movies = movieService.getMoviesByDirector(director);
        ApiResponse<List<MovieResponseDto>> response = ApiResponse.success(
                movies, 
                "Movies retrieved successfully"
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/year/{year}")
    @Operation(summary = "Get movies by release year", description = "Retrieves all movies released in a specific year")
    public ResponseEntity<ApiResponse<List<MovieResponseDto>>> getMoviesByYear(
            @Parameter(description = "Release year") @PathVariable Integer year) {
        log.info("Fetching movies by release year: {}", year);
        
        List<MovieResponseDto> movies = movieService.getMoviesByReleaseYear(year);
        ApiResponse<List<MovieResponseDto>> response = ApiResponse.success(
                movies, 
                "Movies retrieved successfully"
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/rating/{minRating}")
    @Operation(summary = "Get movies by minimum rating", description = "Retrieves all movies with rating greater than or equal to specified value")
    public ResponseEntity<ApiResponse<List<MovieResponseDto>>> getMoviesByRating(
            @Parameter(description = "Minimum rating") @PathVariable Double minRating) {
        log.info("Fetching movies with rating >= {}", minRating);
        
        List<MovieResponseDto> movies = movieService.getMoviesByRatingGreaterThan(minRating);
        ApiResponse<List<MovieResponseDto>> response = ApiResponse.success(
                movies, 
                "Movies retrieved successfully"
        );
        
        return ResponseEntity.ok(response);
    }
}
