package test;

import model.Instructor;
import model.Term;
import model.Unit;
import model.UnitOffering;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class UnitOfferingTest {

    @Before
    public void setup() {
    }

    @After
    public void teardown() {
    }

    @Test
    public void testUnitOfferingConstructor() {
        Unit unit = new Unit("BN231", "Software Development", 6, "OOP", "None");
        Instructor instructor = new Instructor("INS001", "Dr Khan");
        Term term = new Term("T1-2026", "Trimester 1", 2026);
        UnitOffering offering = new UnitOffering("OFF001", unit, instructor, term, 30);

        assertEquals("OFF001", offering.getOfferingId());
        assertEquals("BN231", offering.getUnit().getCode());
        assertEquals("INS001", offering.getInstructor().getInstructorId());
        assertEquals("T1-2026", offering.getTerm().getTermId());
        assertEquals(30, offering.getCapacity());
    }
}
