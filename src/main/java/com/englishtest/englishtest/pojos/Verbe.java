package com.englishtest.englishtest.pojos;

import jakarta.persistence.*;

@Entity
public class Verbe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    private String baseVerbale;

    @Column
    private String preterit;

    @Column
    private String participePasse;

    @Column
    private String traduction;

    public Verbe() {
    }

    public Verbe(String baseVerbale, String preterit, String participePasse, String traduction) {
        this.baseVerbale = baseVerbale;
        this.preterit = preterit;
        this.participePasse = participePasse;
        this.traduction = traduction;
    }

    public String getTraduction() {
        return traduction;
    }

    public void setTraduction(String traduction) {
        this.traduction = traduction;
    }

    public String getParticipePasse() {
        return participePasse;
    }

    public void setParticipePasse(String participePasse) {
        this.participePasse = participePasse;
    }

    public String getPreterit() {
        return preterit;
    }

    public void setPreterit(String preterit) {
        this.preterit = preterit;
    }

    public String getBaseVerbale() {
        return baseVerbale;
    }

    public void setBaseVerbale(String baseVerbale) {
        this.baseVerbale = baseVerbale;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Verbe{" +
                "id=" + id +
                ", baseVerbale='" + baseVerbale + '\'' +
                ", preterit='" + preterit + '\'' +
                ", participePasse='" + participePasse + '\'' +
                ", traduction='" + traduction + '\'' +
                '}';
    }
}
