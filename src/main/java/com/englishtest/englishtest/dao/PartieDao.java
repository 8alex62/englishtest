package com.englishtest.englishtest.dao;

import com.englishtest.englishtest.pojos.Partie;
import com.englishtest.englishtest.utilities.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class PartieDao extends Dao {

    public Partie findById(Long id) {
        Partie partie = null;
        try {
            session = openSession();
            partie = (Partie)session.get(Partie.class, id);
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return partie;
    }

    public List<Partie> findAll() {
        List<Partie> parties = null;
        try {
            session = openSession();
            parties = session.createQuery("select p from Partie p").list();
        } catch (Exception ex) {
            throw ex;
        } finally {
            closeSession();
        }
        return parties;
    }

    public Partie create(Partie partie) {
        Transaction transaction = null;
        try {
            session = openSession();
            transaction = session.beginTransaction();
            session.persist(partie);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
        return partie;
    }

    public Partie update(Partie partie) {
        Transaction transaction = null;
        try {
            session = openSession();
            transaction = session.beginTransaction();
            session.merge(partie);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            closeSession();
        }
        return partie;
    }

    public void delete(Partie partie) {
        Transaction transaction = null;
        try {
            session = openSession();
            transaction = session.beginTransaction();
            session.remove(partie);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw ex;
        }
        finally {
            closeSession();
        }
    }


        public List<Partie> getHallOfFame() {
            Session session = HibernateUtil.getSessionFactory().openSession();
            Query<Partie> query = session.createQuery("FROM Partie p ORDER BY p.score DESC", Partie.class);
            query.setMaxResults(3);
            List<Partie> parties = query.list();
            session.close();
            return parties;
        }
}
