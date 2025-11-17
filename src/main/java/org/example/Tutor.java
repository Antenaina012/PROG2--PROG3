package org.example;

import java.time.LocalDate;

public class Tutor {
    public int id;
    public String nom;
    public String prenom;
    public LocalDate naissance;
    public String email;
    public String tel;
    public String lien;

    public Tutor(int id, String nom, String prenom, LocalDate naissance, String email, String tel, String lien) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.naissance = naissance;
        this.email = email;
        this.tel = tel;
        this.lien = lien;
    }
}
