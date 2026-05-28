package test;

import model.Student;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class StudentTest {

    @Before
    public void setup() {
    }

    @After
    public void teardown() {
    }

    @Test
    public void testStudentConstructorAndGetters() {
        Student student = new Student("MIT230387", "Samir Simkhada");
        assertEquals("MIT230387", student.getStudentId());
        assertEquals("Samir Simkhada", student.getName());
    }

    @Test
    public void testStudentToString() {
        Student student = new Student("MIT230387", "Samir Simkhada");
        assertEquals("MIT230387 - Samir Simkhada", student.toString());
    }
}
