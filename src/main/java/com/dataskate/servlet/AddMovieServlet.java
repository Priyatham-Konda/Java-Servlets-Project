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

@WebServlet("/movies/add")
public class AddMovieServlet extends HttpServlet {
    private final MovieDAO movieDAO = new MovieDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/add_movie.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String title = req.getParameter("title");
        String language = req.getParameter("language");
        String genre = req.getParameter("genre");
        String releaseYearStr = req.getParameter("releaseYear");
        String dateWatchedStr = req.getParameter("dateWatched");
        String ratingStr = req.getParameter("rating");

        try {
            // Server-side validation
            if (title == null || title.isBlank() ||
                language == null || language.isBlank() ||
                genre == null || genre.isBlank() ||
                releaseYearStr == null || releaseYearStr.isBlank()) {
                throw new IllegalArgumentException("All required fields must be filled.");
            }

            int releaseYear = Integer.parseInt(releaseYearStr);
            int currentYear = LocalDate.now().getYear();
            if (releaseYear > currentYear) {
                throw new IllegalArgumentException("Release year cannot be in the future.");
            }

            LocalDate dateWatched = (dateWatchedStr == null || dateWatchedStr.isBlank())
                    ? null : LocalDate.parse(dateWatchedStr);

            Integer rating = (ratingStr == null || ratingStr.isBlank())
                    ? null : Integer.parseInt(ratingStr);

            if (rating != null && (rating < 1 || rating > 10)) {
                throw new IllegalArgumentException("Rating must be between 1 and 10.");
            }

            // Build and persist the Movie object
            Movie movie = new Movie(title, language, genre, releaseYear);
            movie.setDateWatched(dateWatched);
            movie.setRating(rating);

            movieDAO.create(movie);

            // Redirect to movie list
            resp.sendRedirect(req.getContextPath() + "/movies");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/views/add_movie.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "Unexpected error occurred while adding the movie.");
            req.getRequestDispatcher("/views/add_movie.jsp").forward(req, resp);
        }
    }
}
