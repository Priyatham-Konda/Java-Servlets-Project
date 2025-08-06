package com.dataskate.dao;

import com.dataskate.model.Movie;
import com.dataskate.config.DatabaseConfig;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class MovieDAOImpl implements MovieDAO {
    private final DataSource dataSource;

    public MovieDAOImpl() {
        this.dataSource = DatabaseConfig.getDataSource();
    }
    
    // Add constructor for testing
    public MovieDAOImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Movie create(Movie movie) {
        String sql = "INSERT INTO movies (title, language, genre, release_year, date_watched, rating) " +
                    "VALUES (?, ?, ?, ?, ?, ?) RETURNING id";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, movie.getTitle());
            stmt.setString(2, movie.getLanguage());
            stmt.setString(3, movie.getGenre());
            stmt.setInt(4, movie.getReleaseYear());
            stmt.setObject(5, movie.getDateWatched());
            stmt.setObject(6, movie.getRating());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    movie.setId(rs.getLong("id"));
                    return movie;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error creating movie", e);
        }
        return null;
    }

    @Override
    public Movie findById(Long id) {
        String sql = "SELECT * FROM movies WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToMovie(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding movie by id: " + id, e);
        }
        return null;
    }

    @Override
    public List<Movie> findAllWatchlist() {
        return findMoviesByWatchStatus(false);
    }

    @Override
    public List<Movie> findAllWatched() {
        return findMoviesByWatchStatus(true);
    }

    private List<Movie> findMoviesByWatchStatus(boolean watched) {
        String sql = "SELECT * FROM movies WHERE date_watched IS " + (watched ? "NOT NULL" : "NULL");
        List<Movie> movies = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                movies.add(mapResultSetToMovie(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching movies", e);
        }
        return movies;
    }

    @Override
    public Movie update(Movie movie) {
        String sql = "UPDATE movies SET title = ?, language = ?, genre = ?, " +
                    "release_year = ?, date_watched = ?, rating = ? WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, movie.getTitle());
            stmt.setString(2, movie.getLanguage());
            stmt.setString(3, movie.getGenre());
            stmt.setInt(4, movie.getReleaseYear());
            stmt.setObject(5, movie.getDateWatched());
            stmt.setObject(6, movie.getRating());
            stmt.setLong(7, movie.getId());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                return movie;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error updating movie: " + movie.getId(), e);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM movies WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting movie: " + id, e);
        }
    }

    @Override
    public void deleteAllWatched() {
        String sql = "DELETE FROM movies WHERE date_watched IS NOT NULL";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting watched movies", e);
        }
    }

    @Override
    public Movie markAsWatched(Long id) {
        String sql = "UPDATE movies SET date_watched = ?, rating = COALESCE(rating, 5) WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setObject(1, LocalDate.now());
            stmt.setLong(2, id);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                return findById(id);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error marking movie as watched: " + id, e);
        }
        return null;
    }

    // Keep existing getAllMovies() and testConnection() methods
    // ...existing code...

    private Movie mapResultSetToMovie(ResultSet rs) throws SQLException {
        Movie movie = new Movie(
            rs.getString("title"),
            rs.getString("language"),
            rs.getString("genre"),
            rs.getInt("release_year")
        );
        movie.setId(rs.getLong("id"));
        if (rs.getDate("date_watched") != null) {
            movie.setDateWatched(rs.getDate("date_watched").toLocalDate());
        }
        if (rs.getObject("rating") != null) {
            movie.setRating(rs.getInt("rating"));
        }
        return movie;
    }
    
}