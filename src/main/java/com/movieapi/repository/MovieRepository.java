package com.movieapi.repository;

import com.movieapi.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    
    Optional<Movie> findByTitle(String title);
    
    List<Movie> findByReleaseYear(Integer releaseYear);
    
    List<Movie> findByDirector(String director);
    
    @Query("SELECT m FROM Movie m JOIN m.genres g WHERE g = :genre")
    List<Movie> findByGenre(@Param("genre") String genre);
    
    @Query("SELECT m FROM Movie m WHERE m.rating >= :minRating")
    List<Movie> findByRatingGreaterThanEqual(@Param("minRating") Double minRating);
    
    @Query("SELECT m FROM Movie m WHERE m.title LIKE %:title%")
    Page<Movie> findByTitleContainingIgnoreCase(@Param("title") String title, Pageable pageable);
    
    @Query("SELECT m FROM Movie m WHERE " +
           "(:title IS NULL OR LOWER(m.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
           "(:director IS NULL OR LOWER(m.director) LIKE LOWER(CONCAT('%', :director, '%'))) AND " +
           "(:releaseYear IS NULL OR m.releaseYear = :releaseYear) AND " +
           "(:minRating IS NULL OR m.rating >= :minRating)")
    Page<Movie> findMoviesWithFilters(
            @Param("title") String title,
            @Param("director") String director,
            @Param("releaseYear") Integer releaseYear,
            @Param("minRating") Double minRating,
            Pageable pageable
    );
    
    @Query("SELECT m FROM Movie m JOIN m.genres g WHERE " +
           "(:genre IS NULL OR g = :genre) AND " +
           "(:title IS NULL OR LOWER(m.title) LIKE LOWER(CONCAT('%', :title, '%')))")
    Page<Movie> findByGenreAndTitle(
            @Param("genre") String genre,
            @Param("title") String title,
            Pageable pageable
    );
}
