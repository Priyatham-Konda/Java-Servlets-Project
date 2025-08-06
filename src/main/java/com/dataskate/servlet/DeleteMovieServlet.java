package com.dataskate.servlet;

import com.dataskate.dao.MovieDAO;
import com.dataskate.dao.MovieDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/movies/delete")
public class DeleteMovieServlet extends HttpServlet {
    private final MovieDAO movieDAO = new MovieDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String movieId = req.getParameter("id");
            if (movieId == null || movieId.trim().isEmpty()) {
                throw new IllegalArgumentException("Movie ID is required");
            }

            movieDAO.delete(Long.parseLong(movieId));
            resp.sendRedirect(req.getContextPath() + "/movies");
        } catch (Exception e) {
            req.setAttribute("error", "Failed to delete movie: " + e.getMessage());
            req.getRequestDispatcher("/views/list_movies.jsp").forward(req, resp);
        }
    }
}
