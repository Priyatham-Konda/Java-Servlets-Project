package com.dataskate;

import com.dataskate.dao.MovieDAO;
import com.dataskate.dao.MovieDAOImpl;
import com.dataskate.model.Movie;
import com.dataskate.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        MovieDAO movieDAO = new MovieDAOImpl();

        try {
            System.out.println("Testing database connection...");
            try (Connection conn = DatabaseConfig.getDataSource().getConnection()) {
                if (conn.isValid(3)) {
                    System.out.println("Database connection successful!");
                } else {
                    System.out.println("Database connection failed!");
                    return;
                }
            } catch (SQLException e) {
                System.out.println("Database connection failed: " + e.getMessage());
                return;
            }

            System.out.println("\nFetching all movies:");
            // Get both watchlist and watched movies
            movieDAO.findAllWatchlist().forEach(movie -> 
                System.out.printf("Watchlist: %s (%d) - %s, %s%n",
                    movie.getTitle(),
                    movie.getReleaseYear(),
                    movie.getLanguage(),
                    movie.getGenre()
                )
            );

            movieDAO.findAllWatched().forEach(movie -> 
                System.out.printf("Watched: %s (%d) - %s, %s%n",
                    movie.getTitle(),
                    movie.getReleaseYear(),
                    movie.getLanguage(),
                    movie.getGenre()
                )
            );
        } finally {
            DatabaseConfig.closeDataSource();
        }
    }
}