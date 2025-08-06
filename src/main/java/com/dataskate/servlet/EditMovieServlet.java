package com.dataskate.servlet;

import com.dataskate.dao.MovieDAO;
import com.dataskate.dao.MovieDAOImpl;
import com.dataskate.model.Movie;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/movies/edit")
public class EditMovieServlet extends HttpServlet {
    private final MovieDAO movieDAO = new MovieDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String movieId = req.getParameter("id");
            if (movieId == null || movieId.trim().isEmpty()) {
                throw new IllegalArgumentException("Movie ID is required");
            }

            Movie movie = movieDAO.findById(Long.parseLong(movieId));
            if (movie == null) {
                throw new IllegalArgumentException("Movie not found");
            }

            req.setAttribute("movie", movie);
            req.getRequestDispatcher("/views/edit_movie.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "Failed to load movie: " + e.getMessage());
            resp.sendRedirect(req.getContextPath() + "/movies");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Get movie ID
            String movieId = req.getParameter("id");
            if (movieId == null || movieId.trim().isEmpty()) {
                throw new IllegalArgumentException("Movie ID is required");
            }

            // Get existing movie
            Movie movie = movieDAO.findById(Long.parseLong(movieId));
            if (movie == null) {
                throw new IllegalArgumentException("Movie not found");
            }

            // Update movie fields
            String title = req.getParameter("title");
            String language = req.getParameter("language");
            String genre = req.getParameter("genre");
            String releaseYearStr = req.getParameter("releaseYear");
            String dateWatchedStr = req.getParameter("dateWatched");
            String ratingStr = req.getParameter("rating");

            // Validate required fields
            if (title == null || title.isBlank() ||
                language == null || language.isBlank() ||
                genre == null || genre.isBlank() ||
                releaseYearStr == null || releaseYearStr.isBlank()) {
                throw new IllegalArgumentException("All required fields must be filled.");
            }

            // Parse and validate release year
            int releaseYear = Integer.parseInt(releaseYearStr);
            int currentYear = LocalDate.now().getYear();
            if (releaseYear > currentYear) {
                throw new IllegalArgumentException("Release year cannot be in the future.");
            }

            // Update movie object
            movie.setTitle(title);
            movie.setLanguage(language);
            movie.setGenre(genre);
            movie.setReleaseYear(releaseYear);

            // Optional fields
            if (dateWatchedStr != null && !dateWatchedStr.isEmpty()) {
                movie.setDateWatched(LocalDate.parse(dateWatchedStr));
            } else {
                movie.setDateWatched(null);
            }

            if (ratingStr != null && !ratingStr.isEmpty()) {
                int rating = Integer.parseInt(ratingStr);
                if (rating < 1 || rating > 10) {
                    throw new IllegalArgumentException("Rating must be between 1 and 10.");
                }
                movie.setRating(rating);
            } else {
                movie.setRating(null);
            }

            // Save updates
            movieDAO.update(movie);
            resp.sendRedirect(req.getContextPath() + "/movies");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/views/edit_movie.jsp").forward(req, resp);
        }
    }
}
