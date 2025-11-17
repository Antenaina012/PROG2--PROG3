package org.example;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GradeServiceTest {

    @Test
    public void testAddGrade() {
        GradeService service = new GradeService();
        Grade g = new Grade("Test", 12);

        service.addGrade(g);


        assertEquals(1, service.getAllGrades().size());
    }

    @Test
    public void testCalculateAverage() {
        GradeService service = new GradeService();
        service.addGrade(new Grade("Java", 10));
        service.addGrade(new Grade("Maths", 14));


        double avg = service.calculateAverage();


        assertTrue(avg > 11 && avg < 13);
    }

    @Test
    public void testEmptyAverage() {
        GradeService service = new GradeService();


        assertEquals(0, service.calculateAverage());
    }
}
