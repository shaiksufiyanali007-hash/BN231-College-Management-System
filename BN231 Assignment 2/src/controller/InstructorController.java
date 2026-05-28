package controller;

import model.DataManager;
import model.FileManager;
import model.Instructor;

public class InstructorController {

    public boolean addInstructor(Instructor instructor) {
        if (instructor == null || instructor.getInstructorId().trim().isEmpty() || instructor.getName().trim().isEmpty()) {
            return false;
        }
        if (searchInstructorById(instructor.getInstructorId()) != null) {
            return false;
        }
        DataManager.instructors.add(instructor);
        FileManager.saveInstructors(DataManager.instructors);
        return true;
    }

    public Instructor searchInstructorById(String instructorId) {
        if (instructorId == null) return null;
        for (Instructor instructor : DataManager.instructors) {
            if (instructor.getInstructorId().equalsIgnoreCase(instructorId.trim())) {
                return instructor;
            }
        }
        return null;
    }

    public void sortInstructorsByName() {
        DataManager.instructors.sort((i1, i2) -> i1.getName().compareToIgnoreCase(i2.getName()));
        FileManager.saveInstructors(DataManager.instructors);
    }
}
