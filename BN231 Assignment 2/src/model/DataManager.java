package model;

import java.util.ArrayList;

public class DataManager {

    public static ArrayList<Student> students = FileManager.loadStudents();
    public static ArrayList<Unit> units = FileManager.loadUnits();
    public static ArrayList<Instructor> instructors = FileManager.loadInstructors();
    public static ArrayList<Term> terms = FileManager.loadTerms();
    public static ArrayList<UnitOffering> unitOfferings = FileManager.loadUnitOfferings(units, instructors, terms);
    public static ArrayList<Enrollment> enrollments = FileManager.loadEnrollments(students, unitOfferings);

    private DataManager() {
        // Utility class
    }

    public static void clearAll() {
        students.clear();
        units.clear();
        instructors.clear();
        terms.clear();
        unitOfferings.clear();
        enrollments.clear();
    }

    public static void reloadAll() {
        students = FileManager.loadStudents();
        units = FileManager.loadUnits();
        instructors = FileManager.loadInstructors();
        terms = FileManager.loadTerms();
        unitOfferings = FileManager.loadUnitOfferings(units, instructors, terms);
        enrollments = FileManager.loadEnrollments(students, unitOfferings);
    }
}
