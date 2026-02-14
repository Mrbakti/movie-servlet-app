package com.example.lab34;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/movies")
public class MovieServlet extends HttpServlet {

    private static List<Movie> movies = new ArrayList<>();
    private static List<Movie> favorites = new ArrayList<>();

    static {
        movies.add(new Movie(1, "Интерстеллар", "Фантастика", 2014));
        movies.add(new Movie(2, "Начало", "Фантастика", 2010));
        movies.add(new Movie(3, "Побег из Шоушенка", "Драма", 1994));
        movies.add(new Movie(4, "Темный рыцарь", "Боевик", 2008));
        movies.add(new Movie(5, "Форрест Гамп", "Драма", 1994));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String search = req.getParameter("search");
        List<Movie> results = new ArrayList<>();

        if (search == null || search.isEmpty()) {
            results = movies;
        } else {
            for (Movie m : movies) {
                if (m.getTitle().toLowerCase().contains(search.toLowerCase())) {
                    results.add(m);
                }
            }
        }

        req.setAttribute("movies", results);
        req.setAttribute("favorites", favorites);
        req.getRequestDispatcher("/movies.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        int movieId = Integer.parseInt(req.getParameter("movieId"));

        if ("add".equals(action)) {
            for (Movie m : movies) {
                if (m.getId() == movieId && !favorites.contains(m)) {
                    favorites.add(m);
                    break;
                }
            }
        } else if ("remove".equals(action)) {
            favorites.removeIf(m -> m.getId() == movieId);
        }

        resp.sendRedirect("movies");
    }
}