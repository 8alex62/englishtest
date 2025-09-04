package com.englishtest.englishtest.servlets;

import com.englishtest.englishtest.pojos.Joueur;
import com.englishtest.englishtest.services.JoueurService;
import com.englishtest.englishtest.services.VilleService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "inscriptionServlet", value = "/inscription")
public class InscriptionServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        VilleService villeService = new VilleService();
        request.setAttribute("villes", villeService.getVilles());
        this.getServletContext().getRequestDispatcher("/WEB-INF/inscription.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, NumberFormatException {
        HttpSession session = request.getSession();
        JoueurService joueurService = new JoueurService();
        VilleService villeService = new VilleService();

        String email = request.getParameter("email");
        String password = request.getParameter("motDePasse");
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String villeParam = request.getParameter("villeId");

        Joueur joueur = new Joueur();

        List<String> erreurs = new ArrayList<String>();

        if (email.isEmpty()) {
            erreurs.add("L'email est obligatoire");
        }
        if (password.isEmpty()) {
            erreurs.add("Le mot de passe est obligatoire");
        }
        if (nom.isEmpty()) {
            erreurs.add("Le nom est obligatoire");
        }
        if (prenom.isEmpty()) {
            erreurs.add("Le prenom est obligatoire");
        }

        try{
            int villeId = Integer.parseInt(villeParam);
            joueur.setVille(villeService.getVille((long)villeId));
        }
        catch (NumberFormatException e){
            erreurs.add("La sélèction d'une ville est obligatoire");
        }

        joueur.setNom(nom);
        joueur.setPrenom(prenom);
        joueur.setEmail(email);
        joueur.setNiveau("0");
        joueur.setMotDePasse(password);

        session.setAttribute("joueur", joueur);

        if (erreurs.isEmpty()) {
            joueurService.addJoueur(joueur);
            response.sendRedirect("index");
        }

        if (!erreurs.isEmpty()) {
            request.setAttribute("erreurs", erreurs);
            request.setAttribute("villes", villeService.getVilles());
            this.getServletContext().getRequestDispatcher("/WEB-INF/inscription.jsp").forward(request, response);
        }
    }
}
