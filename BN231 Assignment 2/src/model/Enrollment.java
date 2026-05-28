package model;

import java.time.LocalDate;

public class Enrollment {

    private String enrollmentId;
    private Student student;
    private UnitOffering unitOffering;
    private LocalDate enrollmentDate;

    // Backward-compatible constructor used by older code/tests
    public Enrollment(Student student, Unit unit) {
        Instructor defaultInstructor = new Instructor("INS000", "Default Instructor");
        Term defaultTerm = new Term("T1", "Trimester 1", 2026);
        UnitOffering defaultOffering = new UnitOffering(unit.getCode() + "-OFF", unit, defaultInstructor, defaultTerm, 30);
        this.enrollmentId = student.getStudentId() + "-" + defaultOffering.getOfferingId();
        this.student = student;
        this.unitOffering = defaultOffering;
        this.enrollmentDate = LocalDate.now();
    }

    public Enrollment(String enrollmentId, Student student, UnitOffering unitOffering, LocalDate enrollmentDate) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.unitOffering = unitOffering;
        this.enrollmentDate = enrollmentDate;
    }

    public String getEnrollmentId() {
        return enrollmentId;
    }

    public Student getStudent() {
        return student;
    }

    public UnitOffering getUnitOffering() {
        return unitOffering;
    }

    // Backward-compatible helper for old views/tests
    public Unit getUnit() {
        return unitOffering.getUnit();
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    @Override
    public String toString() {
        return enrollmentId + " - " + student.getName() + " enrolled in " + unitOffering.getUnit().getCode();
    }
}
