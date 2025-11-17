package org.example;

import java.time.Instant;

public class Exam {
    public int id;
    public String titre;
    public Course cours;
    public Instant date;
    public int coef;

    public Exam(int id, String titre, Course cours, Instant date, int coef) {
        this.id = id;
        this.titre = titre;
        this.cours = cours;
        this.date = date;
        this.coef = coef;
    }
}
