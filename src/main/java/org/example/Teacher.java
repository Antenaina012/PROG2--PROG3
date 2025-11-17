package org.example;

import java.time.LocalDate;

public class Teacher {
    public int id;
    public String nom;
    public String prenom;
    public LocalDate date;
    public String email;
    public String tel;
    public String specialitee;

    public Teacher(int id, String nom, String prenom, LocalDate date, String email,
                   String tel, String specialitee) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.date = date;
        this.email = email;
        this.tel = tel;
        this.specialitee = specialitee;
    }
}
