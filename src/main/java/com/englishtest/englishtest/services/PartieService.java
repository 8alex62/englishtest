package com.englishtest.englishtest.services;

import com.englishtest.englishtest.dao.PartieDao;
import com.englishtest.englishtest.pojos.Partie;
import java.util.List;

public class PartieService {
    private PartieDao partieDao = new PartieDao();

    public Partie addPartie(Partie partie) {
        return partieDao.create(partie);
    }

    public Partie updatePartie(Partie partie) {
        return partieDao.update(partie);
    }

    public void deletePartie(Partie partie) {
        partieDao.delete(partie);
    }

    public Partie getPartie(Long id) {
        return partieDao.findById(id);
    }

    public List<Partie> getParties() {
        return partieDao.findAll();
    }

    public List<Partie> getHallOfFame() {
        return partieDao.getHallOfFame();
    }
}