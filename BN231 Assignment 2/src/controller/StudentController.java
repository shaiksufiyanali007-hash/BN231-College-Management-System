package controller;

import model.DataManager;
import model.FileManager;
import model.Student;

public class StudentController {

    public boolean addStudent(Student student) {
        if (student == null || student.getStudentId().trim().isEmpty() || student.getName().trim().isEmpty()) {
            return false;
        }
        if (searchStudentById(student.getStudentId()) != null) {
            return false;
        }
        DataManager.students.add(student);
        FileManager.saveStudents(DataManager.students);
        return true;
    }

    // Linear search algorithm
    public Student searchStudentById(String studentId) {
        if (studentId == null) return null;
        for (Student s : DataManager.students) {
            if (s.getStudentId().equalsIgnoreCase(studentId.trim())) {
                return s;
            }
        }
        return null;
    }

    // Sorting algorithm using compareToIgnoreCase
    public void sortStudentsByName() {
        DataManager.students.sort((s1, s2) -> s1.getName().compareToIgnoreCase(s2.getName()));
        FileManager.saveStudents(DataManager.students);
    }
}
