package com.dataskate.servlet;

import com.dataskate.dao.MovieDAO;
import com.dataskate.dao.MovieDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/movies")
public class ListMoviesServlet extends HttpServlet {
    private final MovieDAO movieDAO = new MovieDAOImpl();    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("watchlist", movieDAO.findAllWatchlist());
        req.setAttribute("watchedMovies", movieDAO.findAllWatched());
        req.getRequestDispatcher("/views/list_movies.jsp").forward(req, resp);
    }
}
