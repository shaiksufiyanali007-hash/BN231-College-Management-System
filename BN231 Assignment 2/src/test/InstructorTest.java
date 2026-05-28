package test;

import model.Instructor;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class InstructorTest {

    @Before
    public void setup() {
    }

    @After
    public void teardown() {
    }

    @Test
    public void testInstructorConstructorAndGetters() {
        Instructor instructor = new Instructor("INS001", "Dr Khan");
        assertEquals("INS001", instructor.getInstructorId());
        assertEquals("Dr Khan", instructor.getName());
    }
}
