package com.englishtest.englishtest.servlets;

import com.englishtest.englishtest.pojos.Joueur;
import com.englishtest.englishtest.pojos.Partie;
import com.englishtest.englishtest.services.JoueurService;
import com.englishtest.englishtest.services.PartieService;
import com.englishtest.englishtest.utilities.HibernateUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "indexServlet", urlPatterns = {"", "/index"})
public class IndexServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        PartieService partieService = new PartieService();
        List<Partie> hallOfFame = partieService.getHallOfFame();
        request.setAttribute("hallOfFame", hallOfFame);

        this.getServletContext().getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        JoueurService joueurService = new JoueurService();

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String erreurs ="";

        if (email.isEmpty() || password.isEmpty()) {
            erreurs += "Email ou mot de passe non renseigné !";
        }

        if (erreurs.isEmpty()) {
            Joueur joueur = joueurService.getJoueurByEmail(email);

            if (joueur != null) {

                if (joueur.getMotDePasse().equals(password)) {
                    session.setAttribute("joueur", joueur);
                    response.sendRedirect("jeu");
                }
                else {
                    erreurs += "Email ou mot de passe incorrect !";
                }
            }
            else {
                erreurs += "Email ou mot de passe incorrect !";
            }
        }

        if (!erreurs.isEmpty()) {
            request.setAttribute("erreurs", erreurs);
            this.getServletContext().getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
        }
    }
}
