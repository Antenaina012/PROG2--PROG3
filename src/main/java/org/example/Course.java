package org.example;

public class Course {
    public int id;
    public String lable; // faute
    public int credit;
    public Teacher teacher;

    public Course(int id, String lable, int credit, Teacher teacher) {
        this.id = id;
        this.lable = lable;
        this.credit = credit;
        this.teacher = teacher;
    }
}
