package com.englishtest.englishtest.servlets;

import com.englishtest.englishtest.pojos.Joueur;
import com.englishtest.englishtest.pojos.Partie;
import com.englishtest.englishtest.pojos.Verbe;
import com.englishtest.englishtest.services.VerbeService;
import com.englishtest.englishtest.services.PartieService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet(name = "jeuServlet", value = "/jeu")
public class JeuServlet extends HttpServlet {

    private VerbeService verbeService;
    private PartieService partieService;


    @Override
    public void init() throws ServletException {
        super.init();
        this.verbeService = new VerbeService();
        this.partieService = new PartieService();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();


        Joueur joueur = (Joueur) session.getAttribute("joueur");
        if (joueur == null) {
            response.sendRedirect("index");
            return;
        }


        Partie partie = (Partie) session.getAttribute("partie");
        if (partie == null) {
            partie = new Partie();
            partie.setJoueur(joueur);
            partie.setScore(0);
            partieService.addPartie(partie);
            session.setAttribute("partie", partie);
        }

        List<Verbe> verbesNonTrouves = (List<Verbe>) session.getAttribute("verbesNonTrouves");
        if (verbesNonTrouves == null || verbesNonTrouves.isEmpty()) {

            verbesNonTrouves = verbeService.getVerbes();
            session.setAttribute("verbesNonTrouves", verbesNonTrouves);
        }


        if (verbesNonTrouves.isEmpty()) {
            session.setAttribute("partieGagnee", true);
            response.sendRedirect("fin");
            return;
        }


        Verbe verbe = verbeService.findRandomVerbe(verbesNonTrouves);


        session.setAttribute("verbeActuel", verbe);
        session.setAttribute("heureDebutQuestion", new Date());

        this.getServletContext().getRequestDispatcher("/WEB-INF/jeu.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();


        Partie partie = (Partie) session.getAttribute("partie");
        Verbe verbeActuel = (Verbe) session.getAttribute("verbeActuel");
        Date heureDebutQuestion = (Date) session.getAttribute("heureDebutQuestion");
        List<Verbe> verbesNonTrouves = (List<Verbe>) session.getAttribute("verbesNonTrouves");

        long tempsEcoule = new Date().getTime() - heureDebutQuestion.getTime();
        if (tempsEcoule > 60000) {
            session.setAttribute("partieGagnee", false);
            response.sendRedirect("fin");
            return;
        }


        String preteritSaisi = request.getParameter("preterit");
        String participePasseSaisi = request.getParameter("participePasse");


        if (preteritSaisi != null && preteritSaisi.equalsIgnoreCase(verbeActuel.getPreterit()) &&
                participePasseSaisi != null && participePasseSaisi.equalsIgnoreCase(verbeActuel.getParticipePasse())) {



            int nouveauScore = partie.getScore() + 1;
            partie.setScore(nouveauScore);

            int nouveauMiniScore = partie.getMiniScore() + 1;
            partie.setMiniScore(nouveauMiniScore);

            partieService.updatePartie(partie);

            verbesNonTrouves.remove(verbeActuel);
            session.setAttribute("verbesNonTrouves", verbesNonTrouves);

            if (partie.getMiniScore() >= 5) {
                session.setAttribute("felicitation", true);
                partie.setMiniScore(0) ;
            }

            if (verbesNonTrouves.isEmpty()) {
                session.setAttribute("partieGagnee", true);
                response.sendRedirect("fin");
            } else {
                response.sendRedirect("jeu");
            }

        } else {

            session.setAttribute("partieGagnee", false);
            response.sendRedirect("fin");
        }
    }
}

