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

@WebServlet("/movies/mark-watched")
public class MarkWatchedServlet extends HttpServlet {
    private final MovieDAO movieDAO = new MovieDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String movieId = req.getParameter("id");
            if (movieId == null || movieId.trim().isEmpty()) {
                throw new IllegalArgumentException("Movie ID is required");
            }

            Movie movie = movieDAO.findById(Long.parseLong(movieId));
            if (movie == null) {
                throw new IllegalArgumentException("Movie not found");
            }

            // Set today as the watched date
            movie.setDateWatched(LocalDate.now());
            movieDAO.update(movie);

            resp.sendRedirect(req.getContextPath() + "/movies");
        } catch (Exception e) {
            req.setAttribute("error", "Failed to mark movie as watched: " + e.getMessage());
            req.getRequestDispatcher("/views/list_movies.jsp").forward(req, resp);
        }
    }
}
