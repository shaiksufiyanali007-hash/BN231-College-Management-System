package test;

import controller.StudentController;
import model.DataManager;
import model.FileManager;
import model.Student;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class StudentControllerTest {

    private StudentController controller;

    @Before
    public void setup() {
        FileManager.setBaseDirectory("test-data");
        DataManager.clearAll();
        controller = new StudentController();
    }

    @After
    public void teardown() {
        DataManager.clearAll();
        FileManager.setBaseDirectory(".");
    }

    @Test
    public void testAddStudent() {
        boolean added = controller.addStudent(new Student("MIT230387", "Samir Simkhada"));
        assertTrue(added);
        assertEquals(1, DataManager.students.size());
    }

    @Test
    public void testDuplicateStudentIsRejected() {
        controller.addStudent(new Student("MIT230387", "Samir Simkhada"));
        boolean duplicate = controller.addStudent(new Student("MIT230387", "Another Name"));
        assertFalse(duplicate);
        assertEquals(1, DataManager.students.size());
    }

    @Test
    public void testSearchStudentById() {
        controller.addStudent(new Student("MIT230387", "Samir Simkhada"));
        Student result = controller.searchStudentById("MIT230387");
        assertNotNull(result);
        assertEquals("Samir Simkhada", result.getName());
    }

    @Test
    public void testSortStudentsByName() {
        controller.addStudent(new Student("S002", "Zara"));
        controller.addStudent(new Student("S001", "Aman"));
        controller.sortStudentsByName();
        assertEquals("Aman", DataManager.students.get(0).getName());
    }
}
