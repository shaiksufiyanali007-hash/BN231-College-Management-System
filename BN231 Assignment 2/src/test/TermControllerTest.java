package test;

import controller.TermController;
import model.DataManager;
import model.FileManager;
import model.Term;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class TermControllerTest {

    private TermController controller;

    @Before
    public void setup() {
        FileManager.setBaseDirectory("test-data");
        DataManager.clearAll();
        controller = new TermController();
    }

    @After
    public void teardown() {
        DataManager.clearAll();
        FileManager.setBaseDirectory(".");
    }

    @Test
    public void testAddAndSearchTerm() {
        controller.addTerm(new Term("T1-2026", "Trimester 1", 2026));
        Term result = controller.searchTermById("T1-2026");
        assertNotNull(result);
        assertEquals("Trimester 1", result.getTermName());
    }
}
