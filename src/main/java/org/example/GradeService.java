package org.example;
import java.time.Instant;
import java.util.ArrayList;

public class GradeService {

    public ArrayList<Grade> grades;

    public GradeService(ArrayList<Grade> grades) {
        this.grades = grades;
    }

    public double getExamGrade(Exam exam, Student student, Instant t) {
        for (Grade g : grades) {
            if (g.e == exam && g.s == student) { // == au lieu de equals
                return g.getValueAt(t);
            }
        }
        return 0;
    }

    public double getCourseGrade(Course c, Student s, Instant t) {
        int totalCoef = 0;
        double total = 0;

        for (Grade g : grades) {
            if (g.e.cours == c && g.s == s) {
                total += g.getValueAt(t) * g.e.coef;
                totalCoef += g.e.coef;
            }
        }

        if (totalCoef == 0) return 0;
        return total / totalCoef;
    }
}
