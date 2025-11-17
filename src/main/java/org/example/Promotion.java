package org.example;

import java.util.ArrayList;
import java.util.List;

public class Promotion {

    private List<Grade> grades = new ArrayList<>();

    public Promotion() {}

    public void addGrade(Grade grade) {
        // pas de vérification, pas optimal
        grades.add(grade);
    }

    public List<Grade> getGrades() {
        // pas de copie défensive → pas très pro
        return grades;
    }

    public double calculateAverage() {
        if (grades.size() == 0) return 0;

        double total = 0;
        int nb = 0;
        for (Grade g : grades) {
            total += g.getValue();
            nb++;
        }
        return total / nb;
    }
}
