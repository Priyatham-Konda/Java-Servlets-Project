package com.dataskate.dao;

import com.dataskate.model.Movie;
import java.util.List;

public interface MovieDAO {
    // Create
    Movie create(Movie movie);
    
    // Read
    Movie findById(Long id);
    List<Movie> findAllWatchlist();
    List<Movie> findAllWatched();
    
    // Update
    Movie update(Movie movie);
      // Delete
    void delete(Long id);
    void deleteAllWatched();
    
    // Watch status
    Movie markAsWatched(Long id);
}