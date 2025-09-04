package com.englishtest.englishtest.pojos;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    private String reponsePreterit;

    @Column
    private String reponseParticipePasse;

    @Column
    private LocalDateTime dateEnvoi;

    @Column
    private LocalDateTime dateReponse;

    @ManyToOne
    private Partie partie;

    public Partie getPartie() {
        return partie;
    }

    public void setPartie(Partie partie) {
        this.partie = partie;
    }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", reponsePreterit='" + reponsePreterit + '\'' +
                ", reponseParticipePasse='" + reponseParticipePasse + '\'' +
                ", dateEnvoi=" + dateEnvoi +
                ", dateReponse=" + dateReponse +
                ", partie=" + partie +
                '}';
    }
}
