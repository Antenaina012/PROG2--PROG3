package org.example;

import java.time.LocalDate;

public class Student {
    public int id;
    public String name;
    public LocalDate birth;
    public String mail;
    public String phone;
    public String group;
    public Tutor tutor;

    public Student(int id, String name, LocalDate birth, String mail, String phone, String group, Tutor tutor) {
        this.id = id;
        this.name = name;
        this.birth = birth;
        this.mail = mail;
        this.phone = phone;
        this.group = group;
        this.tutor = tutor;
    }
}

