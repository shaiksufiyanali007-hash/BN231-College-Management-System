package test;

import model.DataManager;
import model.FileManager;
import model.Student;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class DataManagerTest {

    @Before
    public void setup() {
        FileManager.setBaseDirectory("test-data");
        DataManager.clearAll();
    }

    @After
    public void teardown() {
        DataManager.clearAll();
        FileManager.setBaseDirectory(".");
    }

    @Test
    public void testArrayListStorage() {
        DataManager.students.add(new Student("MIT230387", "Samir Simkhada"));
        assertEquals(1, DataManager.students.size());
    }
}
