package test;

import model.Unit;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class UnitTest {

    @Before
    public void setup() {
    }

    @After
    public void teardown() {
    }

    @Test
    public void testFullUnitConstructor() {
        Unit unit = new Unit("BN231", "Software Development Skills and Tools", 6, "OOP Java unit", "None");
        assertEquals("BN231", unit.getCode());
        assertEquals("Software Development Skills and Tools", unit.getName());
        assertEquals(6, unit.getCredits());
        assertEquals("OOP Java unit", unit.getDescription());
        assertEquals("None", unit.getPrerequisites());
    }

    @Test
    public void testUnitToString() {
        Unit unit = new Unit("BN231", "Software Development");
        assertEquals("BN231 - Software Development", unit.toString());
    }
}
