package com.englishtest.englishtest.services;

import com.englishtest.englishtest.dao.VerbeDao;
import com.englishtest.englishtest.pojos.Verbe;
import java.util.List;
import java.util.Random;

public class VerbeService {
    private VerbeDao verbeDao = new VerbeDao();
    private Random random;

    public VerbeService() {
        this.random = new Random(); // Initialisation dans le constructeur
    }


    public Verbe addVerbe(Verbe verbe) {
        return verbeDao.create(verbe);
    }

    public Verbe updateVerbe(Verbe verbe) {
        return verbeDao.update(verbe);
    }

    public void deleteVerbe(Verbe verbe) {
        verbeDao.delete(verbe);
    }

    public Verbe getVerbe(Long id) {
        return verbeDao.findById(id);
    }

    public List<Verbe> getVerbes() {
        return verbeDao.findAll();
    }

    public Verbe findRandomVerbe(List<Verbe> verbes) {
        if (verbes == null || verbes.isEmpty()) {
            return null;
        }

        int randomIndex = this.random.nextInt(verbes.size());

        return verbes.get(randomIndex);
    }


}