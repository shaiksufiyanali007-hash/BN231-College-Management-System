package test;

import java.time.LocalDate;
import model.Enrollment;
import model.Instructor;
import model.Student;
import model.Term;
import model.Unit;
import model.UnitOffering;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class EnrollmentTest {

    @Before
    public void setup() {
    }

    @After
    public void teardown() {
    }

    @Test
    public void testEnrollmentConstructor() {
        Student student = new Student("MIT230387", "Samir Simkhada");
        Unit unit = new Unit("BN231", "Software Development", 6, "OOP", "None");
        Instructor instructor = new Instructor("INS001", "Dr Khan");
        Term term = new Term("T1-2026", "Trimester 1", 2026);
        UnitOffering offering = new UnitOffering("OFF001", unit, instructor, term, 30);
        Enrollment enrollment = new Enrollment("ENR001", student, offering, LocalDate.of(2026, 5, 31));

        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("MIT230387", enrollment.getStudent().getStudentId());
        assertEquals("OFF001", enrollment.getUnitOffering().getOfferingId());
        assertEquals("BN231", enrollment.getUnit().getCode());
    }
}
