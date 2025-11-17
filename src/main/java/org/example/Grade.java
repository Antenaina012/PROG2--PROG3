package org.example;

import java.time.Instant;
import java.util.ArrayList;

public class Grade {
    public Student s;
    public Exam e;
    public ArrayList<GradeHistoryEntry> history;

    public Grade(Student s, Exam e, double value) {
        this.s = s;
        this.e = e;
        history = new ArrayList<>();
        history.add(new GradeHistoryEntry(value, Instant.now(), "init"));
    }

    public Grade(String test, int i) {
    }

    public void update(double value, Instant date, String reason) {
        history.add(new GradeHistoryEntry(value, date, reason));
    }

    public double getValueAt(Instant when) {
        double v = history.get(0).val;
        for (GradeHistoryEntry h : history) {
            if (h.date.isBefore(when) || h.date.equals(when)) {
                v = h.val;
            }
        }
        return v;
    }

    public double getValue() {
        return history.get(history.size() - 1).val;
    }
}
