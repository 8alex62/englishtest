package com.englishtest.englishtest.servlets;

import com.englishtest.englishtest.pojos.Joueur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "finServlet", value = "/fin")
public class FinServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        Joueur joueur = (Joueur) session.getAttribute("joueur");
        Boolean partieGagnee = (Boolean) session.getAttribute("partieGagnee");

        request.setAttribute("joueur", joueur);
        request.setAttribute("partieGagnee", partieGagnee);

        request.getRequestDispatcher("/WEB-INF/fin.jsp").forward(request, response);
    }
}