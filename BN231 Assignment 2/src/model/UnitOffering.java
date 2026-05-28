package model;

public class UnitOffering {

    private String offeringId;
    private Unit unit;
    private Instructor instructor;
    private Term term;
    private int capacity;

    // Backward-compatible constructor used by older code/tests
    public UnitOffering(Unit unit, Instructor instructor) {
        this(unit.getCode() + "-OFF", unit, instructor, new Term("T1", "Trimester 1", 2026), 30);
    }

    public UnitOffering(String offeringId, Unit unit, Instructor instructor, Term term, int capacity) {
        this.offeringId = offeringId;
        this.unit = unit;
        this.instructor = instructor;
        this.term = term;
        this.capacity = capacity;
    }

    public String getOfferingId() {
        return offeringId;
    }

    public Unit getUnit() {
        return unit;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public Term getTerm() {
        return term;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setOfferingId(String offeringId) {
        this.offeringId = offeringId;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public void setTerm(Term term) {
        this.term = term;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return offeringId + " - " + unit.getCode() + " (" + term.getTermName() + " " + term.getYear() + ")";
    }
}
