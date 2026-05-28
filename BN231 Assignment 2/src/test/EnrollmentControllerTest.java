package test;

import controller.EnrollmentController;
import model.DataManager;
import model.FileManager;
import model.Instructor;
import model.Student;
import model.Term;
import model.Unit;
import model.UnitOffering;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class EnrollmentControllerTest {

    private EnrollmentController controller;
    private Student student;
    private UnitOffering offering;

    @Before
    public void setup() {
        FileManager.setBaseDirectory("test-data");
        DataManager.clearAll();
        controller = new EnrollmentController();
        student = new Student("MIT230387", "Samir Simkhada");
        Unit unit = new Unit("BN231", "Software Development", 6, "OOP", "None");
        Instructor instructor = new Instructor("INS001", "Dr Khan");
        Term term = new Term("T1-2026", "Trimester 1", 2026);
        offering = new UnitOffering("OFF001", unit, instructor, term, 30);
        DataManager.students.add(student);
        DataManager.units.add(unit);
        DataManager.instructors.add(instructor);
        DataManager.terms.add(term);
        DataManager.unitOfferings.add(offering);
    }

    @After
    public void teardown() {
        DataManager.clearAll();
        FileManager.setBaseDirectory(".");
    }

    @Test
    public void testCreateEnrollment() {
        assertNotNull(controller.createEnrollment(student, offering));
        assertEquals(1, DataManager.enrollments.size());
    }

    @Test
    public void testDuplicateEnrollmentIsRejected() {
        controller.createEnrollment(student, offering);
        assertNull(controller.createEnrollment(student, offering));
        assertEquals(1, DataManager.enrollments.size());
    }

    @Test
    public void testFilterEnrollmentByStudent() {
        controller.createEnrollment(student, offering);
        assertEquals(1, controller.getEnrollmentsByStudent("MIT230387").size());
    }

    @Test
    public void testFilterEnrollmentByOffering() {
        controller.createEnrollment(student, offering);
        assertEquals(1, controller.getEnrollmentsByOffering("OFF001").size());
    }
}
