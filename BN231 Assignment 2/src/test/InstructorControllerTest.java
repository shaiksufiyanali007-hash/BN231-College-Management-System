package test;

import controller.InstructorController;
import model.DataManager;
import model.FileManager;
import model.Instructor;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class InstructorControllerTest {

    private InstructorController controller;

    @Before
    public void setup() {
        FileManager.setBaseDirectory("test-data");
        DataManager.clearAll();
        controller = new InstructorController();
    }

    @After
    public void teardown() {
        DataManager.clearAll();
        FileManager.setBaseDirectory(".");
    }

    @Test
    public void testAddAndSearchInstructor() {
        controller.addInstructor(new Instructor("INS001", "Dr Khan"));
        Instructor result = controller.searchInstructorById("INS001");
        assertNotNull(result);
        assertEquals("Dr Khan", result.getName());
    }
}
