package com.dataskate.model;

import java.time.LocalDate;
import java.util.Objects;

public class Movie {
    private Long id;
    private String title;
    private String language;
    private String genre;
    private int releaseYear;
    private LocalDate dateWatched;
    private Integer rating;

    public Movie(String title, String language, String genre, int releaseYear) {
        this.title = title;
        this.language = language;
        this.genre = genre;
        this.releaseYear = releaseYear;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    
    public LocalDate getDateWatched() { return dateWatched; }    public void setDateWatched(LocalDate dateWatched) { 
        this.dateWatched = dateWatched;
        // If movie is marked as watched and no rating is provided, set default rating
        if (dateWatched != null && rating == null) {
            this.rating = 5; // Default rating when marking as watched
        }
    }
    
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { 
        if (rating != null && (rating < 1 || rating > 10)) {
            throw new IllegalArgumentException("Rating must be between 1 and 10");
        }
        this.rating = rating;
        
        // If rating is set and movie isn't marked as watched, mark it as watched today
        if (rating != null && dateWatched == null) {
            this.dateWatched = LocalDate.now();
        }
    }

    public boolean isWatched() {
        return dateWatched != null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return releaseYear == movie.releaseYear &&
               Objects.equals(id, movie.id) &&
               Objects.equals(title, movie.title) &&
               Objects.equals(language, movie.language) &&
               Objects.equals(genre, movie.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, language, genre, releaseYear);
    }
}