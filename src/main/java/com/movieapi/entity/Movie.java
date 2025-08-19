package com.movieapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "movies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    @Column(nullable = false)
    private String title;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "movie_genres", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "genre")
    private List<String> genres;
    
    @Min(value = 1888, message = "Release year must be 1888 or later")
    @Max(value = 2030, message = "Release year must not exceed 2030")
    @Column(name = "release_year")
    private Integer releaseYear;
    
    @Size(max = 255, message = "Director name must not exceed 255 characters")
    private String director;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "movie_cast", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "cast_member")
    private List<String> cast;
    
    @DecimalMin(value = "0.0", message = "Rating must be non-negative")
    @DecimalMax(value = "10.0", message = "Rating must not exceed 10.0")
    private Double rating;
    
    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Max(value = 1000, message = "Duration must not exceed 1000 minutes")
    private Integer duration; // in minutes
    
    @Size(max = 2000, message = "Synopsis must not exceed 2000 characters")
    @Column(length = 2000)
    private String synopsis;
    
    @Size(max = 500, message = "Poster URL must not exceed 500 characters")
    @Column(name = "poster_url")
    private String posterUrl;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
