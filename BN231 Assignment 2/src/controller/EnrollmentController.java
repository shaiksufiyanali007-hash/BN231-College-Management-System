package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import model.DataManager;
import model.Enrollment;
import model.FileManager;
import model.Student;
import model.UnitOffering;

public class EnrollmentController {

    public boolean addEnrollment(Enrollment enrollment) {
        if (enrollment == null || enrollment.getStudent() == null || enrollment.getUnitOffering() == null) {
            return false;
        }
        if (isAlreadyEnrolled(enrollment.getStudent(), enrollment.getUnitOffering())) {
            return false;
        }
        if (countEnrollmentsForOffering(enrollment.getUnitOffering()) >= enrollment.getUnitOffering().getCapacity()) {
            return false;
        }
        DataManager.enrollments.add(enrollment);
        FileManager.saveEnrollments(DataManager.enrollments);
        return true;
    }

    public Enrollment createEnrollment(Student student, UnitOffering offering) {
        String enrollmentId = student.getStudentId() + "-" + offering.getOfferingId();
        Enrollment enrollment = new Enrollment(enrollmentId, student, offering, LocalDate.now());
        return addEnrollment(enrollment) ? enrollment : null;
    }

    public ArrayList<Enrollment> getEnrollmentsByStudent(String studentId) {
        ArrayList<Enrollment> results = new ArrayList<>();
        if (studentId == null) return results;
        for (Enrollment e : DataManager.enrollments) {
            if (e.getStudent().getStudentId().equalsIgnoreCase(studentId.trim())) {
                results.add(e);
            }
        }
        return results;
    }

    public ArrayList<Enrollment> getEnrollmentsByOffering(String offeringId) {
        ArrayList<Enrollment> results = new ArrayList<>();
        if (offeringId == null) return results;
        for (Enrollment e : DataManager.enrollments) {
            if (e.getUnitOffering().getOfferingId().equalsIgnoreCase(offeringId.trim())) {
                results.add(e);
            }
        }
        return results;
    }

    public String generateEnrollmentReport() {
        StringBuilder report = new StringBuilder();
        report.append("Student Enrollment and Class Allocation Report\n");
        report.append("================================================\n");
        for (Enrollment e : DataManager.enrollments) {
            report.append(e.getStudent().getStudentId()).append(" - ")
                    .append(e.getStudent().getName()).append(" | ")
                    .append(e.getUnitOffering().getUnit().getCode()).append(" - ")
                    .append(e.getUnitOffering().getUnit().getName()).append(" | Instructor: ")
                    .append(e.getUnitOffering().getInstructor().getName()).append(" | Term: ")
                    .append(e.getUnitOffering().getTerm().getTermName()).append(" ")
                    .append(e.getUnitOffering().getTerm().getYear()).append("\n");
        }
        return report.toString();
    }

    private boolean isAlreadyEnrolled(Student student, UnitOffering offering) {
        for (Enrollment e : DataManager.enrollments) {
            if (e.getStudent().getStudentId().equalsIgnoreCase(student.getStudentId()) &&
                    e.getUnitOffering().getOfferingId().equalsIgnoreCase(offering.getOfferingId())) {
                return true;
            }
        }
        return false;
    }

    private int countEnrollmentsForOffering(UnitOffering offering) {
        int count = 0;
        for (Enrollment e : DataManager.enrollments) {
            if (e.getUnitOffering().getOfferingId().equalsIgnoreCase(offering.getOfferingId())) {
                count++;
            }
        }
        return count;
    }
}
