// filepath: c:\Projects\java_project\src\test\java\com\dataskate\dao\MovieDAOImplTest.java
package com.dataskate.dao;

import com.dataskate.model.Movie;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
class MovieDAOImplTest {

    @Container
    private static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:14-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    private static DataSource dataSource;
    private MovieDAO movieDAO;

    @BeforeAll
    static void setupDataSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(postgres.getJdbcUrl());
        config.setUsername(postgres.getUsername());
        config.setPassword(postgres.getPassword());
        dataSource = new HikariDataSource(config);
    }

    @BeforeEach
    void setup() throws Exception {
        // Create tables
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS movies (
                    id SERIAL PRIMARY KEY,
                    title VARCHAR(255) NOT NULL,
                    language VARCHAR(50) NOT NULL,
                    genre VARCHAR(50) NOT NULL,
                    release_year INTEGER NOT NULL,
                    date_watched DATE,
                    rating INTEGER,
                    CONSTRAINT rating_range CHECK (rating IS NULL OR (rating >= 1 AND rating <= 10)),
                    CONSTRAINT valid_release_year CHECK (release_year <= EXTRACT(YEAR FROM CURRENT_DATE))
                )
            """);
        }
        
        movieDAO = new MovieDAOImpl(dataSource);
    }

    @AfterEach
    void cleanup() throws Exception {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS movies");
        }
    }

    @Test
    void createMovie_ShouldReturnMovieWithId() {
        Movie movie = new Movie("Test Movie", "English", "Action", 2020);
        Movie saved = movieDAO.create(movie);
        
        assertNotNull(saved.getId());
        assertEquals("Test Movie", saved.getTitle());
    }

    @Test
    void findById_ShouldReturnMovie() {
        Movie movie = movieDAO.create(new Movie("Test Movie", "English", "Action", 2020));
        Movie found = movieDAO.findById(movie.getId());
        
        assertNotNull(found);
        assertEquals(movie.getTitle(), found.getTitle());
    }

    @Test
    void findAllWatchlist_ShouldReturnUnwatchedMovies() {
        Movie unwatched = new Movie("Unwatched", "English", "Action", 2020);
        Movie watched = new Movie("Watched", "English", "Drama", 2020);
        watched.setDateWatched(LocalDate.now());
        
        movieDAO.create(unwatched);
        movieDAO.create(watched);
        
        List<Movie> watchlist = movieDAO.findAllWatchlist();
        
        assertEquals(1, watchlist.size());
        assertEquals("Unwatched", watchlist.get(0).getTitle());
    }

    @Test
    void update_ShouldModifyMovie() {
        Movie movie = movieDAO.create(new Movie("Original", "English", "Action", 2020));
        movie.setTitle("Updated");
        
        Movie updated = movieDAO.update(movie);
        
        assertNotNull(updated);
        assertEquals("Updated", updated.getTitle());
    }

    @Test
    void delete_ShouldRemoveMovie() {
        Movie movie = movieDAO.create(new Movie("To Delete", "English", "Action", 2020));
        movieDAO.delete(movie.getId());
        
        Movie found = movieDAO.findById(movie.getId());
        assertNull(found);
    }
}