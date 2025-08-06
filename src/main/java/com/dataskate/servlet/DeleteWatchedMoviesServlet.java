package com.dataskate.servlet;

import com.dataskate.dao.MovieDAO;
import com.dataskate.dao.MovieDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/movies/delete-watched")
public class DeleteWatchedMoviesServlet extends HttpServlet {
    private final MovieDAO movieDAO = new MovieDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            movieDAO.deleteAllWatched();
            resp.sendRedirect(req.getContextPath() + "/movies");
        } catch (Exception e) {
            req.setAttribute("error", "Failed to delete watched movies: " + e.getMessage());
            req.getRequestDispatcher("/views/list_movies.jsp").forward(req, resp);
        }
    }
}
