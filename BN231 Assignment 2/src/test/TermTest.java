package test;

import model.Term;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

public class TermTest {

    @Before
    public void setup() {
    }

    @After
    public void teardown() {
    }

    @Test
    public void testTermConstructorAndGetters() {
        Term term = new Term("T1-2026", "Trimester 1", 2026);
        assertEquals("T1-2026", term.getTermId());
        assertEquals("Trimester 1", term.getTermName());
        assertEquals(2026, term.getYear());
    }
}
