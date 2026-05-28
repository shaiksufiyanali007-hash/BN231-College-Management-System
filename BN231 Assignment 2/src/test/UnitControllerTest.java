package test;

import controller.UnitController;
import model.DataManager;
import model.FileManager;
import model.Unit;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class UnitControllerTest {

    private UnitController controller;

    @Before
    public void setup() {
        FileManager.setBaseDirectory("test-data");
        DataManager.clearAll();
        controller = new UnitController();
    }

    @After
    public void teardown() {
        DataManager.clearAll();
        FileManager.setBaseDirectory(".");
    }

    @Test
    public void testAddUnit() {
        boolean added = controller.addUnit(new Unit("BN231", "Software Development", 6, "OOP", "None"));
        assertTrue(added);
        assertEquals(1, DataManager.units.size());
    }

    @Test
    public void testSearchUnitByCode() {
        controller.addUnit(new Unit("BN231", "Software Development", 6, "OOP", "None"));
        Unit result = controller.searchUnitByCode("BN231");
        assertNotNull(result);
        assertEquals("Software Development", result.getName());
    }

    @Test
    public void testSortUnitsByName() {
        controller.addUnit(new Unit("BN302", "Z Networking"));
        controller.addUnit(new Unit("BN101", "A Programming"));
        controller.sortUnitsByName();
        assertEquals("A Programming", DataManager.units.get(0).getName());
    }
}
