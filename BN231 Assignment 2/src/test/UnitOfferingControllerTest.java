package test;

import controller.UnitOfferingController;
import model.DataManager;
import model.FileManager;
import model.Instructor;
import model.Term;
import model.Unit;
import model.UnitOffering;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class UnitOfferingControllerTest {

    private UnitOfferingController controller;
    private Unit unit;
    private Instructor instructor;
    private Term term;

    @Before
    public void setup() {
        FileManager.setBaseDirectory("test-data");
        DataManager.clearAll();
        controller = new UnitOfferingController();
        unit = new Unit("BN231", "Software Development", 6, "OOP", "None");
        instructor = new Instructor("INS001", "Dr Khan");
        term = new Term("T1-2026", "Trimester 1", 2026);
        DataManager.units.add(unit);
        DataManager.instructors.add(instructor);
        DataManager.terms.add(term);
    }

    @After
    public void teardown() {
        DataManager.clearAll();
        FileManager.setBaseDirectory(".");
    }

    @Test
    public void testCreateAndSearchOffering() {
        UnitOffering created = controller.createOffering("OFF001", unit, instructor, term, 30);
        assertNotNull(created);
        assertNotNull(controller.searchOfferingById("OFF001"));
    }

    @Test
    public void testFilterOfferingsByUnitCode() {
        controller.createOffering("OFF001", unit, instructor, term, 30);
        assertEquals(1, controller.filterOfferingsByUnitCode("BN231").size());
    }
}
