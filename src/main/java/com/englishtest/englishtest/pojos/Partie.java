package com.englishtest.englishtest.pojos;

import jakarta.persistence.*;

@Entity
public class Partie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private int score;

    @Transient
    private int miniScore;


    @ManyToOne
    private Joueur joueur;

    public Partie() {
    }

    public Partie(Joueur joueur) {
        this.joueur = joueur;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }

    public int getMiniScore() {
        return miniScore;
    }

    public void setMiniScore(int miniScore) {
        this.miniScore = miniScore;
    }

    @Override
    public String toString() {
        return "Partie{" +
                "id=" + id +
                ", score=" + score +
                ", joueur=" + joueur +
                '}';
    }
}
