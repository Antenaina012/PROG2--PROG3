package org.example;

import java.time.Instant;

public class GradeHistoryEntry {
    public double val;
    public Instant date;
    public String reason;

    public GradeHistoryEntry(double val, Instant date, String reason) {
        this.val = val;
        this.date = date;
        this.reason = reason;
    }
}
